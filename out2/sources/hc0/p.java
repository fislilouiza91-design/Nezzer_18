package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaInfoListFragment;
import com.aliexpress.component.countrypickerv2.HeaderTreeView;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements HeaderTreeView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectV2Activity a;

    public p(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        this.a = shippingAddressSelectV2Activity;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.aliexpress.component.countrypickerv2.HeaderTreeView.b
    public final void a(@NotNull HeaderTreeView.a aVar) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393248841")) {
            iSurgeon.surgeon$dispatch("393248841", new Object[]{this, aVar});
        } else {
            ShippingAddressSelectV2Activity.access$getFragment$p(this.a).I2(aVar.c(), AreaInfoListFragment.RENDER_TYPE.UNKNOW);
        }
    }
}
