package com.aliexpress.adc.ui.impl.page;

import androidx.lifecycle.f0;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                PageStatusDelegate.a((PageStatusDelegate$onCreate$1) this.b, obj);
                break;
            case 1:
                PlaceOrderActivity.q((PlaceOrderActivity) this.b, (OrderTotalData.PriceReminder) obj);
                break;
            case 2:
                ANCMyAEMixFragment.N2((ANCMyAEMixFragment) this.b, (List) obj);
                break;
            default:
                OpenPadVerifyEmailModel.P0((OpenPadVerifyEmailModel.loadingState.1.1) this.b, obj);
                break;
        }
    }
}
