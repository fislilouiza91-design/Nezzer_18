package o31;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f63710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f63711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f63712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f63713d;

    public a() {
        this(0);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1711506408") ? (String) iSurgeon.surgeon$dispatch("-1711506408", new Object[]{this}) : this.f63711b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1626560474") ? (String) iSurgeon.surgeon$dispatch("1626560474", new Object[]{this}) : this.f63713d;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1668915298") ? (String) iSurgeon.surgeon$dispatch("1668915298", new Object[]{this}) : this.f63712c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583729015") ? (String) iSurgeon.surgeon$dispatch("1583729015", new Object[]{this}) : this.f63710a;
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161622622")) {
            iSurgeon.surgeon$dispatch("1161622622", new Object[]{this, str});
        } else {
            this.f63711b = str;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787503212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("787503212", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!i.a(this.f63710a, aVar.f63710a) || !i.a(this.f63711b, aVar.f63711b) || !i.a(this.f63712c, aVar.f63712c) || !i.a(this.f63713d, aVar.f63713d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408989628")) {
            iSurgeon.surgeon$dispatch("-1408989628", new Object[]{this, str});
        } else {
            this.f63713d = str;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615314772")) {
            iSurgeon.surgeon$dispatch("1615314772", new Object[]{this, str});
        } else {
            this.f63712c = str;
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47359455")) {
            iSurgeon.surgeon$dispatch("47359455", new Object[]{this, str});
        } else {
            this.f63710a = str;
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147676125")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-147676125", new Object[]{this})).intValue();
        }
        String str = this.f63710a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f63711b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f63712c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f63713d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245527999")) {
            return (String) iSurgeon.surgeon$dispatch("-245527999", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DataConfig(title=");
        sb2.append(this.f63710a);
        sb2.append(", content=");
        sb2.append(this.f63711b);
        sb2.append(", img=");
        sb2.append(this.f63712c);
        sb2.append(", goto=");
        return a0.b(sb2, this.f63713d, ")");
    }

    public a(int i12) {
        this.f63710a = null;
        this.f63711b = null;
        this.f63712c = null;
        this.f63713d = null;
    }
}
