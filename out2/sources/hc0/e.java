package hc0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaSearchFragment;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AreaSearchFragment a;

    public e(AreaSearchFragment areaSearchFragment) {
        this.a = areaSearchFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019733396")) {
            iSurgeon.surgeon$dispatch("1019733396", new Object[]{this, view});
            return;
        }
        AreaSearchFragment areaSearchFragment = this.a;
        ShippingAddressSelectV2Activity.b bVar = areaSearchFragment.f;
        if (bVar != null) {
            com.aliexpress.service.utils.a.m(areaSearchFragment.getActivity(), areaSearchFragment.E2(2131363273));
            bVar.a();
        }
    }
}
