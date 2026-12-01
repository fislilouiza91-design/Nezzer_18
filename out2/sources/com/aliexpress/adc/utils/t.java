package com.aliexpress.adc.utils;

import android.app.Activity;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager$initChoiceBarView$4;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV3Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                TaskUtil.b((AdcSafeTask) obj);
                break;
            case 1:
                CartChoiceBarManager$initChoiceBarView$4.m133invoke$lambda0((CartChoiceBarManager) obj);
                break;
            case 2:
                String str = PopLayerBaseView.POPLAYER_VIEW_TAG;
                PopLayerBaseView popLayerBaseView = (PopLayerBaseView) obj;
                popLayerBaseView.getClass();
                popLayerBaseView.close(OnePopModule.OnePopLoseReasonCode.OnViewJSClose, "CloseOnTime", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                break;
            case 3:
                com.aliexpress.module.global.payment.wallet.ui.c.a((com.aliexpress.module.global.payment.wallet.ui.c) obj);
                break;
            case 4:
                tq0.g.e((Activity) obj);
                break;
            case 5:
                CouponCodeDialogV3Fragment.L2((CouponCodeDialogV3Fragment) obj);
                break;
            default:
                ((com.google.firebase.installations.a) obj).c();
                break;
        }
    }
}
