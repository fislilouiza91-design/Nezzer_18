package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectV2Activity a;
    public final /* synthetic */ String b;

    public n(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity, String str) {
        this.a = shippingAddressSelectV2Activity;
        this.b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026684136")) {
            iSurgeon.surgeon$dispatch("2026684136", new Object[]{this, view});
        } else {
            Nav.d(this.a).z(this.b);
        }
    }
}
