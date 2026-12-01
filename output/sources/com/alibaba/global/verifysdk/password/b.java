package com.alibaba.global.verifysdk.password;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14713b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f14712a = i12;
        this.f14713b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f14712a) {
            case 0:
                f.Q2((f) this.f14713b, (Integer) obj);
                break;
            default:
                PlaceOrderHalfScreenActivity.v((PlaceOrderHalfScreenActivity) this.f14713b, (PageConfig) obj);
                break;
        }
    }
}
