package com.aliexpress.adc.bridge.handlers;

import as.g;
import as.m;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0004¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020\n8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "Lcom/aliexpress/adc/bridge/handlers/c;", "<init>", "()V", "Las/g;", "webView", "Las/c;", "pageView", "Ljq/c;", "appController", InitSecurityBridge.BLANK_STRING, AHEWrapperView.MODULE_NAME, "Lkotlin/l;", "init", "(Las/g;Las/c;Ljq/c;Ljava/lang/String;)V", "tag", "msg", "loge", "(Ljava/lang/String;Ljava/lang/String;)V", "Lvp/a$a;", "apiMethodInfo", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "handle", "(Lvp/a$a;Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "destroy", "onDestroy", "Las/m;", "getWebMonitorInfo", "()Las/m;", "Las/g;", "getWebView", "()Las/g;", "setWebView", "(Las/g;)V", "Las/c;", "getPageView", "()Las/c;", "setPageView", "(Las/c;)V", "Ljq/c;", "getAppController", "()Ljq/c;", "setAppController", "(Ljq/c;)V", "module", "Ljava/lang/String;", "getModule", "()Ljava/lang/String;", "setModule", "(Ljava/lang/String;)V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractBridgeHandler implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected jq.c appController;
    protected String module;

    @Nullable
    private as.c pageView;

    @Nullable
    private g webView;

    @Override // com.aliexpress.adc.bridge.handlers.c
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852501230")) {
            iSurgeon.surgeon$dispatch("852501230", new Object[]{this});
        } else {
            onDestroy();
        }
    }

    @NotNull
    public final jq.c getAppController() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925866913")) {
            return (jq.c) iSurgeon.surgeon$dispatch("925866913", new Object[]{this});
        }
        jq.c cVar = this.appController;
        if (cVar != null) {
            return cVar;
        }
        i.o("appController");
        throw null;
    }

    @NotNull
    public final String getModule() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928335462")) {
            return (String) iSurgeon.surgeon$dispatch("-928335462", new Object[]{this});
        }
        String str = this.module;
        if (str != null) {
            return str;
        }
        i.o("module");
        throw null;
    }

    @Nullable
    public final as.c getPageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-466136836") ? (as.c) iSurgeon.surgeon$dispatch("-466136836", new Object[]{this}) : this.pageView;
    }

    @Nullable
    public final m getWebMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789975831")) {
            return (m) iSurgeon.surgeon$dispatch("-1789975831", new Object[]{this});
        }
        g gVar = this.webView;
        if (gVar != null) {
            return gVar.getWebviewMonitorInfo();
        }
        return null;
    }

    @Nullable
    public final g getWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1622897748") ? (g) iSurgeon.surgeon$dispatch("-1622897748", new Object[]{this}) : this.webView;
    }

    @Override // com.aliexpress.adc.bridge.handlers.c
    public final void handle(@NotNull vp.a.C0222a apiMethodInfo, @NotNull JSONObject params, @NotNull b.a callback) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976293039")) {
            iSurgeon.surgeon$dispatch("976293039", new Object[]{this, apiMethodInfo, params, callback});
            return;
        }
        i.f(apiMethodInfo, "apiMethodInfo");
        i.f(params, "params");
        i.f(callback, "callback");
        Method methodA = apiMethodInfo.a();
        try {
            methodA.setAccessible(true);
            methodA.invoke(this, params, callback);
            d.d("handle method: " + getModule() + '.' + methodA.getName() + "，params: " + params);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.d("handle method failed: " + getModule() + '.' + methodA.getName() + "，params: " + params + " ，" + th2);
            ADCErrorType aDCErrorType = ADCErrorType.TYPE_ERROR;
            StringBuilder sb = new StringBuilder("Method: ");
            sb.append(getModule());
            sb.append('.');
            sb.append(methodA.getName());
            sb.append(" failed");
            callback.a(aDCErrorType, sb.toString());
        }
    }

    @Override // com.aliexpress.adc.bridge.handlers.c
    public final void init(@Nullable g webView, @Nullable as.c pageView, @NotNull jq.c appController, @NotNull String moduleName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893448521")) {
            iSurgeon.surgeon$dispatch("-893448521", new Object[]{this, webView, pageView, appController, moduleName});
            return;
        }
        i.f(appController, "appController");
        i.f(moduleName, AHEWrapperView.MODULE_NAME);
        this.webView = webView;
        this.pageView = pageView;
        setAppController(appController);
        setModule(moduleName);
    }

    public void loge(@NotNull String tag, @NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221220363")) {
            iSurgeon.surgeon$dispatch("-221220363", new Object[]{this, tag, msg});
        } else {
            i.f(tag, "tag");
            i.f(msg, "msg");
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788259181")) {
            iSurgeon.surgeon$dispatch("788259181", new Object[]{this});
        }
    }

    public boolean runMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-720793058") ? ((Boolean) iSurgeon.surgeon$dispatch("-720793058", new Object[]{this})).booleanValue() : c.a.a(this);
    }

    public final void setAppController(@NotNull jq.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204349165")) {
            iSurgeon.surgeon$dispatch("204349165", new Object[]{this, cVar});
        } else {
            i.f(cVar, "<set-?>");
            this.appController = cVar;
        }
    }

    public final void setModule(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108720252")) {
            iSurgeon.surgeon$dispatch("-108720252", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.module = str;
        }
    }

    public final void setPageView(@Nullable as.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847112676")) {
            iSurgeon.surgeon$dispatch("-1847112676", new Object[]{this, cVar});
        } else {
            this.pageView = cVar;
        }
    }

    public final void setWebView(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565163840")) {
            iSurgeon.surgeon$dispatch("-565163840", new Object[]{this, gVar});
        } else {
            this.webView = gVar;
        }
    }
}
