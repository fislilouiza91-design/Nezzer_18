package com.alibaba.aliexpress.android.search.activate.net;

import android.util.Log;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.aliexpress.service.task.task.BusinessResult;
import com.ut.mini.UTPageHitHelper;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa.g;
import uu1.l;
import uu1.m;
import uu1.o;
import wt.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nActivateRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivateRepository.kt\ncom/alibaba/aliexpress/android/search/activate/net/ActivateRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,261:1\n766#2:262\n857#2,2:263\n766#2:270\n857#2,2:271\n1855#2,2:273\n23#3,5:265\n*S KotlinDebug\n*F\n+ 1 ActivateRepository.kt\ncom/alibaba/aliexpress/android/search/activate/net/ActivateRepository\n*L\n128#1:262\n128#1:263,2\n187#1:270\n187#1:271,2\n188#1:273,2\n143#1:265,5\n*E\n"})
public final class ActivateRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public HashMap f6807a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f6808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f6809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6812f;

    public ActivateRepository(@Nullable x0 x0Var) {
        this.f6808b = new b(x0Var);
        a aVar = new a();
        aVar.f6813a = null;
        this.f6809c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [hc.f] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.e] */
    public static void a(final ActivateRepository activateRepository, final m mVar) {
        char c10;
        f fVar;
        char c11;
        Map<? extends String, ? extends String> map;
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774555003")) {
            iSurgeon.surgeon$dispatch("1774555003", new Object[]{activateRepository, mVar});
            return;
        }
        i.f(activateRepository, "this$0");
        String strB = activateRepository.f6809c.b();
        if (strB != null && (object = JSON.parseObject(strB)) != null) {
            mVar.onNext(object);
        }
        activateRepository.f6811e = System.currentTimeMillis();
        f fVar2 = new f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-854819906")) {
            fVar = fVar2;
            c10 = 0;
            c11 = 1;
            map = (Map) iSurgeon2.surgeon$dispatch("-854819906", new Object[]{activateRepository});
        } else {
            HashMap map2 = new HashMap();
            HashMap map3 = activateRepository.f6807a;
            String strE = activateRepository.e(map3 != null ? (String) map3.get("osf") : null);
            map2.put("appId", strE);
            HashMap map4 = new HashMap();
            String strFindLocale = Env.findLocale();
            i.e(strFindLocale, "findLocale()");
            map4.put("locale", strFindLocale);
            String strB2 = com.alibaba.aliexpress.painter.util.c.b() == null ? "en" : com.alibaba.aliexpress.painter.util.c.b();
            i.e(strB2, "if (AndroidUtil.getLangu…AndroidUtil.getLanguage()");
            map4.put("language", strB2);
            String strG = tg0.e.q().g();
            i.e(strG, "getInstance().countryCode");
            map4.put("shipToCountry", strG);
            City cityA = tg0.b.c().a();
            String str = cityA == null ? CodeInputView.EMPTY_TEXT : cityA.code;
            i.e(str, "if (city == null) \"\" else city.code");
            map4.put("shipToCity", str);
            map4.put("clientType", "android");
            map4.put("aggrement_version", "1");
            String strC = ne.a.c(com.aidc.immortal.a.f6247a);
            i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            c10 = 0;
            map4.put("utdid", strC);
            String strC2 = ne.a.c(com.aidc.immortal.a.f6247a);
            i.e(strC2, "getWdmDeviceId(ApplicationContext.getContext())");
            map4.put("deviceId", strC2);
            map4.put("appVersion", String.valueOf(wa0.b.b()));
            String strA = xa.e.a();
            i.e(strA, "getSVersion()");
            map4.put("sversion", strA);
            g.a aVar = g.f15443a;
            map4.put("before_page", aVar.e());
            map4.put("querypage", "Page_Search");
            map4.put("isAENSearch", "true");
            try {
                if (j61.a.b().k()) {
                    fVar = fVar2;
                    c11 = 1;
                    try {
                        String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                        map4.put("userMemberSeq", strValueOf);
                        map4.put("userId", strValueOf);
                    } catch (Throwable unused) {
                    }
                } else {
                    fVar = fVar2;
                    c11 = 1;
                }
            } catch (Throwable unused2) {
                fVar = fVar2;
                c11 = 1;
            }
            if (ya.b.d()) {
                map4.put("isAENImageSearch", "true");
            }
            String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
            if (appCurrencyCode != null) {
                map4.put("currency", appCurrencyCode);
            }
            SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
            if (searchDebugUtil.e() && searchDebugUtil.a(strE)) {
                List<ub.b> listB = searchDebugUtil.b();
                ArrayList<ub.b> arrayList = new ArrayList();
                for (Object obj : listB) {
                    ub.b bVar = (ub.b) obj;
                    if (bVar.a().length() > 0 && bVar.b().length() > 0) {
                        arrayList.add(obj);
                    }
                }
                for (ub.b bVar2 : arrayList) {
                    map4.put(bVar2.a(), bVar2.b());
                }
            }
            HashMap map5 = activateRepository.f6807a;
            if (map5 != null) {
                map4.putAll(map5);
            }
            try {
                String jSONString = aVar.d().toJSONString();
                i.e(jSONString, "getActivateTemplateConfig().toJSONString()");
                map4.put("availableNativeMap", jSONString);
            } catch (Exception unused3) {
            }
            String jSONString2 = JSON.toJSONString(map4);
            i.e(jSONString2, "toJSONString(tppParams)");
            map2.put("params", jSONString2);
            map = map2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "80655628")) {
            Object[] objArr = new Object[2];
            objArr[c10] = activateRepository;
            objArr[c11] = map;
            iSurgeon3.surgeon$dispatch("80655628", objArr);
        } else if (map != null && !map.isEmpty()) {
            try {
                List listG = r.g(new String[]{"querypage", "osf", "sversion"});
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listG) {
                    if (!map.containsKey((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    HashMap map6 = new HashMap();
                    map6.put("missingParams", JSON.toJSONString(arrayList2));
                    map6.put("appId", "35141");
                    map6.put("requestParams", JSON.toJSONString(map));
                    sb.a.C0186a.b(20003, 10, null, null, map6);
                }
            } catch (Exception e10) {
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e10.getMessage();
                }
            }
        }
        ?? r6 = fVar;
        r6.rr.f7836a.d().putAll(map);
        hc.f.d().k(r6).h(new b61.b() { // from class: com.alibaba.aliexpress.android.search.activate.net.e
            public final void onBusinessResult(BusinessResult businessResult) {
                ActivateRepository.d(this.f6819a, mVar, businessResult);
            }
        }, true).f().u();
    }

    public static ActivateTppResult b(ActivateRepository$loadData$1 activateRepository$loadData$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632575969")) {
            return (ActivateTppResult) iSurgeon.surgeon$dispatch("632575969", new Object[]{activateRepository$loadData$1, obj});
        }
        i.f(activateRepository$loadData$1, "$tmp0");
        return (ActivateTppResult) activateRepository$loadData$1.invoke(obj);
    }

    public static ActivateTppResult c(ActivateRepository$requestData$2 activateRepository$requestData$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-724276475") ? (ActivateTppResult) iSurgeon.surgeon$dispatch("-724276475", new Object[]{activateRepository$requestData$2, obj}) : (ActivateTppResult) activateRepository$requestData$2.invoke(obj);
    }

    public static void d(ActivateRepository activateRepository, m mVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714338742")) {
            iSurgeon.surgeon$dispatch("-714338742", new Object[]{activateRepository, mVar, businessResult});
            return;
        }
        i.f(activateRepository, "this$0");
        h.a.a();
        activateRepository.f6812f = System.currentTimeMillis();
        if (businessResult == null || !businessResult.isSuccessful() || !(businessResult.getData() instanceof JSONObject)) {
            if (!(businessResult.getData() instanceof Exception)) {
                mVar.tryOnError(new Exception("server down"));
                activateRepository.h(businessResult, null);
                return;
            } else {
                Object data = businessResult.getData();
                i.d(data, "null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
                mVar.tryOnError((Exception) data);
                activateRepository.h(businessResult, null);
                return;
            }
        }
        Object data2 = businessResult.getData();
        i.d(data2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
        mVar.onNext((JSONObject) data2);
        Object data3 = businessResult.getData();
        JSONObject jSONObject = data3 instanceof JSONObject ? (JSONObject) data3 : null;
        if (jSONObject != null) {
            jSONObject.put("fromCache", (Object) "true");
        }
        activateRepository.f6809c.d(JSON.toJSONString(data3));
        mVar.onComplete();
        Object data4 = businessResult.getData();
        activateRepository.h(businessResult, data4 instanceof JSONObject ? (JSONObject) data4 : null);
    }

    public final String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021690204")) {
            return (String) iSurgeon.surgeon$dispatch("-1021690204", new Object[]{this, str});
        }
        return (!za.a.f17434a.s() || i.a(str, "cartDealCombineRecommendLayer")) ? "21144" : "35141";
    }

    @Nullable
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1988425670") ? (Map) iSurgeon.surgeon$dispatch("-1988425670", new Object[]{this}) : this.f6807a;
    }

    @NotNull
    public final l<ActivateTppResult> g() {
        l rVar;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821455830")) {
            return (l) iSurgeon.surgeon$dispatch("-821455830", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1997148097")) {
            rVar = (l) iSurgeon2.surgeon$dispatch("1997148097", new Object[]{this});
        } else {
            this.f6810d = System.currentTimeMillis();
            ObservableSubscribeOn observableSubscribeOnK = new ObservableCreate(new androidx.credentials.playservices.h(this, 1)).k(cv1.a.b);
            final kv1.l<JSONObject, ActivateTppResult> lVar = new kv1.l<JSONObject, ActivateTppResult>() { // from class: com.alibaba.aliexpress.android.search.activate.net.ActivateRepository$requestData$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public final ActivateTppResult invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2127924473")) {
                        return (ActivateTppResult) iSurgeon3.surgeon$dispatch("-2127924473", new Object[]{this, jSONObject});
                    }
                    i.f(jSONObject, "it");
                    ActivateRepository activateRepository = this.this$0;
                    b bVar = activateRepository.f6808b;
                    Map<String, String> mapF = activateRepository.f();
                    String str = mapF != null ? mapF.get("sellerId") : null;
                    Map<String, String> mapF2 = this.this$0.f();
                    return bVar.a(jSONObject, str, mapF2 != null ? mapF2.get("osf") : null);
                }
            };
            rVar = new io.reactivex.internal.operators.observable.r(observableSubscribeOnK, new yu1.h() { // from class: com.alibaba.aliexpress.android.search.activate.net.d
                public final Object apply(Object obj) {
                    switch (i10) {
                        case 0:
                            return ActivateRepository.c((ActivateRepository$requestData$2) lVar, obj);
                        default:
                            return GalaxyPlaceOrderMainViewModel.d1(lVar, obj);
                    }
                }
            });
        }
        o[] oVarArr = {rVar};
        final ActivateRepository$loadData$1 activateRepository$loadData$1 = ActivateRepository$loadData$1.INSTANCE;
        return l.a(oVarArr, new yu1.h() { // from class: com.alibaba.aliexpress.android.search.activate.net.c
            public final Object apply(Object obj) {
                return ActivateRepository.b(activateRepository$loadData$1, obj);
            }
        }).k(cv1.a.a);
    }

    public final void h(BusinessResult businessResult, JSONObject jSONObject) {
        String str;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982592682")) {
            iSurgeon.surgeon$dispatch("-1982592682", new Object[]{this, businessResult, jSONObject});
            return;
        }
        if (businessResult != null) {
            try {
                if (za.a.f17434a.g()) {
                    HashMap map = new HashMap();
                    boolean zIsSuccessful = businessResult.isSuccessful();
                    String str2 = CodeInputView.EMPTY_TEXT;
                    if (zIsSuccessful) {
                        map.put("requestStatus", "success");
                    } else {
                        map.put("requestStatus", "fail");
                        String resultMsg = businessResult.getResultMsg();
                        if (resultMsg == null) {
                            resultMsg = CodeInputView.EMPTY_TEXT;
                        }
                        map.put("msg", resultMsg);
                    }
                    map.put("startRequest", String.valueOf(this.f6810d));
                    map.put("endRequest", String.valueOf(System.currentTimeMillis()));
                    map.put("startRealRequest", String.valueOf(this.f6811e));
                    map.put("endRealRequest", String.valueOf(this.f6812f));
                    map.put("requestTime", String.valueOf(this.f6812f - this.f6811e));
                    HashMap map2 = this.f6807a;
                    if (map2 == null || (str = (String) map2.get("osf")) == null) {
                        str = "default";
                    }
                    map.put("osf", str);
                    HashMap map3 = this.f6807a;
                    map.put("appid", e(map3 != null ? (String) map3.get("osf") : null));
                    if (jSONObject != null && (string2 = jSONObject.getString("pvid")) != null) {
                    }
                    if (jSONObject != null && (string = jSONObject.getString("tpp_trace")) != null) {
                    }
                    String strC = ne.a.c(com.aidc.immortal.a.f6247a);
                    i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
                    map.put("deviceId", strC);
                    String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
                    if (currentPageName != null) {
                        str2 = currentPageName;
                    }
                    ke.i.t(str2, "Search_Active_Request_Track", map);
                    Result.constructor-impl(kotlin.l.a);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public final void i(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291479111")) {
            iSurgeon.surgeon$dispatch("1291479111", new Object[]{this, map});
        } else {
            this.f6807a = map;
            this.f6809c.c((String) map.get("osf"));
        }
    }
}
