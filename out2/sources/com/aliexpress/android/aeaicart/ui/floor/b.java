package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.VehicleProvider;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartHeaderComponent.VH.d0(view, (CartHeaderComponent.VH) this.c, (com.aliexpress.android.aeaicart.viewmodel.floor.b) this.b);
                break;
            case 1:
                ANCHomeTabViewPagerFragment.H2((ANCHomeTabViewPagerFragment) this.b, (String) this.c, view);
                break;
            case 2:
                ForgetPasswordV2Fragment.G2((ForgetPasswordV2Fragment) this.b, (String) this.c, view);
                break;
            default:
                VehicleProvider.VehicleHolder.Y((VehicleProvider.VehicleHolder) this.b, (b70.b) this.c, view);
                break;
        }
    }
}
