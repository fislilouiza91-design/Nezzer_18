package cv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.SreErrorType;
import com.aliexpress.android.aeflash.monitor.page.PageType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SreErrorType a;
    public long b;

    @NotNull
    public String c;

    @NotNull
    public String d;

    @NotNull
    public final HashMap<String, String> e;
    public boolean f;

    public a(@NotNull SreErrorType sreErrorType) {
        i.f(sreErrorType, "errorType");
        this.a = sreErrorType;
        this.b = -1L;
        this.c = InitSecurityBridge.BLANK_STRING;
        this.d = InitSecurityBridge.BLANK_STRING;
        this.e = new HashMap<>();
    }

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29875146") ? (HashMap) iSurgeon.surgeon$dispatch("29875146", new Object[]{this}) : this.e;
    }

    @NotNull
    public final SreErrorType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-374541903") ? (SreErrorType) iSurgeon.surgeon$dispatch("-374541903", new Object[]{this}) : this.a;
    }

    @Nullable
    public final PageType c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992240089")) {
            return (PageType) iSurgeon.surgeon$dispatch("992240089", new Object[]{this});
        }
        return null;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1492280641") ? ((Long) iSurgeon.surgeon$dispatch("-1492280641", new Object[]{this})).longValue() : this.b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663843500") ? ((Boolean) iSurgeon.surgeon$dispatch("-1663843500", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452327870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1452327870", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            boolean z = this.a == aVar.a && i.a(this.c, aVar.c);
            if (!PageType.INSTANCE.a()) {
                return z;
            }
            if (z && i.a(this.d, aVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1523313377")) {
            iSurgeon.surgeon$dispatch("1523313377", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.c = str;
        }
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547848621")) {
            iSurgeon.surgeon$dispatch("1547848621", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.d = str;
        }
    }

    public final void h(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758102373")) {
            iSurgeon.surgeon$dispatch("1758102373", new Object[]{this, Long.valueOf(j)});
        } else {
            this.b = j;
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "842003449") ? ((Integer) iSurgeon.surgeon$dispatch("842003449", new Object[]{this})).intValue() : this.c.hashCode() + (this.a.hashCode() * 31);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811231496")) {
            iSurgeon.surgeon$dispatch("-1811231496", new Object[]{this, Boolean.TRUE});
        } else {
            this.f = true;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960814805")) {
            return (String) iSurgeon.surgeon$dispatch("-960814805", new Object[]{this});
        }
        return "ErrorDetail(errorType=" + this.a + ')';
    }
}
