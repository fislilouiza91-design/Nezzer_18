package com.taobao.message.ripple.db.utils;

import ag0.i;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.DaoMaster;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kz1.d;
import org.android.agoo.common.AgooConstants;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DBUpgradeHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "DBUpgradeHelper";
    private static HashMap<String, Class<? extends a<?, ?>>> tableDaoClassMap;

    private static void dbExecSQL(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786409837")) {
            iSurgeon.surgeon$dispatch("786409837", new Object[]{sQLiteDatabase, str});
        } else {
            if (sQLiteDatabase == null || TextUtils.isEmpty(str)) {
                return;
            }
            sQLiteDatabase.execSQL(str);
        }
    }

    public static void dropTable(SQLiteDatabase sQLiteDatabase, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113490835")) {
            iSurgeon.surgeon$dispatch("-113490835", new Object[]{sQLiteDatabase, str});
        } else {
            dbExecSQL(sQLiteDatabase, getDropTableStatements(str));
        }
    }

    private static List<String> getCommonColumns(List<String> list, List<String> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111105408")) {
            return (List) iSurgeon.surgeon$dispatch("-2111105408", new Object[]{list, list2});
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (list2.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private static HashMap<String, List<String>> getDBAllTableColumns(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552276961")) {
            return (HashMap) iSurgeon.surgeon$dispatch("552276961", new Object[]{sQLiteDatabase});
        }
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : getDBTables(sQLiteDatabase)) {
            map.put(str, getDBTableColumns(sQLiteDatabase, str));
        }
        return map;
    }

    private static List<String> getDBTableColumns(SQLiteDatabase sQLiteDatabase, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262382914")) {
            return (List) iSurgeon.surgeon$dispatch("-262382914", new Object[]{sQLiteDatabase, str});
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(1));
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
                return arrayList;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    private static List<String> getDBTables(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605038402")) {
            return (List) iSurgeon.surgeon$dispatch("-1605038402", new Object[]{sQLiteDatabase});
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type = 'table';", null);
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(0));
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
                return arrayList;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    private static ArrayList<Class<? extends a<?, ?>>> getDaoClassList(SQLiteDatabase sQLiteDatabase) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703379390")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-703379390", new Object[]{sQLiteDatabase});
        }
        ArrayList<Class<? extends a<?, ?>>> arrayList = new ArrayList<>();
        DaoMaster daoMaster = new DaoMaster(sQLiteDatabase);
        try {
            Field declaredField = DaoMaster.class.getSuperclass().getDeclaredField("daoConfigMap");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(daoMaster);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            map = null;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            map = null;
        }
        if (map != null) {
            arrayList.addAll(map.keySet());
        }
        return arrayList;
    }

    private static String getDropTableStatements(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466079906") ? (String) iSurgeon.surgeon$dispatch("1466079906", new Object[]{str}) : android.taobao.windvane.embed.a.c("DROP TABLE IF EXISTS ", str);
    }

    private static HashMap<String, List<String>> getEntityAllColumns(SQLiteDatabase sQLiteDatabase, HashMap<String, Class<? extends a<?, ?>>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177588631")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-177588631", new Object[]{sQLiteDatabase, map});
        }
        HashMap<String, List<String>> map2 = new HashMap<>();
        for (Map.Entry<String, Class<? extends a<?, ?>>> entry : map.entrySet()) {
            map2.put(entry.getKey(), getEntityColumns(entry.getValue()));
        }
        return map2;
    }

    private static List<String> getEntityColumns(Class<? extends a<?, ?>> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249307033")) {
            return (List) iSurgeon.surgeon$dispatch("-1249307033", new Object[]{cls});
        }
        try {
            e[] eVarArrReflectProperties = reflectProperties(cls);
            ArrayList arrayList = new ArrayList();
            for (e eVar : eVarArrReflectProperties) {
                arrayList.add(eVar.e);
            }
            return arrayList;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static String getEntityTableName(Class<? extends a<?, ?>> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435907740")) {
            return (String) iSurgeon.surgeon$dispatch("-1435907740", new Object[]{cls});
        }
        try {
            return (String) cls.getField("TABLENAME").get(null);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return "";
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private static HashMap<String, Class<? extends a<?, ?>>> getTableNameDaoClassMap(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328645618")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1328645618", new Object[]{sQLiteDatabase});
        }
        ArrayList<Class<? extends a<?, ?>>> daoClassList = getDaoClassList(sQLiteDatabase);
        HashMap<String, Class<? extends a<?, ?>>> map = new HashMap<>();
        for (Class<? extends a<?, ?>> cls : daoClassList) {
            map.put(getEntityTableName(cls), cls);
        }
        return map;
    }

    private static void insertToNewTable(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722929238")) {
            iSurgeon.surgeon$dispatch("722929238", new Object[]{sQLiteDatabase, str, str2, str3});
            return;
        }
        StringBuilder sbC = i.c("INSERT OR REPLACE INTO ", str2, " (", str, ")  SELECT ");
        sbC.append(str);
        sbC.append(" FROM ");
        sbC.append(str3);
        sQLiteDatabase.execSQL(sbC.toString());
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
    }

    private static boolean isColumnModified(List<String> list, List<String> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-962679426") ? ((Boolean) iSurgeon.surgeon$dispatch("-962679426", new Object[]{list, list2})).booleanValue() : !new ArrayList(list).equals(new ArrayList(list2));
    }

    private static boolean isTableExists(SQLiteDatabase sQLiteDatabase, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798316528")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1798316528", new Object[]{sQLiteDatabase, str})).booleanValue();
        }
        if (sQLiteDatabase == null || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type = 'table' AND name = '" + str + "'", null);
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                int i = cursorRawQuery.getInt(0);
                cursorRawQuery.close();
                return i > 0;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    private static boolean reflectCreateTable(SQLiteDatabase sQLiteDatabase, Class<? extends a<?, ?>> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399153604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1399153604", new Object[]{sQLiteDatabase, cls})).booleanValue();
        }
        try {
            cls.getDeclaredMethod("createTable", kz1.a.class, Boolean.TYPE).invoke(null, new d(sQLiteDatabase), Boolean.TRUE);
            return true;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return false;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    private static e[] reflectProperties(Class<? extends a<?, ?>> cls) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012695200")) {
            return (e[]) iSurgeon.surgeon$dispatch("-1012695200", new Object[]{cls});
        }
        Field[] declaredFields = Class.forName(cls.getName().concat("$Properties")).getDeclaredFields();
        ArrayList<e> arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof e) {
                    arrayList.add((e) obj);
                }
            }
        }
        e[] eVarArr = new e[arrayList.size()];
        for (e eVar : arrayList) {
            int i = eVar.a;
            if (eVarArr[i] != null) {
                throw new DaoException("Duplicate property ordinals");
            }
            eVarArr[i] = eVar;
        }
        return eVarArr;
    }

    public static void tableUpgradeAuto(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813489053")) {
            iSurgeon.surgeon$dispatch("813489053", new Object[]{sQLiteDatabase});
            return;
        }
        HashMap<String, Class<? extends a<?, ?>>> tableNameDaoClassMap = getTableNameDaoClassMap(sQLiteDatabase);
        tableDaoClassMap = tableNameDaoClassMap;
        HashMap<String, List<String>> entityAllColumns = getEntityAllColumns(sQLiteDatabase, tableNameDaoClassMap);
        HashMap<String, List<String>> dBAllTableColumns = getDBAllTableColumns(sQLiteDatabase);
        for (String str : entityAllColumns.keySet()) {
            if (!dBAllTableColumns.containsKey(str)) {
                MessageLog.d(TAG, "reflectCreateTable: " + str);
                reflectCreateTable(sQLiteDatabase, tableDaoClassMap.get(str));
            }
        }
        for (String str2 : entityAllColumns.keySet()) {
            if (dBAllTableColumns.containsKey(str2)) {
                List<String> list = entityAllColumns.get(str2);
                List<String> list2 = dBAllTableColumns.get(str2);
                if (isColumnModified(list, list2)) {
                    StringBuilder sbA = androidx.appcompat.view.a.a("upgradeTable: ", str2, " entityColumns: ");
                    sbA.append(list.toString());
                    sbA.append(" dbColumns: ");
                    sbA.append(list2.toString());
                    MessageLog.d(TAG, sbA.toString());
                    upgradeTable(sQLiteDatabase, str2, list, list2);
                }
            }
        }
    }

    private static void upgradeTable(SQLiteDatabase sQLiteDatabase, String str, List<String> list, List<String> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312864172")) {
            iSurgeon.surgeon$dispatch("-1312864172", new Object[]{sQLiteDatabase, str, list, list2});
            return;
        }
        sQLiteDatabase.beginTransaction();
        try {
            try {
                List<String> commonColumns = getCommonColumns(list, list2);
                if (commonColumns == null || commonColumns.size() < 1) {
                    throw new Exception("commonColumns null");
                }
                HashMap<String, Class<? extends a<?, ?>>> map = tableDaoClassMap;
                if (map == null) {
                    throw new Exception("tableDaoClassMap null");
                }
                Class<? extends a<?, ?>> cls = map.get(str);
                String str2 = str + "_temp";
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str2 + ";");
                sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + str2);
                if (!reflectCreateTable(sQLiteDatabase, cls)) {
                    throw new Exception("reflectCreateTable failed");
                }
                insertToNewTable(sQLiteDatabase, TextUtils.join(",", commonColumns), str, str2);
                if (!reflectCreateTable(sQLiteDatabase, cls)) {
                    throw new Exception("reflectCreateTable failed");
                }
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.DB_UPGRADE);
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Exception e) {
                e.printStackTrace();
                MsgMonitor.commitFail("im", RippleMonitorConstants.DB_UPGRADE, AgooConstants.ACK_PACK_NULL, e.getMessage());
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }
}
