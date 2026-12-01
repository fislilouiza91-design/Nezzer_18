package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f22539b;

    public /* synthetic */ f(ViewGroup viewGroup, int i12) {
        this.f22538a = i12;
        this.f22539b = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22538a) {
            case 0:
                AISkuSKUBottomBarView.q((AISkuSKUBottomBarView) this.f22539b, view);
                break;
            default:
                PlaceOrderHeaderView.a((PlaceOrderHeaderView) this.f22539b, view);
                break;
        }
    }
}
