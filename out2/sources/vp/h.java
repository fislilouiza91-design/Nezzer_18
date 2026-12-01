package vp;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @Nullable
    public final String d;

    public h(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        i.f(str2, "module");
        i.f(str3, "method");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1943151546") ? (String) iSurgeon.surgeon$dispatch("-1943151546", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "864321105") ? (String) iSurgeon.surgeon$dispatch("864321105", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "830816363") ? (String) iSurgeon.surgeon$dispatch("830816363", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1203685503") ? (String) iSurgeon.surgeon$dispatch("1203685503", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394374362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1394374362", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return i.a(this.a, hVar.a) && i.a(this.b, hVar.b) && i.a(this.c, hVar.c) && i.a(this.d, hVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185949841")) {
            return ((Integer) iSurgeon.surgeon$dispatch("185949841", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iA = d1.a(d1.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c);
        String str2 = this.d;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387608467")) {
            return (String) iSurgeon.surgeon$dispatch("1387608467", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PendingBridgeItem(refId=");
        sb.append(this.a);
        sb.append(", module=");
        sb.append(this.b);
        sb.append(", method=");
        sb.append(this.c);
        sb.append(", params=");
        return z0.b(sb, this.d, ')');
    }
}
