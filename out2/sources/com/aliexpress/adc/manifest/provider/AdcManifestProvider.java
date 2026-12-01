package com.aliexpress.adc.manifest.provider;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.JSServiceConfig;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.manifest.provider.assets.AssetsBizManifestProvider;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcManifestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/AdcManifestProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1855#2,2:117\n1855#2,2:119\n1855#2,2:121\n1855#2,2:123\n*S KotlinDebug\n*F\n+ 1 AdcManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/AdcManifestProvider\n*L\n72#1:117,2\n87#1:119,2\n96#1:121,2\n33#1:123,2\n*E\n"})
public final class AdcManifestProvider implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AdcManifestProvider a = new AdcManifestProvider();

    @NotNull
    public static final e b = f.b(new kv1.a<List<? extends b>>() { // from class: com.aliexpress.adc.manifest.provider.AdcManifestProvider$providers$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<b> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1085393164")) {
                return (List) iSurgeon.surgeon$dispatch("1085393164", new Object[]{this});
            }
            AssetsBizManifestProvider assetsBizManifestProvider = new AssetsBizManifestProvider();
            a aVar = new a();
            c cVar = new c();
            d dVar = new d();
            dVar.c = InitSecurityBridge.BLANK_STRING;
            return r.g(new b[]{assetsBizManifestProvider, aVar, cVar, dVar});
        }
    });

    public static final class a implements com.aliexpress.adc.cache.upr.config.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ nq.a a;

        public a(nq.a aVar) {
            this.a = aVar;
        }

        @Override // com.aliexpress.adc.cache.upr.config.a
        @Nullable
        public final JSServiceConfig a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "215779898")) {
                return (JSServiceConfig) iSurgeon.surgeon$dispatch("215779898", new Object[]{this, str});
            }
            i.f(str, "manifestKey");
            nq.a aVar = this.a;
            if (aVar != null) {
                return aVar.a(str);
            }
            return null;
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084473763")) {
            iSurgeon.surgeon$dispatch("1084473763", new Object[0]);
            return;
        }
        for (b bVar : a.g()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            bVar.init();
            com.aliexpress.adc.utils.d.z("[manifest] " + bVar.getClass().getSimpleName() + " init cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final boolean a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463929972")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("463929972", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (AdcConfigManager.a.e("adc_enable_manifest_preset", true)) {
            Iterator<T> it = g().iterator();
            while (it.hasNext()) {
                if (((b) it.next()).a(uri)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final nq.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203189270")) {
            return (nq.a) iSurgeon.surgeon$dispatch("203189270", new Object[]{this});
        }
        Iterator<T> it = g().iterator();
        while (it.hasNext()) {
            nq.a aVarB = ((b) it.next()).b();
            if (aVarB != null) {
                return aVarB;
            }
        }
        return null;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257443334")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("257443334", new Object[]{this, str});
        }
        i.f(str, "key");
        if (!AdcConfigManager.a.e("adc_enable_manifest_preset", true)) {
            return null;
        }
        synchronized (this) {
            Iterator<T> it = a.g().iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectC = ((b) it.next()).c(str);
                if (jSONObjectC != null) {
                    return jSONObjectC;
                }
            }
            l lVar = l.a;
            return null;
        }
    }

    @NotNull
    public final com.aliexpress.adc.cache.upr.config.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "156563167") ? (com.aliexpress.adc.cache.upr.config.a) iSurgeon.surgeon$dispatch("156563167", new Object[]{this}) : new a(b());
    }

    @Nullable
    public final ManifestModel f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334607189")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("-334607189", new Object[]{this, str});
        }
        i.f(str, "manifestUrl");
        if (str.length() == 0) {
            return null;
        }
        ManifestModel manifestModel = new ManifestModel();
        ArrayList arrayListI = r.i(new String[]{"//assets.alicdn.com/.*", "//g.alicdn.com/.*", "//assets.aliexpress-media.com/.*"});
        String strH = AdcConfigManager.a.h("offline_resources_host", InitSecurityBridge.BLANK_STRING);
        if (strH.length() > 0) {
            arrayListI.add(strH);
        }
        manifestModel.offlineResources.addAll(arrayListI);
        PageModel pageModel = new PageModel();
        pageModel.url = str;
        pageModel.path = str;
        pageModel.enablePullRefresh = Boolean.TRUE;
        pageModel.manifestPreset = true;
        manifestModel.pages.add(pageModel);
        return manifestModel;
    }

    public final List<b> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "263629172") ? (List) iSurgeon.surgeon$dispatch("263629172", new Object[]{this}) : (List) b.getValue();
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242341583")) {
            iSurgeon.surgeon$dispatch("1242341583", new Object[]{this});
        } else {
            TaskUtil.a.g(new com.aliexpress.sky.user.ui.c(1), "manifest_init");
        }
    }
}
