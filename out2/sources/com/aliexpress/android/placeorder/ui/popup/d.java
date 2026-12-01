package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import com.aliexpress.component.photopicker.VideoFragment;
import com.aliexpress.module.cart.anc.biz.components.uni_productitem.OptUniProductItemVH;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                OrderProductListFloatFragment.Q2((OrderProductListFloatFragment) this.b, view);
                break;
            case 1:
                VideoFragment.E2((VideoFragment) this.b);
                break;
            case 2:
                OptUniProductItemVH.VH.e0((OptUniProductItemVH.VH) this.b, view);
                break;
            case 3:
                HomeQuickDebugActivity.l((HomeQuickDebugActivity) this.b, view);
                break;
            case 4:
                com.aliexpress.module.shippingmethod.v2.ui.view.b.b(view, (com.aliexpress.module.shippingmethod.v2.ui.view.b) this.b);
                break;
            default:
                OpenInputEmailFragment.r3((OpenInputEmailFragment) this.b, view);
                break;
        }
    }
}
