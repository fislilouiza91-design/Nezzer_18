package com.alibaba.aliexpress.featuremanager;

import com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class m implements xi1.e, gx.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7665d;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f7662a = obj;
        this.f7663b = obj2;
        this.f7664c = obj3;
        this.f7665d = obj4;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kv1.l] */
    public void c(gx.g gVar) {
        kv1.a aVar = (kv1.a) this.f7664c;
        kv1.a aVar2 = (kv1.a) this.f7665d;
        CategorySubPageViewModel.O0((CategorySubPageViewModel) this.f7662a, (kv1.l) this.f7663b, aVar, aVar2, gVar);
    }

    public void onSuccess(Object obj) {
        s sVar = (s) this.f7662a;
        kotlin.jvm.internal.i.f(sVar, "$request");
        xi1.g gVar = (xi1.g) this.f7663b;
        p pVar = (p) this.f7664c;
        kotlin.jvm.internal.i.f(pVar, "this$0");
        h hVar = (h) this.f7665d;
        kotlin.jvm.internal.i.f(hVar, "$this_run");
        Objects.toString(sVar.f7688a);
        Objects.toString(gVar.k());
        a0.d(gVar);
        com.google.android.play.core.splitinstall.d dVar = null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null && num.intValue() == 0) {
            if (sVar.f7694g != 0) {
                sVar.f7694g = 0;
            }
            r.a(sVar.f7693f, 0, null);
        } else if (num != null && num.intValue() > 0) {
            pVar.f7674a.put(num, sVar);
        }
        com.google.android.play.core.splitinstall.d dVar2 = pVar.f7677d;
        if (dVar2 != null && num != null && num.intValue() > 0 && dVar2.g() == num.intValue()) {
            dVar = dVar2;
        }
        hVar.a(sVar, dVar, obj);
    }
}
