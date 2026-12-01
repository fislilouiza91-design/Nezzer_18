package com.aliexpress.component.ahe.event;

import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kb0.i f25348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f25349b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ke.f f25350c;

    public final kb0.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984386826")) {
            return (kb0.c) iSurgeon.surgeon$dispatch("-984386826", new Object[]{this});
        }
        return null;
    }

    public final ke.f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1229092933") ? (ke.f) iSurgeon.surgeon$dispatch("1229092933", new Object[]{this}) : this.f25350c;
    }

    public final kb0.i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-713263498") ? (kb0.i) iSurgeon.surgeon$dispatch("-713263498", new Object[]{this}) : this.f25348a;
    }

    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1837573851") ? (Map) iSurgeon.surgeon$dispatch("1837573851", new Object[]{this}) : this.f25349b;
    }

    public final void e(ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626236365")) {
            iSurgeon.surgeon$dispatch("626236365", new Object[]{this, fVar});
        } else {
            this.f25350c = fVar;
        }
    }

    public final void f(kb0.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549145430")) {
            iSurgeon.surgeon$dispatch("-1549145430", new Object[]{this, iVar});
        } else {
            this.f25348a = iVar;
        }
    }
}
