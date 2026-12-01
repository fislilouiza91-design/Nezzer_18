package f71;

import b11.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingmethod.v2.engine.ShipIShipTrackingEngine;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ShipIShipTrackingEngine b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent, @NotNull ShipIShipTrackingEngine shipIShipTrackingEngine) {
        super(iDMComponent);
        i.f(iDMComponent, "component");
        i.f(shipIShipTrackingEngine, "engine");
        this.b = shipIShipTrackingEngine;
    }

    @NotNull
    public final ShipIShipTrackingEngine S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "78124873") ? (ShipIShipTrackingEngine) iSurgeon.surgeon$dispatch("78124873", new Object[]{this}) : this.b;
    }
}
