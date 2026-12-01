package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaSearchFragment;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AreaSearchFragment a;

    public c(AreaSearchFragment areaSearchFragment) {
        this.a = areaSearchFragment;
    }

    public final void a(@NotNull h hVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759909447")) {
            iSurgeon.surgeon$dispatch("759909447", new Object[]{this, hVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.g(hVar, "item");
        AreaSearchFragment areaSearchFragment = this.a;
        com.aliexpress.service.utils.a.m(areaSearchFragment.getActivity(), areaSearchFragment.E2(2131363273));
        ShippingAddressSelectV2Activity.b bVar = areaSearchFragment.f;
        if (bVar != null) {
            j jVar = areaSearchFragment.l;
            if (jVar != null) {
                bVar.b(hVar, i, jVar.getItemCount());
            } else {
                kotlin.jvm.internal.i.o("adapter");
                throw null;
            }
        }
    }
}
