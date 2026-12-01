package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.global.payment.front.ui.AEPaymentFrontPageFragment2;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.k0((HeaderImageProvider.HeaderImageHolder) this.b, (Boolean) obj);
                break;
            case 1:
                AISkuPanelFragment.G2((AISkuPanelFragment) this.b, (JSONObject) obj);
                break;
            case 2:
                AEPaymentFrontPageFragment2.F3((AEPaymentFrontPageFragment2) this.b, (List) obj);
                break;
            default:
                OpenSetAddressFragment.o3((OpenSetAddressFragment.initObserver.1) this.b, obj);
                break;
        }
    }
}
