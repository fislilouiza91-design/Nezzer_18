package mtopsdk.mtop.intf;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.DefaultMtopCallback;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.listener.MtopBaseListenerProxy;
import mtopsdk.mtop.common.listener.MtopCacheListenerProxy;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.util.ReflectUtil;
import mtopsdk.mtop.util.f;
import mtopsdk.mtop.util.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopBuilder {
    protected static final int DEFAULT_CALLBACK_TIMEOUT = 60000;
    private static final String TAG = "mtopsdk.MtopBuilder";
    public mtopsdk.mtop.common.b listener;
    protected hx1.a mtopContext;
    protected Mtop mtopInstance;
    protected c mtopPrefetch;
    public final MtopNetworkProp mtopProp;
    public MtopRequest request;

    @Deprecated
    public Object requestContext;
    public String requestId;
    protected f stat;

    public class a implements Runnable {
        public final /* synthetic */ hx1.a a;

        public a(hx1.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar = this.a.g;
            fVar.S0 = System.currentTimeMillis();
            mtopsdk.mtop.util.c.a(fVar.p1, "bizReqProcessStart", "");
            f fVar2 = this.a.g;
            MtopBuilder.this.stat.getClass();
            fVar2.F = f.e();
            if (MtopBuilder.this.mtopInstance.g || !fy1.b.a(this.a)) {
                MtopBuilder.this.mtopInstance.e();
            } else {
                Mtop mtop = MtopBuilder.this.mtopInstance;
                if (!mtop.h) {
                    synchronized (mtop.j) {
                        try {
                            if (!mtop.h) {
                                mtop.j.wait(20000L);
                                if (!mtop.h) {
                                    TBSdkLog.d("mtopsdk.Mtop", null, mtop.c + " [checkMtopSDKSignDegradeInit]Didn't call Mtop.instance(...),please execute global init.");
                                }
                            }
                        } catch (Exception e) {
                            TBSdkLog.d("mtopsdk.Mtop", null, mtop.c + " [checkMtopSDKSignDegradeInit] wait Mtop signDegradeInitLock failed---" + e.toString());
                        }
                    }
                }
            }
            mx1.b bVar = MtopBuilder.this.mtopInstance.d.D;
            if (bVar != null) {
                bVar.d(null, this.a);
            }
            nx1.a.a(bVar, this.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public MtopBuilder(Mtop mtop, Object obj, String str) {
        MtopRequest mtopRequest;
        if (obj == null) {
            mtopRequest = null;
        } else {
            MtopRequest mtopRequest2 = new MtopRequest();
            ReflectUtil.b(mtopRequest2, obj);
            mtopRequest = mtopRequest2;
        }
        this(mtop, mtopRequest, str);
    }

    private ApiID asyncRequest(mtopsdk.mtop.common.b bVar) {
        SpanContext spanContextExtractMapToContext;
        f fVar = this.stat;
        fVar.getClass();
        fVar.E = f.e();
        hx1.a aVarCreateMtopContext = createMtopContext(bVar);
        f fVar2 = aVarCreateMtopContext.g;
        fVar2.c1 = aVarCreateMtopContext.a.c;
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        fVar2.Y1 = mtopNetworkProp.isTimeoutEnable;
        fVar2.d1 = mtopNetworkProp.ttid;
        this.mtopContext = aVarCreateMtopContext;
        aVarCreateMtopContext.f = new ApiID(null, aVarCreateMtopContext);
        try {
            if (Mtop.k) {
                String strCreateRequest = !TextUtils.isEmpty(this.mtopProp.fullTraceId) ? this.mtopProp.fullTraceId : FullTraceAnalysis.getInstance().createRequest("mtop");
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("mtop", "MTOP_UnknownScene");
                    Map<String, String> map = this.mtopProp.openTraceContext;
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(this.mtopProp.openTraceContext)) != null) {
                        falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                    }
                    FalcoNetworkAbilitySpan falcoNetworkAbilitySpanStartNetworkAbilitySpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                    f fVar3 = aVarCreateMtopContext.g;
                    fVar3.p1 = falcoNetworkAbilitySpanStartNetworkAbilitySpan;
                    fVar3.r1 = falcoTracer.injectContextToMap(falcoNetworkAbilitySpanStartNetworkAbilitySpan.context());
                }
                if (!TextUtils.isEmpty(strCreateRequest)) {
                    aVarCreateMtopContext.g.q1 = strCreateRequest;
                    if (TextUtils.isEmpty(this.mtopProp.bizIdStr)) {
                        aVarCreateMtopContext.g.t1 = this.mtopProp.bizId;
                    } else {
                        aVarCreateMtopContext.g.u1 = this.mtopProp.bizIdStr;
                    }
                    f fVar4 = aVarCreateMtopContext.g;
                    MtopNetworkProp mtopNetworkProp2 = this.mtopProp;
                    fVar4.v1 = mtopNetworkProp2.pageIndex;
                    fVar4.w1 = mtopNetworkProp2.bizTopic;
                    fVar4.x1 = mtopNetworkProp2.pTraceId;
                    fVar4.z1 = mtopsdk.common.util.c.f();
                    f fVar5 = aVarCreateMtopContext.g;
                    String str = fVar5.e1;
                    if (str != null) {
                        TBSdkLog.d("mtopsdk", str, "[falcoId:" + fVar5.q1 + "] |start");
                    }
                    f fVar6 = aVarCreateMtopContext.g;
                    String key = aVarCreateMtopContext.b.getKey();
                    fVar6.R0 = System.currentTimeMillis();
                    mtopsdk.mtop.util.c.a(fVar6.p1, "bizReqStart", "api=" + key);
                }
            }
            aVarCreateMtopContext.a.d.getClass();
            if (mtopsdk.common.util.c.f() || !this.mtopInstance.g) {
                mtopsdk.mtop.util.e.e().submit(new a(aVarCreateMtopContext));
            } else {
                f fVar7 = aVarCreateMtopContext.g;
                this.stat.getClass();
                fVar7.F = f.e();
                f fVar8 = aVarCreateMtopContext.g;
                fVar8.S0 = System.currentTimeMillis();
                mtopsdk.mtop.util.c.a(fVar8.p1, "bizReqProcessStart", "");
                mx1.b bVar2 = this.mtopInstance.d.D;
                if (bVar2 != null) {
                    bVar2.d(null, aVarCreateMtopContext);
                }
                nx1.a.a(bVar2, aVarCreateMtopContext);
            }
            return aVarCreateMtopContext.f;
        } catch (Throwable unused) {
            return aVarCreateMtopContext.f;
        }
    }

    private MtopBaseListenerProxy createListenerProxy(mtopsdk.mtop.common.b bVar) {
        if (bVar == null) {
            return new MtopBaseListenerProxy(new DefaultMtopCallback());
        }
        return bVar instanceof MtopCallback$MtopCacheListener ? new MtopCacheListenerProxy(bVar) : new MtopBaseListenerProxy(bVar);
    }

    public MtopBuilder addCacheKeyParamBlackList(List<String> list) {
        if (list != null) {
            this.mtopProp.cacheKeyBlackList = list;
        }
        return this;
    }

    public MtopBuilder addHttpQueryParameter(String str, String str2) {
        if (c3.c(str) || c3.c(str2)) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b(TAG, null, m.c("[addHttpQueryParameter]add HttpQueryParameter error,key=", str, ",value=", str2));
            }
            return this;
        }
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (mtopNetworkProp.queryParameterMap == null) {
            mtopNetworkProp.queryParameterMap = new HashMap();
        }
        this.mtopProp.queryParameterMap.put(str, str2);
        return this;
    }

    public MtopBuilder addListener(mtopsdk.mtop.common.b bVar) {
        this.listener = bVar;
        return this;
    }

    public MtopBuilder addMteeUa(String str) {
        addHttpQueryParameter("ua", str);
        return this;
    }

    public MtopBuilder addOpenApiParams(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.openAppKey = str;
        mtopNetworkProp.accessToken = str2;
        return this;
    }

    public MtopBuilder allowSwitchToPOST(boolean z) {
        this.mtopProp.allowSwitchToPOST = z;
        return this;
    }

    public hx1.a createMtopContext(mtopsdk.mtop.common.b bVar) {
        hx1.a aVar = new hx1.a();
        aVar.d = new MtopNetworkProp();
        aVar.a = this.mtopInstance;
        f fVar = this.stat;
        aVar.g = fVar;
        aVar.h = fVar.e1;
        MtopRequest mtopRequest = this.request;
        aVar.b = mtopRequest;
        aVar.d = this.mtopProp;
        aVar.e = bVar;
        aVar.n = this;
        if (mtopRequest != null) {
            fVar.b1 = mtopRequest.getKey();
            this.stat.g1 = this.mtopProp.reqSource;
        }
        if (c3.c(aVar.d.ttid)) {
            aVar.d.ttid = mtopsdk.xstate.b.b(this.mtopInstance.c, MtopJSBridge.MtopJSParam.TTID);
        }
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        return aVar;
    }

    public MtopBuilder enableMtopExecutorCallback() {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (mtopNetworkProp.executorService == null && mtopNetworkProp.handler == null) {
            if (mtopsdk.mtop.util.e.e == null) {
                synchronized (mtopsdk.mtop.util.e.class) {
                    try {
                        if (mtopsdk.mtop.util.e.e == null) {
                            mtopsdk.mtop.util.e.e = mtopsdk.mtop.util.e.a(2, 4, 10, 0, new mtopsdk.mtop.util.e.a("processPool"));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            mtopNetworkProp.executorService = mtopsdk.mtop.util.e.e;
        }
        return this;
    }

    public MtopBuilder enableProgressListener() {
        this.mtopProp.enableProgressListener = true;
        return this;
    }

    public MtopBuilder executorService(ExecutorService executorService) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (mtopNetworkProp.handler == null) {
            mtopNetworkProp.executorService = executorService;
        }
        return this;
    }

    public MtopBuilder forceRefreshCache() {
        this.mtopProp.forceRefreshCache = true;
        return this;
    }

    public hx1.a getMtopContext() {
        return this.mtopContext;
    }

    public Mtop getMtopInstance() {
        return this.mtopInstance;
    }

    public c getMtopPrefetch() {
        return this.mtopPrefetch;
    }

    public Object getReqContext() {
        return this.mtopProp.reqContext;
    }

    public MtopResponse handleAsyncTimeoutException() {
        MtopResponse mtopResponse = new MtopResponse(this.request.getApiName(), this.request.getVersion(), "ANDROID_SYS_MTOP_APICALL_ASYNC_TIMEOUT", "服务竟然出错了");
        mtopResponse.mappingCodeSuffix = mtopsdk.mtop.util.a.a.get(mtopResponse.getRetCode());
        mtopResponse.mappingCode = mtopsdk.mtop.util.a.a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
        this.stat.v = mtopResponse.getRetCode();
        this.stat.y = mtopResponse.getMappingCode();
        f fVar = this.stat;
        fVar.x = 2;
        mtopResponse.setMtopStat(fVar);
        this.stat.j();
        this.stat.b();
        return mtopResponse;
    }

    public MtopBuilder handler(Handler handler) {
        this.mtopProp.handler = handler;
        return this;
    }

    public MtopBuilder headers(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            MtopNetworkProp mtopNetworkProp = this.mtopProp;
            Map<String, String> map2 = mtopNetworkProp.requestHeaders;
            if (map2 != null) {
                map2.putAll(map);
                return this;
            }
            mtopNetworkProp.requestHeaders = map;
        }
        return this;
    }

    public void mtopCommitStatData(boolean z) {
        this.stat.a = z;
    }

    public MtopBuilder prefetch(long j, List<String> list, c.d dVar) {
        prefetch(j, dVar);
        c cVar = this.mtopPrefetch;
        if (cVar != null) {
            cVar.g = list;
        }
        return this;
    }

    public MtopBuilder prefetchComparator(c.e eVar) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new c(new zx1.d(this.mtopInstance.d.r));
        }
        this.mtopPrefetch.h = eVar;
        return this;
    }

    public MtopBuilder protocol(ProtocolEnum protocolEnum) {
        if (protocolEnum != null) {
            this.mtopProp.protocol = protocolEnum;
        }
        return this;
    }

    public MtopBuilder reqContext(Object obj) {
        this.mtopProp.reqContext = obj;
        return this;
    }

    public MtopBuilder reqMethod(MethodEnum methodEnum) {
        if (methodEnum != null) {
            this.mtopProp.method = methodEnum;
        }
        return this;
    }

    public MtopBuilder retryTime(int i) {
        this.mtopProp.retryTimes = i;
        return this;
    }

    @Deprecated
    public MtopBuilder securitySignDegraded(boolean z) {
        this.mtopProp.signDegraded = z;
        return this;
    }

    @Deprecated
    public MtopBuilder setBizId(int i) {
        this.mtopProp.bizId = i;
        return this;
    }

    public MtopBuilder setBizTopic(String str) {
        this.mtopProp.bizTopic = str;
        return this;
    }

    public MtopBuilder setCacheControlNoCache() {
        Map<String, String> map = this.mtopProp.requestHeaders;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("cache-control", "no-cache");
        this.mtopProp.requestHeaders = map;
        return this;
    }

    public MtopBuilder setConnectionTimeoutMilliSecond(int i) {
        if (i > 0) {
            this.mtopProp.connTimeout = i;
        }
        return this;
    }

    public MtopBuilder setCustomDomain(String str) {
        if (str != null) {
            this.mtopProp.customDomain = str;
        }
        return this;
    }

    public MtopBuilder setJsonType(JsonTypeEnum jsonTypeEnum) {
        if (jsonTypeEnum != null) {
            addHttpQueryParameter("type", jsonTypeEnum.getJsonType());
        }
        return this;
    }

    public MtopBuilder setMiniAppKey(String str) {
        if (str != null) {
            this.mtopProp.miniAppKey = str;
        }
        return this;
    }

    public MtopBuilder setNetInfo(int i) {
        this.mtopProp.netParam = i;
        return this;
    }

    public MtopBuilder setOpenBiz(String str) {
        if (str != null) {
            this.mtopProp.openBiz = str;
        }
        return this;
    }

    public MtopBuilder setOpenBizData(String str) {
        if (str != null) {
            this.mtopProp.openBizData = str;
        }
        return this;
    }

    public MtopBuilder setOpenTracingContext(Map<String, String> map) {
        this.mtopProp.openTraceContext = map;
        return this;
    }

    public MtopBuilder setPTraceId(String str) {
        this.mtopProp.pTraceId = str;
        return this;
    }

    public MtopBuilder setPageIndex(int i) {
        this.mtopProp.pageIndex = i;
        return this;
    }

    public MtopBuilder setPageName(String str) {
        if (str != null) {
            this.mtopProp.pageName = str;
            this.stat.l1 = str;
        }
        return this;
    }

    public MtopBuilder setPageUrl(String str) {
        if (str != null) {
            this.mtopProp.pageUrl = str;
            this.stat.k1 = str;
        }
        return this;
    }

    public MtopBuilder setPlaceId(String str) {
        this.mtopProp.placeId = str;
        return this;
    }

    public MtopBuilder setReqAppKey(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.reqAppKey = str;
        mtopNetworkProp.authCode = str2;
        return this;
    }

    public MtopBuilder setReqBizExt(String str) {
        this.mtopProp.reqBizExt = str;
        return this;
    }

    public MtopBuilder setReqSource(int i) {
        this.mtopProp.reqSource = i;
        return this;
    }

    public MtopBuilder setReqUserId(String str) {
        this.mtopProp.reqUserId = str;
        return this;
    }

    public MtopBuilder setRequestCallbackTimeout(int i) {
        if (i > 0) {
            this.mtopProp.requestCallbackTimeout = i;
        }
        return this;
    }

    public MtopBuilder setRequestSourceAppKey(String str) {
        if (str != null) {
            this.mtopProp.requestSourceAppKey = str;
        }
        return this;
    }

    public MtopBuilder setRouterId(String str) {
        this.mtopProp.routerId = str;
        return this;
    }

    public MtopBuilder setSocketTimeoutMilliSecond(int i) {
        if (i > 0) {
            this.mtopProp.socketTimeout = i;
        }
        return this;
    }

    public MtopBuilder setTraceId(String str) {
        this.mtopProp.fullTraceId = str;
        return this;
    }

    public MtopBuilder setUnitStrategy(String str) {
        if (str != null) {
            str.getClass();
            if (str.equals("UNIT_GUIDE")) {
                setCustomDomain("guide-acs.m.taobao.com", "guide-acs.wapa.taobao.com", "guide-acs.waptest.taobao.com");
            } else if (str.equals("UNIT_TRADE")) {
                setCustomDomain("trade-acs.m.taobao.com", "trade-acs.wapa.taobao.com", "trade-acs.waptest.taobao.com");
                return this;
            }
        }
        return this;
    }

    public MtopBuilder setUserInfo(@Nullable String str) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (c3.c(str)) {
            str = "DEFAULT";
        }
        mtopNetworkProp.userInfo = str;
        return this;
    }

    public MtopResponse syncRequest() {
        this.stat.y1 = true;
        MtopBaseListenerProxy mtopBaseListenerProxyCreateListenerProxy = createListenerProxy(this.listener);
        asyncRequest(mtopBaseListenerProxyCreateListenerProxy);
        synchronized (mtopBaseListenerProxyCreateListenerProxy) {
            try {
                try {
                    if (mtopBaseListenerProxyCreateListenerProxy.response == null) {
                        hx1.a aVar = this.mtopContext;
                        int i = aVar != null ? aVar.d.requestCallbackTimeout : 0;
                        if (i == 0) {
                            i = DEFAULT_CALLBACK_TIMEOUT;
                        }
                        mtopBaseListenerProxyCreateListenerProxy.wait(i);
                    }
                } catch (Exception e) {
                    TBSdkLog.e(TAG, null, "[syncRequest] callback wait error", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MtopResponse mtopResponse = mtopBaseListenerProxyCreateListenerProxy.response;
        Object obj = mtopBaseListenerProxyCreateListenerProxy.reqContext;
        if (obj != null) {
            this.mtopProp.reqContext = obj;
        }
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    public MtopBuilder ttid(String str) {
        this.mtopProp.ttid = str;
        return this;
    }

    public MtopBuilder useCache() {
        this.mtopProp.useCache = true;
        return this;
    }

    public MtopBuilder useWua() {
        return useWua(4);
    }

    public MtopBuilder setBizId(String str) {
        this.mtopProp.bizIdStr = str;
        return this;
    }

    public MtopBuilder setCustomDomain(String str, String str2, String str3) {
        if (c3.e(str)) {
            this.mtopProp.customOnlineDomain = str;
        }
        if (c3.e(str2)) {
            this.mtopProp.customPreDomain = str2;
        }
        if (c3.e(str3)) {
            this.mtopProp.customDailyDomain = str3;
        }
        return this;
    }

    @Deprecated
    public MtopBuilder useWua(int i) {
        this.mtopProp.wuaFlag = i;
        return this;
    }

    public MtopBuilder(Mtop mtop, sx1.a aVar, String str) {
        this(mtop, aVar == null ? null : ReflectUtil.a(aVar), str);
    }

    public MtopBuilder prefetch(long j, c.d dVar) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new c(new zx1.d(this.mtopInstance.d.r));
        }
        if (j > 0) {
            MtopRequest mtopRequest = this.request;
            if (mtopRequest != null) {
                mtopRequest.getKey();
                tx1.c cVar = tx1.c.q;
            }
            c cVar2 = this.mtopPrefetch;
            if (j > 15000) {
                j = 15000;
            }
            cVar2.a = j;
        }
        this.mtopPrefetch.getClass();
        c cVar3 = this.mtopPrefetch;
        if (cVar3.h == null) {
            cVar3.h = new c.C0129c();
        }
        return this;
    }

    public MtopBuilder(Mtop mtop, MtopRequest mtopRequest, String str) {
        MtopNetworkProp mtopNetworkProp = new MtopNetworkProp();
        this.mtopProp = mtopNetworkProp;
        this.listener = null;
        this.requestContext = null;
        this.stat = null;
        this.mtopInstance = mtop;
        this.request = mtopRequest;
        mtopNetworkProp.ttid = str;
        AtomicLong atomicLong = g.a;
        this.requestId = "r_" + g.a.incrementAndGet();
        mtopNetworkProp.pageName = mtopsdk.xstate.b.b(null, "PageName");
        mtopNetworkProp.pageUrl = mtopsdk.xstate.b.b(null, "PageUrl");
        mtopNetworkProp.backGround = mtopsdk.xstate.b.d();
        f fVar = new f(mtop.d.r);
        fVar.l1 = mtopNetworkProp.pageName;
        String strConcat = mtopNetworkProp.pageUrl;
        if (!TextUtils.isEmpty(strConcat)) {
            strConcat = strConcat.startsWith("//") ? "http:".concat(strConcat) : strConcat;
            try {
                int iIndexOf = strConcat.indexOf("?");
                if (iIndexOf != -1) {
                    strConcat = strConcat.substring(0, iIndexOf);
                } else {
                    int iIndexOf2 = strConcat.indexOf("#");
                    if (iIndexOf2 != -1) {
                        strConcat = strConcat.substring(0, iIndexOf2);
                    }
                }
            } catch (Exception unused) {
                strConcat = "";
            }
        } else {
            strConcat = "";
        }
        fVar.k1 = strConcat;
        fVar.m1 = mtopNetworkProp.backGround;
        this.stat = fVar;
    }

    public MtopBuilder prefetch() {
        return prefetch(0L, null);
    }

    @Deprecated
    public MtopBuilder(sx1.a aVar, String str) {
        this(Mtop.instance(null), aVar, str);
    }

    @Deprecated
    public MtopBuilder(MtopRequest mtopRequest, String str) {
        this(Mtop.instance(null), mtopRequest, str);
    }

    @Deprecated
    public MtopBuilder(Object obj, String str) {
        this(Mtop.instance(null), obj, str);
    }

    public ApiID asyncRequest() {
        this.stat.y1 = false;
        return asyncRequest(this.listener);
    }
}
