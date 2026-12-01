package com.taobao.message.ripple.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.DaoMaster;
import com.taobao.message.orm_common.model.DaoSession;
import com.taobao.message.ripple.RippleManager;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.dbmonitor.DBPerformanceMonitor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kz1.b;
import org.android.agoo.common.AgooConstants;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DatabaseManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static Map<String, DatabaseManager> mDatabaseManagerMap = new HashMap();
    private volatile DaoSession daoSession;
    private volatile b mDatabaseHelper;
    private volatile String mIdentifier;
    private String TAG = "ripple_sdk:DatabaseManager";
    private volatile ConcurrentHashMap<String, c> daoSessionMap = new ConcurrentHashMap<>();
    private volatile SQLiteDatabase mDb = getDb();

    private DatabaseManager(String str) {
        this.mIdentifier = "";
        this.mIdentifier = str;
        this.mDatabaseHelper = new DatabaseHelper(Env.getApplication(), RippleManager.getRippleDatabaseChangedListener(), str);
        initBackgroundTask();
    }

    private void commitFail(SQLiteException sQLiteException, String str, Object... objArr) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913327939")) {
            iSurgeon.surgeon$dispatch("1913327939", new Object[]{this, sQLiteException, str, objArr});
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(sQLiteException.getMessage());
        sb.append("|");
        sb.append(str);
        sb.append("|");
        for (Object obj : objArr) {
            if (obj != null) {
                if (obj instanceof String) {
                    sb.append(obj);
                    sb.append("|");
                } else if (obj instanceof String[]) {
                    sb.append(Arrays.toString((String[]) obj));
                    sb.append("|");
                } else if (obj instanceof List) {
                    sb.append(((List) obj).toString());
                    sb.append("|");
                } else if (obj instanceof ContentValues) {
                    sb.append(((ContentValues) obj).toString());
                    sb.append("|");
                } else {
                    sb.append(obj.toString());
                    sb.append("|");
                }
            }
        }
        if (sb.length() > 95) {
            string = sb.substring(0, 95);
            sb.substring(95);
        } else {
            string = sb.toString();
        }
        MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, string);
    }

    private SQLiteStatement compileStatemengInner(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049412300")) {
            return (SQLiteStatement) iSurgeon.surgeon$dispatch("1049412300", new Object[]{this, str});
        }
        this.mDb = getDb();
        if (this.mDb != null) {
            return this.mDb.compileStatement(str);
        }
        MessageLog.e(this.TAG, "compileStatemeng Exception DB Null");
        return null;
    }

    private boolean deleteBatchInner(String str, List<String> list, String[] strArr) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "675720241")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("675720241", new Object[]{this, str, list, strArr})).booleanValue();
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb == null) {
            MessageLog.e(this.TAG, "deleteBatch Exception DB Null");
        } else if (list != null && list.size() > 0) {
            this.mDb.beginTransactionNonExclusive();
            for (int i = 0; i < list.size(); i++) {
                try {
                    MessageLog.d(this.TAG, new Object[]{"delete object::", JSON.toJSONString(list.get(i))});
                    this.mDb.delete(str, list.get(i), null);
                } catch (Throwable th) {
                    this.mDb.endTransaction();
                    throw th;
                }
            }
            this.mDb.setTransactionSuccessful();
            this.mDb.endTransaction();
            z = true;
        }
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.DELETEBATCH, str, jNanoTime);
        return z;
    }

    private int deleteInner(String str, String str2, String[] strArr) {
        int iDelete;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772359235")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-772359235", new Object[]{this, str, str2, strArr})).intValue();
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb != null) {
            iDelete = this.mDb.delete(str, str2, strArr);
        } else {
            MessageLog.e(this.TAG, "delete Exception DB Null");
            iDelete = -1;
        }
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.DELETE, str, jNanoTime);
        return iDelete;
    }

    public static DatabaseManager getInstance(String str) {
        DatabaseManager databaseManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917950315")) {
            return (DatabaseManager) iSurgeon.surgeon$dispatch("-1917950315", new Object[]{str});
        }
        DatabaseManager databaseManager2 = mDatabaseManagerMap.get(str);
        if (databaseManager2 != null) {
            return databaseManager2;
        }
        synchronized (DatabaseManager.class) {
            try {
                databaseManager = mDatabaseManagerMap.get(str);
                if (databaseManager == null) {
                    databaseManager = new DatabaseManager(str);
                    mDatabaseManagerMap.put(str, databaseManager);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return databaseManager;
    }

    private void initBackgroundTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404242235")) {
            iSurgeon.surgeon$dispatch("1404242235", new Object[]{this});
        } else {
            new Thread(new Runnable() { // from class: com.taobao.message.ripple.db.DatabaseManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.lang.Runnable
                public void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1678537870")) {
                        iSurgeon2.surgeon$dispatch("1678537870", new Object[]{this});
                        return;
                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    SQLiteDatabase unused = DatabaseManager.this.mDb;
                }
            }).start();
        }
    }

    private boolean insertBatchInner(String str, String str2, List<ContentValues> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451711502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1451711502", new Object[]{this, str, str2, list})).booleanValue();
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb == null) {
            MessageLog.e(this.TAG, "insertBatch Exception DB Null");
        } else if (list != null && list.size() > 0) {
            this.mDb.beginTransactionNonExclusive();
            for (int i = 0; i < list.size(); i++) {
                try {
                    MessageLog.d(this.TAG, new Object[]{"insert object::", JSON.toJSONString(list.get(i))});
                    insert(str, str2, list.get(i));
                } catch (Throwable th) {
                    this.mDb.endTransaction();
                    throw th;
                }
            }
            this.mDb.setTransactionSuccessful();
            this.mDb.endTransaction();
            z = true;
        }
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.INSERTBATCH, str, jNanoTime);
        return z;
    }

    private long insertInner(String str, String str2, ContentValues contentValues) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531786739")) {
            return ((Long) iSurgeon.surgeon$dispatch("-531786739", new Object[]{this, str, str2, contentValues})).longValue();
        }
        this.mDb = getDb();
        System.nanoTime();
        if (this.mDb != null) {
            return this.mDb.insertWithOnConflict(str, str2, contentValues, 4);
        }
        MessageLog.e(this.TAG, "insert Exception DB Null");
        return -1L;
    }

    private void logStartupTables(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164280839")) {
            iSurgeon.surgeon$dispatch("-1164280839", new Object[]{this, sQLiteDatabase});
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name, name LIKE 'session%' FROM sqlite_master WHERE type='table' ORDER BY name", null);
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        arrayList.add(string);
                        if (cursorRawQuery.getInt(1) != 0) {
                            arrayList2.add(string);
                        }
                    }
                    SessionIdDiagnostics.detail("startup_db_tables", "OBSERVED", "账号数据库打开后的表结构，包含系统表；session 表范围与旧密文识别一致，表数量不代表密文结论", new Object[]{"tableCount", Integer.valueOf(arrayList.size()), "tableNames", arrayList, "sessionTables", Integer.valueOf(arrayList2.size()), "sessionTableNames", arrayList2});
                    cursorRawQuery.close();
                } catch (Throwable th) {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e) {
                            SessionIdDiagnostics.exception("startup_db_tables_close", e, false);
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                SessionIdDiagnostics.exception("startup_db_tables", e2, false);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        } catch (Exception e3) {
            SessionIdDiagnostics.exception("startup_db_tables_close", e3, false);
        }
    }

    private Cursor queryInner(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507212405")) {
            return (Cursor) iSurgeon.surgeon$dispatch("507212405", new Object[]{this, str, strArr, str2, strArr2, str3, str4, str5});
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb == null) {
            MessageLog.e(this.TAG, "query Exception DB Null");
            return null;
        }
        Cursor cursorQuery = this.mDb.query(str, strArr, str2, strArr2, str3, str4, str5, null);
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.QUERY, str, jNanoTime);
        return cursorQuery;
    }

    private Cursor rawQueryInner(String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828729510")) {
            return (Cursor) iSurgeon.surgeon$dispatch("828729510", new Object[]{this, str, strArr});
        }
        this.mDb = getDb();
        if (this.mDb != null) {
            return this.mDb.rawQuery(str, strArr);
        }
        MessageLog.e(this.TAG, "rawQuery Exception DB Null");
        return null;
    }

    private long replaceInner(String str, String str2, ContentValues contentValues) {
        long jReplace;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438965248")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1438965248", new Object[]{this, str, str2, contentValues})).longValue();
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb != null) {
            jReplace = this.mDb.replace(str, str2, contentValues);
        } else {
            MessageLog.e(this.TAG, "replace Exception DB Null");
            jReplace = -1;
        }
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.REPLACE, str, jNanoTime);
        return jReplace;
    }

    private boolean updateBatchInner(String str, List<ContentValues> list, List<String> list2) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77304265")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("77304265", new Object[]{this, str, list, list2})).booleanValue();
        }
        if (list != null && list.size() > 0 && list2 != null && list2.size() > 0 && list.size() <= list2.size()) {
            this.mDb = getDb();
            long jNanoTime = System.nanoTime();
            if (this.mDb != null) {
                this.mDb.beginTransactionNonExclusive();
                for (int i = 0; i < list.size(); i++) {
                    try {
                        MessageLog.d(this.TAG, new Object[]{"update object::", JSON.toJSONString(list.get(i)), " | whereClause::", list2.get(i)});
                        if (this.mDb.update(str, list.get(i), list2.get(i), null) < 0) {
                            this.mDb.endTransaction();
                            return false;
                        }
                    } catch (Throwable th) {
                        this.mDb.endTransaction();
                        throw th;
                    }
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
                z = true;
            } else {
                MessageLog.e(this.TAG, "updateBatch Exception DB Null");
            }
            DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.UPDATEBATCH, str, jNanoTime);
        }
        return z;
    }

    private int updateInner(String str, ContentValues contentValues, String str2, String[] strArr) {
        int iUpdate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502633451")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-502633451", new Object[]{this, str, contentValues, str2, strArr})).intValue();
        }
        this.mDb = getDb();
        long jNanoTime = System.nanoTime();
        if (this.mDb != null) {
            iUpdate = this.mDb.update(str, contentValues, str2, strArr);
        } else {
            MessageLog.e(this.TAG, "update Exception DB Null");
            iUpdate = -1;
        }
        DBPerformanceMonitor.commitStat(RippleMonitorConstants.CURDType.UPDATE, str, jNanoTime);
        return iUpdate;
    }

    public void closeDb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465603306")) {
            iSurgeon.surgeon$dispatch("-465603306", new Object[]{this});
            return;
        }
        MessageLog.d(this.TAG, "closeDb");
        if (this.daoSession != null) {
            this.daoSession.clear();
        }
        if (this.mDb != null) {
            this.mDb.close();
            this.mDb = null;
        }
    }

    public SQLiteStatement compileStatemeng(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1641561654")) {
            return (SQLiteStatement) iSurgeon.surgeon$dispatch("1641561654", new Object[]{this, str});
        }
        try {
            return compileStatemengInner(str);
        } catch (SQLiteException e) {
            commitFail(e, "compileStatemeng", str);
            throw e;
        }
    }

    public int delete(String str, String str2, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953435915")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1953435915", new Object[]{this, str, str2, strArr})).intValue();
        }
        try {
            return deleteInner(str, str2, strArr);
        } catch (SQLiteException e) {
            commitFail(e, "delete", str, str2, strArr);
            throw e;
        }
    }

    public boolean deleteBatch(String str, List<String> list, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98805909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-98805909", new Object[]{this, str, list, strArr})).booleanValue();
        }
        try {
            return deleteBatchInner(str, list, strArr);
        } catch (SQLiteException e) {
            commitFail(e, "deleteBatch", str, list, strArr);
            throw e;
        }
    }

    public synchronized SQLiteDatabase getDb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283344681")) {
            return (SQLiteDatabase) iSurgeon.surgeon$dispatch("-1283344681", new Object[]{this});
        }
        try {
            MessageLog.d(this.TAG, "getDb");
            if (this.mDatabaseHelper == null) {
                this.mDatabaseHelper = new DatabaseHelper(Env.getApplication(), RippleManager.getRippleDatabaseChangedListener(), this.mIdentifier);
            }
            if (this.mDb == null || !this.mDb.isOpen()) {
                this.mDb = this.mDatabaseHelper.getWritableDatabase();
                this.mDb.enableWriteAheadLogging();
                this.daoSession = new DaoMaster(this.mDb).newSession();
                if (RippleManager.getRippleDatabaseChangedListener() != null) {
                    RippleManager.getRippleDatabaseChangedListener().daoSessionPlugin(this.daoSessionMap, this.mDb);
                }
                logStartupTables(this.mDb);
                String str = this.TAG;
                StringBuilder sb = new StringBuilder("mDb=");
                sb.append(this.mDb);
                sb.append(" isopen: ");
                sb.append(this.mDb == null ? "null" : Boolean.valueOf(this.mDb.isOpen()));
                sb.append(" identifier: ");
                sb.append(this.mIdentifier);
                MessageLog.e(str, sb.toString());
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.CREATE_DB_STATE);
            }
            return this.mDb;
        } catch (Exception e) {
            MessageLog.e(this.TAG, new Object[]{"getDb Exception:", e});
            MsgMonitor.commitFail("im", RippleMonitorConstants.CREATE_DB_STATE, "0", e.getMessage());
            return null;
        }
    }

    public DaoSession getSession() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548850135")) {
            return (DaoSession) iSurgeon.surgeon$dispatch("-1548850135", new Object[]{this});
        }
        if (this.mDb == null) {
            this.mDb = getDb();
        }
        if (this.daoSession == null) {
            return null;
        }
        return this.daoSession;
    }

    public long insert(String str, String str2, ContentValues contentValues) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682665289")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1682665289", new Object[]{this, str, str2, contentValues})).longValue();
        }
        try {
            return insertInner(str, str2, contentValues);
        } catch (SQLiteException e) {
            commitFail(e, "insert", str, str2, contentValues);
            throw e;
        }
    }

    public boolean insertBatch(String str, String str2, List<ContentValues> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182554324")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1182554324", new Object[]{this, str, str2, list})).booleanValue();
        }
        try {
            return insertBatchInner(str, str2, list);
        } catch (SQLiteException e) {
            commitFail(e, "insertBatch", str, str2, list);
            throw e;
        }
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179173097")) {
            return (Cursor) iSurgeon.surgeon$dispatch("179173097", new Object[]{this, str, strArr, str2, strArr2, str3, str4, str5});
        }
        try {
            return queryInner(str, strArr, str2, strArr2, str3, str4, str5);
        } catch (SQLiteException e) {
            commitFail(e, "query", str, strArr, str2, strArr2, str3, str4, str5);
            throw e;
        }
    }

    public Cursor rawQuery(String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402537086")) {
            return (Cursor) iSurgeon.surgeon$dispatch("402537086", new Object[]{this, str, strArr});
        }
        try {
            return rawQueryInner(str, strArr);
        } catch (SQLiteException e) {
            commitFail(e, "rawQuery", str, strArr);
            throw e;
        }
    }

    public boolean rebindAfterSessionIdSwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928873225")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1928873225", new Object[]{this})).booleanValue();
        }
        try {
            synchronized (this) {
                try {
                    SQLiteDatabase db = getDb();
                    if (db == null) {
                        return false;
                    }
                    DaoSession daoSessionNewSession = new DaoMaster(db).newSession();
                    ConcurrentHashMap<String, c> concurrentHashMap = new ConcurrentHashMap<>();
                    if (RippleManager.getRippleDatabaseChangedListener() != null) {
                        RippleManager.getRippleDatabaseChangedListener().daoSessionPlugin(concurrentHashMap, db);
                    }
                    if (this.daoSession != null) {
                        this.daoSession.clear();
                    }
                    Iterator<c> it = this.daoSessionMap.values().iterator();
                    while (it.hasNext()) {
                        Iterator<a<?, ?>> it2 = it.next().getAllDaos().iterator();
                        while (it2.hasNext()) {
                            it2.next().detachAll();
                        }
                    }
                    this.daoSessionMap = concurrentHashMap;
                    this.daoSession = daoSessionNewSession;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            SessionIdDiagnostics.exception("dao_rebind", e, true);
            return false;
        }
    }

    public long replace(String str, String str2, ContentValues contentValues) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13424356")) {
            return ((Long) iSurgeon.surgeon$dispatch("13424356", new Object[]{this, str, str2, contentValues})).longValue();
        }
        try {
            return replaceInner(str, str2, contentValues);
        } catch (SQLiteException e) {
            commitFail(e, "replace", str, str2, contentValues);
            throw e;
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232096523")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1232096523", new Object[]{this, str, contentValues, str2, strArr})).intValue();
        }
        try {
            return updateInner(str, contentValues, str2, strArr);
        } catch (SQLiteException e) {
            commitFail(e, "update", str, contentValues, str2, strArr);
            throw e;
        }
    }

    public boolean updateBatch(String str, List<ContentValues> list, List<String> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797823307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("797823307", new Object[]{this, str, list, list2})).booleanValue();
        }
        try {
            return updateBatchInner(str, list, list2);
        } catch (SQLiteException e) {
            commitFail(e, "updateBatch", str, list, list2);
            throw e;
        }
    }

    public <T extends c> T getSession(String str, Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364703911")) {
            return (T) iSurgeon.surgeon$dispatch("364703911", new Object[]{this, str, cls});
        }
        if (this.mDb == null) {
            this.mDb = getDb();
        }
        if (this.daoSessionMap.isEmpty() || this.daoSessionMap.contains(str)) {
            return null;
        }
        try {
            return (T) this.daoSessionMap.get(str);
        } catch (Exception e) {
            MessageLog.e(this.TAG, e, new Object[0]);
            return null;
        }
    }
}
