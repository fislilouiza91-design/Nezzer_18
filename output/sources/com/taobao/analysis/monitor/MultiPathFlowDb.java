package com.taobao.analysis.monitor;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import anet.channel.util.ALog;
import com.taobao.analysis.v3.Constants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MultiPathFlowDb {
    private static final String TAG = "anet.MultiPathFlowDb";
    public SQLiteDatabase mSQLiteDb;

    public static class Holder {
        private static final MultiPathFlowDb INSTANCE = new MultiPathFlowDb();

        private Holder() {
        }
    }

    private void commitUserFlowDistribute(HashMap<String, HashMap<String, Double>> map, int i12) {
        for (String str : map.keySet()) {
            MultiPathFlowStatistic multiPathFlowStatistic = new MultiPathFlowStatistic();
            multiPathFlowStatistic.date = str;
            HashMap<String, Double> map2 = map.get(str);
            StringBuilder sb2 = new StringBuilder();
            double d12 = 0.0d;
            for (String str2 : map2.keySet()) {
                double dDoubleValue = map2.get(str2).doubleValue();
                sb2.append("[");
                sb2.append(str2);
                sb2.append(Constants.Symbol.COLON);
                sb2.append(dDoubleValue);
                sb2.append("] ");
                d12 += dDoubleValue;
            }
            multiPathFlowStatistic.ipList = sb2.toString();
            multiPathFlowStatistic.dayFlowSize = d12;
            multiPathFlowStatistic.flowType = i12;
            a.f73674a.commitStat(multiPathFlowStatistic);
        }
    }

    private void dbStatistic() {
        String str = "date";
        int i12 = 0;
        for (int i13 = 2; i12 <= i13; i13 = 2) {
            Cursor cursorQuery = this.mSQLiteDb.query(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, null, "flowType = ?", new String[]{String.valueOf(i12)}, null, null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                str = str;
            } else {
                try {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        String str2 = simpleDateFormat.format(new Date());
                        int columnIndex = cursorQuery.getColumnIndex(str);
                        int columnIndex2 = cursorQuery.getColumnIndex(MultiPathTaskEntry.COLUMN_NAME_USE_FLOW_SIZE);
                        int columnIndex3 = cursorQuery.getColumnIndex("flag");
                        try {
                            HashMap<String, HashMap<String, Double>> map = new HashMap<>();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(columnIndex);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTime(new Date());
                                str = str;
                                try {
                                    calendar.add(5, -8);
                                    if (string.compareTo(simpleDateFormat.format(calendar.getTime())) <= 0 && this.mSQLiteDb.delete(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, "date = ?", new String[]{string}) <= 0) {
                                        ALog.f(TAG, "delete table flag failed", null, str, string);
                                    }
                                    if (!str2.equals(string) && (str2.equals(string) || 1 != cursorQuery.getInt(columnIndex3))) {
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("host"));
                                        HashMap<String, Double> map2 = new HashMap<>();
                                        boolean z12 = false;
                                        for (String str3 : map.keySet()) {
                                            SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                                            if (str3.equals(string)) {
                                                HashMap<String, Double> map3 = map.get(str3);
                                                map3.put(string2, Double.valueOf(cursorQuery.getDouble(columnIndex2)));
                                                map.put(string, map3);
                                                map2 = map3;
                                                z12 = true;
                                            }
                                            simpleDateFormat = simpleDateFormat2;
                                        }
                                        SimpleDateFormat simpleDateFormat3 = simpleDateFormat;
                                        if (!z12) {
                                            map2.put(string2, Double.valueOf(cursorQuery.getDouble(columnIndex2)));
                                            map.put(string, map2);
                                        }
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put("flag", (Integer) 1);
                                        if (this.mSQLiteDb.update(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, contentValues, "date = ? and host = ?", new String[]{string, string2}) <= 0) {
                                            try {
                                                ALog.f(TAG, "update table flag failed", null, str, string);
                                            } catch (Exception e12) {
                                                e = e12;
                                                ALog.d(TAG, "dbStatistic failed", null, e, new Object[0]);
                                                cursorQuery.close();
                                                i12++;
                                                str = str;
                                            }
                                        }
                                        simpleDateFormat = simpleDateFormat3;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    ALog.d(TAG, "dbStatistic failed", null, e, new Object[0]);
                                    cursorQuery.close();
                                    i12++;
                                    str = str;
                                }
                            }
                            str = str;
                            commitUserFlowDistribute(map, i12);
                            cursorQuery.close();
                        } catch (Exception e14) {
                            e = e14;
                            str = str;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        str = str;
                    }
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            i12++;
            str = str;
        }
    }

    public static MultiPathFlowDb getInstance() {
        return Holder.INSTANCE;
    }

    public void initialize(Context context) {
        SQLiteDatabase writableDatabase = new MultiPathFlowSQLiteOpenHelper(context, MultiPathFlowSQLiteOpenHelper.DATABASE_NAME).getWritableDatabase();
        this.mSQLiteDb = writableDatabase;
        if (writableDatabase != null) {
            dbStatistic();
        }
    }

    public void updateData(double d12, String str, int i12) {
        ALog.c(TAG, "start update db data", null, new Object[0]);
        String str2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        Cursor cursorQuery = this.mSQLiteDb.query(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, null, "date = ? and host = ? and flowType = ?", new String[]{str2, str, String.valueOf(i12)}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0) {
                    int columnIndex = cursorQuery.getColumnIndex("date");
                    int columnIndex2 = cursorQuery.getColumnIndex(MultiPathTaskEntry.COLUMN_NAME_USE_FLOW_SIZE);
                    while (cursorQuery.moveToNext()) {
                        if (str2.equals(cursorQuery.getString(columnIndex))) {
                            double d13 = cursorQuery.getDouble(columnIndex2) + d12;
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(MultiPathTaskEntry.COLUMN_NAME_USE_FLOW_SIZE, Double.valueOf(d13));
                            if (this.mSQLiteDb.update(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, contentValues, "date = ? and host = ? and flowType = ?", new String[]{str2, str, String.valueOf(i12)}) <= 0) {
                                ALog.f(TAG, "update table failed", null, "date", str2);
                            }
                            ALog.c(TAG, "update db data success", null, new Object[0]);
                        }
                    }
                    return;
                }
            } catch (Exception e12) {
                ALog.d(TAG, "no first insert utdid, doOperation failed", null, e12, new Object[0]);
            } finally {
                cursorQuery.close();
            }
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(MultiPathTaskEntry.COLUMN_NAME_FLOW_TYPE, Integer.valueOf(i12));
            contentValues2.put("date", str2);
            contentValues2.put(MultiPathTaskEntry.COLUMN_NAME_USE_FLOW_SIZE, Double.valueOf(d12));
            contentValues2.put("host", str);
            contentValues2.put("flag", (Integer) 0);
            if (this.mSQLiteDb.insert(MultiPathFlowSQLiteOpenHelper.MULTI_PATH_FLOW_TASK_TABLE_NAME, null, contentValues2) == -1) {
                ALog.f(TAG, "insert table failed", null, "date", str2);
            }
            ALog.c(TAG, "insert db data success", null, new Object[0]);
        } catch (Exception e13) {
            ALog.d(TAG, "first insert utdid, doOperation failed", null, e13, new Object[0]);
        }
    }

    private MultiPathFlowDb() {
    }
}
