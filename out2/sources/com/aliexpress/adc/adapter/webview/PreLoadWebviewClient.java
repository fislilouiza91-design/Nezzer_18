package com.aliexpress.adc.adapter.webview;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import as.d;
import as.g;
import as.h;
import as.m;
import as.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.offlineresource.ResourceCacheInterceptor;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import cs.c;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import nr.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PreLoadWebviewClient implements h, d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<c>() { // from class: com.aliexpress.adc.adapter.webview.PreLoadWebviewClient$mInterceptor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final c m5invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1113451299") ? (c) iSurgeon.surgeon$dispatch("-1113451299", new Object[]{this}) : new c(new ResourceCacheInterceptor());
        }
    });

    @Override // as.d
    public final void a(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219816423")) {
            iSurgeon.surgeon$dispatch("-1219816423", new Object[]{this, gVar, str});
        } else {
            i.f(gVar, "view");
        }
    }

    @Override // as.d
    public final void b(@Nullable PermissionRequest permissionRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823883565")) {
            iSurgeon.surgeon$dispatch("823883565", new Object[]{this, permissionRequest});
        }
    }

    @Override // as.d
    public final void c(@NotNull g gVar, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900993414")) {
            iSurgeon.surgeon$dispatch("-1900993414", new Object[]{this, gVar, bitmap});
        } else {
            i.f(gVar, "view");
        }
    }

    @Override // as.d
    public final boolean d(@Nullable ConsoleMessage consoleMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054921919")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2054921919", new Object[]{this, consoleMessage})).booleanValue();
        }
        return false;
    }

    @Override // as.h
    public final boolean e(@NotNull g gVar, @Nullable KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305188787")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1305188787", new Object[]{this, gVar, keyEvent})).booleanValue();
        }
        i.f(gVar, "view");
        return false;
    }

    @Override // as.h
    public final void f(@NotNull g gVar, @Nullable String str, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043867600")) {
            iSurgeon.surgeon$dispatch("-2043867600", new Object[]{this, gVar, str, bitmap});
            return;
        }
        i.f(gVar, "view");
        com.aliexpress.adc.ui.impl.c.a.a("webPageStarted");
        gVar.addPerformance("pageLoadRequestStart", String.valueOf(System.currentTimeMillis()), true);
    }

    @Override // as.h
    public final void g(@NotNull g gVar, @Nullable as.e eVar, @Nullable as.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737820775")) {
            iSurgeon.surgeon$dispatch("-1737820775", new Object[]{this, gVar, eVar, fVar});
            return;
        }
        i.f(gVar, "view");
        try {
            ADCErrorType aDCErrorType = ADCErrorType.WEBVIEW_LOAD_ERROR;
            StringBuilder sb = new StringBuilder("httpError:");
            sb.append(eVar != null ? eVar.getUrl() : null);
            ADCError aDCError = new ADCError(aDCErrorType, sb.toString(), ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = fVar != null ? fVar.getStatusCode() : 0;
            q(gVar, aDCError);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        gVar.getWebviewState().h();
    }

    @Override // as.h
    public final void h(@NotNull g gVar, @Nullable Boolean bool) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635809311")) {
            iSurgeon.surgeon$dispatch("1635809311", new Object[]{this, gVar, bool});
            return;
        }
        i.f(gVar, "view");
        m webviewMonitorInfo = gVar.getWebviewMonitorInfo();
        if (bool == null || (strB = b.b(bool.booleanValue())) == null) {
            strB = "null";
        }
        m.c(webviewMonitorInfo, "renderProcessGone", strB);
    }

    @Override // as.h
    public final void i(@NotNull g gVar, int i, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158989170")) {
            iSurgeon.surgeon$dispatch("158989170", new Object[]{this, gVar, Integer.valueOf(i), obj});
        } else {
            i.f(gVar, "webView");
        }
    }

    @Override // as.h
    @Nullable
    public final as.f j(@NotNull g gVar, @Nullable as.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639226983")) {
            return (as.f) iSurgeon.surgeon$dispatch("-1639226983", new Object[]{this, gVar, eVar});
        }
        i.f(gVar, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        as.f fVarB = (InstrumentAPI.support(iSurgeon2, "-1999609325") ? (c) iSurgeon2.surgeon$dispatch("-1999609325", new Object[]{this}) : (c) this.a.getValue()).b(gVar, eVar);
        if (fVarB == null) {
            return null;
        }
        gVar.getWebviewMonitorInfo().a(fVarB.d());
        return fVarB;
    }

    @Override // as.h
    public final void k(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568323575")) {
            iSurgeon.surgeon$dispatch("568323575", new Object[]{this, gVar, str});
            return;
        }
        i.f(gVar, "view");
        com.aliexpress.adc.ui.impl.c.a.a("PreLoadWebviewClient onPageFinished");
        ISurgeon iSurgeon2 = $surgeonFlag;
        c cVar = InstrumentAPI.support(iSurgeon2, "-1999609325") ? (c) iSurgeon2.surgeon$dispatch("-1999609325", new Object[]{this}) : (c) this.a.getValue();
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        cVar.a(gVar, str);
    }

    @Override // as.h
    public final void l(@Nullable g gVar, int i, @Nullable String str, @Nullable String str2) {
        n webviewState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439532648")) {
            iSurgeon.surgeon$dispatch("-439532648", new Object[]{this, gVar, Integer.valueOf(i), str, str2});
            return;
        }
        ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "e:" + str + ';' + str2, ErrorCode.ERROR_JS_LOAD.getCode());
        aDCError.subCode = i;
        q(gVar, aDCError);
        if (gVar == null || (webviewState = gVar.getWebviewState()) == null) {
            return;
        }
        webviewState.h();
    }

    @Override // as.d
    public final void m(@NotNull g gVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928980644")) {
            iSurgeon.surgeon$dispatch("928980644", new Object[]{this, gVar, Integer.valueOf(i)});
            return;
        }
        i.f(gVar, "view");
        if (i > 10) {
            gVar.getWebviewState().i();
        }
    }

    @Override // as.h
    public final void n(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092547236")) {
            iSurgeon.surgeon$dispatch("2092547236", new Object[]{this, gVar, str});
        } else {
            i.f(gVar, "view");
        }
    }

    @Override // as.h
    public final boolean o(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373509519")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1373509519", new Object[]{this, gVar, str})).booleanValue();
        }
        i.f(gVar, "view");
        ArrayList arrayList = new ArrayList();
        arrayList.add("_wv_preload");
        if (!(AdcConfigManager.a.c() ? com.aliexpress.adc.utils.i.m(gVar.getUrl(), str, arrayList) : com.aliexpress.adc.utils.i.l(gVar.getUrl(), str, arrayList))) {
            return false;
        }
        gVar.reload();
        return true;
    }

    @Override // as.h
    public final void p(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848927409")) {
            iSurgeon.surgeon$dispatch("1848927409", new Object[]{this, gVar});
            return;
        }
        i.f(gVar, "view");
        try {
            ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "sslError", ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = 0;
            q(gVar, aDCError);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void q(g gVar, ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928869008")) {
            iSurgeon.surgeon$dispatch("1928869008", new Object[]{this, gVar, aDCError});
        } else if (gVar != null) {
            gVar.addAdcError(aDCError);
        }
    }
}
