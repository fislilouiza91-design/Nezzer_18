package com.aliexpress.android.aesearch.common.searchbar.repo;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements d61.f.a, i1.a.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18826a;

    public /* synthetic */ o(Object obj) {
        this.f18826a = obj;
    }

    @Override // i1.a.e
    public void onInflateFinished(View view, int i12, ViewGroup viewGroup) {
        com.aliexpress.module.cart.boost.a.a((com.aliexpress.module.cart.boost.b) this.f18826a, view, i12, viewGroup);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return ShadingRepositoryKt.b((kv1.a) this.f18826a, (d61.f.e) bVar);
    }
}
