package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements i, dh0.h.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.i
    public void a(j jVar) {
        ShadingRepository$request$1.m392invoke$lambda0((m) this.a, (i) this.b, jVar);
    }

    public void c() {
        AIPicViewFragment.E2((AIPicViewFragment) this.a, (JSONObject) this.b);
    }
}
