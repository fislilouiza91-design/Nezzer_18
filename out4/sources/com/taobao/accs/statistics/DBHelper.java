package com.taobao.accs.statistics;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.accs.common.Constants;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UtilityImpl;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final int MAX_DB_COUNT = 4000;
    private static final int MAX_SQL_NUM = 5;
    private static final String TAG = "DBHelper";
    private static final Lock lock = new ReentrantLock();
    private static volatile DBHelper sInstance;
    LinkedList<SQLObject> cachedSql;
    public int curLogsCount;
    private Context mContext;

    public class SQLObject {
        Object[] args;
        String sql;

        private SQLObject(String str, Object[] objArr) {
            this.sql = str;
            this.args = objArr;
        }
    }

    private DBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.curLogsCount = 0;
        this.cachedSql = new LinkedList<>();
        this.mContext = context;
    }

    private synchronized boolean checkTrafficsExist(String str, String str2, String str3, boolean z, long j, String str4) {
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase == null) {
                    return false;
                }
                cursorQuery = writableDatabase.query("traffic", new String[]{"_id", "date", "host", "serviceid", "bid", "isbackground", "size"}, "date=? AND host=? AND bid=? AND isbackground=?", new String[]{str4, str, str3, String.valueOf(z)}, null, null, null, String.valueOf(100));
                if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                    if (cursorQuery != null) {
                    }
                    return false;
                }
                cursorQuery.close();
                return true;
            } catch (Exception e) {
                ALog.w(TAG, e.toString(), new Object[0]);
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
            return false;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    private synchronized void execSQL(String str, Object[] objArr, boolean z) {
        try {
            try {
                this.cachedSql.add(new SQLObject(str, objArr));
                if (this.cachedSql.size() > 5 || z) {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    if (writableDatabase == null) {
                        return;
                    }
                    while (this.cachedSql.size() > 0) {
                        try {
                            SQLObject sQLObjectRemoveFirst = this.cachedSql.removeFirst();
                            Object[] objArr2 = sQLObjectRemoveFirst.args;
                            if (objArr2 != null) {
                                writableDatabase.execSQL(sQLObjectRemoveFirst.sql, objArr2);
                            } else {
                                writableDatabase.execSQL(sQLObjectRemoveFirst.sql);
                            }
                            if (sQLObjectRemoveFirst.sql.contains("INSERT")) {
                                int i = this.curLogsCount + 1;
                                this.curLogsCount = i;
                                if (i > 4000) {
                                    ALog.d(TAG, "db is full!", new Object[0]);
                                    onUpgrade(writableDatabase, 0, 1);
                                    this.curLogsCount = 0;
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            writableDatabase.close();
                            throw th;
                        }
                    }
                    writableDatabase.close();
                }
            } catch (Exception e) {
                ALog.d(TAG, e.toString(), new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static DBHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (DBHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DBHelper(context, Constants.DB_NAME, null, 3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void clearTraffics() {
        execSQL("DELETE FROM traffic", null, true);
    }

    public List<TrafficsMonitor.TrafficInfo> getTraffics(boolean z) {
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    if (writableDatabase != null) {
                        Cursor cursorQuery = z ? writableDatabase.query("traffic", new String[]{"_id", "date", "host", "serviceid", "bid", "isbackground", "size"}, "date=?", new String[]{UtilityImpl.formatDay(System.currentTimeMillis())}, null, null, null, String.valueOf(100)) : writableDatabase.query("traffic", new String[]{"_id", "date", "host", "serviceid", "bid", "isbackground", "size"}, null, null, null, null, null, String.valueOf(100));
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    do {
                                        String string = cursorQuery.getString(1);
                                        String string2 = cursorQuery.getString(2);
                                        String string3 = cursorQuery.getString(3);
                                        String string4 = cursorQuery.getString(4);
                                        boolean zBooleanValue = Boolean.valueOf(cursorQuery.getString(5)).booleanValue();
                                        long j = cursorQuery.getLong(6);
                                        if (string4 != null && j > 0) {
                                            arrayList.add(new TrafficsMonitor.TrafficInfo(string, string4, string3, zBooleanValue, string2, j));
                                        }
                                    } while (cursorQuery.moveToNext());
                                }
                                cursorQuery.close();
                            } catch (Exception e) {
                                e = e;
                                cursor = cursorQuery;
                                ALog.w(TAG, e.toString(), new Object[0]);
                                if (cursor != null) {
                                    cursor.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                Throwable th2 = th;
                                if (cursor == null) {
                                    throw th2;
                                }
                                cursor.close();
                                throw th2;
                            }
                            return arrayList;
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                    return null;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), 102400)) {
            return super.getWritableDatabase();
        }
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            if (lock.tryLock()) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS traffic(_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, host TEXT,serviceid TEXT, bid TEXT, isbackground TEXT, size TEXT)");
            }
        } finally {
            lock.unlock();
        }
    }

    public void onTraffics(String str, String str2, String str3, boolean z, long j, String str4) {
        if (checkTrafficsExist(str, str2, str3, z, j, str4)) {
            execSQL("UPDATE traffic SET size=? WHERE date=? AND host=? AND bid=? AND isbackground=?", new Object[]{Long.valueOf(j), str4, str, str3, String.valueOf(z)}, true);
        } else {
            execSQL("INSERT INTO traffic VALUES(null,?,?,?,?,?,?)", new Object[]{str4, str, str2, str3, String.valueOf(z), Long.valueOf(j)}, true);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < i2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS service");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS network");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ping");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS msg");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ack");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS election");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindApp");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindUser");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS traffic");
            onCreate(sQLiteDatabase);
        }
    }
}
