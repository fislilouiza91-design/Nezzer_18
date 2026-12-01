package com.aliexpress.android.placeorder.usecase.half;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    public j(@Nullable String str, @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "213536073") ? (String) iSurgeon.surgeon$dispatch("213536073", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684701222") ? (String) iSurgeon.surgeon$dispatch("-684701222", new Object[]{this}) : this.b;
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
        return kotlin.jvm.internal.i.a(this.a, jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594385795")) {
            return ((Integer) iSurgeon.surgeon$dispatch("594385795", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129745183")) {
            return (String) iSurgeon.surgeon$dispatch("-129745183", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SummaryPromoFeedback(status=");
        sb.append(this.a);
        sb.append(", tip=");
        return z0.b(sb, this.b, ')');
    }
}
