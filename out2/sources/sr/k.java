package sr;

import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.q;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.ssr.debug.DebugCollector;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.network.domain.NetworkStats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nMtopForSsrService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MtopForSsrService.kt\ncom/aliexpress/adc/ssr/MtopForSsrService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1#2:280\n*E\n"})
public final class k implements IssrService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b c = new b();
    public final String a;

    @NotNull
    public final sr.b b;

    public static final class a implements com.aliexpress.adc.ssr.chunk.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final IssrRequestCallback a;

        @Nullable
        public final SsrRequest b;

        public a(@NotNull IssrRequestCallback issrRequestCallback, @Nullable SsrRequest ssrRequest) {
            this.a = issrRequestCallback;
            this.b = ssrRequest;
        }

        @Override // com.aliexpress.adc.ssr.chunk.e
        public final void a(@NotNull byte[] bArr, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "782715768")) {
                iSurgeon.surgeon$dispatch("782715768", new Object[]{this, bArr, Integer.valueOf(i)});
            } else {
                if (bArr.length == 0 || i == 0) {
                    return;
                }
                this.a.onReceiveData(this.b, bArr);
            }
        }

        @Override // com.aliexpress.adc.ssr.chunk.e
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-626068159")) {
                iSurgeon.surgeon$dispatch("-626068159", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("Content-Type", r.i(new String[]{"text/html"}));
            this.a.onResponse(this.b, 200, linkedHashMap);
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final void a(String str, k0.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1207319032")) {
                iSurgeon.surgeon$dispatch("-1207319032", new Object[]{k.c, str, gVar});
                return;
            }
            JSONObject jSONObjectB = gVar != null ? gVar.b() : null;
            if (jSONObjectB == null) {
                return;
            }
            jSONObjectB.put(str, Long.valueOf(System.nanoTime() / 1000000));
            jSONObjectB.put(str.concat("_tm"), v.a());
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-657510373") ? ((Boolean) iSurgeon.surgeon$dispatch("-657510373", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_add_falco_id", true);
        }
    }

    public static final class c extends g0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g0.b b;

        @NotNull
        public final ur.b c;
        public int d;

        @NotNull
        public final DebugCollector e;

        public c(@NotNull g0.b bVar, @NotNull ur.b bVar2) {
            super(bVar.a());
            this.b = bVar;
            this.c = bVar2;
            this.d = -1;
            this.e = new DebugCollector();
        }

        public final void b(gy1.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "230870346")) {
                iSurgeon.surgeon$dispatch("230870346", new Object[]{this, bVar});
                return;
            }
            k0.g gVarA = a();
            NetworkStats networkStats = null;
            JSONObject jSONObjectB = gVarA != null ? gVarA.b() : null;
            if (jSONObjectB == null) {
                return;
            }
            if (bVar != null) {
                try {
                    networkStats = bVar.I;
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return;
                }
            }
            if (networkStats == null) {
                return;
            }
            long j = networkStats.oneWayTime_ANet;
            long j2 = networkStats.sendWaitTime;
            long j3 = networkStats.firstDataTime;
            long j4 = networkStats.recDataTime;
            long j5 = networkStats.processTime;
            long j6 = networkStats.serverRT;
            long j7 = networkStats.sendSize;
            long j8 = networkStats.recvSize;
            long j9 = networkStats.dataSpeed;
            jSONObjectB.put("oneWayTime", Long.valueOf(j));
            jSONObjectB.put("sendWaitTime", Long.valueOf(j2));
            jSONObjectB.put("firstDataTime", Long.valueOf(j3));
            jSONObjectB.put("recDataTime", Long.valueOf(j4));
            jSONObjectB.put("processTime", Long.valueOf(j5));
            jSONObjectB.put("serverRT", Long.valueOf(j6));
            jSONObjectB.put("sendSize", Long.valueOf(j7));
            jSONObjectB.put("recvSize", Long.valueOf(j8));
            jSONObjectB.put("dataSpeed", Long.valueOf(j9));
            jSONObjectB.put("requestPocTime", Long.valueOf(bVar.T));
            jSONObjectB.put("callbackPocTime", Long.valueOf(bVar.V));
            jSONObjectB.put("waitExecute2BuildParamTime", Long.valueOf(bVar.e));
            jSONObjectB.put("buildParams2NetworkTime", Long.valueOf(bVar.f));
            jSONObjectB.put("netSendStartTime", Long.valueOf(bVar.y));
            jSONObjectB.put("firstResponseStart", Long.valueOf(bVar.p));
            Result.constructor-impl(kotlin.l.a);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0092 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:40:0x0083, B:45:0x0092), top: B:53:0x0083 }] */
        public final void onError(@Nullable SsrRequest ssrRequest, @Nullable SsrResponse ssrResponse) {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1986032566")) {
                iSurgeon.surgeon$dispatch("-1986032566", new Object[]{this, ssrRequest, ssrResponse});
                return;
            }
            int i = this.d;
            int i2 = -1;
            if (i == -1) {
                i = ssrResponse != null ? ssrResponse.code : -1;
            }
            String str = ssrResponse != null ? ssrResponse.message : null;
            if (str == null) {
                str = "MtopForSSrService#onError";
            }
            ur.b bVar = this.c;
            if (ssrResponse != null) {
                try {
                    i2 = ssrResponse.netErrorCode;
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            bVar.g(i, i2, str);
            b(ssrRequest != null ? ssrRequest.ssrStatistics : null);
            Result.constructor-impl(kotlin.l.a);
            String str2 = ssrRequest != null ? ssrRequest.url : null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1260277708")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1260277708", new Object[]{this, Integer.valueOf(i), str2})).booleanValue();
            } else if (500 > i || i >= 505) {
                if (str2 != null) {
                    try {
                        if (!er.a.a.N(x.b(str2))) {
                            Result.constructor-impl(kotlin.l.a);
                            zBooleanValue = false;
                        }
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                } else {
                    Result.constructor-impl(kotlin.l.a);
                    zBooleanValue = false;
                }
            }
            if (!zBooleanValue) {
                this.b.onError(ssrRequest, ssrResponse);
            }
            bVar.m(i, str);
            this.e.a();
        }

        public final void onFinish(@Nullable SsrRequest ssrRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "460954675")) {
                iSurgeon.surgeon$dispatch("460954675", new Object[]{this, ssrRequest});
                return;
            }
            b(ssrRequest != null ? ssrRequest.ssrStatistics : null);
            this.c.m(this.d, InitSecurityBridge.BLANK_STRING);
            this.b.onFinish(ssrRequest);
            this.e.a();
        }

        public final void onReceiveData(@Nullable SsrRequest ssrRequest, @Nullable byte[] bArr) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1482091942")) {
                iSurgeon.surgeon$dispatch("-1482091942", new Object[]{this, ssrRequest, bArr});
                return;
            }
            if (!this.c.h(bArr != null ? bArr.length : 0, bArr)) {
                this.b.onReceiveData(ssrRequest, bArr);
            }
            this.e.b(bArr);
        }

        public final void onResponse(@Nullable SsrRequest ssrRequest, int i, @Nullable Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1541528025")) {
                iSurgeon.surgeon$dispatch("-1541528025", new Object[]{this, ssrRequest, Integer.valueOf(i), map});
                return;
            }
            b.a("adcResponseTime", a());
            this.d = i;
            this.c.l(i, map);
            this.b.onResponse(ssrRequest, i, map);
            this.e.c(i, map);
            b(ssrRequest != null ? ssrRequest.ssrStatistics : null);
        }
    }

    public k() {
        Object obj;
        boolean zB = c.b();
        String str = InitSecurityBridge.BLANK_STRING;
        String str2 = str;
        if (zB) {
            try {
                obj = Result.constructor-impl(FullTraceAnalysis.getInstance().createRequest("mtop_ssr"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            str2 = (String) (Result.exceptionOrNull-impl(obj) == null ? obj : str);
        }
        this.a = str2;
        kotlin.jvm.internal.i.e(str2, "falcoId");
        this.b = new sr.b(str2);
    }

    public static void a(ur.b bVar, ur.f fVar) {
        com.aliexpress.adc.utils.l.a aVarA;
        com.aliexpress.adc.utils.l.a aVarA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611570944")) {
            iSurgeon.surgeon$dispatch("611570944", new Object[]{bVar, fVar});
            return;
        }
        com.aliexpress.adc.utils.l.a aVarA3 = q.a("requestHeader");
        if (aVarA3 != null && (aVarA = aVarA3.a("0-2: readChunk", "stage")) != null && (aVarA2 = aVarA.a(Thread.currentThread().getName(), "thread")) != null) {
            aVarA2.d();
        }
        bVar.j(fVar);
    }

    public static void b(k kVar, SsrRequest ssrRequest, IssrRequestCallback issrRequestCallback, ur.b bVar, Handler handler, ur.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946217205")) {
            iSurgeon.surgeon$dispatch("-946217205", new Object[]{kVar, ssrRequest, issrRequestCallback, bVar, handler, fVar});
            return;
        }
        try {
            Result.constructor-impl((String) ssrRequest.headers.put("x-fcc-key", com.aliexpress.adc.ssr.chunk.d.a.c(fVar.a())));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        cr.c.a.a("step3-2:func-asyncSend");
        kVar.b.asyncSend(ssrRequest, new c((g0.b) issrRequestCallback, bVar), handler);
    }

    public static void c(k kVar, SsrRequest ssrRequest, IssrRequestCallback issrRequestCallback, Handler handler) {
        k0.g gVarA;
        JSONObject jSONObjectB;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567309682")) {
            iSurgeon.surgeon$dispatch("567309682", new Object[]{kVar, ssrRequest, issrRequestCallback, handler});
            return;
        }
        cr.c cVar = cr.c.a;
        cVar.a("step3:func-sendTask-runnable");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1018679020")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-1018679020", new Object[]{kVar, ssrRequest, issrRequestCallback, handler})).getClass();
            return;
        }
        if (c.b() && (issrRequestCallback instanceof g0.b) && (gVarA = ((g0.b) issrRequestCallback).a()) != null && (jSONObjectB = gVarA.b()) != null) {
            jSONObjectB.put("x-falco-id", kVar.a);
        }
        boolean zB = StreamingSsrConfig.a.b();
        sr.b bVar = kVar.b;
        if (!zB) {
            bVar.asyncSend(ssrRequest, issrRequestCallback, handler);
            return;
        }
        cVar.a("step3-1:func-sendTask");
        if (!(issrRequestCallback instanceof g0.b)) {
            bVar.asyncSend(ssrRequest, issrRequestCallback, handler);
            return;
        }
        g0.b bVar2 = (g0.b) issrRequestCallback;
        b.a("adcRequestTime", bVar2.a());
        final ur.b bVar3 = new ur.b(new a(issrRequestCallback, ssrRequest), bVar2.a());
        Map map = ssrRequest.headers;
        kotlin.jvm.internal.i.e(map, "request.headers");
        String str = ssrRequest.url;
        kotlin.jvm.internal.i.e(str, "request.url");
        final ur.f fVar = new ur.f(map, str);
        bVar3.f(fVar);
        com.aliexpress.android.aesearch.category.page.h hVar = new com.aliexpress.android.aesearch.category.page.h(kVar, ssrRequest, issrRequestCallback, bVar3, handler, fVar, 1);
        if (fVar.f()) {
            TaskUtil.f(hVar, "send-request");
        } else {
            hVar.run();
        }
        TaskUtil.f(new Runnable() { // from class: sr.j
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        k.a((ur.b) bVar3, (ur.f) fVar);
                        break;
                    default:
                        vl0.a.U2((vl0.a) bVar3, (ct0.c) fVar);
                        break;
                }
            }
        }, "chunk-snapshot-read");
    }

    public final boolean asyncSend(@NotNull final SsrRequest ssrRequest, @NotNull final IssrRequestCallback issrRequestCallback, @Nullable final Handler handler) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464572077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1464572077", new Object[]{this, ssrRequest, issrRequestCallback, handler})).booleanValue();
        }
        kotlin.jvm.internal.i.f(ssrRequest, "request");
        kotlin.jvm.internal.i.f(issrRequestCallback, "callBack");
        cr.c.a.a("step2:MtopForSsrService-asyncSend");
        Runnable runnable = new Runnable() { // from class: sr.i
            @Override // java.lang.Runnable
            public final void run() {
                k.c(this.a, ssrRequest, issrRequestCallback, handler);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "896496065")) {
            iSurgeon2.surgeon$dispatch("896496065", new Object[]{this, runnable});
        } else if (kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper())) {
            TaskUtil.f(runnable, "request-send");
        } else {
            try {
                runnable.run();
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.monitor.i.a.b("MtopForSsrService", th2);
                com.aliexpress.service.utils.l.c("MtopForSsrService", String.valueOf(th2), new Object[0]);
            }
        }
        return true;
    }

    public final boolean cancel(@NotNull SsrRequest ssrRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912339871")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-912339871", new Object[]{this, ssrRequest})).booleanValue();
        }
        kotlin.jvm.internal.i.f(ssrRequest, "request");
        return this.b.cancel(ssrRequest);
    }
}
