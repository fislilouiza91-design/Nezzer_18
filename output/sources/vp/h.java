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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f71644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f71647d;

    public h(@Nullable String str, @NotNull String module, @NotNull String method, @Nullable String str2) {
        i.f(module, "module");
        i.f(method, "method");
        this.f71644a = str;
        this.f71645b = module;
        this.f71646c = method;
        this.f71647d = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1943151546") ? (String) iSurgeon.surgeon$dispatch("-1943151546", new Object[]{this}) : this.f71646c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "864321105") ? (String) iSurgeon.surgeon$dispatch("864321105", new Object[]{this}) : this.f71645b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "830816363") ? (String) iSurgeon.surgeon$dispatch("830816363", new Object[]{this}) : this.f71647d;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1203685503") ? (String) iSurgeon.surgeon$dispatch("1203685503", new Object[]{this}) : this.f71644a;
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
        return i.a(this.f71644a, hVar.f71644a) && i.a(this.f71645b, hVar.f71645b) && i.a(this.f71646c, hVar.f71646c) && i.a(this.f71647d, hVar.f71647d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185949841")) {
            return ((Integer) iSurgeon.surgeon$dispatch("185949841", new Object[]{this})).intValue();
        }
        String str = this.f71644a;
        int iA = d1.a(d1.a((str == null ? 0 : str.hashCode()) * 31, 31, this.f71645b), 31, this.f71646c);
        String str2 = this.f71647d;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387608467")) {
            return (String) iSurgeon.surgeon$dispatch("1387608467", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PendingBridgeItem(refId=");
        sb2.append(this.f71644a);
        sb2.append(", module=");
        sb2.append(this.f71645b);
        sb2.append(", method=");
        sb2.append(this.f71646c);
        sb2.append(", params=");
        return z0.b(sb2, this.f71647d, ')');
    }
}
