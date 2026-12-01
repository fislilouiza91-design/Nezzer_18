package h80;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.address.AddressData;
import jt.c;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613879042")) {
            return (jt.b) iSurgeon.surgeon$dispatch("613879042", new Object[]{this, iGalaxyComponent});
        }
        if (!i.a(iGalaxyComponent.getCompName(), "aeg_address_checkout_std")) {
            return null;
        }
        try {
            obj = Result.constructor-impl((AddressData) JSON.toJavaObject(iGalaxyComponent.getFields(), AddressData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        AddressData addressData = (AddressData) (Result.isFailure-impl(obj) ? null : obj);
        if (addressData == null) {
            addressData = new AddressData();
        }
        return new b(iGalaxyComponent, addressData);
    }
}
