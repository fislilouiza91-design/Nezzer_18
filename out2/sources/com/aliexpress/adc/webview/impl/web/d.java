package com.aliexpress.adc.webview.impl.web;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import as.g;
import as.h;
import as.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class d implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AdcWebPageView a;

    @NotNull
    public final kotlin.e b = f.b(new kv1.a<e>() { // from class: com.aliexpress.adc.webview.impl.web.DefaultWebviewClient$mRefreshLayoutStatusDelegate$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final e m58invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-776094737") ? (e) iSurgeon.surgeon$dispatch("-776094737", new Object[]{this}) : new e(this.this$0.a);
        }
    });

    @NotNull
    public final kotlin.e c;

    public d(@NotNull AdcWebPageView adcWebPageView) {
        this.a = adcWebPageView;
        g webview = adcWebPageView.getWebview();
        if (webview != null) {
            if (webview.getWebviewState().c()) {
                c().d();
            } else if (webview.getWebviewState().b()) {
                c().g();
            }
            webview.getWebview().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.adc.webview.impl.web.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return d.a(this.a, view, motionEvent);
                }
            });
            webview.setOnScrollChangeListener(new c(this));
        }
        this.c = f.b(new kv1.a<cs.c>() { // from class: com.aliexpress.adc.webview.impl.web.DefaultWebviewClient$mInterceptor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final cs.c m57invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-572764598")) {
                    return (cs.c) iSurgeon.surgeon$dispatch("-572764598", new Object[]{this});
                }
                jq.c cVarA = this.this$0.a.a();
                return new cs.c(cVarA != null ? cVarA.f() : null);
            }
        });
    }

    public static boolean a(d dVar, View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199053735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1199053735", new Object[]{dVar, view, motionEvent})).booleanValue();
        }
        i.f(dVar, "this$0");
        dVar.c().a(motionEvent);
        return false;
    }

    public final void b(ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181764242")) {
            iSurgeon.surgeon$dispatch("-1181764242", new Object[]{this, aDCError});
            return;
        }
        KeyEvent.Callback view = this.a.getView();
        g gVar = view instanceof g ? (g) view : null;
        if (gVar == null) {
            return;
        }
        gVar.getWebviewMonitorInfo().b(aDCError);
    }

    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1141078565") ? (e) iSurgeon.surgeon$dispatch("1141078565", new Object[]{this}) : (e) this.b.getValue();
    }

    @Override // as.h
    public final boolean e(@NotNull g gVar, @Nullable KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558480006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1558480006", new Object[]{this, gVar, keyEvent})).booleanValue();
        }
        i.f(gVar, "view");
        return false;
    }

    @Override // as.h
    public final void f(@NotNull g gVar, @Nullable String str, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146033437")) {
            iSurgeon.surgeon$dispatch("-1146033437", new Object[]{this, gVar, str, bitmap});
            return;
        }
        i.f(gVar, "view");
        c().e();
        com.aliexpress.adc.ui.impl.c.a.a("webPageStarted");
        gVar.addPerformance("pageLoadRequestStart", String.valueOf(System.currentTimeMillis()), true);
    }

    @Override // as.h
    public final void g(@NotNull g gVar, @Nullable as.e eVar, @Nullable as.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759703564")) {
            iSurgeon.surgeon$dispatch("759703564", new Object[]{this, gVar, eVar, fVar});
            return;
        }
        i.f(gVar, "view");
        try {
            ADCErrorType aDCErrorType = ADCErrorType.WEBVIEW_LOAD_ERROR;
            StringBuilder sb = new StringBuilder("onReceivedHttpError:");
            sb.append(eVar != null ? eVar.getUrl() : null);
            ADCError aDCError = new ADCError(aDCErrorType, sb.toString(), ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = fVar != null ? fVar.getStatusCode() : 0;
            b(aDCError);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        c().g();
    }

    @Override // as.h
    public final void h(@NotNull g gVar, @Nullable Boolean bool) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189008494")) {
            iSurgeon.surgeon$dispatch("-1189008494", new Object[]{this, gVar, bool});
            return;
        }
        i.f(gVar, "view");
        m webviewMonitorInfo = gVar.getWebviewMonitorInfo();
        if (bool == null || (strB = nr.b.b(bool.booleanValue())) == null) {
            strB = "null";
        }
        m.c(webviewMonitorInfo, "renderProcessGone", strB);
    }

    @Override // as.h
    public final void i(@NotNull g gVar, int i, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870165535")) {
            iSurgeon.surgeon$dispatch("870165535", new Object[]{this, gVar, Integer.valueOf(i), obj});
        } else {
            i.f(gVar, "webView");
        }
    }

    @Override // as.h
    @Nullable
    public final as.f j(@NotNull g gVar, @Nullable as.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889911628")) {
            return (as.f) iSurgeon.surgeon$dispatch("1889911628", new Object[]{this, gVar, eVar});
        }
        i.f(gVar, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        as.f fVarB = (InstrumentAPI.support(iSurgeon2, "-1982238400") ? (cs.c) iSurgeon2.surgeon$dispatch("-1982238400", new Object[]{this}) : (cs.c) this.c.getValue()).b(gVar, eVar);
        if (fVarB == null) {
            return null;
        }
        gVar.getWebviewMonitorInfo().a(fVarB.d());
        return fVarB;
    }

    @Override // as.h
    public final void k(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625492566")) {
            iSurgeon.surgeon$dispatch("-1625492566", new Object[]{this, gVar, str});
            return;
        }
        i.f(gVar, "view");
        com.aliexpress.adc.ui.impl.c.a.a("DefaultWebviewClient onPageFinished");
        c().d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-1982238400") ? (cs.c) iSurgeon2.surgeon$dispatch("-1982238400", new Object[]{this}) : (cs.c) this.c.getValue()).a(gVar, str == null ? InitSecurityBridge.BLANK_STRING : str);
        if (str == null || str.length() == 0 || !er.a.a.A(str)) {
            return;
        }
        com.aliexpress.adc.utils.d.h("onPageFinished, notify webview create");
        ir.f fVarS = ir.c.a().s();
        if (fVarS != null) {
            fVarS.a();
        }
    }

    @Override // as.h
    public final void l(@Nullable g gVar, int i, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776565195")) {
            iSurgeon.surgeon$dispatch("776565195", new Object[]{this, gVar, Integer.valueOf(i), str, str2});
            return;
        }
        ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "onReceivedError:" + str + ';' + str2, ErrorCode.ERROR_JS_LOAD.getCode());
        aDCError.subCode = i;
        b(aDCError);
        c().g();
    }

    @Override // as.h
    public final void n(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101268905")) {
            iSurgeon.surgeon$dispatch("-101268905", new Object[]{this, gVar, str});
        } else {
            i.f(gVar, "view");
        }
    }

    @Override // as.h
    public final boolean o(@NotNull g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170089598")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1170089598", new Object[]{this, gVar, str})).booleanValue();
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
        if (InstrumentAPI.support(iSurgeon, "27070372")) {
            iSurgeon.surgeon$dispatch("27070372", new Object[]{this, gVar});
            return;
        }
        i.f(gVar, "view");
        try {
            ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "onReceivedSslError", ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = 0;
            b(aDCError);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
