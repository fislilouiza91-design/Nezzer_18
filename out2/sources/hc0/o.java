package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectV2Activity a;

    public o(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        this.a = shippingAddressSelectV2Activity;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [android.app.Activity, com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334125208")) {
            iSurgeon.surgeon$dispatch("-334125208", new Object[]{this, view});
            return;
        }
        ?? r6 = this.a;
        r6.setResult(0);
        r6.w(r6.g != null);
        r6.finish();
    }
}
