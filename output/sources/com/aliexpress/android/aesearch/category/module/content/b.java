package com.aliexpress.android.aesearch.category.module.content;

import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18285b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f18284a = i12;
        this.f18285b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18284a) {
            case 0:
                CategoryContentModule.n((CategoryContentModule) this.f18285b, (JSONObject) obj);
                break;
            case 1:
                SearchResultFragment.F2((SearchResultFragment) this.f18285b, (Boolean) obj);
                break;
            case 2:
                AIDetailBottomBarHelper.h((AIDetailBottomBarHelper) this.f18285b, (Boolean) obj);
                break;
            case 3:
                com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d.T0((com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d) this.f18285b, (Boolean) obj);
                break;
            default:
                BonusContainerFragment.I2((BonusContainerFragment) this.f18285b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
