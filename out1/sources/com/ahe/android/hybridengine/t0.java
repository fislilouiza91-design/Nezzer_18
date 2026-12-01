package com.ahe.android.hybridengine;

import android.content.Context;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AHERenderOptions f5318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f5319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f5320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f5321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AHEngine f5322f;

    public t0(AHEngine aHEngine, boolean z10, AHERenderOptions aHERenderOptions, Context context, AHETemplateItem aHETemplateItem, JSONObject jSONObject) {
        this.f5322f = aHEngine;
        this.f5317a = z10;
        this.f5318b = aHERenderOptions;
        this.f5319c = context;
        this.f5320d = aHETemplateItem;
        this.f5321e = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412812037")) {
            iSurgeon.surgeon$dispatch("412812037", new Object[]{this});
            return;
        }
        try {
            boolean z10 = this.f5317a;
            AHEngine aHEngine = this.f5322f;
            AHERenderOptions aHERenderOptions = this.f5318b;
            if (z10) {
                if (aHERenderOptions == null) {
                    aHERenderOptions = AHERenderOptions.f4819m;
                }
                AHERenderOptions aHERenderOptions2 = aHERenderOptions;
                aHEngine.f4880e.t(aHEngine.A(this.f5319c, null, this.f5320d, this.f5321e, null, aHERenderOptions2), aHERenderOptions2);
                return;
            }
            if (aHERenderOptions == null) {
                aHERenderOptions = AHERenderOptions.f4819m;
            }
            AHERenderOptions aHERenderOptions3 = aHERenderOptions;
            aHEngine.f4880e.s(aHEngine.z(this.f5319c, null, this.f5320d, this.f5321e, null, aHERenderOptions3), aHERenderOptions3, aHEngine.f4889n, aHEngine.f4893r, aHEngine.f4890o);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }
}
