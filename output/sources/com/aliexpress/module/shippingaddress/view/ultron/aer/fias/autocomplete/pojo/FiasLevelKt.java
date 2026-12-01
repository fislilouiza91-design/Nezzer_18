package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0005"}, d2 = {"isCity", "", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasLevel;", "isRegion", "isStreet", "module-shipping-address_release"}, k = 2, mv = {1, 4, 2})
public final class FiasLevelKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean isCity(@NotNull FiasLevel isCity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330297445")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1330297445", new Object[]{isCity})).booleanValue();
        }
        i.f(isCity, "$this$isCity");
        return isCity == FiasLevel.ADMINISTRATIVE_LEVEL_3 || isCity == FiasLevel.ADMINISTRATIVE_LEVEL_4 || isCity == FiasLevel.ADMINISTRATIVE_LEVEL_5 || isCity == FiasLevel.ADMINISTRATIVE_LEVEL_6;
    }

    public static final boolean isRegion(@NotNull FiasLevel isRegion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552469774")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-552469774", new Object[]{isRegion})).booleanValue();
        }
        i.f(isRegion, "$this$isRegion");
        return isRegion == FiasLevel.ADMINISTRATIVE_LEVEL_1 || isRegion == FiasLevel.ADMINISTRATIVE_LEVEL_2;
    }

    public static final boolean isStreet(@NotNull FiasLevel isStreet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264740221")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1264740221", new Object[]{isStreet})).booleanValue();
        }
        i.f(isStreet, "$this$isStreet");
        return isStreet == FiasLevel.ADMINISTRATIVE_LEVEL_7;
    }
}
