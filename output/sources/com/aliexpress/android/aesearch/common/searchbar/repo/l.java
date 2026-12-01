package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements i, dh0.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18818b;

    public /* synthetic */ l(Object obj, Object obj2) {
        this.f18817a = obj;
        this.f18818b = obj2;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.i
    public void a(j jVar) {
        ShadingRepository$request$1.m37invoke$lambda0((m) this.f18817a, (i) this.f18818b, jVar);
    }

    @Override // dh0.h.a
    public void c() {
        AIPicViewFragment.E2((AIPicViewFragment) this.f18817a, (JSONObject) this.f18818b);
    }
}
