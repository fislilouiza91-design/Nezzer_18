package com.aliexpress.module.global.payment.wallet.widget;

import android.view.View;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV3Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31137b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f31136a = i12;
        this.f31137b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z12) {
        switch (this.f31136a) {
            case 0:
                WalletInputEditText.a((WalletInputEditText) this.f31137b, view, z12);
                break;
            default:
                CouponCodeDialogV3Fragment.K2((CouponCodeDialogV3Fragment) this.f31137b, view, z12);
                break;
        }
    }
}
