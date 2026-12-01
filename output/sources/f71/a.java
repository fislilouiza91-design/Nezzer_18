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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ShipIShipTrackingEngine f52717b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component, @NotNull ShipIShipTrackingEngine engine) {
        super(component);
        i.f(component, "component");
        i.f(engine, "engine");
        this.f52717b = engine;
    }

    @NotNull
    public final ShipIShipTrackingEngine S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "78124873") ? (ShipIShipTrackingEngine) iSurgeon.surgeon$dispatch("78124873", new Object[]{this}) : this.f52717b;
    }
}
