package com.aliexpress.component.ahe.event;

import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public kb0.i a;
    public final HashMap b = new HashMap();
    public ke.f c;

    public final kb0.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984386826")) {
            return (kb0.c) iSurgeon.surgeon$dispatch("-984386826", new Object[]{this});
        }
        return null;
    }

    public final ke.f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1229092933") ? (ke.f) iSurgeon.surgeon$dispatch("1229092933", new Object[]{this}) : this.c;
    }

    public final kb0.i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-713263498") ? (kb0.i) iSurgeon.surgeon$dispatch("-713263498", new Object[]{this}) : this.a;
    }

    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1837573851") ? (Map) iSurgeon.surgeon$dispatch("1837573851", new Object[]{this}) : this.b;
    }

    public final void e(ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626236365")) {
            iSurgeon.surgeon$dispatch("626236365", new Object[]{this, fVar});
        } else {
            this.c = fVar;
        }
    }

    public final void f(kb0.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549145430")) {
            iSurgeon.surgeon$dispatch("-1549145430", new Object[]{this, iVar});
        } else {
            this.a = iVar;
        }
    }
}
