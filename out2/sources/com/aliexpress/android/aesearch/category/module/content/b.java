package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryContentModule.n((CategoryContentModule) this.b, (JSONObject) obj);
                break;
            case 1:
                SearchResultFragment.F2((SearchResultFragment) this.b, (Boolean) obj);
                break;
            case 2:
                AIDetailBottomBarHelper.h((AIDetailBottomBarHelper) this.b, (Boolean) obj);
                break;
            case 3:
                com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d.T0((com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d) this.b, (Boolean) obj);
                break;
            default:
                BonusContainerFragment.I2((BonusContainerFragment) this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
