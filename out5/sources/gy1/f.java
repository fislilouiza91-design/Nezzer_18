package gy1;

import android.text.TextUtils;
import com.braintreepayments.api.c3;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public static final AtomicInteger o = new AtomicInteger(0);
    public final b a;
    public final MtopNetworkProp b;
    public final String c;
    public final AtomicBoolean d;
    public final Mtop e;
    public final SsrRequest f;
    public int g;
    public long h;
    public volatile boolean i;
    public ky1.a j;
    public IssrRequestCallback k;
    public String l;
    public ConcurrentHashMap<String, f> m;
    public int n;

    public f(Mtop mtop, SsrRequest ssrRequest) {
        MtopNetworkProp mtopNetworkProp = new MtopNetworkProp();
        this.b = mtopNetworkProp;
        this.d = new AtomicBoolean(false);
        this.g = 0;
        this.h = 0L;
        this.l = "silent-ui";
        this.n = 0;
        this.e = mtop;
        this.f = ssrRequest;
        mtopNetworkProp.ttid = null;
        b bVar = new b(mtop.d.r);
        this.a = bVar;
        StringBuilder sbA = androidx.fragment.app.a.a(16, "SSR");
        sbA.append(o.incrementAndGet());
        sbA.append('.');
        sbA.append(bVar.K);
        this.c = sbA.toString();
    }

    public final void a() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("ssr.SsrBusiness", this.c, this.f.url);
        }
        ConcurrentHashMap<String, f> concurrentHashMap = this.m;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            this.m.remove(this.f.url);
        }
        this.i = true;
        ky1.a aVar = this.j;
        if (aVar != null) {
            try {
                if (aVar.b != null) {
                    ((by1.b) aVar.b).c();
                    aVar.c = true;
                }
            } catch (Throwable th) {
                TBSdkLog.j("ssr.SsrBusiness", this.c, this.f.url, th);
            }
        }
    }

    public final void b(SsrResponse ssrResponse) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA = androidx.fragment.app.a.a(32, "doFinish request=");
            sbA.append(this.f);
            if (ssrResponse != null) {
                sbA.append(", retCode=");
                sbA.append(ssrResponse.retCode);
            }
            TBSdkLog.g("ssr.SsrBusiness", this.c, sbA.toString());
        }
        if (this.i) {
            TBSdkLog.i("ssr.SsrBusiness", this.c, "doFinish request is cancelled,don't callback listener.");
            return;
        }
        this.d.compareAndSet(false, true);
        IssrRequestCallback issrRequestCallback = this.k;
        if (issrRequestCallback != null) {
            if (ssrResponse == null) {
                issrRequestCallback.onError(this.f, ssrResponse);
            } else if (ssrResponse.code == 200 && (TextUtils.isEmpty(ssrResponse.retCode) || TextUtils.equals(ssrResponse.retCode, "SUCCESS"))) {
                this.k.onFinish(this.f);
            } else {
                this.k.onError(this.f, ssrResponse);
            }
            this.a.getClass();
            long jC = b.c();
            b bVar = this.a;
            bVar.V = jC - bVar.z;
            bVar.W = jC - bVar.v;
        }
        ConcurrentHashMap<String, f> concurrentHashMap = this.m;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        this.m.remove(this.f.url);
    }

    public final void c(SsrRequest ssrRequest, byte[] bArr) {
        this.d.compareAndSet(false, true);
        if (this.i) {
            TBSdkLog.i("ssr.SsrBusiness", this.c, "doReceiveData request is cancelled,don't callback listener.");
            return;
        }
        IssrRequestCallback issrRequestCallback = this.k;
        if (issrRequestCallback != null) {
            issrRequestCallback.onReceiveData(ssrRequest, bArr);
        }
    }

    public final void d(SsrRequest ssrRequest, int i, Map<String, List<String>> map) {
        this.d.compareAndSet(false, true);
        if (this.i) {
            TBSdkLog.i("ssr.SsrBusiness", this.c, "doResponse request is cancelled,don't callback listener.");
            return;
        }
        IssrRequestCallback issrRequestCallback = this.k;
        if (issrRequestCallback != null) {
            issrRequestCallback.onResponse(ssrRequest, i, map);
        }
    }

    public final void e() {
        SpanContext spanContextExtractMapToContext;
        if (this.f == null) {
            TBSdkLog.d("ssr.SsrBusiness", this.c, "SsrRequest is null");
            return;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("ssr.SsrBusiness", this.c, "startRequest " + this.f);
        }
        this.i = false;
        this.a.a = false;
        this.h = System.currentTimeMillis();
        b bVar = this.a;
        bVar.getClass();
        bVar.v = b.c();
        g gVar = new g();
        gVar.a = new MtopNetworkProp();
        Mtop mtop = this.e;
        gVar.j = mtop;
        b bVar2 = this.a;
        gVar.d = bVar2;
        gVar.b = bVar2.K;
        gVar.g = this.f;
        gVar.a = this.b;
        gVar.k = new SsrCallbackImpl(this);
        gVar.h = this;
        if (c3.c(gVar.a.ttid)) {
            gVar.a.ttid = mtopsdk.xstate.b.b(mtop.c, MtopJSBridge.MtopJSParam.TTID);
        }
        ky1.a aVar = new ky1.a();
        aVar.b = null;
        aVar.a = gVar;
        aVar.c = false;
        gVar.i = aVar;
        try {
            if (Mtop.k) {
                String strCreateRequest = !TextUtils.isEmpty(this.b.fullTraceId) ? this.b.fullTraceId : FullTraceAnalysis.getInstance().createRequest("mtop_ssr");
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("mtop_ssr", "MTOP_SSR_UnknownScene");
                    Map<String, String> map = this.b.openTraceContext;
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(this.b.openTraceContext)) != null) {
                        falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                    }
                    gVar.d.P = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                }
                if (!TextUtils.isEmpty(strCreateRequest)) {
                    b bVar3 = gVar.d;
                    bVar3.Q = strCreateRequest;
                    String str = bVar3.K;
                    if (str != null) {
                        TBSdkLog.d("mtopsdk_ssr", str, "[falcoId:" + bVar3.Q + "] |start");
                    }
                    b bVar4 = gVar.d;
                    String str2 = gVar.g.url;
                    bVar4.B = System.currentTimeMillis();
                    h.a(bVar4.P, "bizReqStart", "api=" + str2);
                }
            }
            if (mtopsdk.common.util.c.f() || !this.e.g) {
                mtopsdk.mtop.util.e.e().submit(new e(this, gVar, 0));
            } else {
                b bVar5 = gVar.d;
                this.a.getClass();
                bVar5.w = b.c();
                b bVar6 = gVar.d;
                bVar6.C = System.currentTimeMillis();
                h.a(bVar6.P, "bizReqProcessStart", "");
                hy1.g gVar2 = this.e.d.E;
                if (gVar2 != null) {
                    gVar2.b(gVar);
                }
                ny1.a.a(gVar2, gVar);
            }
        } catch (Throwable unused) {
        }
        this.j = gVar.i;
        this.f.ssrStatistics = this.a;
    }
}
