package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.global.payment.front.ui.AEPaymentFrontPageFragment2;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$1;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21634b;

    public /* synthetic */ n(Object obj, int i12) {
        this.f21633a = i12;
        this.f21634b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21633a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.k0((HeaderImageProvider.HeaderImageHolder) this.f21634b, (Boolean) obj);
                break;
            case 1:
                AISkuPanelFragment.G2((AISkuPanelFragment) this.f21634b, (JSONObject) obj);
                break;
            case 2:
                AEPaymentFrontPageFragment2.F3((AEPaymentFrontPageFragment2) this.f21634b, (List) obj);
                break;
            default:
                OpenSetAddressFragment.o3((OpenSetAddressFragment$initObserver$1) this.f21634b, obj);
                break;
        }
    }
}
