package com.taobao.android.trade.expr;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.embed.a;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ELEvaluator {
    private static volatile ELEvaluator sELEvaluator;
    private SQLiteDatabase db;

    private ELEvaluator(Context context) {
        this.db = new SqliteHelper(context, null).getReadableDatabase();
    }

    public static ELEvaluator getInstance(Context context) {
        if (context == null && sELEvaluator == null) {
            throw new IllegalArgumentException("context and evaluator cannot be null.");
        }
        if (sELEvaluator == null) {
            synchronized (ELEvaluator.class) {
                try {
                    if (sELEvaluator == null) {
                        sELEvaluator = new ELEvaluator(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sELEvaluator;
    }

    public boolean isConditionMeet(String str) {
        try {
            Cursor cursorRawQuery = this.db.rawQuery(a.c("SELECT ", str), null);
            cursorRawQuery.moveToFirst();
            String string = cursorRawQuery.getString(0);
            cursorRawQuery.close();
            return !string.equals(ConnectionServiceManager.TYPE_NONE);
        } catch (Exception unused) {
            return true;
        }
    }
}
