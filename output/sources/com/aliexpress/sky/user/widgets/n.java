package com.aliexpress.sky.user.widgets;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.CouponCodeHalfScreenView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class n implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f40339b;

    public /* synthetic */ n(ViewGroup viewGroup, int i12) {
        this.f40338a = i12;
        this.f40339b = viewGroup;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z12) {
        switch (this.f40338a) {
            case 0:
                SkyEditTextForPhone.b((SkyEditTextForPhone) this.f40339b, view, z12);
                break;
            default:
                CouponCodeHalfScreenView.a((CouponCodeHalfScreenView) this.f40339b, view, z12);
                break;
        }
    }
}
