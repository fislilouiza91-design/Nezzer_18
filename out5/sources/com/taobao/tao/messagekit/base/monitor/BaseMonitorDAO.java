package com.taobao.tao.messagekit.base.monitor;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.c;
import com.taobao.tao.messagekit.base.model.INeedSysCode;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgDao;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseMonitorDAO implements INeedSysCode {
    public static final String COL_CONTENT = "content";
    public static final String COL_EXT1 = "ext1";
    public static final String COL_EXT2 = "ext2";
    public static final String COL_ID = "id";
    public static final String COL_KEY = "key";
    public static final String COL_TYPE_ID = "type_id";
    static final String TABLE = "MonitorManager";
    private Map<Long, IMonitorInfo> memReportInfoList = new HashMap();

    public static void createTable(SQLiteDatabase sQLiteDatabase, int i) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + generateTableName(i) + "(id VARCHAR(128) not null,key INTEGER not null,type_id INTEGER,content TEXT,ext1 TEXT,ext2 TEXT);");
    }

    private static String generateTableName(int i) {
        return c.a(i, "MonitorManager");
    }

    private void put(IMonitorInfo iMonitorInfo) {
        if (this.memReportInfoList.size() >= max()) {
            MsgLog.e("MonitorManager", Integer.valueOf(sysCode()), "!!! ReportInfoList reach MAX ");
        } else {
            this.memReportInfoList.put(Long.valueOf(iMonitorInfo.key()), iMonitorInfo);
        }
    }

    private void remove(IMonitorInfo iMonitorInfo) {
        this.memReportInfoList.remove(Long.valueOf(iMonitorInfo.key()));
    }

    public static void upgradeTable(SQLiteDatabase sQLiteDatabase, int i, int i2, int i3) {
        if (i2 < 4) {
            MsgLog.e("MonitorManager", Integer.valueOf(i), i2 + "upgradeTable >>" + i3);
            StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
            sb.append(generateTableName(i));
            sb.append(";");
            sQLiteDatabase.execSQL(sb.toString());
            createTable(sQLiteDatabase, i);
        }
    }

    public void add(@NonNull List<IMonitorInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            put(list.get(i));
        }
    }

    public boolean delete4DB(@NonNull List<IMonitorInfo> list) {
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(tableName());
        sb.append(" WHERE ");
        StringBuilder sb2 = new StringBuilder("key IN ( ");
        StringBuilder sb3 = new StringBuilder("id IN ( ");
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                sb2.append(",");
                sb3.append(",");
            }
            sb2.append(list.get(i).key());
            sb3.append("\"");
            sb3.append(list.get(i).ID());
            sb3.append("\"");
        }
        sb2.append(" )");
        sb3.append(" )");
        sb.append((CharSequence) sb2);
        sb.append(" AND ");
        sb.append((CharSequence) sb3);
        MsgDao.DB.execSQL(sb.toString(), null);
        return true;
    }

    @Nullable
    public abstract IMonitorInfo fromJson(long j, @NonNull String str, @Nullable String str2);

    public List<IMonitorInfo> get(int i) {
        ArrayList arrayList = new ArrayList();
        Map<Long, IMonitorInfo> map = this.memReportInfoList;
        if (map != null && map.size() > 0) {
            int i2 = 0;
            for (IMonitorInfo iMonitorInfo : this.memReportInfoList.values()) {
                if (i >= 0 && i2 >= i) {
                    break;
                }
                if (iMonitorInfo != null) {
                    i2++;
                    arrayList.add(iMonitorInfo);
                }
            }
            remove(arrayList, false);
            MsgLog.i("MonitorManager", Integer.valueOf(sysCode()), "dump count >> ", Integer.valueOf(i2));
        }
        return arrayList;
    }

    public void init() {
        createTable(MsgDao.DB.getDb().getWritableDatabase(), sysCode());
    }

    public abstract int max();

    @NonNull
    public String nullColumnHack() {
        return "content";
    }

    public void query() {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = MsgDao.DB.rawQuery("SELECT * FROM " + tableName() + " LIMIT 5000", null);
                if (cursorRawQuery != null) {
                    Iterator<IMonitorInfo> it = query4DB(cursorRawQuery).iterator();
                    while (it.hasNext()) {
                        put(it.next());
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                MsgLog.e("MonitorManager", Integer.valueOf(sysCode()), e);
                if (cursorRawQuery != null) {
                }
            }
            MsgLog.i("MonitorManager", Integer.valueOf(sysCode()), "query from db >", Integer.valueOf(this.memReportInfoList.size()));
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @NonNull
    public List<IMonitorInfo> query4DB(@NonNull Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex("id"));
            long j = cursor.getLong(cursor.getColumnIndex("key"));
            if (0 == j) {
                break;
            }
            IMonitorInfo iMonitorInfoFromJson = fromJson(j, string, cursor.getString(cursor.getColumnIndex("content")));
            if (iMonitorInfoFromJson != null) {
                arrayList.add(iMonitorInfoFromJson);
            }
        }
        return arrayList;
    }

    public void record(@NonNull IMonitorInfo iMonitorInfo) {
        put(iMonitorInfo);
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", iMonitorInfo.ID());
        contentValues.put(COL_TYPE_ID, Integer.valueOf(iMonitorInfo.typeID()));
        contentValues.put("key", Long.valueOf(iMonitorInfo.key()));
        contentValues.put("content", iMonitorInfo.toJson().toJSONString());
        if (MsgDao.DB.insert(tableName(), nullColumnHack(), contentValues) < 1) {
            MsgLog.e("MonitorManager", Integer.valueOf(sysCode()), "insert error ", Long.valueOf(iMonitorInfo.key()));
            MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_IO_ERROR, 1.0d);
        }
    }

    public abstract void reportAckByMtop(String str, IResultCallback iResultCallback);

    public int size() {
        return this.memReportInfoList.size();
    }

    @NonNull
    public String tableName() {
        return generateTableName(sysCode());
    }

    public void remove(List<IMonitorInfo> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            remove(list.get(i));
        }
        if (z) {
            delete4DB(list);
        }
    }
}
