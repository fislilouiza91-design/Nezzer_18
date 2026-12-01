package com.taobao.android.trade.expr;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.embed.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ELEvaluator {
    private static volatile ELEvaluator sELEvaluator;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    private SQLiteDatabase f48936db;

    private ELEvaluator(Context context) {
        this.f48936db = new SqliteHelper(context, null).getReadableDatabase();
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
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sELEvaluator;
    }

    public boolean isConditionMeet(String str) {
        try {
            Cursor cursorRawQuery = this.f48936db.rawQuery(a.c("SELECT ", str), null);
            cursorRawQuery.moveToFirst();
            String string = cursorRawQuery.getString(0);
            cursorRawQuery.close();
            return !string.equals("0");
        } catch (Exception unused) {
            return true;
        }
    }
}
