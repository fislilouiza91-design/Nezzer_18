package com.alibaba.aliexpress.featuremanager;

import com.ahe.android.hybridengine.x0;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.adc.bridge.api.GlobalEventApi;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements xi1.c, d61.f.a, ym.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7671b;

    public /* synthetic */ o(Object obj, Object obj2) {
        this.f7670a = obj;
        this.f7671b = obj2;
    }

    public EventStatus U(xm.a aVar) {
        return GlobalEventApi.a((com.aliexpress.adc.bridge.handlers.b.a) this.f7670a, (String) this.f7671b, aVar);
    }

    public void a(xi1.g gVar) {
        s sVar = (s) this.f7670a;
        kotlin.jvm.internal.i.f(sVar, "$request");
        h hVar = (h) this.f7671b;
        kotlin.jvm.internal.i.f(hVar, "$this_run");
        kotlin.jvm.internal.i.f(gVar, "task");
        Objects.toString(sVar.f7688a);
        a0.d(gVar);
        hVar.b(sVar, gVar);
    }

    public Object run(d61.f.b bVar) {
        return kx.a.a((Map) this.f7670a, (x0) this.f7671b, (d61.f.e) bVar);
    }
}
