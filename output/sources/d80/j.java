package d80;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f51093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f51094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f51095c;

    public j(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f51093a = str;
        this.f51094b = str2;
        this.f51095c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-170617082") ? (String) iSurgeon.surgeon$dispatch("-170617082", new Object[]{this}) : this.f51093a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-712997494") ? (String) iSurgeon.surgeon$dispatch("-712997494", new Object[]{this}) : this.f51094b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1891850637") ? (String) iSurgeon.surgeon$dispatch("-1891850637", new Object[]{this}) : this.f51095c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "438223472")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("438223472", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.i.a(this.f51093a, jVar.f51093a) && kotlin.jvm.internal.i.a(this.f51094b, jVar.f51094b) && kotlin.jvm.internal.i.a(this.f51095c, jVar.f51095c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612868057") ? ((Integer) iSurgeon.surgeon$dispatch("-1612868057", new Object[]{this})).intValue() : this.f51095c.hashCode() + d1.a(this.f51093a.hashCode() * 31, 31, this.f51094b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811701949")) {
            return (String) iSurgeon.surgeon$dispatch("1811701949", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RetainDialogTemplate(name=");
        sb2.append(this.f51093a);
        sb2.append(", url=");
        sb2.append(this.f51094b);
        sb2.append(", version=");
        return z0.b(sb2, this.f51095c, ')');
    }
}
