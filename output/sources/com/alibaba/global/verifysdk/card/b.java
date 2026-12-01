package com.alibaba.global.verifysdk.card;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.module.global.wallet.ae.AEWalletPopoverActivity;
import com.aliexpress.module.placeorder.biz.ui.UseCoinsDialogFragment;
import com.aliexpress.module.shippingmethod.v2.components.shipTo.ShipToProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14666b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f14665a = i12;
        this.f14666b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14665a) {
            case 0:
                i.U2((i) this.f14666b, view);
                break;
            case 1:
                BottomBarView.a(view, (BottomBarView) this.f14666b);
                break;
            case 2:
                PlaceOrderFragment.G2((PlaceOrderFragment) this.f14666b, view);
                break;
            case 3:
                AEWalletPopoverActivity.p((AEWalletPopoverActivity) this.f14666b, view);
                break;
            case 4:
                ((UseCoinsDialogFragment) this.f14666b).J2(0);
                break;
            case 5:
                ShipToProvider.ShipToViewHolder.X((ShipToProvider.ShipToViewHolder) this.f14666b, view);
                break;
            default:
                wu0.b bVar = (wu0.b) this.f14666b;
                aj1.j.c(bVar.a(), "close_click", null);
                bVar.b();
                break;
        }
    }
}
