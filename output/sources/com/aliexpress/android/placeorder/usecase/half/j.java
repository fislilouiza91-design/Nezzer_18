package com.aliexpress.android.placeorder.usecase.half;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f24830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f24831b;

    public j(@Nullable String str, @Nullable String str2) {
        this.f24830a = str;
        this.f24831b = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "213536073") ? (String) iSurgeon.surgeon$dispatch("213536073", new Object[]{this}) : this.f24830a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684701222") ? (String) iSurgeon.surgeon$dispatch("-684701222", new Object[]{this}) : this.f24831b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871329844")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-871329844", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.i.a(this.f24830a, jVar.f24830a) && kotlin.jvm.internal.i.a(this.f24831b, jVar.f24831b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594385795")) {
            return ((Integer) iSurgeon.surgeon$dispatch("594385795", new Object[]{this})).intValue();
        }
        String str = this.f24830a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f24831b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129745183")) {
            return (String) iSurgeon.surgeon$dispatch("-129745183", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SummaryPromoFeedback(status=");
        sb2.append(this.f24830a);
        sb2.append(", tip=");
        return z0.b(sb2, this.f24831b, ')');
    }
}
