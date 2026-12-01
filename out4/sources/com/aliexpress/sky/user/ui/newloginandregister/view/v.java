package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.cart.biz.components.uni_productitem.PriceReductionDialog;
import com.aliexpress.module.shippingmethod.ShipTrackingActivity;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSMSCodeReqFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class v implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View.OnCreateContextMenuListener b;

    public /* synthetic */ v(View.OnCreateContextMenuListener onCreateContextMenuListener, int i) {
        this.a = i;
        this.b = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ShipTrackingActivity shipTrackingActivity = this.b;
        switch (this.a) {
            case 0:
                SkyLoginOrRegisterFragment.e3((SkyLoginOrRegisterFragment) shipTrackingActivity, view);
                break;
            case 1:
                String str = HalfScreenAddressCountrySelectActivity.ARG_TYPE;
                ((HalfScreenAddressCountrySelectActivity) shipTrackingActivity).o();
                break;
            case 2:
                PriceReductionDialog.H2((PriceReductionDialog) shipTrackingActivity, view);
                break;
            case 3:
                SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = (SkyReloginSMSCodeReqFragment) shipTrackingActivity;
                SkyReloginFrameFragment skyReloginFrameFragment = skyReloginSMSCodeReqFragment.w;
                if (skyReloginFrameFragment != null) {
                    skyReloginFrameFragment.W2();
                    com.aliexpress.sky.user.util.c0.m(skyReloginSMSCodeReqFragment.getPage(), "Relogin_Input_Password_Instead_Click");
                    com.aliexpress.sky.user.util.c0.n(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Switch_To_Pass", ke.i.j(skyReloginSMSCodeReqFragment, skyReloginSMSCodeReqFragment.getSPM_B(), "switchpass", ""), new HashMap());
                }
                break;
            case 4:
                wg.b.a((wg.b) shipTrackingActivity, view);
                break;
            default:
                ShipTrackingActivity.o(shipTrackingActivity, view);
                break;
        }
    }
}
