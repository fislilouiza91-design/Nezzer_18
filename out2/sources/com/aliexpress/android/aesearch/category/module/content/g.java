package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.module.addon.anc.engine.ANCAddOnEngine;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryFeedFragment.H2((CategoryFeedFragment) this.b, (hx.n) obj);
                break;
            case 1:
                SearchResultFragment.I2((SearchResultFragment) this.b, (a20.b) obj);
                break;
            case 2:
                AIDetailBottomBarHelper.o((AIDetailBottomBarHelper) this.b, (JSONObject) obj);
                break;
            case 3:
                ANCAddOnEngine.f((ANCAddOnEngine) this.b, (RenderData.PageConfig) obj);
                break;
            case 4:
                AEFrontPaymentTestFragment.J2((AEFrontPaymentTestFragment) this.b, (com.alibaba.global.payment.sdk.request.c) obj);
                break;
            case 5:
                WSignUpCounterFragment2.T2((WSignUpCounterFragment2) this.b, (JSONObject) obj);
                break;
            default:
                AEPaymentBillingAddressViewHolder.c0((AEPaymentBillingAddressViewHolder) this.b, (Boolean) obj);
                break;
        }
    }
}
