package fs;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.m;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import com.aliexpress.adc.webview.impl.uc.BaseUCWebview;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.UCExtension;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements bs.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseUCWebview a;
    public boolean b;
    public boolean c;
    public long d;

    @NotNull
    public String e;

    @Nullable
    public PreRenderCallback f;

    @NotNull
    public final bs.c g;

    public e(@NotNull BaseUCWebview baseUCWebview) {
        i.f(baseUCWebview, "mWebview");
        this.a = baseUCWebview;
        this.e = InitSecurityBridge.BLANK_STRING;
        this.g = new bs.c();
    }

    public static void a(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715904557")) {
            iSurgeon.surgeon$dispatch("715904557", new Object[]{eVar});
            return;
        }
        i.f(eVar, "this$0");
        UCExtension uCExtension = eVar.a.getUCExtension();
        if (uCExtension != null) {
            uCExtension.setIsPreRender(false);
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028301514")) {
            return (String) iSurgeon.surgeon$dispatch("2028301514", new Object[]{this});
        }
        return TextUtils.isEmpty(this.e) ? InitSecurityBridge.BLANK_STRING : a0.b(new StringBuilder(";window.history.replaceState(null, null, '"), this.e, "');");
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017489930")) {
            return (String) iSurgeon.surgeon$dispatch("-2017489930", new Object[]{this});
        }
        try {
            return "document.documentElement.style.setProperty('--safe-area-inset-top', '" + er.a.o(this.e) + "px');";
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final void d() {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512465110")) {
            iSurgeon.surgeon$dispatch("-512465110", new Object[]{this});
            return;
        }
        Long lA = v.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "583506862");
        WebView webView = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("583506862", new Object[]{this});
        } else if (this.b) {
            try {
                if (!TextUtils.isEmpty(this.e)) {
                    webView.setCurrentUrl(this.e, "prerender");
                }
                webView.evaluateJavascript("javascript:window._wv_attached=true;console.log('pre render');" + c() + b());
                com.aliexpress.adc.ui.impl.c.a.a("onAttachedToWindow#updateEnv");
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (this.b) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-299122989")) {
                strB = (String) iSurgeon3.surgeon$dispatch("-299122989", new Object[]{this});
            } else {
                strB = TextUtils.isEmpty(this.e) ? "{}" : a0.b(new StringBuilder("{ \"url\": \""), this.e, "\" }");
            }
            webView.fireEvent("WV.Event.Preload.Attach", strB);
            if (webView.getUCExtension() != null) {
                webView.post(new m(this, 3));
            }
            try {
                IProcedure procedure = ProcedureManagerProxy.PROXY.getProcedure(webView);
                i.e(procedure, "PROXY.getProcedure(mWebview)");
                procedure.addProperty("H5_PreRender", Boolean.TRUE);
                procedure.addProperty("H5_URL", webView.getUrl());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.b = false;
        }
        StringBuilder sb = new StringBuilder("onAttachedToWindow cost:");
        long jLongValue = v.a().longValue();
        i.e(lA, "startTime");
        sb.append(jLongValue - lA.longValue());
        sb.append("ms, isUCWeb: ");
        sb.append(webView.isUCWeb());
        com.aliexpress.adc.utils.d.p(sb.toString());
    }

    public final long getExpireTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1635964092") ? ((Long) iSurgeon.surgeon$dispatch("-1635964092", new Object[]{this})).longValue() : this.d;
    }

    @Override // bs.b
    @NotNull
    public final bs.c getPreRenderInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1421026001") ? (bs.c) iSurgeon.surgeon$dispatch("1421026001", new Object[]{this}) : this.g;
    }

    public final boolean isPreRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1656053785") ? ((Boolean) iSurgeon.surgeon$dispatch("-1656053785", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean isPreRenderSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771840136")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("771840136", new Object[]{this})).booleanValue();
        }
        try {
            JSONObject jSONObject = this.a.getWvPerformance().a;
            Object obj = jSONObject != null ? jSONObject.get("responseCode") : null;
            return (i.a(obj, 200) || obj == null) && this.c;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return this.c;
        }
    }

    public final void preRenderInit(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249120461")) {
            iSurgeon.surgeon$dispatch("-249120461", new Object[]{this, str});
        }
    }

    @Override // bs.b
    public final void setCallback(@NotNull PreRenderCallback preRenderCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941997176")) {
            iSurgeon.surgeon$dispatch("941997176", new Object[]{this, preRenderCallback});
        } else {
            i.f(preRenderCallback, "callback");
            this.f = preRenderCallback;
        }
    }

    public final void setExpireTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115401344")) {
            iSurgeon.surgeon$dispatch("-115401344", new Object[]{this, Long.valueOf(j)});
        } else {
            this.d = j;
        }
    }

    @Override // bs.b
    public final void setIsPreRender(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192412119")) {
            iSurgeon.surgeon$dispatch("-192412119", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.b = z;
        UCExtension uCExtension = this.a.getUCExtension();
        if (uCExtension != null) {
            uCExtension.setIsPreRender(z);
        }
    }

    public final void setPreRenderSuccess(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037332498")) {
            iSurgeon.surgeon$dispatch("-2037332498", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        PreRenderCallback preRenderCallback = this.f;
        if (preRenderCallback != null) {
            preRenderCallback.d(this.g);
        }
        this.c = z;
    }

    @Override // bs.b
    public final void setRealUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098517005")) {
            iSurgeon.surgeon$dispatch("-2098517005", new Object[]{this, str});
            return;
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        this.e = str;
    }
}
