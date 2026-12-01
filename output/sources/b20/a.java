package b20;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f5557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f5559c;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f5557a = str;
        this.f5558b = str2;
        this.f5559c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-706748276") ? (String) iSurgeon.surgeon$dispatch("-706748276", new Object[]{this}) : this.f5557a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123775195") ? (String) iSurgeon.surgeon$dispatch("-123775195", new Object[]{this}) : this.f5559c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-136744595") ? (String) iSurgeon.surgeon$dispatch("-136744595", new Object[]{this}) : this.f5558b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534004712")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("534004712", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f5557a, aVar.f5557a) && i.a(this.f5558b, aVar.f5558b) && i.a(this.f5559c, aVar.f5559c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-386594913") ? ((Integer) iSurgeon.surgeon$dispatch("-386594913", new Object[]{this})).intValue() : this.f5559c.hashCode() + d1.a(this.f5557a.hashCode() * 31, 31, this.f5558b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485953093")) {
            return (String) iSurgeon.surgeon$dispatch("485953093", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchHistoryEntry(keyword=");
        sb2.append(this.f5557a);
        sb2.append(", sellerId=");
        sb2.append(this.f5558b);
        sb2.append(", osf=");
        return z0.b(sb2, this.f5559c, ')');
    }
}
