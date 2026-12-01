package com.aliexpress.module.cart.anc.biz;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;
import com.aliexpress.module.placeorder.biz.components_v2.pay_after_delivery.galaxy.PayAfterDeliveryVH$create$1;
import com.aliexpress.module.qrcode.history.QRHistoryConfirmDialog;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28833b;

    public /* synthetic */ r(Object obj, int i12) {
        this.f28832a = i12;
        this.f28833b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28832a) {
            case 0:
                ANCChoiceCartPopupWindow.i((ANCChoiceCartPopupWindow) this.f28833b, view);
                break;
            case 1:
                ANCElitePopupView.c((ANCElitePopupView) this.f28833b, view);
                break;
            case 2:
                SkyEditTextForPassword.b((SkyEditTextForPassword) this.f28833b, view);
                break;
            case 3:
                PayAfterDeliveryVH$create$1.W((jw0.b) this.f28833b, view);
                break;
            case 4:
                QRHistoryConfirmDialog.F2((QRHistoryConfirmDialog) this.f28833b, view);
                break;
            default:
                NotificationEditTextForPhone.e((NotificationEditTextForPhone) this.f28833b, view);
                break;
        }
    }
}
