package com.aliexpress.adc.cache.upr.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.JSServiceConfig;
import com.aliexpress.adc.cache.upr.pojo.JSServiceResult;
import com.aliexpress.adc.cache.upr.pojo.PageCSSConfig;
import com.aliexpress.adc.cache.upr.pojo.PageConfigResult;
import com.aliexpress.adc.cache.upr.pojo.UprConfig;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class UprPageInfoFetcherV2 implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final gq.a a;

    @NotNull
    public final kotlin.e b;

    public UprPageInfoFetcherV2(@NotNull gq.a aVar) {
        i.f(aVar, "uprDownloadManager");
        this.a = aVar;
        this.b = kotlin.f.b(new kv1.a<f>() { // from class: com.aliexpress.adc.cache.upr.config.UprPageInfoFetcherV2$configFetcher$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final f m13invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "990494126") ? (f) iSurgeon.surgeon$dispatch("990494126", new Object[]{this}) : new f(this.this$0.a);
            }
        });
    }

    @Override // com.aliexpress.adc.cache.upr.config.b
    @Nullable
    public final PageConfigResult a(@NotNull c cVar, @NotNull List<String> list, @NotNull List<String> list2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11073372")) {
            return (PageConfigResult) iSurgeon.surgeon$dispatch("-11073372", new Object[]{this, cVar, list, list2, Boolean.valueOf(z)});
        }
        i.f(cVar, "requestPage");
        i.f(list, "jsModulePaths");
        i.f(list2, "jsModuleNames");
        if (d().e()) {
            UprConfig uprConfigC = d().c();
            PageConfigResult pageModulesByPageId = uprConfigC != null ? uprConfigC.getPageModulesByPageId(cVar.d(), list, list2, z) : null;
            if (pageModulesByPageId != null) {
                return pageModulesByPageId;
            }
        }
        return null;
    }

    @Override // com.aliexpress.adc.cache.upr.config.b
    @Nullable
    public final JSServiceResult b(@NotNull c cVar) {
        a aVarB;
        JSServiceConfig jSServiceConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958018378")) {
            return (JSServiceResult) iSurgeon.surgeon$dispatch("1958018378", new Object[]{this, cVar});
        }
        i.f(cVar, "requestPage");
        if (!d().e() || (aVarB = cVar.b()) == null || (jSServiceConfigA = aVarB.a(cVar.c())) == null) {
            return null;
        }
        return jSServiceConfigA.getJSService();
    }

    @Override // com.aliexpress.adc.cache.upr.config.b
    @Nullable
    public final PageCSSConfig c(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145973799")) {
            return (PageCSSConfig) iSurgeon.surgeon$dispatch("1145973799", new Object[]{this, cVar});
        }
        i.f(cVar, "requestPage");
        if (!d().e()) {
            return null;
        }
        String strD = cVar.d();
        UprConfig uprConfigC = d().c();
        if (uprConfigC != null) {
            return uprConfigC.getPageCssConfig(strD);
        }
        return null;
    }

    public final f d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2055644886") ? (f) iSurgeon.surgeon$dispatch("2055644886", new Object[]{this}) : (f) this.b.getValue();
    }

    @Override // com.aliexpress.adc.cache.upr.config.b
    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403138745")) {
            iSurgeon.surgeon$dispatch("403138745", new Object[]{this});
        } else {
            d().d();
        }
    }
}
