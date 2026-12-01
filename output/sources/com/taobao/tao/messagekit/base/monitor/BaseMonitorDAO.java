package com.taobao.tao.messagekit.base.monitor;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.c;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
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

    public static void createTable(SQLiteDatabase sQLiteDatabase, int i12) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + generateTableName(i12) + "(id VARCHAR(128) not null,key INTEGER not null,type_id INTEGER,content TEXT,ext1 TEXT,ext2 TEXT);");
    }

    private static String generateTableName(int i12) {
        return c.a(i12, "MonitorManager");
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

    public static void upgradeTable(SQLiteDatabase sQLiteDatabase, int i12, int i13, int i14) {
        if (i13 < 4) {
            MsgLog.e("MonitorManager", Integer.valueOf(i12), i13 + "upgradeTable >>" + i14);
            StringBuilder sb2 = new StringBuilder("DROP TABLE IF EXISTS ");
            sb2.append(generateTableName(i12));
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sQLiteDatabase.execSQL(sb2.toString());
            createTable(sQLiteDatabase, i12);
        }
    }

    public void add(@NonNull List<IMonitorInfo> list) {
        for (int i12 = 0; i12 < list.size(); i12++) {
            put(list.get(i12));
        }
    }

    public boolean delete4DB(@NonNull List<IMonitorInfo> list) {
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(tableName());
        sb2.append(" WHERE ");
        StringBuilder sb3 = new StringBuilder("key IN ( ");
        StringBuilder sb4 = new StringBuilder("id IN ( ");
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (i12 != 0) {
                sb3.append(",");
                sb4.append(",");
            }
            sb3.append(list.get(i12).key());
            sb4.append("\"");
            sb4.append(list.get(i12).ID());
            sb4.append("\"");
        }
        sb3.append(" )");
        sb4.append(" )");
        sb2.append((CharSequence) sb3);
        sb2.append(" AND ");
        sb2.append((CharSequence) sb4);
        MsgDao.DB.execSQL(sb2.toString(), null);
        return true;
    }

    @Nullable
    public abstract IMonitorInfo fromJson(long j12, @NonNull String str, @Nullable String str2);

    public List<IMonitorInfo> get(int i12) {
        ArrayList arrayList = new ArrayList();
        Map<Long, IMonitorInfo> map = this.memReportInfoList;
        if (map != null && map.size() > 0) {
            int i13 = 0;
            for (IMonitorInfo iMonitorInfo : this.memReportInfoList.values()) {
                if (i12 >= 0 && i13 >= i12) {
                    break;
                }
                if (iMonitorInfo != null) {
                    i13++;
                    arrayList.add(iMonitorInfo);
                }
            }
            remove(arrayList, false);
            MsgLog.i("MonitorManager", Integer.valueOf(sysCode()), "dump count >> ", Integer.valueOf(i13));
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
            } catch (Exception e12) {
                MsgLog.e("MonitorManager", Integer.valueOf(sysCode()), e12);
                if (cursorRawQuery != null) {
                }
            }
            MsgLog.i("MonitorManager", Integer.valueOf(sysCode()), "query from db >", Integer.valueOf(this.memReportInfoList.size()));
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    @NonNull
    public List<IMonitorInfo> query4DB(@NonNull Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex("id"));
            long j12 = cursor.getLong(cursor.getColumnIndex("key"));
            if (0 == j12) {
                break;
            }
            IMonitorInfo iMonitorInfoFromJson = fromJson(j12, string, cursor.getString(cursor.getColumnIndex("content")));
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

    public void remove(List<IMonitorInfo> list, boolean z12) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            remove(list.get(i12));
        }
        if (z12) {
            delete4DB(list);
        }
    }
}
