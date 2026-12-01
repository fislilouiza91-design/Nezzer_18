package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.floor.sku.VehicleProvider;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16801c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f16799a = i12;
        this.f16800b = obj;
        this.f16801c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16799a) {
            case 0:
                CartHeaderComponent.VH.d0(view, (CartHeaderComponent.VH) this.f16801c, (com.aliexpress.android.aeaicart.viewmodel.floor.b) this.f16800b);
                break;
            case 1:
                ANCHomeTabViewPagerFragment.H2((ANCHomeTabViewPagerFragment) this.f16800b, (String) this.f16801c, view);
                break;
            case 2:
                ForgetPasswordV2Fragment.G2((ForgetPasswordV2Fragment) this.f16800b, (String) this.f16801c, view);
                break;
            default:
                VehicleProvider.VehicleHolder.Y((VehicleProvider.VehicleHolder) this.f16800b, (b70.b) this.f16801c, view);
                break;
        }
    }
}
