package me.rerere.rikkahub.data.db

import android.content.Context
import android.util.Log
import androidx.sqlite.db.SupportSQLiteOpenHelper
import io.requery.android.database.DatabaseErrorHandler
import io.requery.android.database.sqlite.RequerySQLiteOpenHelperFactory
import io.requery.android.database.sqlite.SQLiteCustomExtension
import io.requery.android.database.sqlite.SQLiteDatabase
import io.requery.android.database.sqlite.SQLiteDatabaseConfiguration
import io.requery.android.database.sqlite.SQLiteOpenHelper
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Use the same SQLite extensions for the live database and backup validation. */
internal object SQLiteConfiguration {
    const val DATABASE_NAME = "rikka_hub"

    fun configure(context: Context, configuration: SQLiteDatabaseConfiguration): SQLiteDatabaseConfiguration {
        configuration.customExtensions.add(
            SQLiteCustomExtension(context.applicationInfo.nativeLibraryDir + "/libsimple", null)
        )
        return configuration
    }

    /**
     * 打开数据库的工厂：跟上游 RequerySQLiteOpenHelperFactory 一样（同样的自定义扩展），
     * 只是把 DatabaseErrorHandler 换成「先备份现场、再删库重建」的 [BackupFirstDatabaseErrorHandler]。
     *
     * 为什么：2026-12-16 01:03 那次，库被判损坏后默认处理器直接把库文件删掉，
     * 重启后只剩一个空库，全部对话都没了。现在至少先把 db / -wal / -shm 抄出去留底。
     */
    fun openHelperFactory(context: Context): SupportSQLiteOpenHelper.Factory {
        val options = listOf(RequerySQLiteOpenHelperFactory.ConfigurationOptions { configure(context, it) })
        return object : SupportSQLiteOpenHelper.Factory {
            override fun create(config: SupportSQLiteOpenHelper.Configuration): SupportSQLiteOpenHelper =
                SafeSQLiteOpenHelper(config.context, config.name, config.callback, options)
        }
    }
}

private class SafeSQLiteOpenHelper(
    appContext: Context,
    name: String?,
    private val callback: SupportSQLiteOpenHelper.Callback,
    private val options: List<RequerySQLiteOpenHelperFactory.ConfigurationOptions>,
) : SQLiteOpenHelper(appContext, name, null, callback.version, BackupFirstDatabaseErrorHandler(appContext, name)) {

    override fun onConfigure(db: SQLiteDatabase) = callback.onConfigure(db)

    override fun onCreate(db: SQLiteDatabase) = callback.onCreate(db)

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) =
        callback.onUpgrade(db, oldVersion, newVersion)

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) =
        callback.onDowngrade(db, oldVersion, newVersion)

    override fun onOpen(db: SQLiteDatabase) = callback.onOpen(db)

    override fun createConfiguration(path: String?, openFlags: Int): SQLiteDatabaseConfiguration {
        var config = super.createConfiguration(path, openFlags)
        for (option in options) config = option.apply(config)
        return config
    }
}

/**
 * 库被判损坏（onCorruption）时：先把现场文件拷两份出来，再按原来的做法关连接、删库，
 * 让 Room 建新库继续可用。默认处理器是直接删掉，一损坏就是全丢。
 */
private class BackupFirstDatabaseErrorHandler(
    private val context: Context,
    private val dbName: String?,
) : DatabaseErrorHandler {

    override fun onCorruption(dbObj: SQLiteDatabase) {
        val path = runCatching { dbObj.path }.getOrNull()
            ?: dbName?.let { context.getDatabasePath(it).path }
        if (path != null) {
            runCatching { keepCopies(path) }.onFailure { Log.w(TAG, "备份损坏库失败", it) }
        }
        runCatching { if (dbObj.isOpen) dbObj.close() }
        if (path != null) {
            for (suffix in listOf("", "-wal", "-shm", "-journal")) {
                runCatching { File(path + suffix).delete() }
            }
        }
    }

    private fun keepCopies(path: String) {
        val stamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val name = "rikka_hub_损坏现场_$stamp"
        val dirs = listOfNotNull(
            runCatching { File(context.getExternalFilesDir(null), "corrupt_db") }.getOrNull(),
            File("/sdcard/Download/备份数据/损坏现场"),
        )
        var copied = false
        for (dir in dirs) {
            runCatching {
                if (!dir.exists() && !dir.mkdirs()) error("mkdirs failed: ${dir.path}")
                for (suffix in listOf("", "-wal", "-shm")) {
                    val src = File(path + suffix)
                    if (src.isFile) src.copyTo(File(dir, name + suffix), overwrite = true)
                }
                copied = true
            }.onFailure { Log.w(TAG, "拷到 ${dir.path} 失败", it) }
        }
        if (copied) Log.e(TAG, "数据库损坏，已备份现场（$name），随后删库重建")
        else Log.w(TAG, "数据库损坏但现场没备份成功 path=$path")
    }

    companion object {
        private const val TAG = "BackupFirstDbErr"
    }
}
