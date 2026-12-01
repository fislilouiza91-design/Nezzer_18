package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.global.payment.front.ui.PaymentInlineFloorView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class y1 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23112b;

    public /* synthetic */ y1(Object obj, int i12) {
        this.f23111a = i12;
        this.f23112b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f23111a) {
            case 0:
                AISkuPanelFragment.T2((AISkuPanelFragment) this.f23112b, (JSONObject) obj);
                break;
            default:
                PaymentInlineFloorView.a((PaymentInlineFloorView) this.f23112b, (kotlin.l) obj);
                break;
        }
    }
}
