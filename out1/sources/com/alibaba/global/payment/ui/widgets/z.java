package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.android.aesearch.common.floor.antiaddiction.ViewMoreFloorViewHolder;
import com.aliexpress.module.addon.anc.biz.components.recommend.grid.SearchGridAdapter;
import com.aliexpress.module.cart.biz.components.uni_productitem.CouponPriceDialog;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12503b;

    public /* synthetic */ z(Object obj, int i10) {
        this.f12502a = i10;
        this.f12503b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f12502a) {
            case 0:
                CardDateLayout cardDateLayout = (CardDateLayout) this.f12503b;
                CardDateLayout.f fVar = cardDateLayout.f11986h;
                if (fVar != null) {
                    fVar.a(true);
                }
                cardDateLayout.c();
                break;
            case 1:
                com.aliexpress.module.addon.anc.biz.components.recommend.grid.b.S((SearchGridAdapter.onBindViewHolder.1) this.f12503b, view);
                break;
            case 2:
                SkyLoginOrRegisterFragment.X2((SkyLoginOrRegisterFragment) this.f12503b, view);
                break;
            case 3:
                OpenWalletResultFragment.n3((OpenWalletResultFragment) this.f12503b, view);
                break;
            case 4:
                CouponPriceDialog.G2((CouponPriceDialog) this.f12503b, view);
                break;
            case 5:
                ViewMoreFloorViewHolder.S((ViewMoreFloorViewHolder) this.f12503b, view);
                break;
            default:
                wg.b.c((wg.b) this.f12503b, view);
                break;
        }
    }
}
