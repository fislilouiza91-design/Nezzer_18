package com.taobao.message.ripple.db.dbmonitor;

import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.ripple.constant.RippleMonitorConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DBErrorHandler implements DatabaseErrorHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final DatabaseErrorHandler defaultErrorHandler = new DefaultDatabaseErrorHandler();

    @Override // android.database.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758505883")) {
            iSurgeon.surgeon$dispatch("-758505883", new Object[]{this, sQLiteDatabase});
        } else {
            MsgMonitor.commitFail("im", RippleMonitorConstants.CREATE_DB_STATE, "0", "onCorruption");
            this.defaultErrorHandler.onCorruption(sQLiteDatabase);
        }
    }
}
