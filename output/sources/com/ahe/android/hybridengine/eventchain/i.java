package com.ahe.android.hybridengine.eventchain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7215a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f7216b = new HashMap();

    public final c a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1027764160") ? (c) iSurgeon.surgeon$dispatch("-1027764160", new Object[]{this, str}) : (c) this.f7215a.get(str);
    }

    public final o4.g b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029750645") ? (o4.g) iSurgeon.surgeon$dispatch("1029750645", new Object[]{this, str}) : (o4.g) this.f7216b.get(str);
    }
}
