package com.aliexpress.android.moduleaidetail.ui;

import android.graphics.drawable.Drawable;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.c3((AIProductDetailFragment) this.b, (c60.b) obj);
                break;
            case 1:
                AISkuSKUBottomBarView.e((AISkuSKUBottomBarView) this.b, (Boolean) obj);
                break;
            case 2:
                KRHomeFragmentV5.Q2((KRHomeFragmentV5) this.b, (Drawable) obj);
                break;
            case 3:
                ANCAddOnFragment.I2((ANCContainerView) this.b, (String) obj);
                break;
            default:
                pt.e.p((pt.e) this.b, (pt.e.b) obj);
                break;
        }
    }
}
