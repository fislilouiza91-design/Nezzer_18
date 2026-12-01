package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectV2Activity a;

    public q(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        this.a = shippingAddressSelectV2Activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59365594")) {
            iSurgeon.surgeon$dispatch("-59365594", new Object[]{this, view});
        } else {
            this.a.y();
        }
    }
}
