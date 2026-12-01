package com.alibaba.global.payment.ui.widgets;

import android.widget.PopupWindow;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV2Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14433b;

    public /* synthetic */ a2(Object obj, int i12) {
        this.f14432a = i12;
        this.f14433b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14432a) {
            case 0:
                VerifyOtpView.b((VerifyOtpView) this.f14433b);
                break;
            case 1:
                com.aliexpress.module.global.payment.wallet.ui.c.b((com.aliexpress.module.global.payment.wallet.ui.c) this.f14433b);
                break;
            case 2:
                KRHomeViewPagerFragment.m80onResume$lambda5((KRHomeViewPagerFragment) this.f14433b);
                break;
            case 3:
                PlaceOrderActivity.s((PopupWindow) this.f14433b);
                break;
            default:
                CouponCodeDialogV2Fragment.I2((CouponCodeDialogV2Fragment) this.f14433b);
                break;
        }
    }
}
