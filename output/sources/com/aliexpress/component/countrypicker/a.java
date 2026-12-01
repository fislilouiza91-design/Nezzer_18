package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25921c;

    public a(String str, String str2) {
        this.f25919a = str;
        this.f25920b = str2;
        this.f25921c = "";
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776282995") ? (String) iSurgeon.surgeon$dispatch("-1776282995", new Object[]{this}) : this.f25920b;
    }

    public a() {
    }
}
