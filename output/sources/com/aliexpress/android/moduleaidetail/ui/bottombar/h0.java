package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import com.aliexpress.module.cart.manage.CartManageDialog;
import com.aliexpress.module.global.wallet.floor.viewholder2.BindButtonFloorViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21154b;

    public /* synthetic */ h0(Object obj, int i12) {
        this.f21153a = i12;
        this.f21154b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21153a) {
            case 0:
                BottomBarView.g(view, (BottomBarView) this.f21154b);
                break;
            case 1:
                CartManageDialog.I2((CartManageDialog) this.f21154b, view);
                break;
            default:
                BindButtonFloorViewHolder.U((kp0.a) this.f21154b, view);
                break;
        }
    }
}
