package com.alibaba.global.verifysdk.sms;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelActivity;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements yu1.g, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12648b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f12647a = i10;
        this.f12648b = obj;
    }

    public void accept(Object obj) {
        switch (this.f12647a) {
            case 0:
                SMSVerifyViewModel.U0((SMSVerifyViewModel$sendCode$3) this.f12648b, obj);
                break;
            default:
                GalaxyPlaceOrderMainViewModel.m1((GalaxyPlaceOrderMainViewModel.normalRefresh.2) this.f12648b, obj);
                break;
        }
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return AISkuPanelActivity.o((View) this.f12648b, view, windowInsetsCompat);
    }
}
