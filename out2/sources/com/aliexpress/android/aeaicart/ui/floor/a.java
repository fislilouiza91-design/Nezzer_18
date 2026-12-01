package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.SizeReviewProvider;
import com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.AddressVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartHeaderComponent.VH.X((Context) this.b, (CartHeaderComponent.VH) this.c, view);
                break;
            case 1:
                AddressVH.create.1.Y((com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.b) this.b, (com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.a) this.c, view);
                break;
            default:
                SizeReviewProvider.SizeReviewHolder.X((SizeReviewProvider.SizeReviewHolder) this.b, (b70.a) this.c, view);
                break;
        }
    }
}
