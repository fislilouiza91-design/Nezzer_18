package com.alibaba.global.verifysdk.sms;

import androidx.p004lifecycle.f0;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.aliexpress.android.moduleaisku.ui.AISkuNPSuperLinkPropertiesProvider;
import com.aliexpress.module.shippingmethod.v2.ui.NewShippingFragment;
import com.aliexpress.w.library.page.open.fragment.NameVerifyFragment;
import com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$initObserver$1;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14757b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f14756a = i12;
        this.f14757b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f14756a) {
            case 0:
                SMSOTPVerifyFragment.W2((SMSOTPVerifyFragment) this.f14757b, (SubmitResp) obj);
                break;
            case 1:
                AISkuNPSuperLinkPropertiesProvider.AISkuNPAncSuperLinkPropertiesViewHolder.T((AISkuNPSuperLinkPropertiesProvider.AISkuNPAncSuperLinkPropertiesViewHolder) this.f14757b, (List) obj);
                break;
            case 2:
                NewShippingFragment.I2((NewShippingFragment) this.f14757b, (Integer) obj);
                break;
            default:
                NameVerifyFragment.n3((NameVerifyFragment$initObserver$1) this.f14757b, obj);
                break;
        }
    }
}
