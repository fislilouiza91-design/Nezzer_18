package cs;

import as.i;
import as.k;
import as.m;
import as.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.WebviewStatusType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public as.c c;

    @Nullable
    public k e;

    @NotNull
    public final vp.c a = new vp.c();

    @NotNull
    public final n b = new n(0);

    @NotNull
    public final m d = new m();

    public final void a(@NotNull WebviewStatusType webviewStatusType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758503733")) {
            iSurgeon.surgeon$dispatch("-758503733", new Object[]{this, webviewStatusType});
        } else {
            kotlin.jvm.internal.i.f(webviewStatusType, INoCaptchaComponent.status);
            this.b.g(webviewStatusType);
        }
    }

    @Override // as.i
    public final void addAdcError(@NotNull ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136629845")) {
            iSurgeon.surgeon$dispatch("2136629845", new Object[]{this, aDCError});
        } else {
            kotlin.jvm.internal.i.f(aDCError, "adcError");
            getWebviewMonitorInfo().b(aDCError);
        }
    }

    @Override // as.i
    public final void addPerformance(@NotNull String str, @NotNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325563307")) {
            iSurgeon.surgeon$dispatch("1325563307", new Object[]{this, str, str2, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "value");
        m.c(getWebviewMonitorInfo(), str, str2);
    }

    @Override // as.i
    public final void addRenderListener(@Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160142231")) {
            iSurgeon.surgeon$dispatch("160142231", new Object[]{this, kVar});
        } else {
            this.e = kVar;
        }
    }

    @Override // as.i
    @NotNull
    public final vp.c getBridgeHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1640432147") ? (vp.c) iSurgeon.surgeon$dispatch("-1640432147", new Object[]{this}) : this.a;
    }

    @Override // as.i
    @Nullable
    public final as.c getPageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "509294138") ? (as.c) iSurgeon.surgeon$dispatch("509294138", new Object[]{this}) : this.c;
    }

    @Override // as.i
    @Nullable
    public final k getRenderListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "485165516") ? (k) iSurgeon.surgeon$dispatch("485165516", new Object[]{this}) : this.e;
    }

    @Override // as.i, cs.b
    @NotNull
    public final m getWebviewMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "831623654") ? (m) iSurgeon.surgeon$dispatch("831623654", new Object[]{this}) : this.d;
    }

    @Override // as.i
    @NotNull
    public final n getWebviewState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70323627") ? (n) iSurgeon.surgeon$dispatch("70323627", new Object[]{this}) : this.b;
    }

    @Override // as.i
    public final void setPageView(@NotNull as.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673523554")) {
            iSurgeon.surgeon$dispatch("-1673523554", new Object[]{this, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "pageView");
            this.c = cVar;
        }
    }

    @Override // as.i
    public void setWebviewFetchType(@NotNull WebviewFetchType webviewFetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448574003")) {
            iSurgeon.surgeon$dispatch("448574003", new Object[]{this, webviewFetchType});
            return;
        }
        kotlin.jvm.internal.i.f(webviewFetchType, "fetchType");
        i.a.a(this, webviewFetchType);
        n nVar = this.b;
        nVar.f(webviewFetchType);
        m.c(getWebviewMonitorInfo(), "webViewGetType", String.valueOf(nVar.a().getType()));
    }
}
