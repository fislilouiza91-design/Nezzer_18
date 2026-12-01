package com.ut.mini.behavior.edgecomputing.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.m;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.message.orm_common.model.NodeModelDao;
import com.taobao.walle.datacollector.WADataCollector;
import fh.a;
import hh.d;
import hh.d.b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class DataCollectorAdapter extends AbstractDataCollectorAdapter {
    private static final String TAG = "DataCollectorAdapter";
    private static DataCollectorAdapter _instance = null;
    private static SQLiteDatabase mSQLiteDatabase = null;
    private static boolean useDB = true;

    private DataCollectorAdapter() {
        Context context = a.a().f52801a;
        new HashMap();
        new HashMap();
        new HashMap();
        new HashMap();
        d dVar = new d(context, "ut_ec.db", null, 2, d.f54999f);
        dVar.f55000a = new AtomicInteger();
        dVar.f55002c = dVar.new b();
        mSQLiteDatabase = dVar.getWritableDatabase();
    }

    private void createEdgeTable(String str) {
        try {
            e.m(TAG, "create edge table", str);
            getDB().execSQL("CREATE TABLE IF NOT EXISTS " + str + "(id INTEGER PRIMARY KEY AUTOINCREMENT, left_node_id INTEGER, right_node_id INTEGER, left_node_type  VARCHAR,right_node_type VARCHAR,left_event_id VARCHAR,right_event_id VARCHAR,left_event_name VARCHAR,right_event_name VARCHAR,left_scene VARCHAR,right_scene VARCHAR,create_time VARCHAR)");
        } catch (Exception e12) {
            e.m(TAG, "create db error", e12);
        }
    }

    private void createNodeTable(String str) {
        try {
            e.m(TAG, "create node table", str);
            getDB().execSQL("CREATE TABLE IF NOT EXISTS " + str + "(id INTEGER PRIMARY KEY AUTOINCREMENT, cold_start_id  VARCHAR, session_id  VARCHAR, pv_key  VARCHAR, pv_id VARCHAR, scene  VARCHAR, from_scene  VARCHAR, event_id VARCHAR, create_time  VARCHAR, user_id  VARCHAR, update_time  VARCHAR, page VARCHAR, arg1 VARCHAR,arg2 VARCHAR,arg3 VARCHAR,args VARCHAR,spm_cnt VARCHAR,spm_url VARCHAR,spm_pre VARCHAR,scm VARCHAR,scm_pre VARCHAR,utparam_cnt VARCHAR,utparam_url VARCHAR,utparam_pre VARCHAR,utlogmap VARCHAR,utlogmapedge VARCHAR,object_id  VARCHAR,object_type  VARCHAR,biz_arg1  VARCHAR, biz_arg2  VARCHAR, biz_arg3  VARCHAR, biz_arg4  VARCHAR, biz_arg5  VARCHAR, biz_arg6  VARCHAR, biz_arg7  VARCHAR, biz_arg8  VARCHAR, biz_arg9  VARCHAR, biz_arg10  VARCHAR, biz_args  VARCHAR, sys_arg1  VARCHAR, sys_arg2  VARCHAR, sys_arg3  VARCHAR, sys_arg4  VARCHAR, sys_arg5  VARCHAR,sys_args  VARCHAR )");
        } catch (Exception e12) {
            e.m(TAG, "create db error", e12);
        }
    }

    private SQLiteDatabase getDB() {
        return mSQLiteDatabase;
    }

    public static synchronized DataCollectorAdapter getInstance() {
        try {
            if (_instance == null) {
                _instance = new DataCollectorAdapter();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return _instance;
    }

    private String getTableName(String str, String str2) {
        return m.c("dc_", str, BaseParamBuilder.DIVIDER, str2);
    }

    private boolean isSaveSuccess(HashMap<String, Object> map, String str) {
        if (map == null) {
            return false;
        }
        Object obj = map.get(str);
        return (obj instanceof Long) && ((Long) obj).longValue() > 0;
    }

    private long save(String str, String str2, Map<String, Object> map) {
        if (map == null) {
            return -2L;
        }
        if (getDB() == null) {
            return -3L;
        }
        ContentValues contentValues = new ContentValues();
        for (String str3 : map.keySet()) {
            contentValues.put(str3, stringValue(map.get(str3)));
        }
        String tableName = getTableName(str, str2);
        e.m(TAG, "save table", tableName);
        return getDB().insertWithOnConflict(tableName, "", contentValues, 0);
    }

    private String stringValue(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    @Override // com.ut.mini.behavior.edgecomputing.adapter.AbstractDataCollectorAdapter
    public long commit(String str, String str2, String str3, Map<String, Object> map) {
        if (useDB) {
            return save(str, str2, map);
        }
        HashMap<String, Object> mapCommit = WADataCollector.getInstance().commit(str, str2, str3, map);
        if (!isSaveSuccess(mapCommit, "insertedId")) {
            return -1L;
        }
        Object obj = mapCommit.get("insertedId");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return -1L;
    }

    @Override // com.ut.mini.behavior.edgecomputing.adapter.AbstractDataCollectorAdapter
    public void createTable(String str) {
        if (str.endsWith(NodeModelDao.TABLENAME)) {
            createNodeTable(str);
        } else if (str.endsWith("edge")) {
            createEdgeTable(str);
        }
    }

    @Override // com.ut.mini.behavior.edgecomputing.adapter.AbstractDataCollectorAdapter
    public long update(String str, String str2, String str3, String str4, String[] strArr, Map<String, Object> map) {
        if (useDB) {
            return update(str, str2, str4, strArr, map);
        }
        HashMap<String, Object> mapUpdate = WADataCollector.getInstance().update(str, str2, str3, str4, strArr, map);
        if (!isSaveSuccess(mapUpdate, "affectedRows")) {
            return -1L;
        }
        Object obj = mapUpdate.get("affectedRows");
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue > 0) {
                return iIntValue;
            }
            return -1L;
        }
        if (!(obj instanceof Long)) {
            return -1L;
        }
        long jLongValue = ((Long) obj).longValue();
        if (jLongValue > 0) {
            return jLongValue;
        }
        return -1L;
    }

    private int update(String str, String str2, String str3, String[] strArr, Map<String, Object> map) {
        if (map == null || getDB() == null || str3 == null) {
            return -1;
        }
        ContentValues contentValues = new ContentValues();
        for (String str4 : map.keySet()) {
            contentValues.put(str4, stringValue(map.get(str4)));
        }
        String tableName = getTableName(str, str2);
        e.m(TAG, "update table", tableName);
        return getDB().updateWithOnConflict(tableName, contentValues, str3, strArr, 0);
    }
}
