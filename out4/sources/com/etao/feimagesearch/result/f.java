package com.etao.feimagesearch.result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements ScrollInterceptView.a {
    public final /* synthetic */ k a;

    public f(k kVar) {
        this.a = kVar;
    }

    @Override // com.etao.feimagesearch.result.ScrollInterceptView.a
    public final boolean a() {
        k kVar = this.a;
        if (kVar.r) {
            return false;
        }
        return kVar.v.a();
    }
}
