package com.aliexpress.module.shippingmethod.v2.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897869426")) {
            return (String) iSurgeon.surgeon$dispatch("1897869426", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570009027")) {
            return (String) iSurgeon.surgeon$dispatch("-1570009027", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120281417")) {
            return (String) iSurgeon.surgeon$dispatch("-2120281417", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452878383")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-452878383", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136743816")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1136743816", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-42651780") ? (String) iSurgeon.surgeon$dispatch("-42651780", new Object[]{this}) : "ShipToSelectionResult(countryCode=null, countryName=null, provinceCode=null, provinceName=null, cityCode=null, cityName=null)";
    }
}
