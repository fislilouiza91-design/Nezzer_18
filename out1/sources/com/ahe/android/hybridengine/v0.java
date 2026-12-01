package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHERenderOptions f5356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AHEWidgetNode f5357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.ahe.android.hybridengine.widget.recycler.f.b f5358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AHEngine f5359d;

    public v0(AHEngine aHEngine, AHERenderOptions aHERenderOptions, AHEWidgetNode aHEWidgetNode, com.ahe.android.hybridengine.widget.recycler.f.b bVar) {
        this.f5359d = aHEngine;
        this.f5356a = aHERenderOptions;
        this.f5357b = aHEWidgetNode;
        this.f5358c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714584056")) {
            iSurgeon.surgeon$dispatch("-714584056", new Object[]{this});
            return;
        }
        AHERenderOptions aHERenderOptions = this.f5356a;
        try {
            this.f5359d.f4880e.u(this.f5357b.getAHERuntimeContext(), aHERenderOptions != null ? new AHERenderOptions.a().h(1).i(aHERenderOptions.h()).b(aHERenderOptions.a()).k(aHERenderOptions.j()).c(aHERenderOptions.b()).j(aHERenderOptions.i()).d(aHERenderOptions.k()).e(aHERenderOptions.l()).a() : new AHERenderOptions.a().h(1).i(4).a(), this.f5358c);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }
}
