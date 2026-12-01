package com.aliexpress.adc.bridge.systemwebview.net.interceptor;

import aq.b;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.prefetch.HtmlResourcePrefetchManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ds.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class MainHtmlInterceptor implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = f.b(new a<b>() { // from class: com.aliexpress.adc.bridge.systemwebview.net.interceptor.MainHtmlInterceptor$mNetService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final b m7invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1743332400") ? (b) iSurgeon.surgeon$dispatch("1743332400", new Object[]{this}) : new b();
        }
    });

    @NotNull
    public final kotlin.e b = f.b(new a<aq.a>() { // from class: com.aliexpress.adc.bridge.systemwebview.net.interceptor.MainHtmlInterceptor$mAliNetService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final aq.a m6invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1925106679") ? (aq.a) iSurgeon.surgeon$dispatch("1925106679", new Object[]{this}) : new aq.a();
        }
    });

    @Override // ds.e
    public final void a(@NotNull g gVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128723481")) {
            iSurgeon.surgeon$dispatch("-2128723481", new Object[]{this, gVar, str});
        } else {
            e.a.a(this, gVar, str);
        }
    }

    @Override // ds.e
    @Nullable
    public final as.f b(@NotNull g gVar, @NotNull String str, @NotNull as.e eVar) {
        com.aliexpress.adc.bridge.systemwebview.net.adapter.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938969580")) {
            return (as.f) iSurgeon.surgeon$dispatch("-938969580", new Object[]{this, gVar, str, eVar});
        }
        i.f(gVar, "view");
        i.f(eVar, "request");
        if (!gVar.isUCWeb()) {
            com.aliexpress.adc.bridge.systemwebview.net.adapter.b bVarB = HtmlResourcePrefetchManager.a.b(str);
            k0.g gVarF = gVar.getWebviewMonitorInfo().f();
            if (bVarB == null) {
                String injectJS = gVar.getInjectJS();
                if (injectJS == null) {
                    injectJS = InitSecurityBridge.BLANK_STRING;
                }
                zp.a aVar2 = new zp.a(injectJS, "adc", gVarF);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "362834298")) {
                    aVar = (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon2.surgeon$dispatch("362834298", new Object[]{this, str});
                } else if (er.a.O(str)) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    aVar = InstrumentAPI.support(iSurgeon3, "-938322755") ? (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon3.surgeon$dispatch("-938322755", new Object[]{this}) : (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) this.a.getValue();
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    aVar = InstrumentAPI.support(iSurgeon4, "-702790699") ? (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon4.surgeon$dispatch("-702790699", new Object[]{this}) : (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) this.b.getValue();
                }
                bVarB = aVar.b(str, eVar.getRequestHeaders(), aVar2);
                d.t("interceptRequest from request ".concat(str));
            } else {
                d.t("interceptRequest from cache request ".concat(str));
            }
            try {
                bVarB.d(gVarF);
                as.f fVarC = bVarB.c();
                if (fVarC != null) {
                    return fVarC;
                }
                d.t("interceptRequest not get result");
                return null;
            } catch (Throwable th) {
                Throwable thA = s6.a.a(th);
                if (thA != null) {
                    d.t("system webview  shouldInterceptRequest " + thA);
                }
            }
        }
        return null;
    }
}
