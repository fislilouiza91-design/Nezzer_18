package com.taobao.alivfssdk.cache;

import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.alivfsadapter.AVFSDBCursor;
import com.taobao.alivfsadapter.AVFSDataBase;
import com.taobao.alivfssdk.fresco.cache.common.CacheKey;
import com.taobao.alivfssdk.fresco.cache.common.PairCacheKey;
import com.taobao.alivfssdk.utils.AVFSCacheLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSSQLiteCacheItem {
    private static final String AVFS_SQLITE_CACHE_ITEM__TABLE = "AVFS_KV_TABLE";
    private static final String CREATE_AVFS_SQLITE_CACHE_ITEM__TABLE = "CREATE TABLE IF NOT EXISTS AVFS_KV_TABLE(key TEXT, key2 TEXT, value BLOB, size INTEGER, time INTEGER, PRIMARY KEY(key, key2));";
    private static final String DELETE_ALL_STATEMENT = "DELETE FROM AVFS_KV_TABLE";
    private static final String DELETE_STATEMENT = "DELETE FROM AVFS_KV_TABLE WHERE key = ? AND key2 = ?";
    private static final String INSERT_STATEMENT = "INSERT INTO AVFS_KV_TABLE VALUES(?,?,?,?,?)";
    private static final String KEY_ID = "_id";
    private static final String KEY_KEY = "key";
    private static final String KEY_KEY2 = "key2";
    private static final String KEY_SIZE = "size";
    private static final String KEY_TIME = "time";
    private static final String KEY_VALUE = "value";
    private static final String QUERY_ALL_EXTEND_KEY_STATEMENT = "SELECT key2 FROM AVFS_KV_TABLE WHERE key = ?";
    private static final String QUERY_ALL_STATEMENT = "SELECT * FROM AVFS_KV_TABLE";
    private static final String QUERY_SINGLE_STATEMENT = "SELECT  * FROM AVFS_KV_TABLE WHERE key = ? AND key2 = ? LIMIT 1";
    private static final String REPLACE_STATEMENT = "REPLACE INTO AVFS_KV_TABLE VALUES(?,?,?,?,?)";
    private static final String TAG = "AVFSSQLiteCacheItem";
    private static final String UPDATE_TIME_STATEMENT = "UPDATE AVFS_KV_TABLE SET time = ? WHERE key = ? AND key2 = ?";
    public String key;
    public String key2;
    public long size;
    public long time;
    public byte[] value;

    public class ByteArrayOutputStream extends java.io.ByteArrayOutputStream {
        public ByteArrayOutputStream() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            super.flush();
            AVFSSQLiteCacheItem.this.value = toByteArray();
            AVFSSQLiteCacheItem.this.size = size();
        }

        public ByteArrayOutputStream(int i) {
            super(i);
        }
    }

    public AVFSSQLiteCacheItem(String str, CacheKey cacheKey) {
        this.key = str;
        if (cacheKey instanceof PairCacheKey) {
            PairCacheKey pairCacheKey = (PairCacheKey) cacheKey;
            if (!TextUtils.isEmpty(pairCacheKey.mKey2)) {
                this.key2 = pairCacheKey.mKey2;
                return;
            }
        }
        String str2 = this.key2;
        this.key2 = str2 == null ? "" : str2;
    }

    public static void createTable(AVFSDataBase aVFSDataBase) throws IOException {
        try {
            aVFSDataBase.execUpdate(CREATE_AVFS_SQLITE_CACHE_ITEM__TABLE);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public static boolean delete(AVFSDataBase aVFSDataBase, String str, String str2) throws IOException {
        try {
            System.currentTimeMillis();
            boolean zExecUpdate = aVFSDataBase.execUpdate(DELETE_STATEMENT, new Object[]{str, str2});
            System.currentTimeMillis();
            return zExecUpdate;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, a.c("Error encountered on selecting the key=", str));
            throw new IOException(e);
        }
    }

    public static boolean deleteAll(AVFSDataBase aVFSDataBase) throws IOException {
        try {
            System.currentTimeMillis();
            boolean zExecUpdate = aVFSDataBase.execUpdate(DELETE_ALL_STATEMENT);
            System.currentTimeMillis();
            return zExecUpdate;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, "Error encountered on deleteAll the TABLE=AVFS_KV_TABLE");
            throw new IOException(e);
        }
    }

    public static List<String> extendsKeysForKey(AVFSDataBase aVFSDataBase, String str) throws IOException {
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        AVFSDBCursor aVFSDBCursorExecQuery = null;
        try {
            try {
                aVFSDBCursorExecQuery = aVFSDataBase.execQuery(QUERY_ALL_EXTEND_KEY_STATEMENT, new Object[]{str});
                System.currentTimeMillis();
                if (aVFSDBCursorExecQuery != null && aVFSDBCursorExecQuery.next()) {
                    do {
                        String string = aVFSDBCursorExecQuery.getString(0);
                        if (!TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    } while (aVFSDBCursorExecQuery.next());
                }
                if (aVFSDBCursorExecQuery != null) {
                    aVFSDBCursorExecQuery.close();
                }
                return arrayList;
            } catch (Exception e) {
                AVFSCacheLog.e(TAG, e, "Error encountered on extendsKeysForKey the key=" + str);
                throw new IOException(e);
            }
        } catch (Throwable th) {
            if (aVFSDBCursorExecQuery != null) {
                aVFSDBCursorExecQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public static AVFSSQLiteCacheItem get(AVFSDataBase aVFSDataBase, String str, CacheKey cacheKey) throws IOException {
        String str2;
        if (cacheKey instanceof PairCacheKey) {
            PairCacheKey pairCacheKey = (PairCacheKey) cacheKey;
            if (TextUtils.isEmpty(pairCacheKey.mKey2)) {
                str2 = "";
            } else {
                str2 = pairCacheKey.mKey2;
            }
        } else {
            str2 = "";
        }
        return get(aVFSDataBase, str, str2);
    }

    public static AVFSSQLiteCacheItem[] getItems(AVFSDataBase aVFSDataBase) throws IOException {
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        AVFSDBCursor aVFSDBCursorExecQuery = null;
        try {
            try {
                aVFSDBCursorExecQuery = aVFSDataBase.execQuery(QUERY_ALL_STATEMENT);
                if (aVFSDBCursorExecQuery != null && aVFSDBCursorExecQuery.next()) {
                    do {
                        arrayList.add(loadFromCursor(aVFSDBCursorExecQuery));
                    } while (aVFSDBCursorExecQuery.next());
                }
                if (aVFSDBCursorExecQuery != null) {
                    aVFSDBCursorExecQuery.close();
                }
                AVFSSQLiteCacheItem[] aVFSSQLiteCacheItemArr = new AVFSSQLiteCacheItem[arrayList.size()];
                arrayList.toArray(aVFSSQLiteCacheItemArr);
                System.currentTimeMillis();
                return aVFSSQLiteCacheItemArr;
            } catch (Exception e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            if (aVFSDBCursorExecQuery != null) {
                aVFSDBCursorExecQuery.close();
            }
            throw th;
        }
    }

    @NonNull
    private Object[] getObjects() {
        return new Object[]{this.key, this.key2, this.value, Long.valueOf(this.size), Long.valueOf(this.time)};
    }

    private static AVFSSQLiteCacheItem loadFromCursor(AVFSDBCursor aVFSDBCursor) {
        AVFSSQLiteCacheItem aVFSSQLiteCacheItem = new AVFSSQLiteCacheItem();
        aVFSSQLiteCacheItem.key = aVFSDBCursor.getString(0);
        aVFSSQLiteCacheItem.key2 = aVFSDBCursor.getString(1);
        aVFSSQLiteCacheItem.value = aVFSDBCursor.getBytes(2);
        aVFSSQLiteCacheItem.size = aVFSDBCursor.getLong(3);
        aVFSSQLiteCacheItem.time = aVFSDBCursor.getLong(4);
        return aVFSSQLiteCacheItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AVFSSQLiteCacheItem aVFSSQLiteCacheItem = (AVFSSQLiteCacheItem) obj;
        if (this.size != aVFSSQLiteCacheItem.size || this.time != aVFSSQLiteCacheItem.time) {
            return false;
        }
        String str = this.key;
        if (str == null ? aVFSSQLiteCacheItem.key == null : str.equals(aVFSSQLiteCacheItem.key)) {
            return Arrays.equals(this.value, aVFSSQLiteCacheItem.value);
        }
        return false;
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = str != null ? str.hashCode() : 0;
        int iHashCode2 = Arrays.hashCode(this.value);
        long j = this.size;
        int i = (((iHashCode2 + (iHashCode * 31)) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.time;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public void save(AVFSDataBase aVFSDataBase) throws IOException {
        if (this.key == null) {
            throw new IllegalArgumentException("key cannot be null");
        }
        if (this.value == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
        try {
            System.currentTimeMillis();
            aVFSDataBase.execUpdate(REPLACE_STATEMENT, getObjects());
            System.currentTimeMillis();
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public boolean updateReadTime(AVFSDataBase aVFSDataBase, long j) throws IOException {
        try {
            System.currentTimeMillis();
            boolean zExecUpdate = aVFSDataBase.execUpdate(UPDATE_TIME_STATEMENT, new Object[]{Long.valueOf(j), this.key, this.key2});
            if (zExecUpdate) {
                this.time = j;
            }
            System.currentTimeMillis();
            return zExecUpdate;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public static AVFSSQLiteCacheItem get(AVFSDataBase aVFSDataBase, String str, String str2) throws Throwable {
        AVFSDBCursor aVFSDBCursor = null;
        try {
            try {
                System.currentTimeMillis();
                try {
                    try {
                        AVFSDBCursor aVFSDBCursorExecQuery = aVFSDataBase.execQuery(QUERY_SINGLE_STATEMENT, new Object[]{str, str2});
                        try {
                            System.currentTimeMillis();
                            if (aVFSDBCursorExecQuery == null || !aVFSDBCursorExecQuery.next()) {
                                AVFSCacheLog.w(TAG, "No item found to select.");
                                if (aVFSDBCursorExecQuery != null) {
                                    aVFSDBCursorExecQuery.close();
                                }
                                return null;
                            }
                            AVFSSQLiteCacheItem aVFSSQLiteCacheItemLoadFromCursor = loadFromCursor(aVFSDBCursorExecQuery);
                            aVFSDBCursorExecQuery.close();
                            return aVFSSQLiteCacheItemLoadFromCursor;
                        } catch (Exception e) {
                            e = e;
                            aVFSDBCursor = aVFSDBCursorExecQuery;
                            AVFSCacheLog.e(TAG, e, "Error encountered on selecting the key=" + str);
                            throw new IOException(e);
                        } catch (Throwable th) {
                            th = th;
                            aVFSDBCursor = aVFSDBCursorExecQuery;
                            if (aVFSDBCursor != null) {
                                aVFSDBCursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public AVFSSQLiteCacheItem() {
    }

    public AVFSSQLiteCacheItem(String str, String str2) {
        this.key = str;
        this.key2 = str2 == null ? "" : str2;
    }

    public boolean delete(AVFSDataBase aVFSDataBase) throws IOException {
        try {
            System.currentTimeMillis();
            boolean zExecUpdate = aVFSDataBase.execUpdate(DELETE_STATEMENT, new Object[]{this.key, this.key2});
            System.currentTimeMillis();
            return zExecUpdate;
        } catch (Exception e) {
            AVFSCacheLog.e(TAG, e, "Error encountered on selecting the key=" + this.key);
            throw new IOException(e);
        }
    }
}
