package com.ahe.android.hybridengine;

import android.content.Context;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHERenderOptions f5343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ANCHomeUltronAHEAdapterDelegate.HomeHolder.b f5347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AHEngine f5348f;

    public u0(AHEngine aHEngine, AHERenderOptions aHERenderOptions, Context context, AHETemplateItem aHETemplateItem, JSONObject jSONObject, ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar) {
        this.f5348f = aHEngine;
        this.f5343a = aHERenderOptions;
        this.f5344b = context;
        this.f5345c = aHETemplateItem;
        this.f5346d = jSONObject;
        this.f5347e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar = this.f5347e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394642426")) {
            iSurgeon.surgeon$dispatch("-1394642426", new Object[]{this});
            return;
        }
        try {
            AHERenderOptions aHERenderOptions = this.f5343a;
            AHERuntimeContext aHERuntimeContextZ = this.f5348f.z(this.f5344b, null, this.f5345c, this.f5346d, null, aHERenderOptions);
            AHEngine aHEngine = this.f5348f;
            aHEngine.f4880e.v(aHERuntimeContextZ, aHERenderOptions, aHEngine.f4889n, aHEngine.f4893r, aHEngine.f4890o, bVar);
        } catch (Throwable th2) {
            n4.a.b(th2);
            bVar.a((AHERuntimeContext) null, th2);
        }
    }
}
