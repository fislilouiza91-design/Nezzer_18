package com.taobao.message.ripple.db;

import android.database.sqlite.SQLiteDatabase;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DatabaseTransaction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    private SQLiteDatabase f48942db;

    public DatabaseTransaction(String str) {
        this.f48942db = DatabaseManager.getInstance(str).getDb();
    }

    public void beginTransaction() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426292552")) {
            iSurgeon.surgeon$dispatch("-426292552", new Object[]{this});
            return;
        }
        SQLiteDatabase sQLiteDatabase = this.f48942db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
        }
    }

    public void endTransaction() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484042602")) {
            iSurgeon.surgeon$dispatch("1484042602", new Object[]{this});
            return;
        }
        SQLiteDatabase sQLiteDatabase = this.f48942db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    public void setTransactionSuccessful() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955895479")) {
            iSurgeon.surgeon$dispatch("1955895479", new Object[]{this});
            return;
        }
        SQLiteDatabase sQLiteDatabase = this.f48942db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
        }
    }
}
