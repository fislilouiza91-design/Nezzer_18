package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f72841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f72842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f72843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f72844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f72845e;

    public a() {
        this(null, null, null, null, null);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1584773819") ? (String) iSurgeon.surgeon$dispatch("1584773819", new Object[]{this}) : this.f72843c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-689312119") ? (String) iSurgeon.surgeon$dispatch("-689312119", new Object[]{this}) : this.f72844d;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "176762838") ? (String) iSurgeon.surgeon$dispatch("176762838", new Object[]{this}) : this.f72842b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1033805608") ? (String) iSurgeon.surgeon$dispatch("-1033805608", new Object[]{this}) : this.f72841a;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876697761") ? (String) iSurgeon.surgeon$dispatch("1876697761", new Object[]{this}) : this.f72845e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361471136")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1361471136", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.i.a(this.f72841a, aVar.f72841a) && kotlin.jvm.internal.i.a(this.f72842b, aVar.f72842b) && kotlin.jvm.internal.i.a(this.f72843c, aVar.f72843c) && kotlin.jvm.internal.i.a(this.f72844d, aVar.f72844d) && kotlin.jvm.internal.i.a(this.f72845e, aVar.f72845e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999529047")) {
            return ((Integer) iSurgeon.surgeon$dispatch("999529047", new Object[]{this})).intValue();
        }
        String str = this.f72841a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f72842b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72843c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f72844d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f72845e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367608461")) {
            return (String) iSurgeon.surgeon$dispatch("367608461", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ButtonBean(text=");
        sb2.append(this.f72841a);
        sb2.append(", href=");
        sb2.append(this.f72842b);
        sb2.append(", actionType=");
        sb2.append(this.f72843c);
        sb2.append(", bgColor=");
        sb2.append(this.f72844d);
        sb2.append(", textColor=");
        return z0.b(sb2, this.f72845e, ')');
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f72841a = str;
        this.f72842b = str2;
        this.f72843c = str3;
        this.f72844d = str4;
        this.f72845e = str5;
    }
}
