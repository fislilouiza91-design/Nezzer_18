package sr;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcMtopSsrService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcMtopSsrService.kt\ncom/aliexpress/adc/ssr/AdcMtopSsrService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n215#2,2:177\n766#3:179\n857#3,2:180\n1855#3,2:182\n*S KotlinDebug\n*F\n+ 1 AdcMtopSsrService.kt\ncom/aliexpress/adc/ssr/AdcMtopSsrService\n*L\n112#1:177,2\n118#1:179\n118#1:180,2\n120#1:182,2\n*E\n"})
public final class b extends gy1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String b;

    @NotNull
    public final ConcurrentHashMap<String, gy1.f> c;

    public b(@NotNull String str) {
        ((gy1.a) this).a = new ConcurrentHashMap();
        this.b = str;
        this.c = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0203  */
    /* JADX WARN: Code duplicated, block: B:62:0x0214  */
    /* JADX WARN: Code duplicated, block: B:64:0x022c  */
    /* JADX WARN: Code duplicated, block: B:66:0x023a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0256  */
    /* JADX WARN: Code duplicated, block: B:74:0x025a  */
    /* JADX WARN: Code duplicated, block: B:81:0x026a  */
    /* JADX WARN: Code duplicated, block: B:82:0x026e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0278  */
    public final boolean asyncSend(@Nullable SsrRequest ssrRequest, @Nullable IssrRequestCallback issrRequestCallback, @Nullable Handler handler) {
        char c;
        SsrRequest.Builder builderMethod;
        char c2;
        char c3;
        char c4;
        Object obj;
        SsrRequest ssrRequestBuild;
        ArrayList<String> arrayList;
        Iterator<T> it;
        ISurgeon iSurgeon;
        gy1.f fVar;
        String str;
        boolean zIsEmpty;
        MtopNetworkProp mtopNetworkProp;
        Map map;
        gy1.f fVar2;
        Map map2;
        Uri uri;
        String query;
        String queryParameter;
        com.aliexpress.adc.utils.l.a aVarB;
        SsrRequest ssrRequest2;
        com.aliexpress.adc.utils.l.a aVarA;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "933177868")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("933177868", new Object[]{this, ssrRequest, issrRequestCallback, handler})).booleanValue();
        }
        if (issrRequestCallback == null || ssrRequest == null || TextUtils.isEmpty(ssrRequest.url)) {
            com.aliexpress.service.utils.l.c("ssr.MtopSsrService", "illegal param.", new Object[0]);
            return false;
        }
        if (!k0.f.b(ssrRequest.url)) {
            com.aliexpress.service.utils.l.c("ssr.MtopSsrService", "url invalidate.", new Object[0]);
            Runnable bVar = new ny1.b(issrRequestCallback, ssrRequest, new SsrResponse.Builder().code(417).retCode("SSRE_URL_NOT_SUPPORT").message("URL不支持").build());
            if (handler != null) {
                handler.post(bVar);
                return false;
            }
            jy1.a.a().post(bVar);
            return false;
        }
        com.aliexpress.service.utils.l.c("ssr.MtopSsrService", "send request + " + ssrRequest.url, new Object[0]);
        cr.c cVar = cr.c.a;
        cVar.a("step4:func-AdcMtopSsrService-asyncSend");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1342566408")) {
            ssrRequestBuild = (SsrRequest) iSurgeon3.surgeon$dispatch("-1342566408", new Object[]{this, ssrRequest});
            c = 3;
            c2 = 1;
            c3 = 2;
            c4 = 0;
        } else {
            Map map3 = ssrRequest.headers;
            kotlin.jvm.internal.i.e(map3, "request.headers");
            map3.put("x-mtop-ssr", "true");
            Map map4 = ssrRequest.headers;
            kotlin.jvm.internal.i.e(map4, "request.headers");
            c = 3;
            map4.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*,image/avif;q=0.8");
            Map map5 = ssrRequest.headers;
            kotlin.jvm.internal.i.e(map5, "request.headers");
            map5.put("x-user-agent", com.aliexpress.adc.prefetch.html.k.b());
            try {
                try {
                    ssrRequest.headers.putAll(ur.c.a.b(ssrRequest.url));
                    Map map6 = ssrRequest.headers;
                    kotlin.jvm.internal.i.e(map6, "request.headers");
                    map6.put("f-refer", "adc_ssr");
                    Result.constructor-impl(kotlin.l.a);
                    while (true) {
                        c3 = 2;
                        if (!it.hasNext()) {
                            break;
                        }
                        c2 = 1;
                        try {
                            Object next = it.next();
                            c4 = 0;
                            try {
                                if (!kotlin.jvm.internal.i.a((String) next, "x-ssr")) {
                                    arrayList.add(next);
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c4 = 0;
                            obj = Result.constructor-impl(kotlin.g.a(th));
                            if (Result.exceptionOrNull-impl(obj) != null) {
                                TBSdkLog.d("ssr.MtopSsrService", (String) null, "illegal param.");
                            }
                            ssrRequestBuild = builderMethod.build();
                            ssrRequestBuild.seqNo = ssrRequest.seqNo;
                            cVar.a("step4-1:func-AdcMtopSsrService-rebuildRequest");
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-2108433304")) {
                                Object[] objArr = new Object[4];
                                objArr[c4] = this;
                                objArr[c2] = ssrRequestBuild;
                                objArr[c3] = issrRequestCallback;
                                objArr[c] = handler;
                                fVar2 = (gy1.f) iSurgeon.surgeon$dispatch("-2108433304", objArr);
                            } else {
                                fVar = new gy1.f(Mtop.instance("SSR", com.aidc.immortal.a.a), ssrRequestBuild);
                                str = ssrRequestBuild.url;
                                zIsEmpty = TextUtils.isEmpty(str);
                                mtopNetworkProp = fVar.b;
                                if (!zIsEmpty) {
                                    uri = Uri.parse(str);
                                    query = uri.getQuery();
                                    if (!TextUtils.isEmpty(query)) {
                                        if (query != null) {
                                            mtopNetworkProp.wuaFlag = 4;
                                        }
                                        queryParameter = uri.getQueryParameter("x-login");
                                        if (!TextUtils.isEmpty(queryParameter)) {
                                            fVar.l = queryParameter;
                                        }
                                    }
                                }
                                if (handler != null) {
                                    mtopNetworkProp.handler = handler;
                                }
                                map = ssrRequestBuild.headers;
                                if (map != null) {
                                    map2 = mtopNetworkProp.requestHeaders;
                                    if (map2 != null) {
                                        map2.putAll(map);
                                    } else {
                                        mtopNetworkProp.requestHeaders = map;
                                    }
                                }
                                if (k.c.b()) {
                                    mtopNetworkProp.fullTraceId = this.b;
                                }
                                fVar.k = issrRequestCallback;
                                fVar2 = fVar;
                            }
                            ConcurrentHashMap<String, gy1.f> concurrentHashMap = this.c;
                            String str2 = ssrRequestBuild.url;
                            kotlin.jvm.internal.i.e(str2, "newRequest.url");
                            concurrentHashMap.put(str2, fVar2);
                            cVar.a("step4-2:func-AdcMtopSsrService-buildSsrBusiness");
                            aVarB = new com.aliexpress.adc.utils.l.a().b("mtopSsrService");
                            if (aVarB != null) {
                                aVarA.d();
                            }
                            fVar2.b.allowRedirect = false;
                            fVar2.m = concurrentHashMap;
                            cVar.a("step4-3:func-AdcMtopSsrService-debug");
                            fVar2.e();
                            cVar.a("step4-4:func-AdcMtopSsrService-end");
                            cVar.b();
                            ssrRequest2 = fVar2.f;
                            return ssrRequest2 == null ? true : true;
                        }
                        th = th;
                        obj = Result.constructor-impl(kotlin.g.a(th));
                        if (Result.exceptionOrNull-impl(obj) != null) {
                            TBSdkLog.d("ssr.MtopSsrService", (String) null, "illegal param.");
                        }
                        ssrRequestBuild = builderMethod.build();
                        ssrRequestBuild.seqNo = ssrRequest.seqNo;
                    }
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
                Uri uri2 = Uri.parse(ssrRequest.url);
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                kotlin.jvm.internal.i.e(queryParameterNames, "uri.queryParameterNames");
                arrayList = new ArrayList();
                it = queryParameterNames.iterator();
                c2 = 1;
                c4 = 0;
                Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
                for (String str3 : arrayList) {
                    builderClearQuery.appendQueryParameter(str3, uri2.getQueryParameter(str3));
                }
                builderClearQuery.appendQueryParameter("x-ssr", "true");
                obj = Result.constructor-impl(builderMethod.url(builderClearQuery.toString()));
            } catch (Throwable th4) {
                th = th4;
                c2 = 1;
                c3 = 2;
            }
            builderMethod = new SsrRequest.Builder().headers(ssrRequest.headers).url(ssrRequest.url).timeout(15000).method(ssrRequest.method);
            Map map7 = ssrRequest.extProperties;
            kotlin.jvm.internal.i.e(map7, "request.extProperties");
            for (Map.Entry entry : map7.entrySet()) {
                builderMethod.setExtProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                TBSdkLog.d("ssr.MtopSsrService", (String) null, "illegal param.");
            }
            ssrRequestBuild = builderMethod.build();
            ssrRequestBuild.seqNo = ssrRequest.seqNo;
        }
        cVar.a("step4-1:func-AdcMtopSsrService-rebuildRequest");
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108433304")) {
            Object[] objArr2 = new Object[4];
            objArr2[c4] = this;
            objArr2[c2] = ssrRequestBuild;
            objArr2[c3] = issrRequestCallback;
            objArr2[c] = handler;
            fVar2 = (gy1.f) iSurgeon.surgeon$dispatch("-2108433304", objArr2);
        } else {
            fVar = new gy1.f(Mtop.instance("SSR", com.aidc.immortal.a.a), ssrRequestBuild);
            str = ssrRequestBuild.url;
            zIsEmpty = TextUtils.isEmpty(str);
            mtopNetworkProp = fVar.b;
            if (!zIsEmpty) {
                uri = Uri.parse(str);
                query = uri.getQuery();
                if (!TextUtils.isEmpty(query)) {
                    if (query != null && w.u(query, "x-sec=wua", false)) {
                        mtopNetworkProp.wuaFlag = 4;
                    }
                    queryParameter = uri.getQueryParameter("x-login");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        fVar.l = queryParameter;
                    }
                }
            }
            if (handler != null) {
                mtopNetworkProp.handler = handler;
            }
            map = ssrRequestBuild.headers;
            if (map != null && !map.isEmpty()) {
                map2 = mtopNetworkProp.requestHeaders;
                if (map2 != null) {
                    map2.putAll(map);
                } else {
                    mtopNetworkProp.requestHeaders = map;
                }
            }
            if (k.c.b()) {
                mtopNetworkProp.fullTraceId = this.b;
            }
            fVar.k = issrRequestCallback;
            fVar2 = fVar;
        }
        ConcurrentHashMap<String, gy1.f> concurrentHashMap2 = this.c;
        String str4 = ssrRequestBuild.url;
        kotlin.jvm.internal.i.e(str4, "newRequest.url");
        concurrentHashMap2.put(str4, fVar2);
        cVar.a("step4-2:func-AdcMtopSsrService-buildSsrBusiness");
        aVarB = new com.aliexpress.adc.utils.l.a().b("mtopSsrService");
        if (aVarB != null && (aVarA = aVarB.a(JSON.toJSONString(ssrRequest.headers), "header")) != null) {
            aVarA.d();
        }
        fVar2.b.allowRedirect = false;
        fVar2.m = concurrentHashMap2;
        cVar.a("step4-3:func-AdcMtopSsrService-debug");
        fVar2.e();
        cVar.a("step4-4:func-AdcMtopSsrService-end");
        cVar.b();
        ssrRequest2 = fVar2.f;
        if (ssrRequest2 == null && ssrRequest2.timeout > 0) {
            mtopsdk.mtop.util.e.f().schedule((Runnable) new gy1.d(fVar2), ssrRequest2.timeout, TimeUnit.MILLISECONDS);
            return true;
        }
    }

    public final boolean cancel(@Nullable SsrRequest ssrRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149564774")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-149564774", new Object[]{this, ssrRequest})).booleanValue();
        }
        super.cancel(ssrRequest);
        return false;
    }
}
