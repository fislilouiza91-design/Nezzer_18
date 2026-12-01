package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import com.aliexpress.component.photopicker.VideoFragment;
import com.aliexpress.module.cart.anc.biz.components.uni_productitem.OptUniProductItemVH;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24669b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f24668a = i12;
        this.f24669b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24668a) {
            case 0:
                OrderProductListFloatFragment.Q2((OrderProductListFloatFragment) this.f24669b, view);
                break;
            case 1:
                VideoFragment.E2((VideoFragment) this.f24669b);
                break;
            case 2:
                OptUniProductItemVH.VH.e0((OptUniProductItemVH.VH) this.f24669b, view);
                break;
            case 3:
                HomeQuickDebugActivity.l((HomeQuickDebugActivity) this.f24669b, view);
                break;
            case 4:
                com.aliexpress.module.shippingmethod.v2.ui.view.b.b(view, (com.aliexpress.module.shippingmethod.v2.ui.view.b) this.f24669b);
                break;
            default:
                OpenInputEmailFragment.r3((OpenInputEmailFragment) this.f24669b, view);
                break;
        }
    }
}
