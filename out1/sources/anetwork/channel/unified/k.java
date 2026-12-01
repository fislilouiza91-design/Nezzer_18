package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.SessionCenter;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u3.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f4439a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1074792308")) {
                iSurgeon.surgeon$dispatch("1074792308", new Object[]{this});
            } else {
                k.this.f4439a.f4423e.run();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-732662155")) {
                iSurgeon.surgeon$dispatch("-732662155", new Object[]{this});
                return;
            }
            k kVar = k.this;
            g gVar = kVar.f4439a;
            l3.c cVar = gVar.f4419a.f4331b;
            a4.a aVar = gVar.f4420b;
            kVar.new f(0, cVar, aVar).b(cVar, aVar);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1754850678")) {
                iSurgeon.surgeon$dispatch("1754850678", new Object[]{this});
                return;
            }
            k kVar = k.this;
            g gVar = kVar.f4439a;
            l3.c cVar = gVar.f4419a.f4331b;
            a4.a aVar = gVar.f4420b;
            kVar.new f(0, cVar, aVar).b(cVar, aVar);
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-52603785")) {
                iSurgeon.surgeon$dispatch("-52603785", new Object[]{this});
                return;
            }
            k kVar = k.this;
            g gVar = kVar.f4439a;
            l3.c cVar = gVar.f4419a.f4331b;
            a4.a aVar = gVar.f4420b;
            kVar.new f(0, cVar, aVar).b(cVar, aVar);
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860058248")) {
                iSurgeon.surgeon$dispatch("-1860058248", new Object[]{this});
                return;
            }
            if (k.this.f4439a.f4422d.compareAndSet(false, true)) {
                RequestStatistic requestStatistic = k.this.f4439a.f4419a.f4338i;
                if (requestStatistic.isDone.compareAndSet(false, true)) {
                    requestStatistic.statusCode = -202;
                    requestStatistic.netErrorCode = -202;
                    requestStatistic.msg = u3.g.a(-202);
                    requestStatistic.rspEnd = System.currentTimeMillis();
                    g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                    ALog.e("anet.UnifiedRequestTask", "task time out", k.this.f4439a.f4421c, "rs", requestStatistic);
                    y2.a.f17057a.commitStat(new ExceptionStatistic(-202, null, requestStatistic, null));
                }
                k.this.f4439a.b();
                k.this.f4439a.a();
                k.this.f4439a.c();
                g gVar = k.this.f4439a;
                gVar.f4420b.onFinish(new DefaultFinishEvent(-202, (String) null, gVar.f4419a.f4331b));
            }
        }
    }

    public class f implements a4.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l3.c f4446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a4.a f4447c;

        public f(int i10, l3.c cVar, a4.a aVar) {
            this.f4445a = i10;
            this.f4446b = cVar;
            this.f4447c = aVar;
        }

        public final a4.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1740000009") ? (a4.a) iSurgeon.surgeon$dispatch("1740000009", new Object[]{this}) : this.f4447c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3, types: [anet.channel.statist.RequestStatistic] */
        /* JADX WARN: Type inference failed for: r5v4, types: [anet.channel.statist.RequestStatistic] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Class<q3.b>] */
        /* JADX WARN: Type inference failed for: r7v1, types: [long] */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v2, types: [long] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v9 */
        public final Future b(l3.c cVar, a4.a aVar) {
            b3.a aVar2;
            anetwork.channel.unified.d fVar;
            int length;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1338027943")) {
                return (Future) iSurgeon.surgeon$dispatch("-1338027943", new Object[]{this, cVar, aVar});
            }
            if (k.this.f4439a.f4422d.get()) {
                ALog.f("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", cVar.f14523l, new Object[0]);
                return null;
            }
            int i10 = this.f4445a;
            CopyOnWriteArrayList<a4.b> copyOnWriteArrayList = a4.c.f22a;
            if (i10 < copyOnWriteArrayList.size()) {
                k kVar = k.this;
                int i11 = this.f4445a;
                f fVar2 = kVar.new f(1 + i11, cVar, aVar);
                a4.b bVar = copyOnWriteArrayList.get(i11);
                k.this.f4439a.f4419a.f4338i.lastInterceptor = String.valueOf(bVar.getClass());
                return bVar.intercept(fVar2);
            }
            g gVar = k.this.f4439a;
            gVar.f4419a.f4331b = cVar;
            gVar.f4420b = aVar;
            ALog.e("anet.UnifiedRequestTask", "start task", gVar.f4421c, new Object[0]);
            if (!w3.b.f16709c) {
                aVar2 = null;
                break;
            }
            String strC = k.this.f4439a.f4419a.c();
            Map<String, String> mapB = k.this.f4439a.f4419a.b();
            ReentrantReadWriteLock.ReadLock readLock = v3.b.f16577b;
            try {
                readLock.lock();
                Iterator it = v3.b.f16576a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        readLock.unlock();
                        aVar2 = null;
                        break;
                    }
                    v3.b.a aVar3 = (v3.b.a) it.next();
                    if (aVar3.f16580b.a(strC, mapB)) {
                        aVar2 = aVar3.f16579a;
                        readLock.unlock();
                        break;
                    }
                }
            } catch (Throwable th2) {
                readLock.unlock();
                throw th2;
            }
            boolean z10 = aVar2 != null;
            anetwork.channel.entity.i iVar = k.this.f4439a.f4419a;
            ?? r6 = iVar.f4338i;
            u3.i iVar2 = iVar.f4331b.f14513b;
            String str = iVar.f4342m;
            Random random = q3.b.f15398a;
            ?? r10 = str;
            ?? CurrentTimeMillis = System.currentTimeMillis();
            try {
                if (anet.channel.b.B() && anet.channel.b.q1(iVar2.f16359e)) {
                    boolean z11 = NetworkStatusHelper.f3968a;
                    q3.b.c(r6, r10, CurrentTimeMillis, "ping", anet.channel.status.b.f3980i);
                    anetwork.channel.entity.i iVar3 = k.this.f4439a.f4419a;
                    RequestStatistic requestStatistic = iVar3.f4338i;
                    u3.i iVar4 = iVar3.f4331b.f14513b;
                    SessionCenter sessionCenter = SessionCenter.getInstance();
                    r6 = k.this.f4439a.f4421c;
                    r10 = q3.b.class;
                    synchronized (r10) {
                        try {
                            String[] strArr = q3.b.f15399b;
                            CurrentTimeMillis = strArr;
                            if (strArr != null && (length = strArr.length) != 0) {
                                try {
                                    CurrentTimeMillis = length;
                                    q3.a aVar4 = new q3.a(sessionCenter, r6);
                                    t3.b.f16074f.submit(aVar4);
                                    CurrentTimeMillis = aVar4;
                                } catch (Throwable th3) {
                                    q3.b.f15400c.set(false);
                                    ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] fail!!", r6, "error", th3);
                                    CurrentTimeMillis = "anet.NetworkFullLowLatency";
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                } else {
                    ALog.f("anet.NetworkFullLowLatency", "isNetFullLowLatencyEnable. isNetFullLowLatencyEnable = ".concat(anet.channel.b.B() ? "true " : "false"), r10, new Object[0]);
                }
            } catch (Throwable th5) {
                q3.b.c(r6, r10, CurrentTimeMillis, "error", th5.toString());
            }
            g gVar2 = k.this.f4439a;
            if (z10) {
                anetwork.channel.unified.a aVar5 = new anetwork.channel.unified.a();
                aVar5.f4365a = null;
                aVar5.f4366b = null;
                aVar5.f4367c = false;
                aVar5.f4365a = gVar2;
                aVar5.f4366b = aVar2;
                fVar = aVar5;
            } else {
                fVar = new anetwork.channel.unified.f(k.this.f4439a, null, null);
            }
            gVar2.f4423e = fVar;
            if (z10) {
                t3.b.f(1, k.this.f4439a.f4423e);
            } else {
                k.a(k.this);
                k.b(k.this);
                k.this.f4439a.f4423e.run();
            }
            k.this.d();
            return null;
        }

        public final l3.c c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1401841036") ? (l3.c) iSurgeon.surgeon$dispatch("-1401841036", new Object[]{this}) : this.f4446b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[LOOP:1: B:38:0x0073->B:104:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:2: B:64:0x00d0->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:3: B:76:0x00fb->B:110:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0117  */
    public static void a(k kVar) {
        u3.i iVar;
        ConcurrentHashMap<String, List<Pair<String, String>>> concurrentHashMap;
        List<Pair<String, String>> list;
        ConcurrentHashMap<String, List<String>> concurrentHashMap2;
        List<String> list2;
        Iterator<String> it;
        CopyOnWriteArrayList<Pair<String, String>> copyOnWriteArrayList;
        Iterator<Pair<String, String>> it2;
        Pair<String, String> next;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2;
        kVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110701947")) {
            iSurgeon.surgeon$dispatch("-110701947", new Object[]{kVar});
            return;
        }
        if ((w3.b.D || !(w3.b.B == null || w3.b.B.isEmpty())) && w3.b.C) {
            boolean z10 = NetworkStatusHelper.f3968a;
            if ((anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.WIFI ? anet.channel.status.b.f3992u : null) != null) {
                String str = kVar.f4439a.f4419a.f4331b.f14522k;
                if (TextUtils.isEmpty(str)) {
                    iVar = kVar.f4439a.f4419a.f4331b.f14513b;
                    if (iVar == null) {
                        return;
                    }
                    if (w3.b.D) {
                        concurrentHashMap = w3.b.A;
                        if (concurrentHashMap == null) {
                            return;
                        }
                        while (r3.hasNext()) {
                            if (iVar.f16357c.startsWith((String) pair.first)) {
                                if (w3.b.B != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    if (list2 != w3.b.f16715i) {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                concurrentHashMap = w3.b.A;
                                if (concurrentHashMap == null) {
                                    return;
                                }
                                while (r3.hasNext()) {
                                    if (iVar.f16357c.startsWith((String) pair.first)) {
                                        if (w3.b.B != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                return;
                            }
                            if (iVar.f16357c.startsWith(it.next())) {
                            }
                        }
                    }
                } else {
                    if (w3.b.D && (copyOnWriteArrayList2 = w3.b.f16730x) != null) {
                        Iterator<String> it3 = copyOnWriteArrayList2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                copyOnWriteArrayList = w3.b.f16732z;
                                if (copyOnWriteArrayList != null) {
                                    it2 = copyOnWriteArrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (str.equalsIgnoreCase((String) next.first)) {
                                                if (w3.b.B != null || !w3.b.B.contains(next.second)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (str.equalsIgnoreCase(it3.next())) {
                            }
                            if (!"picture".equalsIgnoreCase(kVar.f4439a.f4419a.f4345p)) {
                            }
                        }
                    } else {
                        copyOnWriteArrayList = w3.b.f16732z;
                        if (copyOnWriteArrayList != null) {
                            it2 = copyOnWriteArrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (str.equalsIgnoreCase((String) next.first)) {
                                        if (w3.b.B != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iVar = kVar.f4439a.f4419a.f4331b.f14513b;
                    if (iVar == null) {
                        return;
                    }
                    if (w3.b.D || (concurrentHashMap2 = w3.b.f16731y) == null || (list2 = concurrentHashMap2.get(iVar.f16356b)) == null) {
                        concurrentHashMap = w3.b.A;
                        if (concurrentHashMap == null) {
                            return;
                        }
                        while (r3.hasNext()) {
                            if (iVar.f16357c.startsWith((String) pair.first)) {
                                if (w3.b.B != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    if (list2 != w3.b.f16715i) {
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                concurrentHashMap = w3.b.A;
                                if (concurrentHashMap == null && (list = concurrentHashMap.get(iVar.f16356b)) != null) {
                                    for (Pair<String, String> pair : list) {
                                        if (iVar.f16357c.startsWith((String) pair.first)) {
                                            if (w3.b.B != null || !w3.b.B.contains(pair.second)) {
                                                return;
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            if (iVar.f16357c.startsWith(it.next())) {
                            }
                        }
                    }
                }
                if (anet.channel.g.m()) {
                    ALog.e("anet.UnifiedRequestTask", "[submitMultiPathTask]not allow to use multi path in background.", kVar.f4439a.f4421c, new Object[0]);
                    return;
                }
                if (kVar.f4439a.f4419a.f4331b.f14529r.retryTimes > 0 && kVar.f4439a.f4419a.f4338i.retryTimes <= kVar.f4439a.f4419a.f4338i.maxRetryTime + kVar.f4439a.f4419a.f4338i.maxLongLinkRetryTime) {
                    l3.c.a aVarF = kVar.f4439a.f4419a.f4331b.f();
                    aVarF.a("x-nw-retry", "true");
                    kVar.f4439a.f4419a.f4331b = aVarF.b();
                }
                if (!kVar.f4439a.f4419a.d()) {
                    ALog.e("anet.UnifiedRequestTask", "[submitMultiPathTask]not allow to retry.", kVar.f4439a.f4421c, new Object[0]);
                    return;
                }
                g gVar = kVar.f4439a;
                g gVar2 = kVar.f4439a;
                anetwork.channel.unified.e eVar = new anetwork.channel.unified.e();
                eVar.f4379a = false;
                eVar.f4380b = null;
                eVar.f4382d = 0;
                eVar.f4383e = 0;
                eVar.f4385g = new AtomicBoolean(false);
                eVar.f4381c = gVar2;
                anetwork.channel.entity.i iVar2 = gVar2.f4419a;
                eVar.f4384f = iVar2.f4331b;
                iVar2.b().get("f-refer");
                gVar.f4424f = eVar;
                kVar.f4439a.f4419a.f4338i.allowMultiPath = 1;
                t3.b.h(new i(kVar), w3.b.f16729w, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static void b(k kVar) {
        kVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380550484")) {
            iSurgeon.surgeon$dispatch("-1380550484", new Object[]{kVar});
            return;
        }
        if (anet.channel.b.h1() && r3.g.f().g().contains(kVar.f4439a.f4419a.f4331b.f14513b.f16356b)) {
            if (anet.channel.g.n()) {
                ALog.e("anet.UnifiedRequestTask", "[submitStandbyReqTask]not allow to use standby in background.", kVar.f4439a.f4421c, new Object[0]);
                return;
            }
            if (kVar.f4439a.f4419a.f4331b.f14529r.retryTimes > 0 && kVar.f4439a.f4419a.f4338i.retryTimes <= kVar.f4439a.f4419a.f4338i.maxRetryTime + kVar.f4439a.f4419a.f4338i.maxLongLinkRetryTime) {
                l3.c.a aVarF = kVar.f4439a.f4419a.f4331b.f();
                aVarF.a("x-nw-retry", "true");
                kVar.f4439a.f4419a.f4331b = aVarF.b();
            }
            if (!kVar.f4439a.f4419a.d()) {
                ALog.e("anet.UnifiedRequestTask", "[submitStandbyReqTask]not allow to retry.", kVar.f4439a.f4421c, new Object[0]);
                return;
            }
            g gVar = kVar.f4439a;
            h hVar = new h();
            hVar.f4429c = 0;
            hVar.f4430d = 0;
            hVar.f4431e = new AtomicBoolean(false);
            hVar.f4432f = false;
            hVar.f4433g = null;
            hVar.f4427a = gVar;
            hVar.f4428b = gVar.f4419a.f4331b;
            gVar.f4425g = hVar;
            t3.b.h(new j(kVar), anet.channel.b.q(), TimeUnit.SECONDS);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412891195")) {
            iSurgeon.surgeon$dispatch("412891195", new Object[]{this});
            return;
        }
        if (this.f4439a.f4422d.compareAndSet(false, true)) {
            g gVar = this.f4439a;
            ALog.e("anet.UnifiedRequestTask", "task cancelled", gVar.f4421c, "URL", gVar.f4419a.f4331b.f14513b.f16360f);
            RequestStatistic requestStatistic = this.f4439a.f4419a.f4338i;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = -204;
                requestStatistic.netErrorCode = -204;
                requestStatistic.msg = u3.g.a(-204);
                requestStatistic.rspEnd = System.currentTimeMillis();
                g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                y2.a.f17057a.commitStat(new ExceptionStatistic(-204, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    j3.c.b.f14185a.a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f4439a.b();
            this.f4439a.a();
            this.f4439a.c();
            this.f4439a.d();
            g gVar2 = this.f4439a;
            gVar2.f4420b.onFinish(new DefaultFinishEvent(-204, (String) null, gVar2.f4419a.f4331b));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710613089")) {
            iSurgeon.surgeon$dispatch("710613089", new Object[]{this});
            return;
        }
        g gVar = this.f4439a;
        e eVar = new e();
        anetwork.channel.entity.i iVar = gVar.f4419a;
        gVar.f4426h = t3.b.f16069a.schedule(eVar, (iVar.f4333d + 1) * iVar.f4340k, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    public final Future e() {
        x2.b.a aVar;
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        x2.b bVar;
        SpanContext spanContextExtractMapToContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969874551")) {
            return (Future) iSurgeon.surgeon$dispatch("969874551", new Object[]{this});
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f4439a.f4419a.f4338i.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f4439a.f4419a.f4338i.start = jCurrentTimeMillis;
        anetwork.channel.entity.i iVar = this.f4439a.f4419a;
        RequestStatistic requestStatistic = iVar.f4338i;
        requestStatistic.isReqSync = iVar.f4344o;
        requestStatistic.isReqMain = Looper.myLooper() == Looper.getMainLooper();
        this.f4439a.f4419a.f4338i.multiPathOpened = w3.b.C ? 1 : 0;
        this.f4439a.f4419a.f4338i.mpquicOpened = w3.b.H ? 1 : 0;
        try {
            anetwork.channel.entity.i iVar2 = this.f4439a.f4419a;
            iVar2.f4338i.netReqStart = Long.valueOf(iVar2.f4330a.getExtProperty("f-netReqStart")).longValue();
        } catch (Exception unused) {
        }
        g3.a.b bVar2 = g3.a.f13434b;
        Map<String, String> map = this.f4439a.f4419a.f4330a.extProperties;
        bVar2.getClass();
        if (g3.a.f13436d && (bVar = bVar2.f13438a) != null) {
            try {
                if (bVar.f16856a) {
                    FalcoTracer falcoTracer = bVar.f16857b;
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("network", "Network_UnknownScene");
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(map)) != null) {
                        falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                    }
                    FalcoNetworkAbilitySpan falcoNetworkAbilitySpanStartNetworkAbilitySpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                    falcoNetworkAbilitySpanStartNetworkAbilitySpan.setOperationName("process_request");
                    aVar = new x2.b.a(falcoNetworkAbilitySpanStartNetworkAbilitySpan);
                } else {
                    aVar = null;
                }
            } catch (Throwable unused2) {
                g3.a.f13436d = false;
                ALog.e("anet.AnalysisFactory", "createRequest log fail.", null, new Object[0]);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            this.f4439a.f4419a.f4338i.span = aVar;
            g3.a.f13434b.a(aVar, "netReqStart", "url=" + this.f4439a.f4419a.c());
        }
        String extProperty = this.f4439a.f4419a.f4330a.getExtProperty("f-traceId");
        if (!TextUtils.isEmpty(extProperty)) {
            this.f4439a.f4419a.f4338i.falcoId = extProperty;
        }
        String extProperty2 = this.f4439a.f4419a.f4330a.getExtProperty("f-reqProcess");
        anetwork.channel.entity.i iVar3 = this.f4439a.f4419a;
        RequestStatistic requestStatistic2 = iVar3.f4338i;
        requestStatistic2.process = extProperty2;
        requestStatistic2.pTraceId = iVar3.f4330a.getExtProperty("f-pTraceId");
        String strB = android.taobao.windvane.extra.uc.i.b("[falcoId:", extProperty, "]start");
        g gVar = this.f4439a;
        String str = gVar.f4421c;
        anetwork.channel.entity.i iVar4 = gVar.f4419a;
        ALog.e("anet.UnifiedRequestTask", strB, str, "bizId", iVar4.f4331b.f14522k, "processFrom", extProperty2, "url", iVar4.c());
        u3.i iVar5 = this.f4439a.f4419a.f4331b.f14513b;
        if (iVar5 != null && (concurrentHashMap = w3.b.f16721o) != null && (list = concurrentHashMap.get(iVar5.f16356b)) != null) {
            if (list != w3.b.f16715i) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (iVar5.f16357c.startsWith(it.next())) {
                    }
                }
            }
            g gVar2 = this.f4439a;
            anetwork.channel.unified.b bVar3 = new anetwork.channel.unified.b();
            bVar3.f4368a = false;
            bVar3.f4369b = null;
            bVar3.f4371d = 0;
            bVar3.f4372e = 0;
            bVar3.f4370c = gVar2;
            bVar3.f4373f = gVar2.f4419a.f4331b;
            this.f4439a.f4423e = bVar3;
            bVar3.f4369b = new l3.b(t3.b.f16074f.submit(new a()), this.f4439a.f4419a.f4331b.f14523l);
            d();
            return new anetwork.channel.unified.c(this);
        }
        if (anet.channel.b.d0() && "picture".equals(this.f4439a.f4419a.f4345p)) {
            this.f4439a.f4419a.f4338i.threadPoolType = "picture";
            t3.b.e(new b());
        } else if (anet.channel.b.g0()) {
            t3.b.f("mtop".equals(this.f4439a.f4419a.f4345p) ? 0 : m.a(this.f4439a.f4419a.f4331b), new c());
        } else {
            t3.b.f(0, new d());
        }
        return new anetwork.channel.unified.c(this);
    }
}
