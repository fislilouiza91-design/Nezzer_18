package com.aliexpress.android.aesearch.category.page;

import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryFragment.F2((CategoryFragment) this.b, (hx.n) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.p0((AISkuNPANCBottomBarVHV2) this.b, (JSONObject) obj);
                break;
            default:
                PlaceOrderActivity.C((PlaceOrderActivity) this.b, (Boolean) obj);
                break;
        }
    }
}
