package com.taobao.android.ultron.datamodel.cache.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.LruCache;
import androidx.appcompat.view.menu.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileCache {
    private static final String ID_WHERE = "_id=?";
    private static final int LRU_CAPACITY = 4;
    private static final String QUERY_WHERE = "hash_code=? AND tag=?";
    private static final String TAG = "FileCache";
    private long mCapacity;
    private DatabaseHelper mDbHelper;
    private final LruCache<String, CacheEntry> mEntryMap;
    private boolean mInitialized;
    private File mRootDir;
    private static final String TABLE_NAME = FileEntry.SCHEMA.getTableName();
    private static final String[] PROJECTION_SIZE_SUM = {"sum(size)"};

    public static final class CacheEntry {
        public File cacheFile;
        private long id;
        public String tag;

        private CacheEntry(long j12, String str, File file) {
            this.id = j12;
            this.tag = str;
            this.cacheFile = file;
        }
    }

    public final class DatabaseHelper extends SQLiteOpenHelper {
        public static final int DATABASE_VERSION = 1;

        public DatabaseHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            FileEntry.SCHEMA.createTables(sQLiteDatabase);
            File[] fileArrListFiles = FileCache.this.mRootDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (!file.delete()) {
                        file.getAbsolutePath();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
            FileEntry.SCHEMA.dropTables(sQLiteDatabase);
            onCreate(sQLiteDatabase);
        }
    }

    @Entry.Table("file_cache")
    public static class FileEntry extends Entry {
        public static final EntrySchema SCHEMA = new EntrySchema(FileEntry.class);

        @Entry.Column("filename")
        public String filename;

        @Entry.Column(indexed = true, value = "hash_code")
        public long hashCode;

        @Entry.Column(indexed = true, value = "last_access")
        public long lastAccess;

        @Entry.Column("size")
        public long size;

        @Entry.Column("tag")
        public String tag;

        public interface Columns extends Entry.Columns {
            public static final String FILENAME = "filename";
            public static final String HASH_CODE = "hash_code";
            public static final String LAST_ACCESS = "last_access";
            public static final String SIZE = "size";
            public static final String TAG = "tag";
        }

        private FileEntry() {
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FileEntry{hashCode=");
            sb2.append(this.hashCode);
            sb2.append(", tag='");
            sb2.append(this.tag);
            sb2.append("', filename='");
            sb2.append(this.filename);
            sb2.append("', size=");
            sb2.append(this.size);
            sb2.append(", lastAccess=");
            return a.b(sb2, this.lastAccess, '}');
        }
    }

    public FileCache(Context context, File file, String str, long j12) {
        this(context, file, str, j12, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<FileEntry> getAllFiles() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        Object[] objArr = 0;
        try {
            Cursor cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, FileEntry.SCHEMA.getProjection(), null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    FileEntry fileEntry = new FileEntry();
                    FileEntry.SCHEMA.cursorToObject(cursorQuery, fileEntry);
                    updateLastAccess(fileEntry.id);
                    arrayList.add(fileEntry);
                } catch (Throwable unused) {
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable unused2) {
        }
    }

    private FileEntry queryDatabase(String str) {
        Cursor cursorQuery;
        String[] strArr = {String.valueOf(Utils.crc64Long(str)), str};
        try {
            SQLiteDatabase readableDatabase = this.mDbHelper.getReadableDatabase();
            String str2 = TABLE_NAME;
            EntrySchema entrySchema = FileEntry.SCHEMA;
            cursorQuery = readableDatabase.query(str2, entrySchema.getProjection(), QUERY_WHERE, strArr, null, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                FileEntry fileEntry = new FileEntry();
                entrySchema.cursorToObject(cursorQuery, fileEntry);
                updateLastAccess(fileEntry.id);
                cursorQuery.close();
                return fileEntry;
            } catch (Throwable unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
    }

    private void updateLastAccess(long j12) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_access", Long.valueOf(System.currentTimeMillis()));
        try {
            this.mDbHelper.getWritableDatabase().update(TABLE_NAME, contentValues, ID_WHERE, new String[]{String.valueOf(j12)});
        } catch (Exception unused) {
        }
    }

    public void del(String str) {
        synchronized (this) {
            FileEntry fileEntryQueryDatabase = queryDatabase(str);
            if (fileEntryQueryDatabase != null) {
                CacheEntry cacheEntry = new CacheEntry(fileEntryQueryDatabase.id, str, new File(this.mRootDir, fileEntryQueryDatabase.filename));
                try {
                    this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntryQueryDatabase.id)});
                } catch (Throwable unused) {
                }
                try {
                    cacheEntry.cacheFile.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<CacheEntry> getAll() {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception unused) {
                return null;
            }
        }
        synchronized (this) {
            try {
                ArrayList arrayList = new ArrayList();
                List<FileEntry> allFiles = getAllFiles();
                if (allFiles == null) {
                    return null;
                }
                for (FileEntry fileEntry : allFiles) {
                    CacheEntry cacheEntry = new CacheEntry(fileEntry.id, fileEntry.tag, new File(this.mRootDir, fileEntry.filename));
                    if (cacheEntry.cacheFile.isFile()) {
                        arrayList.add(cacheEntry);
                    } else {
                        this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntry.id)});
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void initialize() {
        if (this.mInitialized) {
            return;
        }
        this.mInitialized = true;
        if (!this.mRootDir.isDirectory()) {
            this.mRootDir.mkdirs();
            if (!this.mRootDir.isDirectory()) {
                throw new RuntimeException("cannot create: " + this.mRootDir.getAbsolutePath());
            }
        }
    }

    public CacheEntry lookup(String str) {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception unused) {
                return null;
            }
        }
        CacheEntry cacheEntry = this.mEntryMap.get(str);
        if (cacheEntry != null) {
            if (cacheEntry.cacheFile.isFile()) {
                synchronized (this) {
                    updateLastAccess(cacheEntry.id);
                }
                return cacheEntry;
            }
            this.mEntryMap.remove(str);
        }
        synchronized (this) {
            try {
                FileEntry fileEntryQueryDatabase = queryDatabase(str);
                if (fileEntryQueryDatabase == null) {
                    return null;
                }
                CacheEntry cacheEntry2 = new CacheEntry(fileEntryQueryDatabase.id, str, new File(this.mRootDir, fileEntryQueryDatabase.filename));
                if (cacheEntry2.cacheFile.isFile()) {
                    this.mEntryMap.put(str, cacheEntry2);
                    return cacheEntry2;
                }
                try {
                    this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntryQueryDatabase.id)});
                } catch (Throwable unused2) {
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void store(String str, File file) {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception unused) {
                return;
            }
        }
        Utils.assertTrue(file.getParentFile().equals(this.mRootDir));
        FileEntry fileEntry = new FileEntry();
        fileEntry.hashCode = Utils.crc64Long(str);
        fileEntry.tag = str;
        fileEntry.filename = file.getName();
        fileEntry.size = file.length();
        fileEntry.lastAccess = System.currentTimeMillis();
        if (fileEntry.size >= this.mCapacity) {
            file.delete();
            throw new IllegalArgumentException("file too large: " + fileEntry.size);
        }
        synchronized (this) {
            try {
                FileEntry fileEntryQueryDatabase = queryDatabase(str);
                if (fileEntryQueryDatabase != null) {
                    fileEntry.filename = fileEntryQueryDatabase.filename;
                    fileEntry.size = fileEntryQueryDatabase.size;
                }
                FileEntry.SCHEMA.insertOrReplace(this.mDbHelper.getWritableDatabase(), fileEntry);
                fileEntry.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FileCache(Context context, File file, String str, long j12, int i12) {
        this.mInitialized = false;
        this.mRootDir = file;
        this.mCapacity = j12;
        this.mEntryMap = new LruCache<>(i12);
        DatabaseHelper databaseHelper = new DatabaseHelper(context, str);
        this.mDbHelper = databaseHelper;
        databaseHelper.setWriteAheadLoggingEnabled(false);
    }
}
