package com.aliexpress.service.eventcenter.lbm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventType;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoftReference<com.aliexpress.service.eventcenter.a> f39225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventType f39226b;

    public static d a(com.aliexpress.service.eventcenter.a aVar, EventType eventType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180286220")) {
            return (d) iSurgeon.surgeon$dispatch("1180286220", new Object[]{aVar, eventType});
        }
        d dVar = new d();
        dVar.f39225a = new SoftReference<>(aVar);
        dVar.f39226b = eventType;
        return dVar;
    }

    public final EventType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129961483") ? (EventType) iSurgeon.surgeon$dispatch("-2129961483", new Object[]{this}) : this.f39226b;
    }

    public final com.aliexpress.service.eventcenter.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290001751")) {
            return (com.aliexpress.service.eventcenter.a) iSurgeon.surgeon$dispatch("-290001751", new Object[]{this});
        }
        SoftReference<com.aliexpress.service.eventcenter.a> softReference = this.f39225a;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }
}
