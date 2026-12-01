package com.ahe.android.hybridengine;

import android.content.Context;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f5507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j4.a f5509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AHEngine f5510d;

    public w0(AHEngine aHEngine, List list, Context context, j4.a aVar) {
        this.f5510d = aHEngine;
        this.f5507a = list;
        this.f5508b = context;
        this.f5509c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841980149")) {
            iSurgeon.surgeon$dispatch("-1841980149", new Object[]{this});
            return;
        }
        AHERenderOptions aHERenderOptionsA = m4.a.m() ? new AHERenderOptions.a().h(1).i(1).a() : j4.d.f();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f5507a.iterator();
        while (it.hasNext()) {
            AHERenderOptions aHERenderOptions = aHERenderOptionsA;
            arrayList.add(this.f5510d.z(this.f5508b, null, (AHETemplateItem) it.next(), new JSONObject(1), null, aHERenderOptions));
            aHERenderOptionsA = aHERenderOptions;
        }
        AHEngine aHEngine = this.f5510d;
        aHEngine.f4880e.i(aHEngine.f4893r, aHERenderOptionsA, aHEngine.f4889n, this.f5509c, aHEngine.f4890o, arrayList);
    }
}
