package qa;

import android.util.Log;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShadingDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.UTPageHitHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nShadingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadingTask.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/shadow/ShadingTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,199:1\n766#2:200\n857#2,2:201\n23#3,5:203\n*S KotlinDebug\n*F\n+ 1 ShadingTask.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/shadow/ShadingTask\n*L\n180#1:200\n180#1:201,2\n195#1:203,5\n*E\n"})
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f15430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ra.a f15431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Map<String, String> f15435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ea.a f15436g;

    public b(@NotNull Map map, @NotNull ra.a aVar) {
        i.f(map, "requestParams");
        this.f15430a = map;
        this.f15431b = aVar;
        this.f15436g = new ea.a();
    }

    public final void a(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993237506")) {
            iSurgeon.surgeon$dispatch("-1993237506", new Object[]{this, map});
            return;
        }
        if (map.isEmpty()) {
            return;
        }
        try {
            List listG = r.g(new String[]{"osf", "sversion"});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (!map.containsKey((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("missingParams", JSON.toJSONString(arrayList));
            map2.put("appId", "31908");
            map2.put("requestParams", JSON.toJSONString(map));
            sb.a.C0186a.b(20002, 10, null, null, map2);
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void b(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075292794")) {
            iSurgeon.surgeon$dispatch("-2075292794", new Object[]{this, map});
        } else {
            this.f15435f = map;
        }
    }

    public final void c(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823961285")) {
            iSurgeon.surgeon$dispatch("1823961285", new Object[]{this, jSONObject, str, jSONObject2});
            return;
        }
        if (jSONObject != null) {
            try {
                if (za.a.f17434a.g()) {
                    HashMap map = new HashMap();
                    String string3 = jSONObject.getString("code");
                    if (string3 == null || !string3.equals("200")) {
                        map.put("requestStatus", "fail");
                        String string4 = jSONObject.getString("msg");
                        i.e(string4, "headObj.getString(\"msg\")");
                        map.put("msg", string4);
                    } else {
                        map.put("requestStatus", "success");
                    }
                    map.put("startRequest", String.valueOf(this.f15432c));
                    map.put("endRequest", String.valueOf(System.currentTimeMillis()));
                    map.put("startRealRequest", String.valueOf(this.f15433d));
                    map.put("endRealRequest", String.valueOf(this.f15434e));
                    map.put("requestTime", String.valueOf(this.f15434e - this.f15433d));
                    if (str == null) {
                        str = "default";
                    }
                    map.put("osf", str);
                    String str2 = this.f15430a.get("appId");
                    if (str2 == null) {
                        str2 = "31908";
                    }
                    map.put("appid", str2);
                    if (jSONObject2 != null && (string2 = jSONObject2.getString("pvid")) != null) {
                    }
                    if (jSONObject2 != null && (string = jSONObject2.getString("tpp_trace")) != null) {
                    }
                    String strC = ne.a.c(com.aidc.immortal.a.f6247a);
                    i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
                    map.put("deviceId", strC);
                    String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
                    if (currentPageName == null) {
                        currentPageName = CodeInputView.EMPTY_TEXT;
                    }
                    ke.i.t(currentPageName, "Search_Active_Request_Track", map);
                    Result.constructor-impl(l.a);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        Map<String, String> map = this.f15430a;
        ra.a aVar = this.f15431b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225255084")) {
            iSurgeon.surgeon$dispatch("1225255084", new Object[]{this});
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f15432c = jCurrentTimeMillis;
            this.f15433d = jCurrentTimeMillis;
            a(map);
            JSONObject jSONObjectB = new a().b(map, this.f15436g, null);
            this.f15434e = System.currentTimeMillis();
            JSONObject jSONObject = jSONObjectB.getJSONObject("head");
            JSONObject jSONObject2 = jSONObjectB.getJSONObject("body");
            if (jSONObject == null || (string = jSONObject.getString("code")) == null || !string.equals("200")) {
                Map<String, String> map2 = this.f15435f;
                c(jSONObject, null, map2 != null ? map2.get("osf") : null);
            } else {
                Map<String, String> map3 = this.f15435f;
                c(jSONObject, jSONObject2, map3 != null ? map3.get("osf") : null);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jSONObject2 != null) {
                JSONArray jSONArray = jSONObject2.getJSONArray("result");
                if (jSONArray != null && jSONArray.size() != 0) {
                    if (jSONArray.isEmpty()) {
                        aVar.c(null);
                        return;
                    }
                    Object obj = jSONArray.get(0);
                    JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject3 != null) {
                        ShadingDTO shadingDTO = (ShadingDTO) JSON.toJavaObject(jSONObject3, ShadingDTO.class);
                        String appLanguage = tg0.i.e().getAppLanguage();
                        i.e(appLanguage, "language");
                        oa.e eVar = new oa.e(appLanguage, jSONObject3, shadingDTO);
                        oa.c.a().g(eVar);
                        aVar.d(eVar);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                        JSONObject jSONObject4 = jSONObjectB.getJSONObject("networkPerformance");
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "731782693")) {
                            iSurgeon2.surgeon$dispatch("731782693", new Object[]{this, Long.valueOf(jCurrentTimeMillis3), jSONObject4});
                        } else if (jSONObject4 != null) {
                            jSONObject4.put("mtopJsonParseTime", Long.valueOf(jCurrentTimeMillis3));
                        }
                        JSONObject jSONObject5 = jSONObjectB.getJSONObject("networkPerformance");
                        if (jSONObject5 != null) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1548431747")) {
                                iSurgeon3.surgeon$dispatch("1548431747", new Object[]{this, jSONObject5});
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                aVar.c(null);
            }
        } catch (Exception unused) {
            aVar.c(null);
        }
    }
}
