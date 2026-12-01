package com.aliexpress.android.placeorder.ui.floors.shipping;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.types.shipping.ShippingMethodData;
import com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import d80.h;
import ke.f;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ShippingMethodData d;

    @Nullable
    public ShippingUseCase e;

    @Nullable
    public String f;

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull ShippingMethodData shippingMethodData) {
        super(iGalaxyComponent);
        this.d = shippingMethodData;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ShippingUseCase shippingUseCase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774469385")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1774469385", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.p) {
            a1(MailingAddressView.ADDRESS_TYPE_NORMAL);
            return false;
        }
        if ((aVar instanceof e80.a.f) && (shippingUseCase = this.e) != null) {
            e80.a.f fVar = (e80.a.f) aVar;
            shippingUseCase.c(fVar.b(), fVar.c(), fVar.a());
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432428896")) {
            iSurgeon.surgeon$dispatch("-432428896", new Object[]{this, gVar});
        } else {
            this.e = new ShippingUseCase(getData(), gVar, this.d);
        }
    }

    public final void a1(@Nullable String str) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169512308")) {
            iSurgeon.surgeon$dispatch("-169512308", new Object[]{this, str});
            return;
        }
        if (str.length() == 0 || str.equals(this.d.selectedType)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "419683828")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("419683828", new Object[]{this})).booleanValue();
        } else {
            h hVarU0 = U0();
            zBooleanValue = !(hVarU0 != null && hVarU0.z());
        }
        if (zBooleanValue) {
            return;
        }
        this.f = str;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1592458293")) {
            iSurgeon3.surgeon$dispatch("-1592458293", new Object[]{this, str});
        } else {
            g gVarT0 = T0();
            f fVarE = gVarT0 != null ? gVarT0.e() : null;
            if (!(fVarE != null)) {
                fVarE = null;
            }
            if (fVarE != null) {
                ke.i.E(fVarE.getPage(), "ShipMtd_card", ke.i.j(fVarE, "placeorder", "ShipMtd_card", (String) null), i0.k(new Pair[]{new Pair("ship_mtd_type", str)}));
            }
        }
        if (str.equals(MailingAddressView.ADDRESS_TYPE_SELF_PICK_UP)) {
            ShippingUseCase shippingUseCase = this.e;
            if (shippingUseCase != null) {
                shippingUseCase.d(this.f);
                return;
            }
            return;
        }
        ShippingUseCase shippingUseCase2 = this.e;
        if (shippingUseCase2 != null) {
            shippingUseCase2.e(str, this.f);
        }
    }
}
