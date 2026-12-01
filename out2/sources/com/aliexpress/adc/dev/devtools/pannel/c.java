package com.aliexpress.adc.dev.devtools.pannel;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ADCDevFragment.b.E2((ADCDevFragment.b) this.b, view);
                break;
            case 1:
                AISkuSKUBottomBarView.o((AISkuSKUBottomBarView) this.b, view);
                break;
            case 2:
                com.aliexpress.module.addon.anc.biz.ui.b.F2((com.aliexpress.module.addon.anc.biz.ui.b) this.b, view);
                break;
            case 3:
                SkyLoginOrRegisterFragment.U2((SkyLoginOrRegisterFragment) this.b, view);
                break;
            case 4:
                PasswordVerifyFragment.q3((PasswordVerifyFragment) this.b, view);
                break;
            default:
                ((SelectCountryFragmentV2) this.b).d.setText(InitSecurityBridge.BLANK_STRING);
                break;
        }
    }
}
