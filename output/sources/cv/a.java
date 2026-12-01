package cv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.SreErrorType;
import com.aliexpress.android.aeflash.monitor.page.PageType;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SreErrorType f50468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f50470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public String f50471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f50472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f50473f;

    public a(@NotNull SreErrorType errorType) {
        i.f(errorType, "errorType");
        this.f50468a = errorType;
        this.f50469b = -1L;
        this.f50470c = "";
        this.f50471d = "";
        this.f50472e = new HashMap<>();
    }

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29875146") ? (HashMap) iSurgeon.surgeon$dispatch("29875146", new Object[]{this}) : this.f50472e;
    }

    @NotNull
    public final SreErrorType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-374541903") ? (SreErrorType) iSurgeon.surgeon$dispatch("-374541903", new Object[]{this}) : this.f50468a;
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
        return InstrumentAPI.support(iSurgeon, "-1492280641") ? ((Long) iSurgeon.surgeon$dispatch("-1492280641", new Object[]{this})).longValue() : this.f50469b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663843500") ? ((Boolean) iSurgeon.surgeon$dispatch("-1663843500", new Object[]{this})).booleanValue() : this.f50473f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452327870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1452327870", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            boolean z12 = this.f50468a == aVar.f50468a && i.a(this.f50470c, aVar.f50470c);
            if (!PageType.INSTANCE.a()) {
                return z12;
            }
            if (z12 && i.a(this.f50471d, aVar.f50471d)) {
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
            this.f50470c = str;
        }
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547848621")) {
            iSurgeon.surgeon$dispatch("1547848621", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.f50471d = str;
        }
    }

    public final void h(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758102373")) {
            iSurgeon.surgeon$dispatch("1758102373", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f50469b = j12;
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "842003449") ? ((Integer) iSurgeon.surgeon$dispatch("842003449", new Object[]{this})).intValue() : this.f50470c.hashCode() + (this.f50468a.hashCode() * 31);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811231496")) {
            iSurgeon.surgeon$dispatch("-1811231496", new Object[]{this, Boolean.TRUE});
        } else {
            this.f50473f = true;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960814805")) {
            return (String) iSurgeon.surgeon$dispatch("-960814805", new Object[]{this});
        }
        return "ErrorDetail(errorType=" + this.f50468a + ')';
    }
}
