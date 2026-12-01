package anet.channel.strategy;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.Log;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.aidc.netdetect.NetDetectInner;
import com.aidc.netdetect.accs.AmdcPushHandlerService;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.measurement.internal.e8;
import com.taobao.accs.client.GlobalClientInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile k f4038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ENV f4039d = ENV.ONLINE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f4040e = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f4041f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f4043b;

    public class a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f4044a;

        /* JADX INFO: renamed from: anet.channel.strategy.k$a$a, reason: collision with other inner class name */
        public class RunnableC0040a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ q.g f4046a;

            public RunnableC0040a(q.g gVar) {
                this.f4046a = gVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1891170526")) {
                    iSurgeon.surgeon$dispatch("-1891170526", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                if (k.this.b(aVar.f4044a)) {
                    q.g gVar = this.f4046a;
                    if (gVar.f4145k) {
                        k.d().g(gVar);
                    } else if (k.d().c() != null) {
                        k.d().f();
                    }
                }
            }
        }

        public a(f fVar) {
            this.f4044a = fVar;
        }

        @Override // anet.channel.strategy.g
        public final void a(q.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-904018596")) {
                iSurgeon.surgeon$dispatch("-904018596", new Object[]{this, gVar});
            } else {
                t3.b.c(new RunnableC0040a(gVar));
            }
        }
    }

    public class b implements u3.d.InterfaceC0205d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f4048a;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "606845411")) {
                    iSurgeon.surgeon$dispatch("606845411", new Object[]{this});
                    return;
                }
                b bVar = b.this;
                if (k.this.b(bVar.f4048a)) {
                    k.this.f();
                }
            }
        }

        public b(f fVar) {
            this.f4048a = fVar;
        }

        @Override // u3.d.InterfaceC0205d
        public final void background() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1762233851")) {
                iSurgeon.surgeon$dispatch("1762233851", new Object[]{this});
            } else {
                t3.b.c(new a());
            }
        }

        @Override // u3.d.InterfaceC0205d
        public final void forground() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1220487409")) {
                iSurgeon.surgeon$dispatch("1220487409", new Object[]{this});
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f4051a;

        public c(f fVar) {
            this.f4051a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-12690409")) {
                iSurgeon.surgeon$dispatch("-12690409", new Object[]{this});
            } else {
                k.this.b(this.f4051a);
            }
        }
    }

    public k() {
        try {
            this.f4042a = true;
        } catch (Throwable unused) {
            this.f4042a = false;
            ALog.e("awcn.netd.NetDetectAdapter", "未集成net-detect AIDCNetDetect类找不到", null, new Object[0]);
        }
    }

    public static k d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908440143")) {
            return (k) iSurgeon.surgeon$dispatch("-908440143", new Object[0]);
        }
        if (f4038c == null) {
            synchronized (k.class) {
                try {
                    if (f4038c == null) {
                        f4038c = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f4038c;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289620846")) {
            iSurgeon.surgeon$dispatch("-289620846", new Object[]{this});
            return;
        }
        if (this.f4042a) {
            if (!anet.channel.b.O0()) {
                ALog.e("awcn.netd.NetDetectAdapter", "switchEnv 探测开关为 false", null, new Object[0]);
                return;
            }
            ENV envG = anet.channel.g.g();
            String strA = r3.c.a();
            if (f4039d == envG && f4040e.equals(strA)) {
                return;
            }
            f4039d = envG;
            f4040e = strA;
            com.aidc.netdetect.f fVar = new com.aidc.netdetect.f();
            fVar.f6336a = strA;
            r3.h hVarC = r3.a.c();
            fVar.f6337b = hVarC != null ? hVarC.getAppkey() : null;
            fVar.f6338c = r3.a.f15576f;
            fVar.f6339d = anet.channel.b.h0();
            com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
            aVarA.f6319d = fVar;
            com.aidc.netdetect.o oVar = aVarA.f6316a;
            if (oVar != null) {
                oVar.f6380d = fVar;
                oVar.f6382f = fVar.f6336a;
            }
            NetDetectInner.setReoprtDnsServer(true);
        }
    }

    public final boolean b(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "356534870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("356534870", new Object[]{this, fVar})).booleanValue();
        }
        if (!this.f4042a) {
            return false;
        }
        if (!anet.channel.b.O0()) {
            ALog.e("awcn.netd.NetDetectAdapter", "探测开关为 false", null, new Object[0]);
            return false;
        }
        AtomicBoolean atomicBoolean = f4041f;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return atomicBoolean.get();
        }
        this.f4043b = fVar instanceof p ? (p) fVar : null;
        f4040e = r3.c.a();
        com.aidc.netdetect.f fVar2 = new com.aidc.netdetect.f();
        fVar2.f6336a = r3.c.a();
        r3.h hVarC = r3.a.c();
        fVar2.f6337b = hVarC != null ? hVarC.getAppkey() : null;
        fVar2.f6338c = r3.a.f15576f;
        fVar2.f6339d = anet.channel.b.h0();
        com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
        aVarA.getClass();
        if (!com.aidc.netdetect.a.f6314h) {
            fh.b.f13357a = new c1.d();
            try {
                if (Log.isLoggable("awcn_useSysLogPrint", 2)) {
                    com.aidc.netdetect.a.f6315i = true;
                    fh.b.c("netd.NetDetectMrg", "useSysLogPrint is true");
                }
            } catch (Throwable unused) {
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVarA.f6319d = fVar2;
            com.aidc.netdetect.o oVar = new com.aidc.netdetect.o();
            aVarA.f6316a = oVar;
            oVar.f6380d = fVar2;
            oVar.f6382f = fVar2.f6336a;
            if (oVar.f6379c != null) {
                fh.b.b("netd.PolicyMgr", "loadLocalPolicyAsync 已从本地完成了load，不再load");
            } else {
                com.aidc.netdetect.q.f6387b.submit(new com.aidc.netdetect.n(oVar));
            }
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("host");
            dimensionSetCreate.addDimension("detect_az");
            dimensionSetCreate.addDimension("host_ip");
            dimensionSetCreate.addDimension("port");
            dimensionSetCreate.addDimension(WVPluginManager.KEY_METHOD);
            dimensionSetCreate.addDimension("paths");
            dimensionSetCreate.addDimension("customMap");
            dimensionSetCreate.addDimension("detect_id");
            dimensionSetCreate.addDimension("falcoId");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure("detect_count");
            measureSetCreate.addMeasure("detect_response_num");
            measureSetCreate.addMeasure("detect_loss");
            measureSetCreate.addMeasure("detect_min");
            measureSetCreate.addMeasure("detect_max");
            measureSetCreate.addMeasure("detect_avg");
            measureSetCreate.addMeasure("detect_stddev");
            measureSetCreate.addMeasure("detect_total");
            measureSetCreate.addMeasure("netQresult");
            AppMonitor.register("networkPrefer", "netDetect", measureSetCreate, dimensionSetCreate);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension("host");
            dimensionSetCreate2.addDimension(WVPluginManager.KEY_METHOD);
            dimensionSetCreate2.addDimension("errCode");
            dimensionSetCreate2.addDimension("errMsg");
            MeasureSet measureSetCreate2 = MeasureSet.create();
            measureSetCreate2.addMeasure("error_count");
            AppMonitor.register("networkPrefer", "netDetectError", measureSetCreate2, dimensionSetCreate2);
            aVarA.f6317b = new com.aidc.netdetect.k();
            fh.b.b("netd.NetDetectMrg", "registerAmdcPushService");
            if (w6.c.f16753b == null) {
                try {
                    w6.c.f16753b = GlobalClientInfo.getContext();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            GlobalClientInfo.getInstance(w6.c.f16753b).registerService("amdc-push", AmdcPushHandlerService.class.getName());
            NetDetectInner.setReoprtDnsServer(true);
            fh.b.b("netd.NetDetectMrg", com.facebook.m.a(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("AIDCNetDetect init finish, use time: ")));
            com.aidc.netdetect.a.f6314h = true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1642578341")) {
            iSurgeon2.surgeon$dispatch("1642578341", new Object[]{this});
        } else {
            com.aidc.netdetect.a.a().f6318c = new l(this);
        }
        return true;
    }

    public final String c() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190118659")) {
            return (String) iSurgeon.surgeon$dispatch("-1190118659", new Object[]{this});
        }
        if (!this.f4042a) {
            return null;
        }
        if (!anet.channel.b.O0()) {
            ALog.e("awcn.netd.NetDetectAdapter", "getCurrDetectKey 探测开关为 false", null, new Object[0]);
            return null;
        }
        com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
        if (com.aidc.netdetect.a.f6314h) {
            strA = aVarA.f6316a.a();
        } else {
            aVarA.getClass();
            strA = null;
        }
        ALog.f("awcn.netd.NetDetectAdapter", android.taobao.windvane.embed.a.c("getCurrDetectKey:", strA), null, new Object[0]);
        return strA;
    }

    public final void e(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235161849")) {
            iSurgeon.surgeon$dispatch("1235161849", new Object[]{this, fVar});
            return;
        }
        n.a().j(new a(fVar));
        u3.d.e(new b(fVar));
        c cVar = new c(fVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        t3.b.a();
        ThreadPoolExecutor threadPoolExecutor = t3.b.f16075g;
        if (threadPoolExecutor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) threadPoolExecutor).schedule(cVar, 3000L, timeUnit);
        } else {
            t3.b.f16069a.schedule((Runnable) new e8(cVar, 1), 3000L, timeUnit);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693494567")) {
            iSurgeon.surgeon$dispatch("-1693494567", new Object[]{this});
            return;
        }
        if (this.f4042a) {
            if (!anet.channel.b.O0()) {
                ALog.e("awcn.netd.NetDetectAdapter", "startNetDetect 探测开关为 false", null, new Object[0]);
                return;
            }
            if (!anet.channel.b.I()) {
                ALog.e("awcn.netd.NetDetectAdapter", "startNetDetect 探测实验为 false", null, new Object[0]);
                return;
            }
            a();
            com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
            if (!com.aidc.netdetect.a.f6314h) {
                aVarA.getClass();
                return;
            }
            com.aidc.netdetect.o oVar = aVarA.f6316a;
            JSONObject jSONObject = oVar.f6377a;
            if (jSONObject == null) {
                oVar.f6381e = aVarA.f6320e;
                return;
            }
            fh.b.b("netd.NetDetectMrg", "startDetectWithPolicyAsync policy：" + jSONObject);
            com.aidc.netdetect.q.f6387b.submit(new com.aidc.netdetect.c(aVarA, jSONObject, 0));
        }
    }

    public final void g(q.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440438146")) {
            iSurgeon.surgeon$dispatch("-440438146", new Object[]{this, gVar});
            return;
        }
        if (this.f4042a) {
            if (!anet.channel.b.O0()) {
                ALog.e("awcn.netd.NetDetectAdapter", "探测开关为 false", null, new Object[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder("startNetDetect: ");
            String str = gVar.f4143i;
            sb2.append(str);
            ALog.e("awcn.netd.NetDetectAdapter", sb2.toString(), null, new Object[0]);
            a();
            com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
            aVarA.getClass();
            if (com.aidc.netdetect.a.f6314h && str != null) {
                com.aidc.netdetect.o oVar = aVarA.f6316a;
                oVar.getClass();
                com.aidc.netdetect.q.f6387b.submit(new com.aidc.netdetect.m(oVar, str));
                aVarA.f6316a.f6381e = aVarA.f6320e;
            }
            HashMap map = new HashMap();
            q.e[] eVarArr = gVar.f4136b;
            if (eVarArr != null) {
                for (q.e eVar : eVarArr) {
                    if (eVar != null) {
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = eVar.f4122f;
                        if (strArr != null) {
                            arrayList.addAll(Arrays.asList(strArr));
                        }
                        q.j[] jVarArr = eVar.f4125i;
                        if (jVarArr != null) {
                            for (q.j jVar : jVarArr) {
                                arrayList.add(jVar.f4151a);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            map.put(eVar.f4117a, arrayList);
                        }
                    }
                }
                com.aidc.netdetect.a aVarA2 = com.aidc.netdetect.a.a();
                aVarA2.getClass();
                com.aidc.netdetect.q.f6387b.submit(new com.aidc.netdetect.b(aVarA2, map, 0));
            }
        }
    }
}
