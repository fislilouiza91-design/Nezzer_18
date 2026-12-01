package sy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f68634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f68635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f68636c;

    public f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f68634a = str;
        this.f68635b = str2;
        this.f68636c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2048476052") ? (String) iSurgeon.surgeon$dispatch("2048476052", new Object[]{this}) : this.f68634a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1887860458") ? (String) iSurgeon.surgeon$dispatch("-1887860458", new Object[]{this}) : this.f68636c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693042177") ? (String) iSurgeon.surgeon$dispatch("-693042177", new Object[]{this}) : this.f68635b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622790044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1622790044", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return i.a(this.f68634a, fVar.f68634a) && i.a(this.f68635b, fVar.f68635b) && i.a(this.f68636c, fVar.f68636c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "526871579") ? ((Integer) iSurgeon.surgeon$dispatch("526871579", new Object[]{this})).intValue() : this.f68636c.hashCode() + d1.a(this.f68634a.hashCode() * 31, 31, this.f68635b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950174903")) {
            return (String) iSurgeon.surgeon$dispatch("-1950174903", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JarvisTemplate(templateName=");
        sb2.append(this.f68634a);
        sb2.append(", version=");
        sb2.append(this.f68635b);
        sb2.append(", url=");
        return z0.b(sb2, this.f68636c, ')');
    }
}
