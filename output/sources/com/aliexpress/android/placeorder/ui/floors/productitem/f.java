package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.module.qrcode.history.QRHistoryConfirmDialog;
import com.aliexpress.w.library.page.setting.UpdatePwdActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24402b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f24401a = i12;
        this.f24402b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24401a) {
            case 0:
                ProductListDialogFragment.K2((ProductListDialogFragment) this.f24402b, view);
                break;
            case 1:
                UpdatePwdActivity.u((UpdatePwdActivity) this.f24402b, view);
                break;
            case 2:
                QRHistoryConfirmDialog.E2((QRHistoryConfirmDialog) this.f24402b, view);
                break;
            default:
                NotificationEditTextForPhone.c((NotificationEditTextForPhone) this.f24402b, view);
                break;
        }
    }
}
