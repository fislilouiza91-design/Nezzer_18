package com.aliexpress.module.home.debug;

import android.view.View;
import com.alibaba.aliexpress.android.search.product.SearchProductSimilarActivity;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f31251b;

    public /* synthetic */ j0(View.OnCreateContextMenuListener onCreateContextMenuListener, int i12) {
        this.f31250a = i12;
        this.f31251b = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f31250a) {
            case 0:
                HomeQuickDebugActivity.o((HomeQuickDebugActivity) this.f31251b, view);
                break;
            case 1:
                com.aliexpress.module.shippingmethod.v2.ui.view.b.c(view, (com.aliexpress.module.shippingmethod.v2.ui.view.b) this.f31251b);
                break;
            case 2:
                OpenInputEmailFragment.p3((OpenInputEmailFragment) this.f31251b, view);
                break;
            default:
                SearchProductSimilarActivity.o((SearchProductSimilarActivity) this.f31251b, view);
                break;
        }
    }
}
