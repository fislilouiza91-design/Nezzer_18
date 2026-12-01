package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuUSVehicleProvider;
import com.aliexpress.android.moduleaisku.viewmodel.z2;
import com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdNewFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartHeaderComponent.VH.e0(view, (CartHeaderComponent.VH) this.c, (com.aliexpress.android.aeaicart.viewmodel.floor.b) this.b);
                break;
            case 1:
                AISkuUSVehicleProvider.AISkuAncVehicleVH.U((AISkuUSVehicleProvider.AISkuAncVehicleVH) this.b, (z2) this.c, view);
                break;
            default:
                DetailStoreCombineRcmdNewFragment.E2((DetailStoreCombineRcmdNewFragment) this.b, this.c, view);
                break;
        }
    }
}
