package com.alibaba.aliexpresshd.push;

import android.view.View;
import android.widget.PopupWindow;
import com.aliexpress.module.cart.us.header.BagsPopupManager;
import com.aliexpress.module.placeorder.biz.ui.UseCoinsDialogFragment;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8826b;

    public /* synthetic */ y(Object obj, int i10) {
        this.f8825a = i10;
        this.f8826b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8825a) {
            case 0:
                NotificationSubscribeDialogFragment.E2((NotificationSubscribeDialogFragment) this.f8826b, view);
                break;
            case 1:
                com.alibaba.global.verifysdk.card.i.Y2((com.alibaba.global.verifysdk.card.i) this.f8826b, view);
                break;
            case 2:
                BagsPopupManager.c((PopupWindow) this.f8826b, view);
                break;
            case 3:
                ((UseCoinsDialogFragment) this.f8826b).J2(0);
                break;
            case 4:
                SkyEditTextForEmailOrPhone.g((SkyEditTextForEmailOrPhone) this.f8826b, view);
                break;
            case 5:
                SkyReloginFrameFragment skyReloginFrameFragment = ((SkySMSLoginVerifyFragment) this.f8826b).x;
                if (skyReloginFrameFragment != null) {
                    skyReloginFrameFragment.P2();
                }
                break;
            default:
                wu0.b bVar = (wu0.b) this.f8826b;
                aj1.j.c(bVar.a(), "close_click", (Map) null);
                bVar.b();
                break;
        }
    }
}
