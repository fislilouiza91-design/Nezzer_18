package com.aliexpress.android.aesearch.srp.module.brandzone;

import android.view.View;
import com.aliexpress.module.addon.anc.biz.components.recommend.ANCRecommendListPage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19751b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f19750a = i12;
        this.f19751b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        switch (this.f19750a) {
            case 0:
                BrandZoneBackgroundModule.r((BrandZoneBackgroundModule) this.f19751b, view, i12, i13, i14, i15, i16, i17, i18, i19);
                break;
            default:
                ANCRecommendListPage.d((ANCRecommendListPage) this.f19751b, view, i12, i13, i14, i15, i16, i17, i18, i19);
                break;
        }
    }
}
