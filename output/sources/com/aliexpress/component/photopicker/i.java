package com.aliexpress.component.photopicker;

import android.database.Cursor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends a61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f26638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26639e;

    public i() {
        this.f26637c = false;
        this.f26638d = 0L;
        this.f26639e = "";
        this.f249a = "";
    }

    public i(Cursor cursor) {
        this.f26637c = false;
        this.f26638d = 0L;
        this.f26639e = "";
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
            this.f249a = cursor.getString(8);
        }
        if (!cursor.isNull(9)) {
            this.f250b = cursor.getInt(9);
        }
        if (!cursor.isNull(10)) {
            cursor.getLong(10);
        }
        if (!cursor.isNull(11)) {
            this.f26638d = cursor.getLong(11);
        }
        if (cursor.isNull(12)) {
            return;
        }
        this.f26639e = cursor.getString(12);
    }
}
