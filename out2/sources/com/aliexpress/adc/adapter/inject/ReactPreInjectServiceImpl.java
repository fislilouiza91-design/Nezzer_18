package com.aliexpress.adc.adapter.inject;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterRequest;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterResult;
import com.aliexpress.adc.cache.upr.config.c;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.provider.AdcManifestProvider;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.h;
import sp.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ReactPreInjectServiceImpl implements rp.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new kv1.a<d>() { // from class: com.aliexpress.adc.adapter.inject.ReactPreInjectServiceImpl$preInjector$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1296416753") ? (d) iSurgeon.surgeon$dispatch("1296416753", new Object[]{this}) : new d();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Uri a;

        @NotNull
        public final d b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        public a(@NotNull Uri uri, @NotNull d dVar) {
            i.f(uri, "uri");
            i.f(dVar, "preInjector");
            this.a = uri;
            this.b = dVar;
            String str = InitSecurityBridge.BLANK_STRING;
            this.c = InitSecurityBridge.BLANK_STRING;
            this.d = InitSecurityBridge.BLANK_STRING;
            String strA = fq.d.a(uri);
            this.c = strA == null ? InitSecurityBridge.BLANK_STRING : strA;
            String strK = er.a.a.k(uri.toString());
            this.d = strK != null ? strK : str;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-266268651")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-266268651", new Object[]{this})).booleanValue();
            }
            if (!TextUtils.isEmpty(this.c) && !TextUtils.isEmpty(this.d) && this.b.b() && AdcConfigManager.a.e("enable_react_preload", true)) {
                er.a aVar = er.a.a;
                Uri uri = this.a;
                if (!aVar.b(uri) && aVar.s(uri.toString())) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1229339720") ? (c) iSurgeon.surgeon$dispatch("1229339720", new Object[]{this}) : new c(this.c, this.d, AdcManifestProvider.a.e());
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ g a;
        public final /* synthetic */ rp.g b;

        public b(g gVar, rp.g gVar2) {
            this.a = gVar;
            this.b = gVar2;
        }

        public final void a(@NotNull sp.e.a aVar) {
            String strB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1643372349")) {
                iSurgeon.surgeon$dispatch("-1643372349", new Object[]{this, aVar});
                return;
            }
            i.f(aVar, "result");
            h hVarC = aVar.c();
            rp.g gVar = this.b;
            g gVar2 = this.a;
            if (hVarC == null || !hVarC.f()) {
                gVar.onResult(false);
            } else {
                gVar2.injectJsEarly(hVarC.b());
                gVar2.getWebview().setTag(2131366691, aVar.b());
                gVar.onResult(true);
            }
            h hVarA = aVar.a();
            if (hVarA == null || !hVarA.f()) {
                return;
            }
            h hVarA2 = aVar.a();
            if (hVarA2 == null || (strB = hVarA2.b()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            gVar2.injectJsEarly(strB);
        }
    }

    @Override // rp.b
    public final void a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463999701")) {
            iSurgeon.surgeon$dispatch("-463999701", new Object[]{this, uri});
            return;
        }
        i.f(uri, "uri");
        a aVar = new a(uri, d());
        if (aVar.a()) {
            d().f(aVar);
        }
    }

    @Override // rp.b
    @Nullable
    public final InjectFilterResult b(@NotNull View view, @NotNull InjectFilterRequest injectFilterRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1326937368") ? (InjectFilterResult) iSurgeon.surgeon$dispatch("1326937368", new Object[]{this, view, injectFilterRequest}) : rp.b.a.a(this, view, injectFilterRequest);
    }

    @Override // rp.b
    public final void c(@NotNull Uri uri, @NotNull g gVar, @NotNull rp.g gVar2) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429907012")) {
            iSurgeon.surgeon$dispatch("-429907012", new Object[]{this, uri, gVar, gVar2});
            return;
        }
        i.f(uri, "uri");
        a aVar = new a(uri, d());
        if (!aVar.a()) {
            gVar2.onResult(false);
            return;
        }
        c cVarB = aVar.b();
        sp.e.a aVarD = d().d(cVarB);
        String strH = AdcConfigManager.a.h("adc_manifest_react", "campaign-react");
        if (!aVarD.h()) {
            h hVarD = aVarD.d();
            StringBuilder sb = new StringBuilder("inject: ");
            sb.append(cVarB.a());
            sb.append(" async, jsServiceValid:");
            sb.append(hVarD != null ? Boolean.valueOf(hVarD.f()) : null);
            com.aliexpress.adc.utils.d.A(sb.toString());
            if (hVarD == null || !hVarD.f()) {
                gVar2.onResult(false);
                return;
            }
            gVar.injectJsEarly(hVarD.b());
            rp.e eVarE = aVarD.e();
            gVar.getWebview().setTag(2131366693, strH);
            d().e(cVarB, eVarE, new b(gVar, gVar2));
            return;
        }
        com.aliexpress.adc.utils.d.A("inject: " + cVarB.a() + " valid");
        gVar.injectJsEarly(aVarD.g().b());
        h hVarA = aVarD.a();
        if (hVarA != null && hVarA.f()) {
            h hVarA2 = aVarD.a();
            if (hVarA2 == null || (strB = hVarA2.b()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            gVar.injectJsEarly(strB);
        }
        gVar.getWebview().setTag(2131366693, strH);
        gVar.getWebview().setTag(2131366691, aVarD.b());
        gVar2.onResult(true);
    }

    public final d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102930295") ? (d) iSurgeon.surgeon$dispatch("-102930295", new Object[]{this}) : (d) this.a.getValue();
    }

    @Override // rp.b
    public final int getCacheSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260966283") ? ((Integer) iSurgeon.surgeon$dispatch("260966283", new Object[]{this})).intValue() : d().c();
    }
}
