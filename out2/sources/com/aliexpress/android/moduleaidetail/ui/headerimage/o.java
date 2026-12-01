package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.global.payment.front.ui.AEPaymentFrontPageFragment2;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.b0((HeaderImageProvider.HeaderImageHolder) this.b, (Boolean) obj);
                break;
            case 1:
                AISkuPanelFragment.i3((AISkuPanelFragment) this.b, (Boolean) obj);
                break;
            case 2:
                AEPaymentFrontPageFragment2.G3((AEPaymentFrontPageFragment2) this.b, (Boolean) obj);
                break;
            default:
                OpenSetAddressFragment.n3((OpenSetAddressFragment.initObserver.2) this.b, obj);
                break;
        }
    }
}
