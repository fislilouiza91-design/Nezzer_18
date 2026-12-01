package com.aliexpress.android.order.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.sms.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$loadOrderDetail$1;
import com.aliexpress.android.order.viewmodel.OrderListPageViewModel$loadOrderList$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.orange.OrangeConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public static final Set<String> d = o.A(new String[]{"disputing", "aeIssueOrders"});

    @NotNull
    public final kv1.a<String> a;

    @NotNull
    public final kv1.a<String> b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1233645986")) {
                return (String) iSurgeon.surgeon$dispatch("1233645986", new Object[]{this});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("protocolStd", "1");
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "JSONObject().apply {\n   …         }.toJSONString()");
            return jSONString;
        }

        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "885177560")) {
                return (String) iSurgeon.surgeon$dispatch("885177560", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "statusTab");
            return d.d.contains(str) ? "mtop.aliexpress.buyer.reverse.buyerAppReverseOrderList" : "mtop.aliexpress.trade.buyer.order.list";
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/android/order/repo/d$b", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b extends va0.a<JSONObject> {
        public b() {
            super("mtop.aliexpress.performance.wishlist.rt.expression", "mtop.aliexpress.performance.wishlist.rt.expression", "1.0", NetType.POST);
        }
    }

    public d(Object obj) {
        OrderRepositoryImpl$1 orderRepositoryImpl$1 = new kv1.a<String>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "846997835")) {
                    return (String) iSurgeon.surgeon$dispatch("846997835", new Object[]{this});
                }
                String strF = ug0.j.f();
                kotlin.jvm.internal.i.e(strF, "getTimeZone()");
                return strF;
            }
        };
        OrderRepositoryImpl$2 orderRepositoryImpl$2 = new kv1.a<String>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1540099532")) {
                    return (String) iSurgeon.surgeon$dispatch("1540099532", new Object[]{this});
                }
                String strG = tg0.e.q().g();
                kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
                return strG;
            }
        };
        kotlin.jvm.internal.i.f(orderRepositoryImpl$1, "getTimeZone");
        kotlin.jvm.internal.i.f(orderRepositoryImpl$2, "getCountryCode");
        this.a = orderRepositoryImpl$1;
        this.b = orderRepositoryImpl$2;
    }

    public static void a(d dVar, long j, BusinessResult businessResult) {
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141828170")) {
            iSurgeon.surgeon$dispatch("-141828170", new Object[]{dVar, Long.valueOf(j), businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "this$0");
        if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof JSONObject)) {
            try {
                Object data = businessResult.getData();
                kotlin.jvm.internal.i.d(data, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject = (JSONObject) data;
                Object obj2 = businessResult.get("StatisticData");
                String string2 = null;
                ec.l lVar = obj2 instanceof ec.l ? (ec.l) obj2 : null;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("sendDataSize", lVar != null ? Long.valueOf(lVar.j).toString() : null);
                linkedHashMap.put("recDataSize", lVar != null ? Long.valueOf(lVar.k).toString() : null);
                linkedHashMap.put("firstDataRecTime", lVar != null ? Long.valueOf(lVar.i).toString() : null);
                linkedHashMap.put("shipTo", dVar.b.invoke());
                linkedHashMap.put("bizTag", "order_list");
                linkedHashMap.put("traceId", lVar != null ? lVar.n : null);
                linkedHashMap.put("serverRT", lVar != null ? lVar.o : null);
                linkedHashMap.put("allDataTime", String.valueOf(jCurrentTimeMillis));
                Map requestParams = businessResult.getRequestParams();
                if (requestParams != null && (string = requestParams.toString()) != null) {
                    byte[] bytes = string.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    string2 = Integer.valueOf(bytes.length).toString();
                }
                linkedHashMap.put("bizSendSize", string2);
                String jSONString = jSONObject.toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "responseData.toJSONString()");
                byte[] bytes2 = jSONString.getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                linkedHashMap.put("bizRecSize", String.valueOf(bytes2.length));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                new jt.c(new com.aliexpress.android.galaxy.datamodel.imp.a(), new jt.c.InterfaceC0150c[0]).e(jSONObject);
                linkedHashMap.put("bizParseTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                linkedHashMap.put("uiRenderTime", "0");
                ke.i.u("ete_full_link_time_statistic", linkedHashMap);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("OrderRepository", i.a.a(th2, new StringBuilder("ete statistics second round failed: ")), new Object[0]);
            }
        }
    }

    public static void b(d dVar, long j, BusinessResult businessResult) {
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957382528")) {
            iSurgeon.surgeon$dispatch("1957382528", new Object[]{dVar, Long.valueOf(j), businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "$this_runCatching");
        if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof JSONObject)) {
            try {
                Object data = businessResult.getData();
                kotlin.jvm.internal.i.d(data, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject = (JSONObject) data;
                Object obj2 = businessResult.get("StatisticData");
                String string2 = null;
                ec.l lVar = obj2 instanceof ec.l ? (ec.l) obj2 : null;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("sendDataSize", lVar != null ? Long.valueOf(lVar.j).toString() : null);
                linkedHashMap.put("recDataSize", lVar != null ? Long.valueOf(lVar.k).toString() : null);
                linkedHashMap.put("firstDataRecTime", lVar != null ? Long.valueOf(lVar.i).toString() : null);
                linkedHashMap.put("shipTo", dVar.b.invoke());
                linkedHashMap.put("bizTag", "order_list");
                linkedHashMap.put("traceId", lVar != null ? lVar.n : null);
                linkedHashMap.put("serverRT", lVar != null ? lVar.o : null);
                linkedHashMap.put("allDataTime", String.valueOf(jCurrentTimeMillis));
                Map requestParams = businessResult.getRequestParams();
                if (requestParams != null && (string = requestParams.toString()) != null) {
                    byte[] bytes = string.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    string2 = Integer.valueOf(bytes.length).toString();
                }
                linkedHashMap.put("bizSendSize", string2);
                String jSONString = jSONObject.toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "responseData.toJSONString()");
                byte[] bytes2 = jSONString.getBytes(kotlin.text.d.b);
                kotlin.jvm.internal.i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                linkedHashMap.put("bizRecSize", String.valueOf(bytes2.length));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                new jt.c(new com.aliexpress.android.galaxy.datamodel.imp.a(), new jt.c.InterfaceC0150c[0]).e(jSONObject);
                linkedHashMap.put("bizParseTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                linkedHashMap.put("uiRenderTime", "0");
                ke.i.u("ete_full_link_time_statistic", linkedHashMap);
                String jSONString2 = jSONObject.toJSONString();
                kotlin.jvm.internal.i.e(jSONString2, "responseData.toJSONString()");
                dVar.h(jSONString2);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("OrderRepository", i.a.a(th2, new StringBuilder("ete statistics first round failed: ")), new Object[0]);
            }
        }
    }

    public static Integer c(final d dVar, d61.f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110752479")) {
            return (Integer) iSurgeon.surgeon$dispatch("-1110752479", new Object[]{dVar, eVar});
        }
        kotlin.jvm.internal.i.f(dVar, "$this_runCatching");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1007003024")) {
            iSurgeon2.surgeon$dispatch("1007003024", new Object[]{dVar});
            return null;
        }
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            hc.f.d().k(new m()).j(false).h(new b61.b() { // from class: com.aliexpress.android.order.repo.b
                public final void onBusinessResult(BusinessResult businessResult) {
                    d.b(this.a, jCurrentTimeMillis, businessResult);
                }
            }, true).f().u();
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return null;
        }
        com.aliexpress.service.utils.l.c("OrderRepository", i.a.a(th2, new StringBuilder("requestEteStatistics failed: ")), new Object[0]);
        return null;
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [com.aliexpress.android.order.repo.OrderRepositoryImpl$asyncRequest$2$callback$1] */
    @Nullable
    public final Object d(@NotNull String str, @NotNull String str2, @NotNull SuspendLambda suspendLambda) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179213157")) {
            return iSurgeon.surgeon$dispatch("1179213157", new Object[]{this, str, str2, suspendLambda});
        }
        final kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(suspendLambda));
        jVar.r();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("feature", ManifestProperty.FetchType.UPDATE);
        mapBuilder.put("params", str2);
        mapBuilder.put("compress", "true");
        mapBuilder.put("shipToCountry", this.b.invoke());
        mapBuilder.put(LoginRefererHolder.EXT_PARAM, c.a());
        Map mapBuild = mapBuilder.build();
        ?? r8 = new kv1.l<com.aliexpress.android.order.repo.a, kotlin.l>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$asyncRequest$2$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1042958131")) {
                    iSurgeon2.surgeon$dispatch("-1042958131", new Object[]{this, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "result");
                if (jVar.isActive()) {
                    if (aVar.b() && (aVar.a() instanceof JSONObject)) {
                        Object objA = aVar.a();
                        kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        jVar.resumeWith(Result.constructor-impl(new x70.i.b((JSONObject) objA)));
                    } else {
                        kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar = jVar;
                        Object objA2 = aVar.a();
                        Exception exc = objA2 instanceof Exception ? (Exception) objA2 : null;
                        if (exc == null) {
                            exc = new Exception(InitSecurityBridge.BLANK_STRING);
                        }
                        iVar.resumeWith(Result.constructor-impl(new x70.i.a(exc)));
                    }
                }
            }
        };
        f fVar = new f(str, str, "1.0", NetType.POST);
        for (Map.Entry entry : mapBuild.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                fVar.putRequest(str3, value.toString());
            }
        }
        hc.f.e(600001).k(fVar).h(new e(r8), true).f().u();
        Object objP = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [com.aliexpress.android.order.repo.OrderRepositoryImpl$executeOrderOperation$2$callback$1] */
    @Nullable
    public final Object e(@NotNull x70.h hVar, @NotNull SuspendLambda suspendLambda) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761214138")) {
            return iSurgeon.surgeon$dispatch("-761214138", new Object[]{this, hVar, suspendLambda});
        }
        final kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(suspendLambda));
        jVar.r();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("optType", hVar.c());
        mapBuilder.put("optData", hVar.b());
        if (hVar.d().length() > 0) {
            mapBuilder.put("actionOrderId", hVar.d());
        }
        if (hVar.a().length() > 0) {
            mapBuilder.put("actionData", hVar.a());
        }
        Map mapBuild = mapBuilder.build();
        ?? r8 = new kv1.l<com.aliexpress.android.order.repo.a, kotlin.l>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$executeOrderOperation$2$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1534187258")) {
                    iSurgeon2.surgeon$dispatch("-1534187258", new Object[]{this, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "result");
                if (aVar.b() && (aVar.a() instanceof JSONObject)) {
                    kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar = jVar;
                    Object objA = aVar.a();
                    kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    iVar.resumeWith(Result.constructor-impl(new x70.i.b((JSONObject) objA)));
                    return;
                }
                kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar2 = jVar;
                Object objA2 = aVar.a();
                Exception exc = objA2 instanceof Exception ? (Exception) objA2 : null;
                if (exc == null) {
                    exc = new Exception(InitSecurityBridge.BLANK_STRING);
                }
                iVar2.resumeWith(Result.constructor-impl(new x70.i.a(exc)));
            }
        };
        h hVar2 = new h("mtop.aliexpress.trade.buyer.order.operation", "mtop.aliexpress.trade.buyer.order.operation", "1.0", NetType.POST);
        for (Map.Entry entry : mapBuild.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                hVar2.putRequest(str, value.toString());
            }
        }
        hc.f.e(600001).k(hVar2).h(new g(r8), true).f().u();
        Object objP = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [com.aliexpress.android.order.repo.OrderRepositoryImpl$fetchOrderDetail$2$callback$1] */
    @Nullable
    public final Object f(@NotNull x70.d dVar, @NotNull OrderDetailPageViewModel$loadOrderDetail$1 orderDetailPageViewModel$loadOrderDetail$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120134917")) {
            return iSurgeon.surgeon$dispatch("-2120134917", new Object[]{this, dVar, orderDetailPageViewModel$loadOrderDetail$1});
        }
        final kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(orderDetailPageViewModel$loadOrderDetail$1));
        jVar.r();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("tradeOrderId", dVar.a());
        mapBuilder.put("timeZone", this.a.invoke());
        mapBuilder.put("shipToCountry", this.b.invoke());
        mapBuilder.put(LoginRefererHolder.EXT_PARAM, c.a());
        Map mapBuild = mapBuilder.build();
        ?? r8 = new kv1.l<com.aliexpress.android.order.repo.a, kotlin.l>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$fetchOrderDetail$2$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-56204709")) {
                    iSurgeon2.surgeon$dispatch("-56204709", new Object[]{this, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "result");
                if (jVar.isActive()) {
                    if (aVar.b() && (aVar.a() instanceof JSONObject)) {
                        Object objA = aVar.a();
                        kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        jVar.resumeWith(Result.constructor-impl(new x70.i.b((JSONObject) objA)));
                    } else {
                        kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar = jVar;
                        Object objA2 = aVar.a();
                        Exception exc = objA2 instanceof Exception ? (Exception) objA2 : null;
                        if (exc == null) {
                            exc = new Exception(InitSecurityBridge.BLANK_STRING);
                        }
                        iVar.resumeWith(Result.constructor-impl(new x70.i.a(exc)));
                    }
                }
            }
        };
        j jVar2 = new j("mtop.aliexpress.trade.buyer.order.detail", "mtop.aliexpress.trade.buyer.order.detail", "1.0", NetType.POST);
        for (Map.Entry entry : mapBuild.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jVar2.putRequest(str, value.toString());
            }
        }
        hc.f.e(600001).k(jVar2).h(new i(r8), true).f().u();
        Object objP = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    /* JADX WARN: Type inference failed for: r9v12, types: [com.aliexpress.android.order.repo.OrderRepositoryImpl$fetchOrderList$2$callback$1] */
    @Nullable
    public final Object g(@NotNull x70.g gVar, @NotNull OrderListPageViewModel$loadOrderList$1 orderListPageViewModel$loadOrderList$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973545707")) {
            return iSurgeon.surgeon$dispatch("-973545707", new Object[]{this, gVar, orderListPageViewModel$loadOrderList$1});
        }
        final kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(orderListPageViewModel$loadOrderList$1));
        jVar.r();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1275177890")) {
            iSurgeon2.surgeon$dispatch("-1275177890", new Object[]{this});
        } else {
            try {
                String config = OrangeConfig.getInstance().getConfig("ete_statistic", "enable_statistic_v2", "false");
                if (config != null && Boolean.parseBoolean(config)) {
                    d61.e.b().b(new n(this, 1));
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        a aVar = c;
        String strB = aVar.b(gVar.c());
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("statusTab", gVar.c());
        mapBuilder.put("searchWord", gVar.b());
        mapBuilder.put("timeOption", gVar.d());
        mapBuilder.put("timeZone", this.a.invoke());
        mapBuilder.put("shipToCountry", this.b.invoke());
        mapBuilder.put(LoginRefererHolder.EXT_PARAM, aVar.a());
        Map mapBuild = mapBuilder.build();
        ?? r9 = new kv1.l<com.aliexpress.android.order.repo.a, kotlin.l>() { // from class: com.aliexpress.android.order.repo.OrderRepositoryImpl$fetchOrderList$2$callback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull a aVar2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1180168750")) {
                    iSurgeon3.surgeon$dispatch("1180168750", new Object[]{this, aVar2});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar2, "result");
                if (jVar.isActive()) {
                    if (aVar2.b() && (aVar2.a() instanceof JSONObject)) {
                        Object objA = aVar2.a();
                        kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        jVar.resumeWith(Result.constructor-impl(new x70.i.b((JSONObject) objA)));
                    } else {
                        kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar = jVar;
                        Object objA2 = aVar2.a();
                        Exception exc = objA2 instanceof Exception ? (Exception) objA2 : null;
                        if (exc == null) {
                            exc = new Exception(InitSecurityBridge.BLANK_STRING);
                        }
                        iVar.resumeWith(Result.constructor-impl(new x70.i.a(exc)));
                    }
                }
            }
        };
        try {
            fd0.b bVarA = fd0.a.a.a();
            if (bVarA != null) {
                bVarA.f(OrderListActivity.PAGE_NAME);
            }
            gd0.e.a.a().p(OrderListActivity.PAGE_NAME, false);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        l lVar = new l(strB, strB, "1.0", NetType.POST);
        for (Map.Entry entry : mapBuild.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                lVar.putRequest(str, value.toString());
            }
        }
        hc.f.e(600001).k(lVar).h(new k(this, r9), true).f().u();
        Object objP = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235663530")) {
            iSurgeon.surgeon$dispatch("235663530", new Object[]{this, str});
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = new b();
        bVar.putRequest(AHEWrapperView.DATA, str);
        hc.f.d().k(bVar).j(false).h(new b61.b() { // from class: com.aliexpress.android.order.repo.c
            public final void onBusinessResult(BusinessResult businessResult) {
                d.a(this.a, jCurrentTimeMillis, businessResult);
            }
        }, true).f().u();
    }
}
