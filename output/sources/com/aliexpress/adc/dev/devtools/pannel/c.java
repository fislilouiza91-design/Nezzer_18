package com.aliexpress.adc.dev.devtools.pannel;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15517b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f15516a = i12;
        this.f15517b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f15516a) {
            case 0:
                ADCDevFragment.b.E2((ADCDevFragment.b) this.f15517b, view);
                break;
            case 1:
                AISkuSKUBottomBarView.o((AISkuSKUBottomBarView) this.f15517b, view);
                break;
            case 2:
                com.aliexpress.module.addon.anc.biz.ui.b.F2((com.aliexpress.module.addon.anc.biz.ui.b) this.f15517b, view);
                break;
            case 3:
                SkyLoginOrRegisterFragment.U2((SkyLoginOrRegisterFragment) this.f15517b, view);
                break;
            case 4:
                PasswordVerifyFragment.q3((PasswordVerifyFragment) this.f15517b, view);
                break;
            default:
                ((SelectCountryFragmentV2) this.f15517b).f26072d.setText("");
                break;
        }
    }
}
