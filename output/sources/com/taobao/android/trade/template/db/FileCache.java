package com.taobao.android.trade.template.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.LruCache;
import androidx.appcompat.view.menu.a;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileCache {
    private static final String ID_WHERE = "_id=?";
    private static final int LRU_CAPACITY = 4;
    private static final int MAX_DELETE_COUNT = 16;
    private static final String QUERY_WHERE = "hash_code=? AND tag=?";
    private static final String TAG = "FileCache";
    private long mCapacity;
    private DatabaseHelper mDbHelper;
    private final LruCache<String, CacheEntry> mEntryMap;
    private boolean mInitialized;
    private File mRootDir;
    private long mTotalBytes;
    private OnDeleteFileListener onDeleteFileListener;
    private static final String TABLE_NAME = FileEntry.SCHEMA.getTableName();
    private static final String[] PROJECTION_SIZE_SUM = {"sum(size)"};
    private static final String[] FREE_SPACE_PROJECTION = {"_id", "filename", "tag", "size"};
    private static final String FREE_SPACE_ORDER_BY = "last_access ASC";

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

    public interface OnDeleteFileListener {
        void afterDeleteFile();

        void beforeDeleteFile(File file);
    }

    public FileCache(Context context, File file, String str, long j12) {
        this(context, file, str, j12, 4);
    }

    private boolean deleteFileAndCallListener(File file) {
        if (file == null) {
            return true;
        }
        OnDeleteFileListener onDeleteFileListener = this.onDeleteFileListener;
        if (onDeleteFileListener != null) {
            try {
                onDeleteFileListener.beforeDeleteFile(file);
            } catch (Throwable unused) {
            }
        }
        boolean zDelete = file.delete();
        OnDeleteFileListener onDeleteFileListener2 = this.onDeleteFileListener;
        if (onDeleteFileListener2 != null) {
            try {
                onDeleteFileListener2.afterDeleteFile();
            } catch (Throwable unused2) {
            }
        }
        return zDelete;
    }

    public static void deleteFiles(Context context, File file, String str) {
        try {
            context.getDatabasePath(str).delete();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    file2.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void freeSomeSpaceIfNeed(int i12) {
        Cursor cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, FREE_SPACE_PROJECTION, null, null, null, null, FREE_SPACE_ORDER_BY);
        while (i12 > 0) {
            try {
                if (this.mTotalBytes <= this.mCapacity || !cursorQuery.moveToNext()) {
                    break;
                }
                long j12 = cursorQuery.getLong(0);
                String string = cursorQuery.getString(1);
                String string2 = cursorQuery.getString(2);
                long j13 = cursorQuery.getLong(3);
                synchronized (this.mEntryMap) {
                    try {
                        if (this.mEntryMap.get(string2) == null) {
                            i12--;
                            if (deleteFileAndCallListener(new File(this.mRootDir, string))) {
                                this.mTotalBytes -= j13;
                                this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(j12)});
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                cursorQuery.close();
                throw th3;
            }
        }
        cursorQuery.close();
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

    /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0014, B:14:0x0022, B:15:0x0039, B:24:0x0060, B:27:0x0067, B:29:0x006f), top: B:34:0x0003 }] */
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
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, PROJECTION_SIZE_SUM, null, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                this.mTotalBytes = cursorQuery.getLong(0);
            }
        } catch (Throwable unused) {
            if (cursorQuery != null) {
            }
            if (this.mTotalBytes > this.mCapacity) {
                freeSomeSpaceIfNeed(16);
            }
        }
        cursorQuery.close();
        if (this.mTotalBytes > this.mCapacity) {
            freeSomeSpaceIfNeed(16);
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
                    this.mTotalBytes -= fileEntryQueryDatabase.size;
                } catch (Throwable unused2) {
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setOnDeleteFileListener(OnDeleteFileListener onDeleteFileListener) {
        this.onDeleteFileListener = onDeleteFileListener;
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
                } else {
                    this.mTotalBytes += fileEntry.size;
                }
                FileEntry.SCHEMA.insertOrReplace(this.mDbHelper.getWritableDatabase(), fileEntry);
                if (this.mTotalBytes > this.mCapacity) {
                    freeSomeSpaceIfNeed(16);
                }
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
        this.mDbHelper = new DatabaseHelper(context, str);
    }
}
