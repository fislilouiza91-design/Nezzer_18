package com.aliexpress.module.home.debug;

import android.view.View;
import com.alibaba.aliexpress.android.search.product.SearchProductSimilarActivity;
import com.aliexpress.module.navigation.ahe.RcmdController;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31255b;

    public /* synthetic */ k0(Object obj, int i12) {
        this.f31254a = i12;
        this.f31255b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f31254a) {
            case 0:
                HomeQuickDebugActivity.m((HomeQuickDebugActivity) this.f31255b, view);
                break;
            case 1:
                RcmdController.c((RcmdController) this.f31255b, view);
                break;
            case 2:
                com.aliexpress.module.shippingmethod.v2.ui.view.b.d(view, (com.aliexpress.module.shippingmethod.v2.ui.view.b) this.f31255b);
                break;
            default:
                SearchProductSimilarActivity.n((SearchProductSimilarActivity) this.f31255b, view);
                break;
        }
    }
}
