package com.aliexpress.android.aesearch.category.page;

import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18455b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f18454a = i12;
        this.f18455b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18454a) {
            case 0:
                CategoryFragment.F2((CategoryFragment) this.f18455b, (hx.n) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.p0((AISkuNPANCBottomBarVHV2) this.f18455b, (JSONObject) obj);
                break;
            default:
                PlaceOrderActivity.C((PlaceOrderActivity) this.f18455b, (Boolean) obj);
                break;
        }
    }
}
