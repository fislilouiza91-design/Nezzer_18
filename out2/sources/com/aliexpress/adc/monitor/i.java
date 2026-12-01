package com.aliexpress.adc.monitor;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nStabilityMonitorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StabilityMonitorManager.kt\ncom/aliexpress/adc/monitor/StabilityMonitorManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n215#2,2:336\n215#2,2:339\n1#3:338\n*S KotlinDebug\n*F\n+ 1 StabilityMonitorManager.kt\ncom/aliexpress/adc/monitor/StabilityMonitorManager\n*L\n77#1:336,2\n311#1:339,2\n*E\n"})
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    public static final class a extends com.aliexpress.adc.monitor.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;
        public final /* synthetic */ Throwable c;

        public a(String str, Throwable th) {
            this.b = str;
            this.c = th;
        }

        @Override // com.aliexpress.adc.monitor.b
        public final void a() {
            String message;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-412810624")) {
                iSurgeon.surgeon$dispatch("-412810624", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.b;
            linkedHashMap.put("pos", str);
            Throwable th = this.c;
            if (th == null || (message = th.getMessage()) == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put("msg", message);
            ke.i.v("AdcError", "container_pha", linkedHashMap);
            StringBuilder sb = new StringBuilder("==================");
            sb.append(str);
            sb.append("==================, ");
            sb.append(th != null ? th.getMessage() : null);
            com.aliexpress.adc.utils.d.l(sb.toString());
        }
    }

    public static final class b extends com.aliexpress.adc.monitor.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        public b(String str, String str2, String str3, String str4, String str5) {
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
        }

        @Override // com.aliexpress.adc.monitor.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1321602549")) {
                iSurgeon.surgeon$dispatch("-1321602549", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("adcPageId", this.b);
            linkedHashMap.put("snpCacheTraceId", this.c);
            linkedHashMap.put("snpCurrentTraceId", this.d);
            linkedHashMap.put("snpCacheChunkVersion", this.e);
            linkedHashMap.put("snpCurrentChunkVersion", this.f);
            ke.i.v("AdcFirstChunkNotMatch", "container_pha", linkedHashMap);
            if (com.aliexpress.adc.utils.j.a.f()) {
                com.aliexpress.adc.utils.d.e("reportSnapShotCacheNotMatch: " + JSON.toJSONString(linkedHashMap));
            }
        }
    }

    public static final class c extends com.aliexpress.adc.monitor.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public c(String str, String str2, String str3) {
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // com.aliexpress.adc.monitor.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1215712937")) {
                iSurgeon.surgeon$dispatch("-1215712937", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.b;
            linkedHashMap.put("msg", str);
            String str2 = this.c;
            linkedHashMap.put("code", str2);
            linkedHashMap.put(DialogData.ActionBtn.ACTION_URL, this.d);
            ke.i.v("AdcWebviewCreateError", "container_pha", linkedHashMap);
            com.aliexpress.adc.utils.d.l("==================webview create error ===== code: " + str2 + ", msg: " + str);
        }
    }

    public static final class d extends com.aliexpress.adc.monitor.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject b;

        public d(JSONObject jSONObject) {
            this.b = jSONObject;
        }

        @Override // com.aliexpress.adc.monitor.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-775016243")) {
                iSurgeon.surgeon$dispatch("-775016243", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = this.b;
            String string = jSONObject.getString("adcTTI");
            kotlin.jvm.internal.i.e(string, "performanceData.getString(\"adcTTI\")");
            linkedHashMap.put("adcTTI", string);
            linkedHashMap.put("renderType", g.c.a(jSONObject));
            String string2 = jSONObject.getString("traceId");
            kotlin.jvm.internal.i.e(string2, "performanceData.getString(\"traceId\")");
            linkedHashMap.put("traceId", string2);
            String string3 = jSONObject.getString("manifestUrl");
            kotlin.jvm.internal.i.e(string3, "performanceData.getString(MANIFEST_URL)");
            linkedHashMap.put(DialogData.ActionBtn.ACTION_URL, string3);
            ke.i.v("AdcRebuild", "container_pha", linkedHashMap);
        }
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83560185")) {
            iSurgeon.surgeon$dispatch("-83560185", new Object[]{str});
        } else {
            ke.i.v("ADCOnRenderProcessGone", "container_pha", h0.b(new Pair(DialogData.ActionBtn.ACTION_URL, String.valueOf(str))));
        }
    }

    public final void b(@NotNull String str, @Nullable Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791559126")) {
            iSurgeon.surgeon$dispatch("-791559126", new Object[]{this, str, th});
            return;
        }
        kotlin.jvm.internal.i.f(str, "scene");
        if (AdcConfigManager.a.e("enable_report_fatal_error", true)) {
            h.a.a(new a(str, th));
        }
    }

    public final void c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447600728")) {
            iSurgeon.surgeon$dispatch("-1447600728", new Object[]{this, str, str2, str3, str4, str5});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0 || str5 == null || str5.length() == 0) {
            return;
        }
        h.a.a(new b(str, str2, str3, str4, str5));
    }

    public final void d(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808707487")) {
            iSurgeon.surgeon$dispatch("1808707487", new Object[]{this, map});
        } else {
            h.a.a(new j(map));
        }
    }

    public final void e(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827573077")) {
            iSurgeon.surgeon$dispatch("827573077", new Object[]{this, linkedHashMap});
            return;
        }
        StringBuilder sb = new StringBuilder("reportNativeWhiteDetect params:\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sb.append(((String) entry.getKey()) + '=' + ((String) entry.getValue()) + '\n');
        }
        com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "logBuilder.toString()");
        dVar.g(string);
        ke.i.v("AENativeWhiteScreenDetect", "container_native", linkedHashMap);
        if (kotlin.jvm.internal.i.a(linkedHashMap.get("isWhite"), "true")) {
            ke.i.v("AENativeWhiteScreenDetectWhite", "container_native", linkedHashMap);
        }
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266729170")) {
            iSurgeon.surgeon$dispatch("-266729170", new Object[]{this, str, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "msg");
        if (AdcConfigManager.a.e("enable_report_not_hit_webview_create", true)) {
            h.a.a(new c(str2, str, str3));
        }
    }

    public final void g(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21447190")) {
            iSurgeon.surgeon$dispatch("21447190", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                return;
            }
            h.a.a(new d(jSONObject));
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464905015")) {
            iSurgeon.surgeon$dispatch("464905015", new Object[]{this, str});
        } else {
            TaskUtil.j(new com.alibaba.aliexpress.android.search.recommend.core.a(str, 1), "onRenderProcessGone");
        }
    }

    public final void i(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505633324")) {
            iSurgeon.surgeon$dispatch("1505633324", new Object[]{this, map});
            return;
        }
        com.aliexpress.adc.utils.d.a.g("reportWhiteDetect: " + JSON.toJSONString(map));
        ke.i.v("AEWhiteScreenDetect", "AEWhiteScreenDetect", map);
    }

    public final void j(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226339401")) {
            iSurgeon.surgeon$dispatch("226339401", new Object[]{this, map});
        } else {
            ke.i.v("AEWhiteScreenDetectFAILED", "container_adc", map);
        }
    }
}
