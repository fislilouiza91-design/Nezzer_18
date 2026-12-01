package com.aliexpress.adc.adapter.inject;

import android.net.Uri;
import android.taobao.windvane.extra.uc.WVUCWebView;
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
import fq.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.h;
import rp.j;
import rp.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nRaxPreInjectServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RaxPreInjectServiceImpl.kt\ncom/aliexpress/adc/adapter/inject/RaxPreInjectServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1855#2,2:195\n*S KotlinDebug\n*F\n+ 1 RaxPreInjectServiceImpl.kt\ncom/aliexpress/adc/adapter/inject/RaxPreInjectServiceImpl\n*L\n143#1:195,2\n*E\n"})
public final class RaxPreInjectServiceImpl implements rp.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new kv1.a<j>() { // from class: com.aliexpress.adc.adapter.inject.RaxPreInjectServiceImpl$preInjector$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-906299649") ? (j) iSurgeon.surgeon$dispatch("-906299649", new Object[]{this}) : new j();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        public a(@NotNull Uri uri, @NotNull j jVar) {
            i.f(uri, "uri");
            i.f(jVar, "preInjector");
            this.a = jVar;
            String str = InitSecurityBridge.BLANK_STRING;
            this.b = InitSecurityBridge.BLANK_STRING;
            this.c = InitSecurityBridge.BLANK_STRING;
            String strA = d.a(uri);
            this.b = strA == null ? InitSecurityBridge.BLANK_STRING : strA;
            String strK = er.a.a.k(uri.toString());
            this.c = strK != null ? strK : str;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "535317483")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("535317483", new Object[]{this})).booleanValue();
            }
            if (!TextUtils.isEmpty(this.b)) {
                String str = this.c;
                if (!TextUtils.isEmpty(str) && this.a.b(str) && AdcConfigManager.a.e("enable_UPR_cache", true)) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "964247346") ? (c) iSurgeon.surgeon$dispatch("964247346", new Object[]{this}) : new c(this.b, this.c, AdcManifestProvider.a.e());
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

        public final void a(@NotNull k.a aVar) {
            String strB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215059645")) {
                iSurgeon.surgeon$dispatch("1215059645", new Object[]{this, aVar});
                return;
            }
            i.f(aVar, "result");
            h hVarB = aVar.b();
            rp.g gVar = this.b;
            g gVar2 = this.a;
            if (hVarB == null || !hVarB.f()) {
                gVar.onResult(false);
            } else {
                gVar2.injectJsEarly(hVarB.b());
                gVar.onResult(true);
            }
            h hVarA = aVar.a();
            if (hVarA != null && hVarA.f()) {
                h hVarA2 = aVar.a();
                if (hVarA2 == null || (strB = hVarA2.b()) == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                gVar2.injectJsEarly(strB);
            }
            View webview = gVar2.getWebview();
            h hVarB2 = aVar.b();
            webview.setTag(2131366690, hVarB2 != null ? hVarB2.d() : null);
        }
    }

    @Override // rp.b
    public final void a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208501759")) {
            iSurgeon.surgeon$dispatch("-208501759", new Object[]{this, uri});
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
        if (InstrumentAPI.support(iSurgeon, "226126190")) {
            return (InjectFilterResult) iSurgeon.surgeon$dispatch("226126190", new Object[]{this, view, injectFilterRequest});
        }
        i.f(view, "view");
        if (!(view instanceof WVUCWebView) || ((WVUCWebView) view).getUCExtension() != null) {
            Object tag = view.getTag(2131366692);
            rp.e eVar = tag instanceof rp.e ? (rp.e) tag : null;
            if (eVar != null) {
                List<String> listB = eVar.b();
                if (listB.isEmpty()) {
                    InjectFilterResult injectFilterResult = new InjectFilterResult(false, null, false, null, null, 30, null);
                    injectFilterResult.setMessage("js path is empty");
                    return injectFilterResult;
                }
                InjectFilterResult injectFilterResult2 = new InjectFilterResult(false, null, false, null, null, 30, null);
                if (!injectFilterRequest.isCombo()) {
                    String modulePathAsNotCombo = injectFilterRequest.getModulePathAsNotCombo();
                    if (listB.contains(modulePathAsNotCombo)) {
                        injectFilterResult2.setSuccess(true);
                        return injectFilterResult2;
                    }
                    injectFilterResult2.setAfterInjectUrl(modulePathAsNotCombo);
                    return injectFilterResult2;
                }
                List<String> comboUrls = injectFilterRequest.getComboUrls();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = comboUrls.iterator();
                while (it.hasNext()) {
                    String strC = com.aliexpress.adc.utils.g.c((String) it.next());
                    if (!listB.contains(strC)) {
                        arrayList.add(strC);
                    }
                }
                if (arrayList.isEmpty()) {
                    injectFilterResult2.setCombos(EmptyList.INSTANCE);
                    injectFilterResult2.setSuccess(true);
                    return injectFilterResult2;
                }
                injectFilterResult2.setCombos(arrayList);
                injectFilterResult2.setAfterInjectUrl(com.aliexpress.adc.utils.h.c(injectFilterRequest.getUrl(), arrayList));
                injectFilterResult2.setPartlyHitInject(arrayList.size() < comboUrls.size() && arrayList.size() > 0);
                return injectFilterResult2;
            }
        }
        return null;
    }

    @Override // rp.b
    public final void c(@NotNull Uri uri, @NotNull g gVar, @NotNull rp.g gVar2) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730720934")) {
            iSurgeon.surgeon$dispatch("730720934", new Object[]{this, uri, gVar, gVar2});
            return;
        }
        i.f(uri, "uri");
        a aVar = new a(uri, d());
        if (!aVar.a()) {
            gVar2.onResult(false);
            return;
        }
        c cVarB = aVar.b();
        k.a aVarD = d().d(cVarB);
        String strH = AdcConfigManager.a.h("adc_manifest_rax", "campaign-rax");
        if (!aVarD.g()) {
            h hVarC = aVarD.c();
            StringBuilder sb = new StringBuilder("inject: ");
            sb.append(cVarB.a());
            sb.append(" async, jsServiceValid:");
            sb.append(hVarC != null ? Boolean.valueOf(hVarC.f()) : null);
            com.aliexpress.adc.utils.d.A(sb.toString());
            if (hVarC == null || !hVarC.f()) {
                gVar2.onResult(false);
                return;
            }
            gVar.injectJsEarly(hVarC.b());
            rp.e eVarD = aVarD.d();
            gVar.getWebview().setTag(2131366692, eVarD);
            gVar.getWebview().setTag(2131366693, strH);
            d().e(cVarB, eVarD, new b(gVar, gVar2));
            return;
        }
        com.aliexpress.adc.utils.d.A("inject: " + cVarB.a() + " valid");
        gVar.injectJsEarly(aVarD.f().b());
        h hVarA = aVarD.a();
        if (hVarA != null && hVarA.f()) {
            h hVarA2 = aVarD.a();
            if (hVarA2 == null || (strB = hVarA2.b()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            gVar.injectJsEarly(strB);
        }
        gVar.getWebview().setTag(2131366692, aVarD.d());
        gVar.getWebview().setTag(2131366693, strH);
        gVar2.onResult(true);
    }

    public final j d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1174360041") ? (j) iSurgeon.surgeon$dispatch("-1174360041", new Object[]{this}) : (j) this.a.getValue();
    }

    @Override // rp.b
    public final int getCacheSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1954304159") ? ((Integer) iSurgeon.surgeon$dispatch("-1954304159", new Object[]{this})).intValue() : d().c();
    }
}
