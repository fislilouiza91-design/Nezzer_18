package com.aliexpress.android.order.ui.widget;

import android.view.View;
import com.aliexpress.component.photopicker.pop.PhotoPickerDialogFragment;
import com.aliexpress.module.qrcode.view.QRScanActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                u.a((u) obj, view);
                break;
            case 1:
                com.aliexpress.module.cart.dynamic_island.g.I2((com.aliexpress.module.cart.dynamic_island.g) obj, view);
                break;
            case 2:
                int i = QRScanActivity.m;
                ((QRScanActivity) obj).finish();
                break;
            case 3:
                ((PhotoPickerDialogFragment) obj).dismissAllowingStateLoss();
                break;
            case 4:
                BonusHistoryFragment.I2((BonusHistoryFragment) obj, view);
                break;
            default:
                SkyPasskeyCreateAccountFragment.Y2((SkyPasskeyCreateAccountFragment) obj, view);
                break;
        }
    }
}
