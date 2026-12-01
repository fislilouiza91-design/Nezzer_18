package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(LinearLayout linearLayout, Context context, c60.e.b bVar) {
        this.c = linearLayout;
        this.b = context;
        this.d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartHeaderComponent.VH.Z(this.b, view, (CartHeaderComponent.VH) this.d, (com.aliexpress.android.aeaicart.viewmodel.floor.b) this.c);
                break;
            default:
                KRNSSkuProvider.C((LinearLayout) this.c, this.b, (c60.e.b) this.d, view);
                break;
        }
    }

    public /* synthetic */ e(com.aliexpress.android.aeaicart.viewmodel.floor.b bVar, CartHeaderComponent.VH vh, Context context) {
        this.c = bVar;
        this.d = vh;
        this.b = context;
    }
}
