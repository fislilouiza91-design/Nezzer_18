package com.aliexpress.adc.manifest.provider;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.cache.upr.pojo.JSServiceConfig;
import com.aliexpress.adc.utils.l;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.q;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @NotNull
    public final eq.a b;

    @SourceDebugExtension({"SMAP\nMultiSolutionManifestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiSolutionManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/MultiSolutionManifestProvider$JSServiceConfigHolder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,107:1\n215#2,2:108\n*S KotlinDebug\n*F\n+ 1 MultiSolutionManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/MultiSolutionManifestProvider$JSServiceConfigHolder\n*L\n64#1:108,2\n*E\n"})
    public static final class a implements nq.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ConcurrentHashMap<String, JSServiceConfig> a = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: com.aliexpress.adc.manifest.provider.c$a$a, reason: collision with other inner class name */
        public static final class C0020a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ JSServiceConfig a;

            public C0020a(JSServiceConfig jSServiceConfig) {
                this.a = jSServiceConfig;
            }

            public final void a(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-662744012")) {
                    iSurgeon.surgeon$dispatch("-662744012", new Object[]{this, str});
                } else {
                    i.f(str, "content");
                    this.a.setJsContent(str);
                }
            }
        }

        @Override // nq.a
        @Nullable
        public final JSServiceConfig a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "789686776")) {
                return (JSServiceConfig) iSurgeon.surgeon$dispatch("789686776", new Object[]{this, str});
            }
            i.f(str, "manifestKey");
            JSServiceConfig jSServiceConfig = this.a.get(str);
            com.aliexpress.adc.utils.d.w("fetchJSServiceConfig:: " + jSServiceConfig);
            return jSServiceConfig;
        }

        public final void b(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2007117584")) {
                iSurgeon.surgeon$dispatch("-2007117584", new Object[]{this, jSONObject});
                return;
            }
            l.b bVarF = new l.b().f("MultiSolutionManifestProvider");
            HashSet<String> hashSet = new HashSet<>();
            for (Map.Entry entry : jSONObject.entrySet()) {
                if (!(entry.getValue() instanceof JSONObject)) {
                    return;
                }
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                i.d(value, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject2 = ((JSONObject) value).getJSONObject("jsService");
                if (jSONObject2 != null) {
                    if (bVarF != null) {
                        bVarF.g("parse");
                    }
                    JSServiceConfig fromJSONObject = JSServiceConfig.INSTANCE.parseFromJSONObject(jSONObject2);
                    if (bVarF != null) {
                        bVarF.g("end");
                    }
                    if (fromJSONObject != null) {
                        ConcurrentHashMap<String, JSServiceConfig> concurrentHashMap = this.a;
                        i.e(str, "manifestKey");
                        concurrentHashMap.put(str, fromJSONObject);
                        String url = fromJSONObject.getUrl();
                        if (url != null && url.length() != 0) {
                            UprManager.a.e(url, new C0020a(fromJSONObject));
                        }
                        List<String> paths = fromJSONObject.getPaths();
                        if (paths != null && !paths.isEmpty()) {
                            hashSet.addAll(paths);
                        }
                    }
                }
            }
            UprManager.a.d(hashSet);
            if (bVarF != null) {
                bVarF.g("addDownloadTask");
            }
            if (bVarF != null) {
                bVarF.d();
            }
        }
    }

    public c() {
        a aVar = new a();
        this.a = aVar;
        this.b = new eq.a("gcp_adc_manifest_preset", q.b("ruleIndexUrlV2"), aVar);
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final boolean a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313701438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1313701438", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        JSONObject jSONObjectC = this.b.c("ruleIndexUrlV2");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "-1625035847") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1625035847", new Object[]{this, uri, jSONObjectC})).booleanValue() : b.a.a(this, uri, jSONObjectC);
        com.aliexpress.adc.utils.d.w("hasPageHtml:: " + zBooleanValue);
        return zBooleanValue;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final nq.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723079908") ? (nq.a) iSurgeon.surgeon$dispatch("723079908", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115492564")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2115492564", new Object[]{this, str});
        }
        i.f(str, "key");
        JSONObject jSONObjectC = this.b.c("ruleIndexUrlV2");
        Object obj = jSONObjectC != null ? jSONObjectC.get(str) : null;
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        return null;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330017309")) {
            iSurgeon.surgeon$dispatch("330017309", new Object[]{this});
        } else {
            b.a.c(this);
            this.b.d();
        }
    }
}
