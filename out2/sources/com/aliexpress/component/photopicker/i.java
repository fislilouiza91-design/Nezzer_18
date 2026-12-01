package com.aliexpress.component.photopicker;

import android.database.Cursor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends a61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean c;
    public final long d;
    public final String e;

    public i() {
        this.c = false;
        this.d = 0L;
        this.e = InitSecurityBridge.BLANK_STRING;
        ((a61.c) this).a = InitSecurityBridge.BLANK_STRING;
    }

    public i(Cursor cursor) {
        this.c = false;
        this.d = 0L;
        this.e = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585829943")) {
            iSurgeon.surgeon$dispatch("585829943", new Object[]{this, cursor});
            return;
        }
        if (!cursor.isNull(0)) {
            cursor.getInt(0);
        }
        if (!cursor.isNull(1)) {
            cursor.getString(1);
        }
        if (!cursor.isNull(2)) {
            cursor.getString(2);
        }
        if (!cursor.isNull(3)) {
            cursor.getDouble(3);
        }
        if (!cursor.isNull(4)) {
            cursor.getDouble(4);
        }
        if (!cursor.isNull(5)) {
            cursor.getLong(5);
        }
        if (!cursor.isNull(8)) {
            ((a61.c) this).a = cursor.getString(8);
        }
        if (!cursor.isNull(9)) {
            ((a61.c) this).b = cursor.getInt(9);
        }
        if (!cursor.isNull(10)) {
            cursor.getLong(10);
        }
        if (!cursor.isNull(11)) {
            this.d = cursor.getLong(11);
        }
        if (cursor.isNull(12)) {
            return;
        }
        this.e = cursor.getString(12);
    }
}
