package com.etao.feimagesearch.result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements ScrollInterceptView.a {
    public final /* synthetic */ k a;

    public e(k kVar) {
        this.a = kVar;
    }

    @Override // com.etao.feimagesearch.result.ScrollInterceptView.a
    public final boolean a() {
        k kVar = this.a;
        if (kVar.r) {
            return false;
        }
        ig1.a aVar = kVar.o;
        if (aVar.c != null) {
            return aVar.f();
        }
        if (aVar.d != null) {
            return aVar.h;
        }
        if (aVar.e != null) {
            return aVar.d();
        }
        return false;
    }
}
