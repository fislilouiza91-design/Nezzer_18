package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.global.payment.front.ui.AEPaymentFrontPageFragment2;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21636b;

    public /* synthetic */ o(Object obj, int i12) {
        this.f21635a = i12;
        this.f21636b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21635a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.b0((HeaderImageProvider.HeaderImageHolder) this.f21636b, (Boolean) obj);
                break;
            case 1:
                AISkuPanelFragment.i3((AISkuPanelFragment) this.f21636b, (Boolean) obj);
                break;
            case 2:
                AEPaymentFrontPageFragment2.G3((AEPaymentFrontPageFragment2) this.f21636b, (Boolean) obj);
                break;
            default:
                OpenSetAddressFragment.n3((OpenSetAddressFragment$initObserver$2) this.f21636b, obj);
                break;
        }
    }
}
