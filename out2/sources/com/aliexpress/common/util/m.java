package com.aliexpress.common.util;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.TraceRouteReportResult;
import com.aliexpress.common.io.net.akita.net.PingFinishCallback;
import com.aliexpress.common.io.net.akita.net.PingRule;
import com.aliexpress.common.io.net.akita.net.PingTask;
import com.aliexpress.service.utils.x;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ScheduledThreadPoolExecutor a = new ScheduledThreadPoolExecutor(6);
    public static final c b = new c();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ PingRule b;

        public a(String str, PingRule pingRule) {
            this.a = str;
            this.b = pingRule;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PingRule pingRule = this.b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1548294938")) {
                iSurgeon.surgeon$dispatch("-1548294938", new Object[]{this});
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = m.a;
            com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "request second time host " + this.a, new Object[0]);
            try {
                new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), this.a, pingRule.getUri(), pingRule.getType(), m.b).sendNetworkRequest();
            } catch (Error unused) {
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ PingRule b;
        public final /* synthetic */ String c;

        public b(String str, PingRule pingRule, String str2) {
            this.a = str;
            this.b = pingRule;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PingRule pingRule = this.b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "939217895")) {
                iSurgeon.surgeon$dispatch("939217895", new Object[]{this});
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = m.a;
            String str = this.a;
            com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "request second time host ".concat(str), new Object[0]);
            try {
                new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str, this.c, pingRule.getType(), m.b).sendNetworkRequest();
            } catch (Error unused) {
            }
        }
    }

    public static class c implements PingFinishCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements d61.f.a<Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
            public final Object run(d61.f.b bVar) throws GdmBaseException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1708113790")) {
                    return iSurgeon.surgeon$dispatch("-1708113790", new Object[]{this, bVar});
                }
                try {
                    String str = this.a;
                    ta0.c cVar = new ta0.c(ta0.c.a);
                    cVar.putRequest("records", str);
                    TraceRouteReportResult traceRouteReportResultRequest = cVar.request();
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = m.a;
                    com.aliexpress.service.utils.l.h("com.aliexpress.common.util.m", traceRouteReportResultRequest == null ? "result null" : traceRouteReportResultRequest.result, new Object[0]);
                    return null;
                } catch (Exception e) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = m.a;
                    com.aliexpress.service.utils.l.d("com.aliexpress.common.util.m", e, new Object[0]);
                    return null;
                }
            }
        }

        @Override // com.aliexpress.common.io.net.akita.net.PingFinishCallback
        public final void callback(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-880765340")) {
                iSurgeon.surgeon$dispatch("-880765340", new Object[]{this, str});
            } else {
                d61.e.b().b(new a(str));
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052655077")) {
            iSurgeon.surgeon$dispatch("2052655077", new Object[0]);
            return;
        }
        ConcurrentHashMap concurrentHashMap = c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            ((ScheduledFuture) it.next()).cancel(true);
        }
        concurrentHashMap.clear();
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514610091")) {
            iSurgeon.surgeon$dispatch("-1514610091", new Object[]{str});
            return;
        }
        a();
        if (x.c(str)) {
            return;
        }
        try {
            int i = ie.a.a;
            PingRule pingRule = (PingRule) JSON.parseObject(str, PingRule.class);
            com.aliexpress.service.utils.l.h("com.aliexpress.common.util.m", "start new rule " + str, new Object[0]);
            if (com.aliexpress.service.utils.c.a(pingRule.getEnable())) {
                com.aliexpress.service.utils.l.a("com.aliexpress.common.util.m", "Ping stopped by server", new Object[0]);
                return;
            }
            boolean zA = x.a(pingRule.getType(), "amdc");
            c cVar = b;
            if (!zA) {
                com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "pingRule host " + pingRule.getHosts(), new Object[0]);
                for (String str2 : pingRule.getHosts()) {
                    com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "pingRule host " + str2, new Object[0]);
                    c.put(str2, a.scheduleAtFixedRate(new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str2, pingRule.getUri(), pingRule.getType(), cVar), 5L, (long) pingRule.getIntervalSec(), TimeUnit.SECONDS));
                }
                return;
            }
            if (pingRule.getHosts() != null) {
                for (String str3 : pingRule.getHosts()) {
                    if (str3 != null) {
                        boolean zContains = str3.contains("aliexpress.com");
                        boolean zContains2 = str3.contains("alicdn.com");
                        if (zContains || zContains2) {
                        }
                    }
                    com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "pingRule host " + str3, new Object[0]);
                    new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str3, pingRule.getUri(), pingRule.getType(), cVar).sendNetworkRequest();
                    if (Looper.myLooper() == null) {
                        Looper.prepare();
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(new a(str3, pingRule), 15000L);
                }
            }
            if (pingRule.getDests() != null) {
                for (Map<String, String> map : pingRule.getDests()) {
                    String str4 = map.get("host");
                    String str5 = map.get("uri");
                    if (x.f(str4) && x.f(str5)) {
                        boolean zContains3 = str4.contains("aliexpress.com");
                        boolean zContains4 = str4.contains("alicdn.com");
                        if (zContains3 || zContains4) {
                            com.aliexpress.service.utils.l.e("com.aliexpress.common.util.m", "pingRule host " + str4, new Object[0]);
                            new PingTask(pingRule.getTimeoutSec(), pingRule.getTtlMax(), str4, str5, pingRule.getType(), cVar).sendNetworkRequest();
                            if (Looper.myLooper() == null) {
                                Looper.prepare();
                            }
                            new Handler(Looper.getMainLooper()).postDelayed(new b(str4, pingRule, str5), 15000L);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.aliexpress.service.utils.l.d("com.aliexpress.common.util.m", th, new Object[0]);
        }
    }
}
