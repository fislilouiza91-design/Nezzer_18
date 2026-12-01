package as;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.WebviewStatusType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public WebviewFetchType f5152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public WebviewStatusType f5153b;

    public n() {
        this(0);
    }

    @NotNull
    public final WebviewFetchType a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1391529661") ? (WebviewFetchType) iSurgeon.surgeon$dispatch("1391529661", new Object[]{this}) : this.f5152a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233370878")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1233370878", new Object[]{this})).booleanValue();
        }
        return this.f5153b == WebviewStatusType.ERROR;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646213735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("646213735", new Object[]{this})).booleanValue();
        }
        return this.f5153b == WebviewStatusType.LOADED;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395157406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1395157406", new Object[]{this})).booleanValue();
        }
        return this.f5152a == WebviewFetchType.PRE_RENDER;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974554441")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1974554441", new Object[]{this})).booleanValue();
        }
        return this.f5153b == WebviewStatusType.NONE;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135955362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1135955362", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f5152a == nVar.f5152a && this.f5153b == nVar.f5153b;
    }

    public final void f(@NotNull WebviewFetchType webviewFetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575749287")) {
            iSurgeon.surgeon$dispatch("-575749287", new Object[]{this, webviewFetchType});
        } else {
            kotlin.jvm.internal.i.f(webviewFetchType, "<set-?>");
            this.f5152a = webviewFetchType;
        }
    }

    public final void g(@NotNull WebviewStatusType webviewStatusType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757043593")) {
            iSurgeon.surgeon$dispatch("-757043593", new Object[]{this, webviewStatusType});
        } else {
            kotlin.jvm.internal.i.f(webviewStatusType, "<set-?>");
            this.f5153b = webviewStatusType;
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402012144")) {
            iSurgeon.surgeon$dispatch("-402012144", new Object[]{this});
        } else {
            this.f5153b = WebviewStatusType.ERROR;
        }
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "109364569") ? ((Integer) iSurgeon.surgeon$dispatch("109364569", new Object[]{this})).intValue() : this.f5153b.hashCode() + (this.f5152a.hashCode() * 31);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465307091")) {
            iSurgeon.surgeon$dispatch("465307091", new Object[]{this});
        } else {
            this.f5153b = WebviewStatusType.LOADED;
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665244310")) {
            iSurgeon.surgeon$dispatch("1665244310", new Object[]{this});
        } else {
            this.f5153b = WebviewStatusType.LOADING;
        }
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078113477")) {
            iSurgeon.surgeon$dispatch("-2078113477", new Object[]{this, Boolean.valueOf(z12)});
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966554059")) {
            return (String) iSurgeon.surgeon$dispatch("1966554059", new Object[]{this});
        }
        return "WebviewState(fetchType=" + this.f5152a + ", loadStatus=" + this.f5153b + ')';
    }

    public n(int i12) {
        WebviewFetchType fetchType = WebviewFetchType.NONE;
        WebviewStatusType loadStatus = WebviewStatusType.NONE;
        kotlin.jvm.internal.i.f(fetchType, "fetchType");
        kotlin.jvm.internal.i.f(loadStatus, "loadStatus");
        this.f5152a = fetchType;
        this.f5153b = loadStatus;
    }
}
