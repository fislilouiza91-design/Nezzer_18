package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.aliexpress.android.search.core.dsa.DSAPopupActivityV2;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class w1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14608b;

    public /* synthetic */ w1(Object obj, int i12) {
        this.f14607a = i12;
        this.f14608b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14607a) {
            case 0:
                VerifyOtpView.f((VerifyOtpView) this.f14608b, view);
                break;
            case 1:
                com.aliexpress.android.aesearch.category.module.content.floor.lv3.e.p((com.aliexpress.android.aesearch.category.module.content.floor.lv3.e) this.f14608b, view);
                break;
            case 2:
                PlaceOrderActivity.A((PlaceOrderActivity) this.f14608b, view);
                break;
            case 3:
                mp1.c.J((AlertDialog) this.f14608b, view);
                break;
            default:
                DSAPopupActivityV2.o((DSAPopupActivityV2) this.f14608b, view);
                break;
        }
    }
}
