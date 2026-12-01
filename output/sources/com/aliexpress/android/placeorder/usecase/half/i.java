package com.aliexpress.android.placeorder.usecase.half;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f24827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f24828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Boolean f24829d;

    public i(int i12, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
        this.f24826a = i12;
        this.f24827b = str;
        this.f24828c = str2;
        this.f24829d = bool;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-999978342") ? (String) iSurgeon.surgeon$dispatch("-999978342", new Object[]{this}) : this.f24828c;
    }

    @Nullable
    public final Boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063616786") ? (Boolean) iSurgeon.surgeon$dispatch("1063616786", new Object[]{this}) : this.f24829d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839849399") ? (String) iSurgeon.surgeon$dispatch("-839849399", new Object[]{this}) : this.f24827b;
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
        return this.f24826a == iVar.f24826a && kotlin.jvm.internal.i.a(this.f24827b, iVar.f24827b) && kotlin.jvm.internal.i.a(this.f24828c, iVar.f24828c) && kotlin.jvm.internal.i.a(this.f24829d, iVar.f24829d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697694356")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1697694356", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f24826a * 31, 31, this.f24827b);
        String str = this.f24828c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f24829d;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543764976")) {
            return (String) iSurgeon.surgeon$dispatch("1543764976", new Object[]{this});
        }
        return "SemiTaxRow(index=" + this.f24826a + ", schema=" + this.f24827b + ", dataJson=" + this.f24828c + ", initialChecked=" + this.f24829d + ')';
    }
}
