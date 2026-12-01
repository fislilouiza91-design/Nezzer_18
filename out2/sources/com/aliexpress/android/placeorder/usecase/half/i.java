package com.aliexpress.android.placeorder.usecase.half;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final Boolean d;

    public i(int i, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bool;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-999978342") ? (String) iSurgeon.surgeon$dispatch("-999978342", new Object[]{this}) : this.c;
    }

    @Nullable
    public final Boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063616786") ? (Boolean) iSurgeon.surgeon$dispatch("1063616786", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839849399") ? (String) iSurgeon.surgeon$dispatch("-839849399", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676506333")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1676506333", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && kotlin.jvm.internal.i.a(this.b, iVar.b) && kotlin.jvm.internal.i.a(this.c, iVar.c) && kotlin.jvm.internal.i.a(this.d, iVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697694356")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1697694356", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.d;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543764976")) {
            return (String) iSurgeon.surgeon$dispatch("1543764976", new Object[]{this});
        }
        return "SemiTaxRow(index=" + this.a + ", schema=" + this.b + ", dataJson=" + this.c + ", initialChecked=" + this.d + ')';
    }
}
