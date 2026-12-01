package r60;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$1;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$2;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$3;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$4;
import com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$5;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaidetail.usecase.async.AIDetailAsyncDispatcher$5;
import com.aliexpress.android.moduleaidetail.usecase.async.AsyncRequestInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIDetailPageSource$asyncDispatcher$1 a;

    @NotNull
    public final AIDetailPageSource$asyncDispatcher$2 b;

    @NotNull
    public final l<Set<String>, kotlin.l> c;

    @NotNull
    public final kv1.a<String> d;

    @NotNull
    public final kv1.a<Activity> e;

    @NotNull
    public final kv1.a<com.aliexpress.service.task.task.async.a> f;

    @NotNull
    public final kv1.a<IRcmdService> g;

    @NotNull
    public final d h;

    @NotNull
    public final Handler i;

    @NotNull
    public final LinkedHashMap j;

    @NotNull
    public final LinkedHashMap k;

    @NotNull
    public final LinkedHashSet<String> l;
    public boolean m;

    @NotNull
    public final b9.a n;

    public a(AIDetailPageSource$asyncDispatcher$1 aIDetailPageSource$asyncDispatcher$1, AIDetailPageSource$asyncDispatcher$2 aIDetailPageSource$asyncDispatcher$2, AIDetailPageSource$asyncDispatcher$3 aIDetailPageSource$asyncDispatcher$3, AIDetailPageSource$asyncDispatcher$4 aIDetailPageSource$asyncDispatcher$4, AIProductDetailFragment.AnonymousClass1 anonymousClass1, AIDetailPageSource$asyncDispatcher$5 aIDetailPageSource$asyncDispatcher$5) {
        AIDetailAsyncDispatcher$5 aIDetailAsyncDispatcher$5 = new kv1.a<IRcmdService>() { // from class: com.aliexpress.android.moduleaidetail.usecase.async.AIDetailAsyncDispatcher$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IRcmdService m770invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-120606199")) {
                    return (IRcmdService) iSurgeon.surgeon$dispatch("-120606199", new Object[]{this});
                }
                c serviceInstance = c.getServiceInstance(IRcmdService.class);
                i.e(serviceInstance, "getServiceInstance(IRcmdService::class.java)");
                return (IRcmdService) serviceInstance;
            }
        };
        d dVar = new d();
        Handler handler = new Handler(Looper.getMainLooper());
        i.f(aIDetailAsyncDispatcher$5, "rcmdServiceProvider");
        this.a = aIDetailPageSource$asyncDispatcher$1;
        this.b = aIDetailPageSource$asyncDispatcher$2;
        this.c = aIDetailPageSource$asyncDispatcher$3;
        this.d = aIDetailPageSource$asyncDispatcher$4;
        this.e = anonymousClass1;
        this.f = aIDetailPageSource$asyncDispatcher$5;
        this.g = aIDetailAsyncDispatcher$5;
        this.h = dVar;
        this.i = handler;
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashSet<>();
        this.m = true;
        this.n = new b9.a(this, 5);
    }

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055787691")) {
            iSurgeon.surgeon$dispatch("-1055787691", new Object[]{aVar});
            return;
        }
        i.f(aVar, "this$0");
        aVar.b.invoke();
        LinkedHashSet<String> linkedHashSet = aVar.l;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        aVar.c.invoke(y.m0(linkedHashSet));
        linkedHashSet.clear();
    }

    public final va0.a<?> b(JSONObject jSONObject, AsyncRequestInfo asyncRequestInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419922368")) {
            return (va0.a) iSurgeon.surgeon$dispatch("-419922368", new Object[]{this, jSONObject, asyncRequestInfo});
        }
        if (asyncRequestInfo.isHttp()) {
            JSONObject jSONObject2 = asyncRequestInfo.params;
            String string = jSONObject2 != null ? jSONObject2.getString("nativeDescUrl") : null;
            if (string == null || string.length() <= 0) {
                return null;
            }
            b bVar = new b(null);
            JSONObject jSONObject3 = asyncRequestInfo.params;
            bVar.setCustomUrl(jSONObject3 != null ? jSONObject3.getString("nativeDescUrl") : null);
            return bVar;
        }
        this.h.a(jSONObject, asyncRequestInfo);
        c cVar = new c(String.valueOf(asyncRequestInfo.hashCode()), asyncRequestInfo.apiName, asyncRequestInfo.apiVersion, asyncRequestInfo.apiMethod);
        JSONObject jSONObject4 = asyncRequestInfo.params;
        if (jSONObject4 != null) {
            for (Map.Entry entry : jSONObject4.entrySet()) {
                try {
                    cVar.putRequest((String) entry.getKey(), entry.getValue().toString());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        LinkedHashMap<String, String> configParams = asyncRequestInfo.getConfigParams();
        i.e(configParams, "asyncParam.configParams");
        for (Map.Entry<String, String> entry2 : configParams.entrySet()) {
            cVar.putRequest(entry2.getKey(), entry2.getValue());
        }
        return cVar;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148532210")) {
            iSurgeon.surgeon$dispatch("148532210", new Object[]{this});
            return;
        }
        this.i.removeCallbacks(this.n);
        this.j.clear();
        this.k.clear();
        this.l.clear();
    }

    public final void d(JSONObject jSONObject, AsyncRequestInfo asyncRequestInfo) {
        Activity activity;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114351512")) {
            iSurgeon.surgeon$dispatch("2114351512", new Object[]{this, asyncRequestInfo, jSONObject});
            return;
        }
        Object obj2 = jSONObject.get("needLocalRecommendParams");
        if (i.a(obj2 != null ? obj2.toString() : null, "true") && (activity = (Activity) this.e.invoke()) != null) {
            try {
                obj = Result.constructor-impl((IRcmdService) this.g.invoke());
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            IRcmdService iRcmdService = (IRcmdService) (Result.isFailure-impl(obj) ? null : obj);
            if (iRcmdService == null) {
                return;
            }
            if (asyncRequestInfo.params == null) {
                asyncRequestInfo.params = new JSONObject();
            }
            JSONObject jSONObject2 = new JSONObject();
            Map<String, String> requestParams = iRcmdService.getRequestParams(asyncRequestInfo.params, activity);
            if (requestParams != null) {
                jSONObject2.putAll(requestParams);
            }
            JSONObject jSONObject3 = asyncRequestInfo.params;
            if (jSONObject3 != null) {
                jSONObject2.putAll(jSONObject3);
            }
            jSONObject2.remove("appId");
            JSONObject jSONObject4 = asyncRequestInfo.params;
            if (jSONObject4 != null) {
                jSONObject4.put("params", jSONObject2);
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036681667")) {
            iSurgeon.surgeon$dispatch("-2036681667", new Object[]{this});
            return;
        }
        this.i.removeCallbacks(this.n);
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m = true;
    }

    public final void f(@NotNull List<? extends IGalaxyComponent> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198230513")) {
            iSurgeon.surgeon$dispatch("-198230513", new Object[]{this, list});
            return;
        }
        i.f(list, "components");
        if (this.m) {
            this.m = false;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1625107735")) {
                iSurgeon2.surgeon$dispatch("-1625107735", new Object[]{this, list});
                return;
            }
            ArrayList<IGalaxyComponent> arrayList = new ArrayList();
            for (Object obj : list) {
                JSONObject fields = ((IGalaxyComponent) obj).getFields();
                if (fields != null && fields.containsKey("async")) {
                    arrayList.add(obj);
                }
            }
            for (IGalaxyComponent iGalaxyComponent : arrayList) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1506752609")) {
                    iSurgeon3.surgeon$dispatch("-1506752609", new Object[]{this, iGalaxyComponent});
                } else {
                    JSONObject fields2 = iGalaxyComponent.getFields();
                    JSONObject jSONObject = fields2 != null ? fields2.getJSONObject("async") : null;
                    if (jSONObject != null) {
                        try {
                            AsyncRequestInfo asyncRequestInfo = (AsyncRequestInfo) JSON.toJavaObject(jSONObject, AsyncRequestInfo.class);
                            if (asyncRequestInfo != null) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject("configParams");
                                if (jSONObject2 == null) {
                                    jSONObject2 = new JSONObject();
                                }
                                if (!jSONObject2.containsKey("sourceType")) {
                                    jSONObject2.put("sourceType", this.d.invoke());
                                }
                                asyncRequestInfo.setConfigParams(jSONObject2);
                                d(jSONObject2, asyncRequestInfo);
                                va0.a<?> aVarB = b(jSONObject, asyncRequestInfo);
                                if (aVarB != null) {
                                    int iHashCode = asyncRequestInfo.hashCode();
                                    this.j.put(Integer.valueOf(iHashCode), asyncRequestInfo);
                                    LinkedHashMap linkedHashMap = this.k;
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    String key = iGalaxyComponent.getKey();
                                    i.e(key, "component.key");
                                    linkedHashMap.put(numValueOf, key);
                                    fb0.a.a().executeRequest(iHashCode, (com.aliexpress.service.task.task.async.a) this.f.invoke(), aVarB, this);
                                    Result.constructor-impl(kotlin.l.a);
                                }
                            }
                        } catch (Throwable th) {
                            Result.constructor-impl(g.a(th));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        Object string;
        String str;
        boolean zBooleanValue;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780093849")) {
            iSurgeon.surgeon$dispatch("1780093849", new Object[]{this, businessResult});
            return;
        }
        k50.a aVar = k50.a.a;
        LinkedHashMap linkedHashMap = this.j;
        AIDetailPageSource$asyncDispatcher$1 aIDetailPageSource$asyncDispatcher$1 = this.a;
        if (businessResult == null || businessResult.mResultCode != 0 || businessResult.getData() == null) {
            if (businessResult != null) {
                AsyncRequestInfo asyncRequestInfo = (AsyncRequestInfo) linkedHashMap.get(Integer.valueOf(businessResult.id));
                if (asyncRequestInfo == null || (str = asyncRequestInfo.apiName) == null) {
                    str = "unknown";
                }
                aVar.a(businessResult, str);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            JSONObject jSONObject = (JSONObject) aIDetailPageSource$asyncDispatcher$1.invoke();
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("itemInfo") : null;
            if (jSONObject2 == null || (string = jSONObject2.getString("itemId")) == null) {
                Object string2 = jSONObject2 != null ? jSONObject2.getString("productId") : null;
                string = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
            }
            linkedHashMap2.put("productId", string);
            ke.i.s(linkedHashMap2, businessResult);
            return;
        }
        AsyncRequestInfo asyncRequestInfo2 = (AsyncRequestInfo) linkedHashMap.get(Integer.valueOf(businessResult.id));
        String str2 = asyncRequestInfo2 != null ? asyncRequestInfo2.mountedKey : null;
        if (asyncRequestInfo2 == null || str2 == null || str2.length() == 0) {
            return;
        }
        String str3 = asyncRequestInfo2.apiName;
        if (str3 == null) {
            str3 = str2;
        }
        aVar.b(str3);
        Object data = businessResult.getData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-348513205")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-348513205", new Object[]{this, str2, data, asyncRequestInfo2})).booleanValue();
        } else {
            JSONObject jSONObject3 = (JSONObject) aIDetailPageSource$asyncDispatcher$1.invoke();
            if (jSONObject3 == null) {
                zBooleanValue = false;
            } else if (asyncRequestInfo2.isHttp() && (data instanceof String)) {
                try {
                    obj = Result.constructor-impl(JSON.parseObject((String) data));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                JSONObject jSONObject4 = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
                if (jSONObject4 == null) {
                    zBooleanValue = false;
                } else {
                    jSONObject3.put(str2, jSONObject4);
                    zBooleanValue = !jSONObject4.isEmpty();
                }
            } else {
                d dVar = this.h;
                if (dVar.c(asyncRequestInfo2)) {
                    String jSONString = JSON.toJSONString(jSONObject3.get(str2));
                    dVar.b(jSONObject3, data, str2);
                    JSONObject jSONObject5 = jSONObject3.getJSONObject(str2);
                    if (jSONObject5 == null || !(!jSONObject5.isEmpty()) || i.a(JSON.toJSONString(jSONObject5), jSONString)) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                } else {
                    jSONObject3.put(str2, data);
                    JSONObject jSONObject6 = jSONObject3.getJSONObject(str2);
                    if (jSONObject6 == null || !(!jSONObject6.isEmpty())) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                }
            }
        }
        String str4 = (String) this.k.get(Integer.valueOf(businessResult.id));
        if (zBooleanValue && str4 != null && !w.E(str4)) {
            this.l.add(str4);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "988798694")) {
            iSurgeon3.surgeon$dispatch("988798694", new Object[]{this});
            return;
        }
        Handler handler = this.i;
        b9.a aVar2 = this.n;
        handler.removeCallbacks(aVar2);
        handler.postDelayed(aVar2, 400L);
    }
}
