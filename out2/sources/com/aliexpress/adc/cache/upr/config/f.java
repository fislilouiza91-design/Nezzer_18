package com.aliexpress.adc.cache.upr.config;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.UprConfig;
import com.aliexpress.adc.cache.upr.pojo.UprRemoteConfig;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.q;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final gq.a a;

    @NotNull
    public final fq.a b;

    @NotNull
    public final a c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final wr.b a = dq.a.a("upr_group", "sp");

        @NotNull
        public final ConcurrentHashMap<String, UprRemoteConfig> b = new ConcurrentHashMap<>();

        public final boolean a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1402680099")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1402680099", new Object[]{this, "adc_upr_config", str})).booleanValue();
            }
            UprRemoteConfig uprRemoteConfig = this.b.get("adc_upr_config");
            return uprRemoteConfig != null && i.a(uprRemoteConfig.getDownloadUrl(), str) && uprRemoteConfig.getDownloaded() && uprRemoteConfig.getData() != null;
        }

        @Nullable
        public final String b() {
            UprRemoteConfig uprRemoteConfig;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "155459941")) {
                return (String) iSurgeon.surgeon$dispatch("155459941", new Object[]{this, "adc_upr_config"});
            }
            synchronized (this) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-572461223")) {
                    uprRemoteConfig = (UprRemoteConfig) iSurgeon2.surgeon$dispatch("-572461223", new Object[]{this, "adc_upr_config"});
                } else {
                    l.b bVarF = new l.b().h("upr").f("getRemoteConfig");
                    if (this.b.containsKey("adc_upr_config")) {
                        if (bVarF != null) {
                            bVarF.d();
                        }
                        uprRemoteConfig = this.b.get("adc_upr_config");
                    } else {
                        String str = this.a.read("adc_upr_config");
                        if (bVarF != null) {
                            bVarF.g("getData");
                        }
                        if (str != null) {
                            try {
                                UprRemoteConfig uprRemoteConfig2 = UprRemoteConfig.INSTANCE.parserJSon(str);
                                if (bVarF != null) {
                                    bVarF.g("parser");
                                }
                                this.b.put("adc_upr_config", uprRemoteConfig2);
                                if (bVarF != null) {
                                    bVarF.d();
                                }
                                uprRemoteConfig = uprRemoteConfig2;
                            } catch (Throwable th) {
                                Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(g.a(th)));
                                if (th2 != null) {
                                    com.aliexpress.service.utils.l.c("UprConfigCacheV3", String.valueOf(th2), new Object[0]);
                                }
                                uprRemoteConfig = null;
                            }
                        } else {
                            uprRemoteConfig = null;
                        }
                    }
                }
            }
            if (uprRemoteConfig == null) {
                return null;
            }
            if (uprRemoteConfig.getDownloaded()) {
                return uprRemoteConfig.getData();
            }
            String strH = or.c.h(6, uprRemoteConfig.getDownloadUrl(), null);
            com.aliexpress.adc.utils.d.w("loadConfigData thread, " + uprRemoteConfig.getDownloadUrl());
            if (strH == null || TextUtils.isEmpty(strH)) {
                return null;
            }
            uprRemoteConfig.setDownloaded(true);
            uprRemoteConfig.setData(strH);
            d(uprRemoteConfig, true);
            return strH;
        }

        @Nullable
        public final String c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1612923493")) {
                return (String) iSurgeon.surgeon$dispatch("-1612923493", new Object[]{this, "adc_upr_config", str});
            }
            UprRemoteConfig uprRemoteConfig = this.b.get("adc_upr_config");
            if (uprRemoteConfig != null && uprRemoteConfig.getDownloaded() && i.a(uprRemoteConfig.getDownloadUrl(), str)) {
                return uprRemoteConfig.getData();
            }
            return null;
        }

        public final synchronized void d(UprRemoteConfig uprRemoteConfig, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1748548620")) {
                iSurgeon.surgeon$dispatch("1748548620", new Object[]{this, "adc_upr_config", uprRemoteConfig, Boolean.valueOf(z)});
                return;
            }
            UprRemoteConfig uprRemoteConfig2 = this.b.get("adc_upr_config");
            if (z && uprRemoteConfig2 != null && uprRemoteConfig2.getDownloaded() && !TextUtils.isEmpty(uprRemoteConfig2.getData())) {
                com.aliexpress.adc.utils.d.w("upr not save config, adc_upr_config");
                return;
            }
            this.b.put("adc_upr_config", uprRemoteConfig);
            wr.b bVar = this.a;
            String jSONString = JSON.toJSONString(uprRemoteConfig);
            i.e(jSONString, "toJSONString(config)");
            bVar.a("adc_upr_config", jSONString);
        }

        public final synchronized void e(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1253672049")) {
                iSurgeon.surgeon$dispatch("-1253672049", new Object[]{this, "adc_upr_config", str});
                return;
            }
            UprRemoteConfig uprRemoteConfig = this.b.get("adc_upr_config");
            if (uprRemoteConfig != null) {
                if (!str.equals(uprRemoteConfig.getDownloadUrl())) {
                    uprRemoteConfig.setDownloadUrl(str);
                    uprRemoteConfig.setDownloaded(false);
                }
                uprRemoteConfig.setData(null);
            } else {
                uprRemoteConfig = new UprRemoteConfig(str, false, null);
            }
            String strH = or.c.h(6, str, null);
            if (strH != null && !TextUtils.isEmpty(strH)) {
                uprRemoteConfig.setDownloaded(true);
                uprRemoteConfig.setData(strH);
            }
            d(uprRemoteConfig, false);
        }
    }

    public f(@NotNull gq.a aVar) {
        i.f(aVar, "uprDownloader");
        this.a = aVar;
        this.b = new fq.a();
        this.c = new a();
    }

    public static void a(f fVar, String str) {
        l.b bVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863535290")) {
            iSurgeon.surgeon$dispatch("-863535290", new Object[]{fVar, str});
            return;
        }
        i.f(fVar, "this$0");
        l.b bVarF = new l.b().h("upr updateUpr").f("UprConfigFetcher");
        a aVar = fVar.c;
        aVar.e(str);
        if (bVarF != null) {
            bVarF.g("updateAndDownloadConfig");
        }
        String strC = aVar.c(str);
        if (strC == null) {
            return;
        }
        if (bVarF != null) {
            bVarF.g("getConfigData");
        }
        fq.a aVar2 = fVar.b;
        aVar2.d(strC);
        if (bVarF != null) {
            bVarF.g("updateUprConfig");
        }
        fVar.a.h(aVar2.a(), bVarF);
        if (bVarF == null || (bVarG = bVarF.g("updateUprResourceCache")) == null) {
            return;
        }
        bVarG.d();
    }

    public static void b(f fVar, String str, Map map) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707199921")) {
            iSurgeon.surgeon$dispatch("707199921", new Object[]{fVar, str, map});
            return;
        }
        i.f(fVar, "this$0");
        if (map != null) {
            try {
                str2 = (String) map.get("ruleIndexUrl");
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        } else {
            str2 = null;
        }
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1736304569")) {
                iSurgeon2.surgeon$dispatch("1736304569", new Object[]{fVar, str2});
            } else if (fVar.c.a(str2)) {
                com.aliexpress.adc.utils.d.w("updateUpr, no need update ".concat(str2));
            } else {
                TaskUtil.h(new e(fVar, str2, 0), "upr-update");
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }

    @Nullable
    public final UprConfig c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1353378698") ? (UprConfig) iSurgeon.surgeon$dispatch("1353378698", new Object[]{this}) : this.b.a();
    }

    public final void d() {
        l.b bVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539770557")) {
            iSurgeon.surgeon$dispatch("1539770557", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-600494507")) {
            iSurgeon2.surgeon$dispatch("-600494507", new Object[]{this});
        } else {
            l.b bVarF = new l.b().h("upr").f("UprConfigFetcher");
            String strB = this.c.b();
            if (strB != null) {
                if (bVarF != null) {
                    bVarF.g("getData cache");
                }
                fq.a aVar = this.b;
                aVar.d(strB);
                if (bVarF != null) {
                    bVarF.g("updateUprConfig");
                }
                this.a.h(aVar.a(), bVarF);
                if (bVarF != null && (bVarG = bVarF.g("updateUprResourceCache")) != null) {
                    bVarG.d();
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1622927070")) {
            iSurgeon3.surgeon$dispatch("-1622927070", new Object[]{this});
        } else {
            q.a.b("gcp_adc_page_upr_config", new zg0.c() { // from class: com.aliexpress.adc.cache.upr.config.d
                public final void onConfigUpdate(String str, Map map) {
                    f.b(this.a, str, map);
                }
            });
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118376977")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-118376977", new Object[]{this})).booleanValue();
        }
        return this.b.a() != null;
    }
}
