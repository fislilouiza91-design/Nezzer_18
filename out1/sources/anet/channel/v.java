package anet.channel;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.session.TnetSpdySession;
import anet.channel.session.a.RunnableC0037a;
import anet.channel.session.a.b;
import anet.channel.session.a.c;
import anet.channel.statist.H3TransOptStat;
import anet.channel.statist.SessionConnStat;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import aq0.a0;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.FlowCenter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ConcurrentHashMap f4170t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SessionCenter f4174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f4175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f4176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile k f4177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile k f4178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile ScheduledFuture f4179i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile c f4184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile ScheduledFuture f4185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile k f4186p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap<m, d> f4180j = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SessionConnStat f4181k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4182l = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f4187q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f4188r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Set<anet.channel.strategy.d> f4189s = Collections.newSetFromMap(new ConcurrentHashMap());

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f4190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<e3.a> f4191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e3.a f4192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4193d = false;

        /* JADX INFO: renamed from: anet.channel.v$a$a, reason: collision with other inner class name */
        public class RunnableC0041a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ k f4195a;

            public RunnableC0041a(k kVar) {
                this.f4195a = kVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f4195a;
                a aVar = a.this;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1971095711")) {
                    iSurgeon.surgeon$dispatch("-1971095711", new Object[]{this});
                } else {
                    try {
                        v.this.w(aVar.f4190a, kVar.getConnType().a(), kVar.getConnType().b() ? 2 : 1, u3.o.a(v.this.f4174d.seqNum), null, 0L);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public a(Context context, List<e3.a> list, e3.a aVar) {
            this.f4190a = context;
            this.f4191b = list;
            this.f4192c = aVar;
        }

        public final void a(k kVar, long j10, int i10) {
            o oVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1591846887")) {
                iSurgeon.surgeon$dispatch("1591846887", new Object[]{this, kVar, Long.valueOf(j10), Integer.valueOf(i10)});
                return;
            }
            boolean zM = g.m();
            ALog.c("awcn.SessionRequest", "Connect Disconnect", this.f4192c.f13018c, "session", kVar, "host", v.this.p(), "appIsBg", Boolean.valueOf(zM), "isHandleFinish", Boolean.valueOf(this.f4193d));
            v vVar = v.this;
            vVar.f4175e.i(vVar, kVar);
            if (this.f4193d) {
                return;
            }
            this.f4193d = true;
            if (kVar.autoReCreate) {
                if (zM && ((oVar = v.this.f4176f) == null || !oVar.f3863c || anet.channel.b.w())) {
                    ALog.e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.f4192c.f13018c, "session", kVar);
                    return;
                }
                if (!NetworkStatusHelper.d()) {
                    ALog.e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.f4192c.f13018c, "session", kVar);
                    return;
                }
                try {
                    v vVar2 = v.this;
                    if (vVar2.f4175e.f(vVar2, 1) != null) {
                        ALog.e("awcn.SessionRequest", "[onDisConnect]already have other session.", this.f4192c.f13018c, new Object[0]);
                        return;
                    }
                    o oVar2 = v.this.f4176f;
                    int iE = (oVar2 == null || !oVar2.f3863c) ? 10000 : anet.channel.b.e();
                    ALog.e("awcn.SessionRequest", "session disconnected, try to recreate session.", this.f4192c.f13018c, "delay period ", Integer.valueOf(iE));
                    t3.b.h(new RunnableC0041a(kVar), (long) (Math.random() * ((double) iE)), TimeUnit.MILLISECONDS);
                } catch (Exception unused) {
                }
            }
        }

        public final void b(k kVar, long j10, int i10, int i11) {
            anet.channel.strategy.d dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "730283197")) {
                iSurgeon.surgeon$dispatch("730283197", new Object[]{this, kVar, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            ALog.c("awcn.SessionRequest", "Connect failed", this.f4192c.f13018c, "session", kVar, "host", v.this.p(), "isHandleFinish", Boolean.valueOf(this.f4193d));
            try {
                e3.a aVar = this.f4192c;
                if (aVar != null && aVar.a() != null && this.f4192c.a().b() && (dVar = this.f4192c.f13016a) != null) {
                    v.this.f4189s.add(dVar);
                }
            } catch (Throwable unused) {
            }
            v.this.getClass();
            if (this.f4193d) {
                return;
            }
            this.f4193d = true;
            if (v.this.f4188r.get()) {
                v vVar = v.this;
                vVar.f4175e.i(vVar, kVar);
                if (!kVar.tryNextWhenFail || !NetworkStatusHelper.d() || this.f4191b.isEmpty()) {
                    v.this.k();
                    v.b(v.this, kVar, i10, i11);
                    synchronized (v.this.f4180j) {
                        try {
                            for (Map.Entry<m, d> entry : v.this.f4180j.entrySet()) {
                                d value = entry.getValue();
                                if (value.f4206b.compareAndSet(false, true)) {
                                    t3.b.f16069a.remove(value);
                                    entry.getKey().a();
                                }
                            }
                            v.this.f4180j.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
                ALog.c("awcn.SessionRequest", "use next connInfo to create session", this.f4192c.f13018c, "host", v.this.p());
                e3.a aVar2 = this.f4192c;
                if (aVar2.f13019d == aVar2.f13020e && (i11 == -2003 || i11 == -2410)) {
                    ListIterator<e3.a> listIterator = this.f4191b.listIterator();
                    while (listIterator.hasNext()) {
                        if (kVar.getIp().equals(listIterator.next().f13016a.getIp())) {
                            listIterator.remove();
                        }
                    }
                }
                if (s3.b.d(kVar.getIp())) {
                    ListIterator<e3.a> listIterator2 = this.f4191b.listIterator();
                    while (listIterator2.hasNext()) {
                        if (s3.b.d(listIterator2.next().f13016a.getIp())) {
                            listIterator2.remove();
                        }
                    }
                    if (v.this.f4185o != null) {
                        if (v.this.f4185o.isDone()) {
                            ALog.c("awcn.SessionRequest", "we already start complex!", kVar.mSeq, new Object[0]);
                            return;
                        }
                        ALog.c("awcn.SessionRequest", "it already failed , so start complex task!", kVar.mSeq, new Object[0]);
                        v.this.f4185o.cancel(false);
                        t3.b.f(1, v.this.f4184n);
                        return;
                    }
                    List<e3.a> list = this.f4191b;
                    if ((list == null || list.isEmpty()) && u3.j.f() == 3) {
                        this.f4191b = v.this.m(kVar.mSeq, anet.channel.strategy.n.a().o(v.this.o(), kVar.getRealHost(), v.this.p().startsWith("https")));
                        ALog.e("awcn.SessionRequest", "ipv6 failed will retry with local dns ipv4 " + this.f4191b.toString(), kVar.mSeq, new Object[0]);
                    }
                }
                if (this.f4192c.a().b() && g.n()) {
                    ListIterator<e3.a> listIterator3 = this.f4191b.listIterator();
                    while (listIterator3.hasNext()) {
                        if (listIterator3.next().a().b()) {
                            listIterator3.remove();
                        }
                    }
                }
                if (anet.channel.b.i0() && this.f4192c.a().b() && v.this.f4189s.size() > anet.channel.b.g()) {
                    ListIterator<e3.a> listIterator4 = this.f4191b.listIterator();
                    StringBuilder sb2 = new StringBuilder();
                    int i12 = 0;
                    while (listIterator4.hasNext()) {
                        e3.a next = listIterator4.next();
                        if (next.a().b()) {
                            anet.channel.strategy.d dVar2 = next.f13016a;
                            if (dVar2 != null && dVar2.getIp() != null) {
                                if (i12 > 0) {
                                    sb2.append('|');
                                }
                                sb2.append(next.f13016a.toString());
                            }
                            i12++;
                            listIterator4.remove();
                        }
                    }
                    if (i12 > 0) {
                        ALog.f("awcn.SessionRequest", "Removed H3 strategies after reaching fail threshold", this.f4192c.f13018c, "failedH3Count", String.valueOf(v.this.f4189s.size()), "removedH3Strategies", sb2.toString());
                    }
                }
                if (!this.f4191b.isEmpty()) {
                    e3.a aVarRemove = this.f4191b.remove(0);
                    if (kVar.isComplex) {
                        v vVar2 = v.this;
                        Context context = this.f4190a;
                        List<e3.a> list2 = this.f4191b;
                        vVar2.h(context, aVarRemove, list2, vVar2.new a(context, list2, aVarRemove), aVarRemove.f13018c);
                        return;
                    }
                    v vVar3 = v.this;
                    Context context2 = this.f4190a;
                    List<e3.a> list3 = this.f4191b;
                    vVar3.j(context2, aVarRemove, list3, vVar3.new a(context2, list3, aVarRemove), aVarRemove.f13018c);
                    return;
                }
                v.this.k();
                v.b(v.this, kVar, i10, i11);
                synchronized (v.this.f4180j) {
                    try {
                        for (Map.Entry<m, d> entry2 : v.this.f4180j.entrySet()) {
                            d value2 = entry2.getValue();
                            if (value2.f4206b.compareAndSet(false, true)) {
                                t3.b.f16069a.remove(value2);
                                entry2.getKey().a();
                            }
                        }
                        v.this.f4180j.clear();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00d1 A[Catch: all -> 0x00f4, TryCatch #0 {all -> 0x00f4, blocks: (B:29:0x00bf, B:30:0x00cb, B:32:0x00d1, B:34:0x00e5, B:37:0x00f7, B:38:0x00fe), top: B:68:0x00bf }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0105 A[Catch: all -> 0x0078, Exception -> 0x007b, TryCatch #1 {Exception -> 0x007b, blocks: (B:12:0x0058, B:14:0x0063, B:16:0x006d, B:23:0x007e, B:26:0x0083, B:27:0x0097, B:28:0x00be, B:39:0x00ff, B:41:0x0105, B:42:0x010e, B:44:0x0113, B:46:0x0119, B:48:0x0123, B:49:0x0149, B:51:0x014f, B:53:0x0159, B:54:0x0178, B:56:0x017e, B:58:0x0188, B:61:0x01ba), top: B:70:0x0058, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0113 A[Catch: all -> 0x0078, Exception -> 0x007b, TryCatch #1 {Exception -> 0x007b, blocks: (B:12:0x0058, B:14:0x0063, B:16:0x006d, B:23:0x007e, B:26:0x0083, B:27:0x0097, B:28:0x00be, B:39:0x00ff, B:41:0x0105, B:42:0x010e, B:44:0x0113, B:46:0x0119, B:48:0x0123, B:49:0x0149, B:51:0x014f, B:53:0x0159, B:54:0x0178, B:56:0x017e, B:58:0x0188, B:61:0x01ba), top: B:70:0x0058, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0149 A[Catch: all -> 0x0078, Exception -> 0x007b, TryCatch #1 {Exception -> 0x007b, blocks: (B:12:0x0058, B:14:0x0063, B:16:0x006d, B:23:0x007e, B:26:0x0083, B:27:0x0097, B:28:0x00be, B:39:0x00ff, B:41:0x0105, B:42:0x010e, B:44:0x0113, B:46:0x0119, B:48:0x0123, B:49:0x0149, B:51:0x014f, B:53:0x0159, B:54:0x0178, B:56:0x017e, B:58:0x0188, B:61:0x01ba), top: B:70:0x0058, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0178 A[Catch: all -> 0x0078, Exception -> 0x007b, TryCatch #1 {Exception -> 0x007b, blocks: (B:12:0x0058, B:14:0x0063, B:16:0x006d, B:23:0x007e, B:26:0x0083, B:27:0x0097, B:28:0x00be, B:39:0x00ff, B:41:0x0105, B:42:0x010e, B:44:0x0113, B:46:0x0119, B:48:0x0123, B:49:0x0149, B:51:0x014f, B:53:0x0159, B:54:0x0178, B:56:0x017e, B:58:0x0188, B:61:0x01ba), top: B:70:0x0058, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x017e A[Catch: all -> 0x0078, Exception -> 0x007b, TryCatch #1 {Exception -> 0x007b, blocks: (B:12:0x0058, B:14:0x0063, B:16:0x006d, B:23:0x007e, B:26:0x0083, B:27:0x0097, B:28:0x00be, B:39:0x00ff, B:41:0x0105, B:42:0x010e, B:44:0x0113, B:46:0x0119, B:48:0x0123, B:49:0x0149, B:51:0x014f, B:53:0x0159, B:54:0x0178, B:56:0x017e, B:58:0x0188, B:61:0x01ba), top: B:70:0x0058, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x00e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x00cb A[SYNTHETIC] */
        public final void c(k kVar, long j10) {
            d value;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-343021327")) {
                iSurgeon.surgeon$dispatch("-343021327", new Object[]{this, kVar, Long.valueOf(j10)});
                return;
            }
            ALog.c("awcn.SessionRequest", "Connect Success", this.f4192c.f13018c, "session", kVar, "host", v.this.p());
            try {
                if (kVar.getConnType() != null && kVar.getConnType().b()) {
                    v.this.f4189s.clear();
                }
            } catch (Throwable unused) {
            }
            try {
                try {
                    v.this.getClass();
                    if (!anet.channel.b.T() || (v.this.f4187q.compareAndSet(false, true) && v.this.f4188r.get())) {
                        ALog.e("awcn.SessionRequest", "session connect Success", kVar.mSeq, "session", kVar);
                        v vVar = v.this;
                        vVar.f4175e.a(vVar, kVar);
                        v.this.f4178h = kVar;
                        v.c(v.this, kVar);
                        synchronized (v.this.f4180j) {
                            try {
                                for (Map.Entry<m, d> entry : v.this.f4180j.entrySet()) {
                                    value = entry.getValue();
                                    if (value.f4206b.compareAndSet(false, true)) {
                                        t3.b.f16069a.remove(value);
                                        entry.getKey().b(kVar);
                                    }
                                }
                                v.this.f4180j.clear();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (anet.channel.b.g1()) {
                            w.h(v.this).c();
                        }
                        if (kVar.isComplex) {
                            if (v.this.f4177g != null && !v.this.f4177g.isAvailable()) {
                                v.this.f4177g.mSessionStat.isReported = false;
                                v.this.f4177g.close(false, "session_already_true");
                                ALog.e("awcn.SessionRequest", "Complex session is success, cancel connectingSession !", null, "host", v.this.f4172b);
                            }
                        } else if (v.this.f4185o == null && !v.this.f4185o.isDone()) {
                            v.this.f4185o.cancel(true);
                            v.this.f4185o = null;
                            ALog.e("awcn.SessionRequest", " session is success, remove complex task !", null, "host", v.this.f4172b);
                        } else if (v.this.f4186p != null && !v.this.f4186p.isAvailable()) {
                            v.this.f4186p.mSessionStat.isReported = false;
                            v.this.f4186p.close(false, "session_already_true");
                            ALog.e("awcn.SessionRequest", " session is success, cancel complex session !", v.this.f4186p.mSeq, "host", v.this.f4172b);
                        }
                    } else if (kVar.isCreated) {
                        ALog.e("awcn.SessionRequest", "session connect Success", kVar.mSeq, "session", kVar);
                        v vVar2 = v.this;
                        vVar2.f4175e.a(vVar2, kVar);
                        v.this.f4178h = kVar;
                        v.c(v.this, kVar);
                        synchronized (v.this.f4180j) {
                            while (r11.hasNext()) {
                                value = entry.getValue();
                                if (value.f4206b.compareAndSet(false, true)) {
                                    t3.b.f16069a.remove(value);
                                    entry.getKey().b(kVar);
                                }
                            }
                            v.this.f4180j.clear();
                            if (anet.channel.b.g1()) {
                                w.h(v.this).c();
                            }
                            if (kVar.isComplex) {
                                if (v.this.f4177g != null) {
                                    v.this.f4177g.mSessionStat.isReported = false;
                                    v.this.f4177g.close(false, "session_already_true");
                                    ALog.e("awcn.SessionRequest", "Complex session is success, cancel connectingSession !", null, "host", v.this.f4172b);
                                }
                            } else if (v.this.f4185o == null) {
                                if (v.this.f4186p != null) {
                                    v.this.f4186p.mSessionStat.isReported = false;
                                    v.this.f4186p.close(false, "session_already_true");
                                    ALog.e("awcn.SessionRequest", " session is success, cancel complex session !", v.this.f4186p.mSeq, "host", v.this.f4172b);
                                }
                            } else if (v.this.f4186p != null) {
                                v.this.f4186p.mSessionStat.isReported = false;
                                v.this.f4186p.close(false, "session_already_true");
                                ALog.e("awcn.SessionRequest", " session is success, cancel complex session !", v.this.f4186p.mSeq, "host", v.this.f4172b);
                            }
                        }
                    } else {
                        ALog.e("awcn.SessionRequest", "session connect already finish", kVar.mSeq, new Object[0]);
                        kVar.close(false, "session_already_finish");
                    }
                } catch (Exception e10) {
                    ALog.d("awcn.SessionRequest", "[onSuccess]:", this.f4192c.f13018c, e10, new Object[0]);
                }
                v.this.k();
            } catch (Throwable th3) {
                v.this.k();
                throw th3;
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4197a;

        public b(String str) {
            this.f4197a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "927774373")) {
                iSurgeon.surgeon$dispatch("927774373", new Object[]{this});
                return;
            }
            if (v.this.f4188r.get()) {
                ALog.e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.f4197a, new Object[0]);
                SessionConnStat sessionConnStat = v.this.f4181k;
                sessionConnStat.ret = 2;
                sessionConnStat.totalTime = System.currentTimeMillis() - v.this.f4181k.start;
                if (v.this.f4177g != null) {
                    v.this.f4177g.tryNextWhenFail = false;
                    v.this.f4177g.close("Connecting timeout");
                    v vVar = v.this;
                    vVar.f4181k.syncValueFromSession(vVar.f4177g);
                }
                if (v.this.f4186p != null) {
                    v.this.f4186p.tryNextWhenFail = false;
                    v.this.f4186p.close("Connecting timeout");
                }
                y2.a.f17057a.commitStat(v.this.f4181k);
                v.this.v(false);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v f4201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f4202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f4203e;

        public c(Context context, v vVar, int i10, int i11, ArrayList arrayList) {
            new ArrayList();
            this.f4202d = context;
            this.f4201c = vVar;
            this.f4199a = i10;
            this.f4200b = i11;
            this.f4203e = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "7515720")) {
                iSurgeon.surgeon$dispatch("7515720", new Object[]{this});
                return;
            }
            v vVar = v.this;
            if (vVar.f4175e.g(this.f4201c, this.f4199a, this.f4200b) != null) {
                ALog.e("awcn.SessionRequest", "SessionComplexTask cancel,  already connect successfully", null, "host", vVar.f4172b);
                return;
            }
            ArrayList arrayList = this.f4203e;
            if (arrayList == null || arrayList.size() <= 0) {
                ALog.e("awcn.SessionRequest", "SessionComplexTask cancel,  conn list is null", null, "host", vVar.f4172b);
                return;
            }
            e3.a aVar = (e3.a) arrayList.remove(0);
            ALog.e("awcn.SessionRequest", "SessionComplexTask run :" + aVar.toString(), aVar.f13018c, "host", vVar.f4172b);
            Context context = this.f4202d;
            ArrayList arrayList2 = this.f4203e;
            v vVar2 = v.this;
            vVar2.h(context, aVar, arrayList2, vVar2.new a(context, arrayList2, aVar), aVar.f13018c);
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f4205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f4206b = new AtomicBoolean(false);

        public d(m mVar) {
            this.f4205a = null;
            this.f4205a = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188997278")) {
                iSurgeon.surgeon$dispatch("1188997278", new Object[]{this});
                return;
            }
            if (this.f4206b.compareAndSet(false, true)) {
                ALog.e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (v.this.f4180j) {
                    v.this.f4180j.remove(this.f4205a);
                }
                this.f4205a.a();
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    public v(SessionCenter sessionCenter, String str) {
        this.f4171a = str;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        this.f4172b = strSubstring;
        if (strSubstring != null && strSubstring.contains("/")) {
            String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf("/"));
            String strSubstring3 = strSubstring.substring(strSubstring.indexOf("/"));
            this.f4172b = strSubstring2;
            this.f4173c = strSubstring3;
        }
        this.f4174d = sessionCenter;
        this.f4176f = sessionCenter.attributeManager.b(this.f4172b);
        this.f4175e = sessionCenter.sessionPool;
    }

    public static void a(v vVar, k kVar, int i10, String str) {
        o oVar;
        vVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031733098")) {
            iSurgeon.surgeon$dispatch("-1031733098", new Object[]{vVar, kVar, Integer.valueOf(i10), str});
            return;
        }
        if (anet.channel.b.a1()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "804232616")) {
                iSurgeon2.surgeon$dispatch("804232616", new Object[]{vVar, kVar, Integer.valueOf(i10), str});
            } else {
                Context contextD = g.d();
                if (contextD != null && (oVar = vVar.f4176f) != null && oVar.f3863c) {
                    ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, new Object[0]);
                    try {
                        Intent intent = new Intent("com.taobao.accs.intent.action.RECEIVE");
                        intent.setPackage(contextD.getPackageName());
                        intent.setClassName(contextD, "com.taobao.accs.data.MsgDistributeService");
                        intent.putExtra("command", 103);
                        intent.putExtra("host", kVar.getHost());
                        intent.putExtra("is_center_host", true);
                        boolean zIsAvailable = kVar.isAvailable();
                        if (!zIsAvailable) {
                            intent.putExtra("errorCode", i10);
                            intent.putExtra("errorDetail", str);
                        }
                        intent.putExtra("connect_avail", zIsAvailable);
                        intent.putExtra("type_inapp", true);
                        if (Build.VERSION.SDK_INT >= 26) {
                            contextD.bindService(intent, new u(contextD, intent), 1);
                        } else {
                            contextD.startService(intent);
                        }
                    } catch (Throwable th2) {
                        ALog.d("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, th2, new Object[0]);
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1215591698")) {
            iSurgeon3.surgeon$dispatch("1215591698", new Object[]{vVar, kVar, Integer.valueOf(i10), str});
            return;
        }
        o oVar2 = vVar.f4176f;
        if (oVar2 == null || !oVar2.f3863c) {
            return;
        }
        ALog.e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack", null, new Object[0]);
        Intent intent2 = new Intent("com.taobao.ACCS_CONNECT_INFO");
        intent2.putExtra("command", 103);
        intent2.putExtra("host", kVar.getHost());
        intent2.putExtra("is_center_host", true);
        boolean zIsAvailable2 = kVar.isAvailable();
        if (!zIsAvailable2) {
            intent2.putExtra("errorCode", i10);
            intent2.putExtra("errorDetail", str);
        }
        intent2.putExtra("connect_avail", zIsAvailable2);
        intent2.putExtra("type_inapp", true);
        vVar.f4174d.accsSessionManager.d(intent2);
    }

    public static void b(v vVar, k kVar, int i10, int i11) {
        vVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778523121")) {
            iSurgeon.surgeon$dispatch("778523121", new Object[]{vVar, kVar, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (256 != i10 || i11 == -2613 || i11 == -2601) {
            return;
        }
        p3.a aVar = new p3.a();
        aVar.f15236e = "networkPrefer";
        aVar.f15237f = "policy";
        aVar.f15233b = vVar.f4171a;
        aVar.f15234c = String.valueOf(i11);
        aVar.f15232a = false;
        y2.a.f17057a.a(aVar);
        SessionConnStat sessionConnStat = vVar.f4181k;
        sessionConnStat.ret = 0;
        sessionConnStat.appendErrorTrace(i11);
        vVar.f4181k.errorCode = String.valueOf(i11);
        vVar.f4181k.totalTime = System.currentTimeMillis() - vVar.f4181k.start;
        vVar.f4181k.syncValueFromSession(kVar);
        SessionConnStat sessionConnStat2 = vVar.f4181k;
        SessionStatistic sessionStatistic = kVar.mSessionStat;
        sessionConnStat2.isComplex = sessionStatistic.isComplex;
        if (!sessionStatistic.isReported) {
            sessionConnStat2.ret = 2;
        }
        y2.a.f17057a.commitStat(vVar.f4181k);
    }

    public static void c(v vVar, k kVar) {
        vVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935910776")) {
            iSurgeon.surgeon$dispatch("-1935910776", new Object[]{vVar, kVar});
            return;
        }
        p3.a aVar = new p3.a();
        aVar.f15236e = "networkPrefer";
        aVar.f15237f = "policy";
        aVar.f15233b = vVar.f4171a;
        aVar.f15232a = true;
        y2.a.f17057a.a(aVar);
        vVar.f4181k.syncValueFromSession(kVar);
        SessionConnStat sessionConnStat = vVar.f4181k;
        sessionConnStat.ret = 1;
        sessionConnStat.totalTime = System.currentTimeMillis() - vVar.f4181k.start;
        SessionConnStat sessionConnStat2 = vVar.f4181k;
        sessionConnStat2.isComplex = kVar.mSessionStat.isComplex;
        sessionConnStat2.isCreated = kVar.isCreated;
        o oVar = vVar.f4176f;
        if (oVar != null && oVar.f3863c) {
            List<k> listC = vVar.f4175e.c(vVar);
            vVar.f4181k.sessionCount = listC != null ? listC.size() : 0;
            ALog.e("awcn.SessionRequest", "[commitSuccess]", kVar.mSeq, "count", Integer.valueOf(vVar.f4181k.sessionCount));
        }
        f3.a.C0115a c0115a = f3.a.f13282a;
        SessionConnStat sessionConnStat3 = vVar.f4181k;
        String str = sessionConnStat3.host;
        String str2 = sessionConnStat3.ip;
        String str3 = sessionConnStat3.protocolType;
        x2.c cVar = c0115a.f13283a;
        if (cVar != null && cVar.f16860a) {
            ALog.c("DefaultNetworkAnalysis", "createConnect", null, new Object[0]);
            FlowCenter.getInstance().createConnectCount(str, str2, str3);
        }
        y2.a.f17057a.commitStat(vVar.f4181k);
        if (!r3.g.f().g().contains(kVar.mRealHost) || kVar.getConnType() == null || kVar.getConnType().b() || !u3.a.f16334o.booleanValue()) {
            return;
        }
        H3TransOptStat h3TransOptStat = new H3TransOptStat();
        h3TransOptStat.host = vVar.f4172b;
        h3TransOptStat.type = "h2_create_succ";
        h3TransOptStat.xqcConnEnv = kVar.mSessionStat.xqcConnEnv;
        y2.a.f17057a.commitStat(h3TransOptStat);
    }

    public final void d(long j10) throws InterruptedException, TimeoutException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3900382")) {
            iSurgeon.surgeon$dispatch("3900382", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        ALog.c("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j10));
        if (j10 <= 0) {
            return;
        }
        synchronized (this.f4182l) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + j10;
                while (this.f4188r.get()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                        break;
                    } else {
                        this.f4182l.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                    }
                }
                if (this.f4188r.get()) {
                    throw new TimeoutException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688035318")) {
            iSurgeon.surgeon$dispatch("-1688035318", new Object[]{this});
            return;
        }
        List<k> listH = this.f4175e.h(this);
        if (listH != null) {
            for (k kVar : listH) {
                if (kVar != null && kVar.isAvailable() && !kVar.getConnType().c()) {
                    kVar.ping(true, 5000);
                }
            }
        }
    }

    public final void f(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710197169")) {
            iSurgeon.surgeon$dispatch("1710197169", new Object[]{this, Boolean.valueOf(z10), Boolean.TRUE, str});
            return;
        }
        ALog.f("awcn.SessionRequest", "closeSessions", this.f4174d.seqNum, "host", this.f4171a, "autoCreate", Boolean.valueOf(z10), "closeReason", str);
        if (!z10 && this.f4177g != null) {
            this.f4177g.tryNextWhenFail = false;
            this.f4177g.close(false, str);
            if (this.f4186p != null) {
                this.f4186p.tryNextWhenFail = false;
                this.f4186p.close(false, str);
            }
        }
        List<k> listH = this.f4175e.h(this);
        if (listH != null) {
            for (k kVar : listH) {
                if (kVar != null) {
                    kVar.close(z10, str);
                }
            }
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389231206")) {
            iSurgeon.surgeon$dispatch("-1389231206", new Object[]{this, Boolean.FALSE, Boolean.TRUE, str});
            return;
        }
        ALog.f("awcn.SessionRequest", "closeSessionsOpt", this.f4174d.seqNum, "host", this.f4171a, "autoCreate", Boolean.FALSE, "closeReason", str);
        if (this.f4177g != null) {
            if (System.currentTimeMillis() - this.f4177g.connectingTime < FelinCountDownView.MIN_MILL) {
                ALog.f("awcn.SessionRequest", "closeSessionsOpt connectingSession no need close", this.f4177g.getConnSeq(), "interval", Long.valueOf(System.currentTimeMillis() - this.f4177g.connectingTime));
            } else {
                this.f4177g.tryNextWhenFail = false;
                this.f4177g.close(false, str);
                if (this.f4186p != null) {
                    this.f4186p.tryNextWhenFail = false;
                    this.f4186p.close(false, str);
                }
            }
        }
        List<k> listH = this.f4175e.h(this);
        if (listH != null) {
            for (k kVar : listH) {
                if (kVar != null) {
                    if (System.currentTimeMillis() - kVar.connectedTime < FelinCountDownView.MIN_MILL) {
                        ALog.f("awcn.SessionRequest", "closeSessionsOpt sessionPool session no need close", kVar.getConnSeq(), "interval", Long.valueOf(System.currentTimeMillis() - this.f4177g.connectingTime));
                    } else {
                        kVar.close(false, str);
                    }
                }
            }
        }
    }

    public final void h(Context context, e3.a aVar, List list, a aVar2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990994190")) {
            iSurgeon.surgeon$dispatch("1990994190", new Object[]{this, context, aVar, list, aVar2, str});
            return;
        }
        ConnType connTypeA = aVar.a();
        if (context == null || connTypeA.c()) {
            this.f4186p = new anet.channel.session.i(context, aVar);
        } else {
            TnetSpdySession tnetSpdySession = new TnetSpdySession(context, aVar);
            tnetSpdySession.initConfig(this.f4174d.config);
            tnetSpdySession.initSessionInfo(this.f4176f);
            tnetSpdySession.setTnetPublicKey(this.f4174d.attributeManager.a(this.f4172b));
            this.f4186p = tnetSpdySession;
        }
        this.f4186p.isComplex = true;
        String strP = p();
        ConnType connTypeA2 = aVar.a();
        String strB = aVar.b();
        Integer numValueOf = Integer.valueOf(aVar.c());
        anet.channel.strategy.d dVar = aVar.f13016a;
        ALog.e("awcn.SessionRequest", "create complex connection...", str, "Host", strP, "Type", connTypeA2, "IP", strB, "Port", numValueOf, "heartbeat", Integer.valueOf(dVar != null ? dVar.getHeartbeat() : 45000), "session", this.f4186p);
        u(this.f4186p, aVar2, System.currentTimeMillis(), str);
        this.f4186p.mSessionStat.isComplex = true;
        this.f4186p.connect();
    }

    public final void i(Context context, e3.a aVar, ArrayList arrayList, List list, a aVar2, String str) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        String str2;
        String strB;
        TnetSpdySession tnetSpdySession;
        TnetSpdySession lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365062189")) {
            iSurgeon.surgeon$dispatch("-1365062189", new Object[]{this, context, aVar, arrayList, list, aVar2, str});
            return;
        }
        ConnType connTypeA = aVar.a();
        if (context == null || connTypeA.c() || (ConnType.f3828f.equals(connTypeA) && !anet.channel.b.k0())) {
            c10 = 6;
            c11 = 5;
            c12 = 4;
            c13 = 3;
            c14 = 7;
            c15 = 2;
            this.f4177g = new anet.channel.session.i(context, aVar);
            String str3 = this.f4172b;
            if ((n3.b.a() && anet.channel.b.S0() && anet.channel.b.z0(str3)) || o3.a.c(this.f4172b)) {
                ((anet.channel.session.i) this.f4177g).b();
            }
            str2 = str;
        } else {
            if (arrayList == null || arrayList.isEmpty()) {
                c10 = 6;
                c11 = 5;
                c12 = 4;
                c13 = 3;
                c14 = 7;
                c15 = 2;
                strB = str;
                tnetSpdySession = new TnetSpdySession(context, aVar);
            } else {
                Boolean boolJ = u3.a.j();
                if (boolJ == null) {
                    c10 = 6;
                    c11 = 5;
                    c12 = 4;
                    t3.b.h(new r(), 3L, TimeUnit.SECONDS);
                } else {
                    c10 = 6;
                    c11 = 5;
                    c12 = 4;
                }
                ALog.f("awcn.SessionRequest", "useCompositeSession ab", null, "isPolictRaceOpen", boolJ);
                if (!(boolJ == null || boolJ.booleanValue()) || aVar.f13016a == null) {
                    c13 = 3;
                    c14 = 7;
                    c15 = 2;
                    strB = str;
                    lVar = new TnetSpdySession(context, aVar);
                } else if (anet.channel.b.X0()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(aVar.f13018c);
                    sb2.append("_ucbrace_main_");
                    sb2.append(TextUtils.isEmpty(aVar.f13016a.getCdnType()) ? "direct" : aVar.f13016a.getCdnType());
                    strB = sb2.toString();
                    aVar.f13018c = strB;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        e3.a aVar3 = (e3.a) arrayList.get(i10);
                        aVar3.f13018c = b.b.a(aVar3.f13018c, "_ucbrace_2nd_", TextUtils.isEmpty(aVar3.f13016a.getCdnType()) ? "direct" : aVar3.f13016a.getCdnType(), new StringBuilder());
                    }
                    c13 = 3;
                    c14 = 7;
                    c15 = 2;
                    lVar = new anet.channel.session.l(context, this.f4174d, aVar, arrayList);
                } else {
                    c13 = 3;
                    c14 = 7;
                    c15 = 2;
                    e3.a aVar4 = (e3.a) arrayList.get(0);
                    strB = a0.b(new StringBuilder(), aVar.f13018c, "_composite");
                    aVar.f13018c = strB;
                    aVar4.f13018c = a0.b(new StringBuilder(), aVar4.f13018c, "_composite_2nd");
                    SessionCenter sessionCenter = this.f4174d;
                    anet.channel.session.a aVar5 = new anet.channel.session.a(context, aVar);
                    aVar5.f3904b = null;
                    aVar5.f3907e = false;
                    aVar5.f3908f = 0;
                    aVar5.f3909g = new HashMap();
                    aVar5.f3910h = aVar5.new RunnableC0037a();
                    aVar5.f3911i = aVar5.new b();
                    anet.channel.session.a.c cVar = aVar5.new c();
                    aVar5.f3912j = cVar;
                    aVar5.f3903a = sessionCenter;
                    aVar5.f3906d = aVar4;
                    aVar5.b();
                    u3.d.e(cVar);
                    lVar = aVar5;
                }
                lVar.mSessionStat.policyRaceTag = 1;
                tnetSpdySession = lVar;
            }
            tnetSpdySession.initConfig(this.f4174d.config);
            o oVarB = this.f4174d.attributeManager.b(this.f4172b);
            this.f4176f = oVarB;
            tnetSpdySession.initSessionInfo(oVarB);
            tnetSpdySession.setTnetPublicKey(this.f4174d.attributeManager.a(this.f4172b));
            tnetSpdySession.mSessionStat.xqcConnEnv += "-isContainHttp3=" + this.f4183m;
            this.f4177g = tnetSpdySession;
            str2 = strB;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(p());
        String str4 = this.f4173c;
        String str5 = CodeInputView.EMPTY_TEXT;
        if (str4 == null) {
            str4 = CodeInputView.EMPTY_TEXT;
        }
        sb3.append(str4);
        String string = sb3.toString();
        ConnType connTypeA2 = aVar.a();
        String strB2 = aVar.b();
        Integer numValueOf = Integer.valueOf(aVar.c());
        anet.channel.strategy.d dVar = aVar.f13016a;
        Integer numValueOf2 = Integer.valueOf(dVar != null ? dVar.getHeartbeat() : 45000);
        Object obj = this.f4176f;
        if (obj == null) {
            obj = "null";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f4177g);
        if ((this.f4177g instanceof anet.channel.session.l) || (this.f4177g instanceof anet.channel.session.a)) {
            str5 = " CompositeSession";
        }
        sb4.append(str5);
        String string2 = sb4.toString();
        Object[] objArr = new Object[14];
        objArr[0] = "Host";
        objArr[1] = string;
        objArr[c15] = "Type";
        objArr[c13] = connTypeA2;
        objArr[c12] = "IP";
        objArr[c11] = strB2;
        objArr[c10] = "Port";
        objArr[c14] = numValueOf;
        objArr[8] = "heartbeat";
        objArr[9] = numValueOf2;
        objArr[10] = "sessionInfo";
        objArr[11] = obj;
        objArr[12] = "session";
        objArr[13] = string2;
        ALog.f("awcn.SessionRequest", "create connection...", str2, objArr);
        this.f4177g.setConnInfos(list);
        u(this.f4177g, aVar2, System.currentTimeMillis(), str2);
        this.f4177g.connect();
        SessionConnStat sessionConnStat = this.f4181k;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        SessionConnStat sessionConnStat2 = this.f4181k;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", aVar.b());
            anet.channel.strategy.d dVar2 = aVar.f13016a;
            if (dVar2 != null) {
                this.f4181k.firstIpType = dVar2.getIpType();
            }
        }
    }

    public final void j(Context context, e3.a aVar, List list, a aVar2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819967972")) {
            iSurgeon.surgeon$dispatch("819967972", new Object[]{this, context, aVar, list, aVar2, str});
        } else {
            i(context, aVar, null, list, aVar2, str);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419381861")) {
            iSurgeon.surgeon$dispatch("-419381861", new Object[]{this});
            return;
        }
        ALog.f("awcn.SessionRequest", "sessionRequest finish!", this.f4177g != null ? this.f4177g.mSeq : null, "host", this.f4171a);
        v(false);
        synchronized (this.f4182l) {
            this.f4182l.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:7:0x0037, B:10:0x0042, B:12:0x004c, B:15:0x0061, B:17:0x0069, B:19:0x006f, B:21:0x0077, B:24:0x009a, B:26:0x00a0, B:28:0x00ae, B:33:0x00b8, B:34:0x00bc, B:36:0x00c2, B:39:0x00d3, B:41:0x00d9, B:43:0x00e1, B:44:0x00e5, B:46:0x00eb, B:48:0x00ef, B:50:0x00f5, B:52:0x00f9, B:59:0x0107, B:61:0x0111, B:62:0x0115, B:64:0x011b, B:66:0x0123, B:68:0x0129, B:69:0x014b, B:70:0x0150, B:22:0x0091), top: B:74:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:7:0x0037, B:10:0x0042, B:12:0x004c, B:15:0x0061, B:17:0x0069, B:19:0x006f, B:21:0x0077, B:24:0x009a, B:26:0x00a0, B:28:0x00ae, B:33:0x00b8, B:34:0x00bc, B:36:0x00c2, B:39:0x00d3, B:41:0x00d9, B:43:0x00e1, B:44:0x00e5, B:46:0x00eb, B:48:0x00ef, B:50:0x00f5, B:52:0x00f9, B:59:0x0107, B:61:0x0111, B:62:0x0115, B:64:0x011b, B:66:0x0123, B:68:0x0129, B:69:0x014b, B:70:0x0150, B:22:0x0091), top: B:74:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2 A[SYNTHETIC] */
    public final List<anet.channel.strategy.d> l(int i10, int i11, String str) {
        List<anet.channel.strategy.d> listH;
        boolean zEqualsIgnoreCase;
        boolean z10;
        ListIterator<anet.channel.strategy.d> listIterator;
        ConnType connTypeE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256265445")) {
            return (List) iSurgeon.surgeon$dispatch("-1256265445", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), str});
        }
        List<anet.channel.strategy.d> list = Collections.EMPTY_LIST;
        try {
            u3.i iVarB = u3.i.b(p());
            if (iVarB == null) {
                return list;
            }
            String str2 = iVarB.f16356b;
            if (!TextUtils.isEmpty(this.f4173c)) {
                str2 = str2 + this.f4173c;
            }
            ConcurrentHashMap concurrentHashMap = f4170t;
            if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str2)) {
                List list2 = (List) concurrentHashMap.get(str2);
                if (list2 != null) {
                    ALog.e("awcn.forceIp", "返回mock策略ip: " + list2, null, new Object[0]);
                    listH = new LinkedList<>(list2);
                }
                if (!list.isEmpty()) {
                    zEqualsIgnoreCase = "https".equalsIgnoreCase(iVarB.f16355a);
                    if (!u3.j.g() || d3.l.a() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    listIterator = list.listIterator();
                    while (listIterator.hasNext()) {
                        anet.channel.strategy.d next = listIterator.next();
                        connTypeE = ConnType.e(next.getProtocol());
                        if (connTypeE != null) {
                            if (anet.channel.b.j0() && ConnType.f3828f.equals(connTypeE)) {
                                listIterator.remove();
                            } else {
                                if (connTypeE.d() != zEqualsIgnoreCase && (i10 == e3.e.f13025a || connTypeE.a() == i10)) {
                                    if (i11 != e3.d.f13024a) {
                                        if ((connTypeE.b() ? 2 : 1) != i11) {
                                        }
                                    }
                                    if (z10 && s3.b.d(next.getIp())) {
                                        listIterator.remove();
                                    } else {
                                        boolean z11 = NetworkStatusHelper.f3968a;
                                        if (anet.channel.status.b.f3981j && u3.a.f16340u.booleanValue() && connTypeE.b()) {
                                            listIterator.remove();
                                            ALog.f("awcn.SessionRequest", "getAvailStrategy remove vpn h3: " + str2, str, "strategy", next);
                                        }
                                    }
                                }
                                listIterator.remove();
                            }
                        }
                    }
                }
                ALog.e("awcn.SessionRequest", "[getAvailStrategy] " + str2, str, "strategies", list);
                return list;
            }
            listH = anet.channel.strategy.n.a().h(str2);
            list = listH;
            if (!list.isEmpty()) {
                zEqualsIgnoreCase = "https".equalsIgnoreCase(iVarB.f16355a);
                if (u3.j.g()) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    anet.channel.strategy.d next2 = listIterator.next();
                    connTypeE = ConnType.e(next2.getProtocol());
                    if (connTypeE != null) {
                        if (anet.channel.b.j0()) {
                        }
                        if (connTypeE.d() != zEqualsIgnoreCase) {
                        }
                        listIterator.remove();
                    }
                }
            }
            ALog.e("awcn.SessionRequest", "[getAvailStrategy] " + str2, str, "strategies", list);
            return list;
        } catch (Throwable th2) {
            ALog.d("awcn.SessionRequest", CodeInputView.EMPTY_TEXT, str, th2, new Object[0]);
            return list;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    public final List m(String str, List list) {
        IPConnStrategy iPConnStrategyM96clone;
        char c10 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949355234")) {
            return (List) iSurgeon.surgeon$dispatch("-949355234", new Object[]{this, list, str});
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f4183m = false;
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) list.get(i10);
            int retryTimes = iPConnStrategy.getRetryTimes();
            int i12 = 0;
            while (i12 <= retryTimes) {
                i11++;
                if (anet.channel.b.t1() && i12 == retryTimes) {
                    boolean z10 = NetworkStatusHelper.f3968a;
                    if (anet.channel.status.b.f3981j && TextUtils.isEmpty(iPConnStrategy.getCdnType()) && iPConnStrategy.port != 80 && ("http3".equals(iPConnStrategy.getProtocol().protocol) || "http3_1rtt".equals(iPConnStrategy.getProtocol().protocol))) {
                        try {
                            iPConnStrategyM96clone = iPConnStrategy.m96clone();
                            iPConnStrategyM96clone.port = 80;
                            String strP = p();
                            try {
                                Object[] objArr = new Object[4];
                                objArr[0] = "host";
                                objArr[1] = strP;
                                objArr[2] = "currstrategy";
                                objArr[c10] = iPConnStrategyM96clone;
                                ALog.f("awcn.SessionRequest", "vpn-net add 80 port retry", str, objArr);
                            } catch (CloneNotSupportedException unused) {
                                iPConnStrategyM96clone = iPConnStrategy;
                            }
                        } catch (CloneNotSupportedException unused2) {
                        }
                    }
                    iPConnStrategyM96clone = iPConnStrategy;
                } else {
                    iPConnStrategyM96clone = iPConnStrategy;
                }
                e3.a aVar = new e3.a(p(), str + "_" + i11, iPConnStrategyM96clone);
                aVar.f13019d = i12;
                aVar.f13020e = retryTimes;
                arrayList.add(aVar);
                if (aVar.a().b()) {
                    this.f4183m = true;
                }
                i12++;
                c10 = 3;
            }
            i10++;
            c10 = 3;
        }
        return arrayList;
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484090223")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1484090223", new Object[]{this})).intValue();
        }
        k kVar = this.f4177g;
        if (kVar != null) {
            return kVar.mConnType.b() ? 2 : 1;
        }
        return -1;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651180505")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-651180505", new Object[]{this})).intValue();
        }
        k kVar = this.f4177g;
        if (kVar != null) {
            return kVar.mConnType.a();
        }
        return -1;
    }

    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-432587710") ? (String) iSurgeon.surgeon$dispatch("-432587710", new Object[]{this}) : this.f4171a;
    }

    public final String q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-534232960") ? (String) iSurgeon.surgeon$dispatch("-534232960", new Object[]{this}) : this.f4172b;
    }

    public final SessionCenter r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2122448544") ? (SessionCenter) iSurgeon.surgeon$dispatch("-2122448544", new Object[]{this}) : this.f4174d;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1099029904") ? ((Boolean) iSurgeon.surgeon$dispatch("1099029904", new Object[]{this})).booleanValue() : this.f4188r.get();
    }

    public final void t(NetworkStatusHelper.NetworkStatus networkStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600946262")) {
            iSurgeon.surgeon$dispatch("1600946262", new Object[]{this, null, networkStatus});
        } else {
            ALog.f("awcn.SessionRequest", "reCreateSession", null, "host", this.f4171a);
            f("network_change", true);
        }
    }

    public final void u(k kVar, a aVar, long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196679438")) {
            iSurgeon.surgeon$dispatch("-1196679438", new Object[]{this, kVar, aVar, Long.valueOf(j10), str});
        } else {
            kVar.registerEventcb(4095, new s(this, aVar, j10));
            kVar.registerEventcb(1792, new t(this, kVar));
        }
    }

    public final void v(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768225198")) {
            iSurgeon.surgeon$dispatch("-768225198", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f4188r.set(z10);
        if (z10) {
            return;
        }
        if (this.f4179i != null) {
            this.f4179i.cancel(true);
            this.f4179i = null;
        }
        this.f4177g = null;
        this.f4186p = null;
        if (this.f4185o != null) {
            this.f4185o.cancel(true);
            this.f4185o = null;
        }
        this.f4184n = null;
        this.f4187q.set(false);
    }

    public final synchronized void w(Context context, int i10, int i11, String str, m mVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500674175")) {
            iSurgeon.surgeon$dispatch("1500674175", new Object[]{this, context, Integer.valueOf(i10), Integer.valueOf(i11), str, mVar, Long.valueOf(j10)});
        } else {
            x(context, i10, i11, str, mVar, j10, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021f A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0239 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x023a A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0252 A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x029c  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x02d1 A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02dd A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02e6 A[Catch: all -> 0x032d, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0316 A[Catch: all -> 0x032d, TRY_ENTER, TryCatch #7 {all -> 0x032d, blocks: (B:46:0x011d, B:96:0x01f5, B:99:0x0205, B:101:0x020b, B:103:0x022d, B:115:0x0252, B:117:0x025b, B:119:0x0261, B:121:0x029e, B:124:0x02a6, B:131:0x02d1, B:133:0x02dd, B:134:0x02e2, B:136:0x02e6, B:137:0x030d, B:129:0x02c4, B:142:0x0316, B:143:0x031d, B:146:0x0324, B:150:0x032c, B:106:0x023a, B:108:0x0240, B:110:0x0247, B:102:0x021f, B:126:0x02b6, B:144:0x031e, B:145:0x0323), top: B:192:0x011d, outer: #5, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x031e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0203 A[ADDED_TO_REGION] */
    public final synchronized void x(Context context, int i10, int i11, String str, m mVar, long j10, List<anet.channel.strategy.d> list) {
        ArrayList arrayList;
        String str2;
        boolean z10;
        List<e3.a> list2;
        d dVar;
        int i12;
        k kVarD;
        ArrayList arrayListA;
        anet.channel.strategy.d dVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068437136")) {
            iSurgeon.surgeon$dispatch("-2068437136", new Object[]{this, context, Integer.valueOf(i10), Integer.valueOf(i11), str, mVar, Long.valueOf(j10), list});
            return;
        }
        String strA = TextUtils.isEmpty(str) ? u3.o.a(null) : str;
        ALog.f("awcn.SessionRequest", "SessionRequest start", strA, "host", this.f4171a, "sessionType", Integer.valueOf(i10), "protocolType", Integer.valueOf(i11));
        if (!this.f4188r.compareAndSet(false, true)) {
            ALog.e("awcn.SessionRequest", "session connecting", strA, "host", p());
            if (mVar != null) {
                if (o() == i10 && n() == i11) {
                    d dVar3 = new d(mVar);
                    synchronized (this.f4180j) {
                        this.f4180j.put(mVar, dVar3);
                    }
                    t3.b.h(dVar3, j10, TimeUnit.MILLISECONDS);
                } else {
                    mVar.a();
                }
            }
            return;
        }
        if (!anet.channel.b.I0() || list == null || list.isEmpty()) {
            k kVarG = this.f4175e.g(this, i10, i11);
            if (kVarG != null) {
                ALog.e("awcn.SessionRequest", "Available Session exist!!!", strA, new Object[0]);
                if (mVar != null) {
                    mVar.b(kVarG);
                }
                k();
                return;
            }
            v(true);
            this.f4179i = t3.b.f16069a.schedule(new b(strA), 45L, TimeUnit.SECONDS);
            SessionConnStat sessionConnStat = new SessionConnStat();
            this.f4181k = sessionConnStat;
            sessionConnStat.start = System.currentTimeMillis();
        } else {
            v(true);
            this.f4179i = t3.b.f16069a.schedule(new b(strA), 45L, TimeUnit.SECONDS);
            SessionConnStat sessionConnStat2 = new SessionConnStat();
            this.f4181k = sessionConnStat2;
            sessionConnStat2.start = System.currentTimeMillis();
        }
        if (!NetworkStatusHelper.d()) {
            ALog.f("awcn.SessionRequest", "network is not available, can't create session", strA, "isConnected", Boolean.valueOf(NetworkStatusHelper.d()));
            k();
            throw new RuntimeException("no network");
        }
        boolean z11 = (list == null || list.isEmpty()) ? false : true;
        List<anet.channel.strategy.d> listL = z11 ? list : l(i10, i11, strA);
        if (listL.isEmpty()) {
            ALog.f("awcn.SessionRequest", "no avalible strategy, can't create session", strA, "host", this.f4172b, "sessionType", Integer.valueOf(i10), "prototoclType", Integer.valueOf(i11));
            k();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List<e3.a> listM = m(strA, listL);
        try {
            e3.a aVarRemove = listM.remove(0);
            try {
                boolean zK = anet.channel.session.j.k();
                try {
                    boolean zStartsWith = aVarRemove.f13016a.getProtocol().protocol.startsWith("http3");
                    boolean zV = ((anet.channel.strategy.p) anet.channel.strategy.n.a()).v(this.f4172b);
                    if (zK && anet.channel.session.j.j(this.f4172b) && zStartsWith && zV) {
                        String cdnType = aVarRemove.f13016a.getCdnType();
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        try {
                            for (e3.a aVar : listM) {
                                strA = strA;
                                try {
                                    if (!aVarRemove.b().equals(aVar.b()) && (dVar2 = aVar.f13016a) != null) {
                                        String cdnType2 = dVar2.getCdnType();
                                        if (aVar.f13016a.getProtocol().protocol.startsWith("http3")) {
                                            if (TextUtils.isEmpty(cdnType)) {
                                                if (!TextUtils.isEmpty(cdnType2) && !hashSet.contains(cdnType2)) {
                                                    arrayList.add(aVar);
                                                    hashSet.add(cdnType2);
                                                }
                                            } else if (!cdnType.equals(cdnType2) && !hashSet.contains(cdnType2)) {
                                                arrayList.add(aVar);
                                                hashSet.add(cdnType2);
                                            }
                                        }
                                    }
                                    strA = strA;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str2 = null;
                                    ALog.d("awcn.SessionRequest", "compositeSession 策略获取异常", null, th, new Object[0]);
                                    z10 = false;
                                    if (z10) {
                                        j(context, aVarRemove, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                                        list2 = listM;
                                    } else {
                                        j(context, aVarRemove, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                                        list2 = listM;
                                    }
                                    if (anet.channel.b.T()) {
                                        if (!(!anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVarRemove.b()))) {
                                        }
                                        if (anet.channel.b.g1()) {
                                            try {
                                                kVarD = w.h(this).d(this.f4177g, list2);
                                                i12 = 0;
                                            } catch (Throwable th3) {
                                                i12 = 0;
                                                ALog.d("awcn.SessionRequest", "checkSessionTimeoutAndCreateStandby exception!", strA, th3, new Object[0]);
                                                kVarD = null;
                                            }
                                            if (kVarD != null) {
                                                ALog.e("awcn.SessionRequest", "use standby exist Session!", strA, new Object[i12]);
                                                if (mVar != null) {
                                                    mVar.b(kVarD);
                                                }
                                                if (this.f4177g != null) {
                                                    this.f4177g.mSessionStat.isReported = false;
                                                    this.f4177g.close(false, "standby_session_already");
                                                    ALog.e("awcn.SessionRequest", "standby session is success, cancel connectingSession !", null, "host", this.f4172b);
                                                }
                                                k();
                                                return;
                                            }
                                        }
                                        if (mVar != null) {
                                            dVar = new d(mVar);
                                            synchronized (this.f4180j) {
                                                this.f4180j.put(mVar, dVar);
                                                t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
                                            }
                                        }
                                        return;
                                    }
                                    if (!(!anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVarRemove.b()))) {
                                    }
                                    if (anet.channel.b.g1()) {
                                        kVarD = w.h(this).d(this.f4177g, list2);
                                        i12 = 0;
                                        if (kVarD != null) {
                                            ALog.e("awcn.SessionRequest", "use standby exist Session!", strA, new Object[i12]);
                                            if (mVar != null) {
                                                mVar.b(kVarD);
                                            }
                                            if (this.f4177g != null) {
                                                this.f4177g.mSessionStat.isReported = false;
                                                this.f4177g.close(false, "standby_session_already");
                                                ALog.e("awcn.SessionRequest", "standby session is success, cancel connectingSession !", null, "host", this.f4172b);
                                            }
                                            k();
                                            return;
                                        }
                                    }
                                    if (mVar != null) {
                                        dVar = new d(mVar);
                                        synchronized (this.f4180j) {
                                            this.f4180j.put(mVar, dVar);
                                            t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
                                        }
                                    }
                                    return;
                                }
                            }
                            strA = strA;
                            z10 = !arrayList.isEmpty();
                        } catch (Throwable th4) {
                            th = th4;
                            strA = strA;
                        }
                    } else {
                        strA = strA;
                        z10 = false;
                        arrayList = null;
                    }
                    str2 = null;
                } catch (Throwable th5) {
                    th = th5;
                    arrayList = null;
                    str2 = null;
                    ALog.d("awcn.SessionRequest", "compositeSession 策略获取异常", null, th, new Object[0]);
                    z10 = false;
                    if (z10) {
                        j(context, aVarRemove, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                        list2 = listM;
                    } else {
                        j(context, aVarRemove, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                        list2 = listM;
                    }
                    if (anet.channel.b.T()) {
                        if (!(!anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVarRemove.b()))) {
                        }
                        if (anet.channel.b.g1()) {
                            kVarD = w.h(this).d(this.f4177g, list2);
                            i12 = 0;
                            if (kVarD != null) {
                                ALog.e("awcn.SessionRequest", "use standby exist Session!", strA, new Object[i12]);
                                if (mVar != null) {
                                    mVar.b(kVarD);
                                }
                                if (this.f4177g != null) {
                                    this.f4177g.mSessionStat.isReported = false;
                                    this.f4177g.close(false, "standby_session_already");
                                    ALog.e("awcn.SessionRequest", "standby session is success, cancel connectingSession !", null, "host", this.f4172b);
                                }
                                k();
                                return;
                            }
                        }
                        if (mVar != null) {
                            dVar = new d(mVar);
                            synchronized (this.f4180j) {
                                this.f4180j.put(mVar, dVar);
                                t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
                            }
                        }
                        return;
                    }
                    if (!(!anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVarRemove.b()))) {
                    }
                    if (anet.channel.b.g1()) {
                        kVarD = w.h(this).d(this.f4177g, list2);
                        i12 = 0;
                        if (kVarD != null) {
                            ALog.e("awcn.SessionRequest", "use standby exist Session!", strA, new Object[i12]);
                            if (mVar != null) {
                                mVar.b(kVarD);
                            }
                            if (this.f4177g != null) {
                                this.f4177g.mSessionStat.isReported = false;
                                this.f4177g.close(false, "standby_session_already");
                                ALog.e("awcn.SessionRequest", "standby session is success, cancel connectingSession !", null, "host", this.f4172b);
                            }
                            k();
                            return;
                        }
                    }
                    if (mVar != null) {
                        dVar = new d(mVar);
                        synchronized (this.f4180j) {
                            this.f4180j.put(mVar, dVar);
                            t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
                        }
                    }
                    return;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (z10 || arrayList == null || arrayList.isEmpty()) {
                j(context, aVarRemove, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                list2 = listM;
            } else {
                i(context, aVarRemove, arrayList, listM, new a(context, listM, aVarRemove), aVarRemove.f13018c);
                list2 = listM;
            }
            if (!(!anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVarRemove.b())) && (arrayListA = u3.f.a(this.f4177g, list2, 1)) != null && arrayListA.size() > 0) {
                long jF = anet.channel.b.f();
                ALog.c("awcn.SessionRequest", "sessionComplexTask will start", str2, "delay", Long.valueOf(jF));
                this.f4184n = new c(context, this, i10, i11, arrayListA);
                this.f4185o = t3.b.f16069a.schedule(this.f4184n, jF, TimeUnit.MILLISECONDS);
            }
            if (anet.channel.b.g1() && !z11 && r3.g.f().g().contains(this.f4172b)) {
                kVarD = w.h(this).d(this.f4177g, list2);
                i12 = 0;
                if (kVarD != null) {
                    ALog.e("awcn.SessionRequest", "use standby exist Session!", strA, new Object[i12]);
                    if (mVar != null) {
                        mVar.b(kVarD);
                    }
                    if (this.f4177g != null) {
                        this.f4177g.mSessionStat.isReported = false;
                        this.f4177g.close(false, "standby_session_already");
                        ALog.e("awcn.SessionRequest", "standby session is success, cancel connectingSession !", null, "host", this.f4172b);
                    }
                    k();
                    return;
                }
            }
            if (mVar != null) {
                dVar = new d(mVar);
                synchronized (this.f4180j) {
                    this.f4180j.put(mVar, dVar);
                }
                t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable unused) {
            k();
        }
        return;
        throw th;
    }

    public final synchronized void y(Context context, int i10, String str, m mVar, long j10) {
        ArrayList arrayListA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861883264")) {
            iSurgeon.surgeon$dispatch("1861883264", new Object[]{this, context, Integer.valueOf(i10), str, mVar, Long.valueOf(j10)});
            return;
        }
        String strA = TextUtils.isEmpty(str) ? u3.o.a(null) : str;
        ALog.c("awcn.SessionRequest", "SessionRequest start", strA, "host", this.f4171a, "type", Integer.valueOf(i10));
        if (!this.f4188r.compareAndSet(false, true)) {
            ALog.e("awcn.SessionRequest", "session connecting", strA, "host", p());
            if (o() == i10) {
                d dVar = new d(mVar);
                synchronized (this.f4180j) {
                    this.f4180j.put(mVar, dVar);
                }
                t3.b.h(dVar, j10, TimeUnit.MILLISECONDS);
            } else {
                mVar.a();
            }
            return;
        }
        k kVarF = this.f4175e.f(this, i10);
        if (kVarF != null) {
            ALog.c("awcn.SessionRequest", "Available Session exist!!!", strA, new Object[0]);
            mVar.b(kVarF);
            k();
            return;
        }
        v(true);
        b bVar = new b(strA);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = t3.b.f16069a;
        this.f4179i = scheduledThreadPoolExecutor.schedule(bVar, 45L, timeUnit);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.f4181k = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.d()) {
            ALog.c("awcn.SessionRequest", "network is not available, can't create session", strA, "isConnected", Boolean.valueOf(NetworkStatusHelper.d()));
            k();
            throw new RuntimeException("no network");
        }
        int i11 = e3.d.f13024a;
        List<anet.channel.strategy.d> listL = l(i10, i11, strA);
        if (listL.isEmpty()) {
            ALog.f("awcn.SessionRequest", "no avalible strategy, can't create session", strA, "host", this.f4171a, "type", Integer.valueOf(i10));
            k();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List listM = m(strA, listL);
        try {
            e3.a aVar = (e3.a) listM.remove(0);
            j(context, aVar, listM, new a(context, listM, aVar), aVar.f13018c);
            if ((anet.channel.b.T() && anet.channel.b.y(this.f4172b) && u3.j.f() == 3 && s3.b.d(aVar.b())) && (arrayListA = u3.f.a(this.f4177g, listM, 1)) != null && arrayListA.size() > 0) {
                long jF = anet.channel.b.f();
                ALog.c("awcn.SessionRequest", "sessionComplexTask will start", null, "delay", Long.valueOf(jF));
                this.f4184n = new c(context, this, i10, i11, arrayListA);
                this.f4185o = scheduledThreadPoolExecutor.schedule(this.f4184n, jF, TimeUnit.MILLISECONDS);
            }
            d dVar2 = new d(mVar);
            synchronized (this.f4180j) {
                this.f4180j.put(mVar, dVar2);
            }
            t3.b.h(dVar2, j10, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            k();
        }
        return;
        throw th;
    }

    public v(String str, String str2, SessionCenter sessionCenter) {
        this.f4171a = str;
        this.f4173c = str2;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        this.f4172b = strSubstring;
        this.f4174d = sessionCenter;
        this.f4176f = sessionCenter.attributeManager.b(strSubstring);
        this.f4175e = sessionCenter.sessionPool;
    }
}
