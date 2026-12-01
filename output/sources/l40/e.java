package l40;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f60511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f60513c;

    public e(@NotNull String title, int i12, @NotNull String desc) {
        i.f(title, "title");
        i.f(desc, "desc");
        this.f60511a = title;
        this.f60512b = i12;
        this.f60513c = desc;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-876320662") ? (String) iSurgeon.surgeon$dispatch("-876320662", new Object[]{this}) : this.f60513c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-681201663") ? ((Integer) iSurgeon.surgeon$dispatch("-681201663", new Object[]{this})).intValue() : this.f60512b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254989653") ? (String) iSurgeon.surgeon$dispatch("1254989653", new Object[]{this}) : this.f60511a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855500594")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1855500594", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.getClass();
                if (i.a(this.f60511a, eVar.f60511a) && this.f60512b == eVar.f60512b && i.a(this.f60513c, eVar.f60513c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003921029") ? ((Integer) iSurgeon.surgeon$dispatch("1003921029", new Object[]{this})).intValue() : this.f60513c.hashCode() + ((d1.a(3418029, 31, this.f60511a) + this.f60512b) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574267361")) {
            return (String) iSurgeon.surgeon$dispatch("-574267361", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Permission(type=opt, title=");
        sb2.append(this.f60511a);
        sb2.append(", icon=");
        sb2.append(this.f60512b);
        sb2.append(", desc=");
        return z0.b(sb2, this.f60513c, ')');
    }
}
