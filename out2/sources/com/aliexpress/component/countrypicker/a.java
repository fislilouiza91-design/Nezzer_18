package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public String b;
    public final String c;

    public a(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = InitSecurityBridge.BLANK_STRING;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776282995") ? (String) iSurgeon.surgeon$dispatch("-1776282995", new Object[]{this}) : this.b;
    }

    public a() {
    }
}
