package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ f(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuSKUBottomBarView.q((AISkuSKUBottomBarView) this.b, view);
                break;
            default:
                PlaceOrderHeaderView.a((PlaceOrderHeaderView) this.b, view);
                break;
        }
    }
}
