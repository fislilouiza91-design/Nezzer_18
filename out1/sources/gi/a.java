package gi;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.selfmonitor.exception.AppMonitorException;
import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.offline.TempAlarm;
import com.alibaba.appmonitor.offline.TempCounter;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ph.m;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f13611a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Application f13612b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f13613c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f13614d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: gi.a$a, reason: collision with other inner class name */
    public static class C0128a {
        /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
        public static void a(String str, String str2, String str3, String str4, String str5) {
            char c10;
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    HashMap map = new HashMap();
                    map.put("_status", SplashScreen.track.spmD);
                    if (a.f13613c) {
                        fh.c cVar = fh.c.E;
                        EventType eventType = EventType.ALARM;
                        if (eventType.isOpen()) {
                            if (a.c()) {
                                c10 = 5;
                            } else {
                                c10 = 5;
                                if (com.alibaba.appmonitor.sample.a.d().c(str, str2, Boolean.FALSE, map)) {
                                }
                            }
                            Object[] objArr = new Object[8];
                            objArr[0] = TempEvent.TAG_MODULE;
                            objArr[1] = str;
                            objArr[2] = "monitorPoint";
                            objArr[3] = str2;
                            objArr[4] = "errorCode:";
                            objArr[c10] = str4;
                            objArr[6] = "errorMsg:";
                            objArr[7] = str5;
                            ph.e.f("commitFail ", objArr);
                            if (!com.alibaba.appmonitor.sample.a.d().e(eventType, str, str2)) {
                                com.alibaba.appmonitor.event.a.j().a(eventType.getEventId(), str, str2, str3, str4, str5, null, null, null);
                                return;
                            } else {
                                Context context = fh.c.E.f13359b;
                                hi.a.f13803j.c(eventType, new TempAlarm(str, str2, str3, str4, str5, false, kh.e.a(context), kh.e.b(context)));
                                return;
                            }
                        }
                        c10 = 5;
                    } else {
                        c10 = 5;
                    }
                    Object[] objArr2 = new Object[8];
                    objArr2[0] = TempEvent.TAG_MODULE;
                    objArr2[1] = str;
                    objArr2[2] = "monitorPoint";
                    objArr2[3] = str2;
                    objArr2[4] = "errorCode:";
                    objArr2[c10] = str4;
                    objArr2[6] = "errorMsg:";
                    objArr2[7] = str5;
                    ph.e.f("log discard !", objArr2);
                    return;
                }
                ph.e.m("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }

        public static void b(String str, String str2, String str3) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (a.f13613c) {
                        fh.c cVar = fh.c.E;
                        EventType eventType = EventType.ALARM;
                        if (eventType.isOpen() && (a.c() || com.alibaba.appmonitor.sample.a.d().c(str, str2, Boolean.TRUE, null))) {
                            ph.e.f("commitSuccess", TempEvent.TAG_MODULE, str, "monitorPoint", str2, "arg", str3);
                            if (!com.alibaba.appmonitor.sample.a.d().e(eventType, str, str2)) {
                                com.alibaba.appmonitor.event.a.j().b(eventType.getEventId(), str, str2, str3, null, null, null);
                                return;
                            } else {
                                Context context = fh.c.E.f13359b;
                                hi.a.f13803j.c(eventType, new TempAlarm(str, str2, str3, null, null, true, kh.e.a(context), kh.e.b(context)));
                                return;
                            }
                        }
                    }
                    ph.e.f("log discard !", TempEvent.TAG_MODULE, str, "monitorPoint", str2, "arg", str3);
                    return;
                }
                ph.e.m("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }
    }

    public static class b {
        /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
        public static void a(String str, String str2, String str3, double d10) {
            char c10;
            char c11;
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (a.f13613c) {
                        fh.c cVar = fh.c.E;
                        EventType eventType = EventType.COUNTER;
                        if (eventType.isOpen()) {
                            if (a.c()) {
                                c10 = 7;
                                c11 = 6;
                            } else {
                                c10 = 7;
                                c11 = 6;
                                if (com.alibaba.appmonitor.sample.a.d().f(eventType, str, str2, null)) {
                                }
                            }
                            Double dValueOf = Double.valueOf(d10);
                            Object[] objArr = new Object[8];
                            objArr[0] = TempEvent.TAG_MODULE;
                            objArr[1] = str;
                            objArr[2] = "monitorPoint";
                            objArr[3] = str2;
                            objArr[4] = "args";
                            objArr[5] = str3;
                            objArr[c11] = "value";
                            objArr[c10] = dValueOf;
                            ph.e.f("commitCount", objArr);
                            if (!com.alibaba.appmonitor.sample.a.d().e(eventType, str, str2)) {
                                com.alibaba.appmonitor.event.a.j().f(eventType.getEventId(), str, str2, str3, d10, null, null, null);
                                return;
                            } else {
                                Context context = fh.c.E.f13359b;
                                hi.a.f13803j.c(eventType, new TempCounter(str, str2, str3, d10, kh.e.a(context), kh.e.b(context)));
                                return;
                            }
                        }
                        c10 = 7;
                        c11 = 6;
                    } else {
                        c10 = 7;
                        c11 = 6;
                    }
                    Double dValueOf2 = Double.valueOf(d10);
                    Object[] objArr2 = new Object[8];
                    objArr2[0] = TempEvent.TAG_MODULE;
                    objArr2[1] = str;
                    objArr2[2] = "monitorPoint";
                    objArr2[3] = str2;
                    objArr2[4] = "args";
                    objArr2[5] = str3;
                    objArr2[c11] = "value";
                    objArr2[c10] = dValueOf2;
                    ph.e.f("log discard !", objArr2);
                    return;
                }
                ph.e.m("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }
    }

    public static class c {
        public static void a(String str, String str2, String str3) {
            try {
                if (a.f13613c) {
                    fh.c cVar = fh.c.E;
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (a.c() || com.alibaba.appmonitor.sample.a.d().f(eventType, str, str2, null)) {
                            ph.e.f("AppMonitorDelegate", "statEvent begin. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                            com.alibaba.appmonitor.event.a aVarJ = com.alibaba.appmonitor.event.a.j();
                            Integer numValueOf = Integer.valueOf(eventType.getEventId());
                            aVarJ.getClass();
                            Metric metric = MetricRepo.getRepo().getMetric(str, str2);
                            String transactionId = metric != null ? metric.getTransactionId() : null;
                            if (transactionId != null) {
                                aVarJ.c(transactionId, numValueOf, str, str2, str3);
                                return;
                            }
                            return;
                        }
                    }
                }
                ph.e.f("log discard !", TempEvent.TAG_MODULE, str, "monitorPoint", str2);
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        
            if (com.alibaba.appmonitor.sample.a.d().f(r5, r8, r9, r10 != null ? r10.getMap() : null) != false) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void b(java.lang.String r8, java.lang.String r9, com.alibaba.mtl.appmonitor.model.DimensionValueSet r10, double r11) {
            /*
                r0 = 3
                r1 = 2
                r2 = 4
                r3 = 1
                r4 = 0
                boolean r5 = gi.a.f13613c     // Catch: java.lang.Throwable -> L8b
                if (r5 == 0) goto L75
                fh.c r5 = fh.c.E     // Catch: java.lang.Throwable -> L8b
                com.alibaba.appmonitor.event.EventType r5 = com.alibaba.appmonitor.event.EventType.STAT     // Catch: java.lang.Throwable -> L8b
                boolean r6 = r5.isOpen()     // Catch: java.lang.Throwable -> L8b
                if (r6 == 0) goto L75
                boolean r6 = gi.a.c()     // Catch: java.lang.Throwable -> L8b
                if (r6 != 0) goto L2b
                com.alibaba.appmonitor.sample.a r6 = com.alibaba.appmonitor.sample.a.d()     // Catch: java.lang.Throwable -> L8b
                if (r10 == 0) goto L24
                java.util.Map r7 = r10.getMap()     // Catch: java.lang.Throwable -> L8b
                goto L25
            L24:
                r7 = 0
            L25:
                boolean r5 = r6.f(r5, r8, r9, r7)     // Catch: java.lang.Throwable -> L8b
                if (r5 == 0) goto L75
            L2b:
                java.lang.String r5 = "AppMonitorDelegate"
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L8b
                java.lang.String r6 = "statEvent commit. module: "
                r2[r4] = r6     // Catch: java.lang.Throwable -> L8b
                r2[r3] = r8     // Catch: java.lang.Throwable -> L8b
                java.lang.String r6 = " monitorPoint: "
                r2[r1] = r6     // Catch: java.lang.Throwable -> L8b
                r2[r0] = r9     // Catch: java.lang.Throwable -> L8b
                ph.e.f(r5, r2)     // Catch: java.lang.Throwable -> L8b
                com.alibaba.appmonitor.model.MetricRepo r0 = com.alibaba.appmonitor.model.MetricRepo.getRepo()     // Catch: java.lang.Throwable -> L8b
                com.alibaba.appmonitor.model.Metric r0 = r0.getMetric(r8, r9)     // Catch: java.lang.Throwable -> L8b
                if (r0 == 0) goto L91
                com.alibaba.mtl.appmonitor.model.MeasureSet r0 = r0.getMeasureSet()     // Catch: java.lang.Throwable -> L8b
                java.util.List r0 = r0.getMeasures()     // Catch: java.lang.Throwable -> L8b
                int r1 = r0.size()     // Catch: java.lang.Throwable -> L8b
                if (r1 != r3) goto L91
                java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L8b
                com.alibaba.mtl.appmonitor.model.Measure r0 = (com.alibaba.mtl.appmonitor.model.Measure) r0     // Catch: java.lang.Throwable -> L8b
                java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L8b
                ii.a r1 = ii.a.f14043b     // Catch: java.lang.Throwable -> L8b
                java.lang.Class<com.alibaba.mtl.appmonitor.model.MeasureValueSet> r2 = com.alibaba.mtl.appmonitor.model.MeasureValueSet.class
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L8b
                com.alibaba.appmonitor.pool.Reusable r1 = r1.c(r2, r3)     // Catch: java.lang.Throwable -> L8b
                com.alibaba.mtl.appmonitor.model.MeasureValueSet r1 = (com.alibaba.mtl.appmonitor.model.MeasureValueSet) r1     // Catch: java.lang.Throwable -> L8b
                com.alibaba.mtl.appmonitor.model.MeasureValueSet r11 = r1.setValue(r0, r11)     // Catch: java.lang.Throwable -> L8b
                c(r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L8b
                return
            L75:
                java.lang.String r10 = "log discard !"
                java.lang.Object[] r11 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L8b
                java.lang.String r12 = "module"
                r11[r4] = r12     // Catch: java.lang.Throwable -> L8b
                r11[r3] = r8     // Catch: java.lang.Throwable -> L8b
                java.lang.String r8 = "monitorPoint"
                r11[r1] = r8     // Catch: java.lang.Throwable -> L8b
                r11[r0] = r9     // Catch: java.lang.Throwable -> L8b
                ph.e.f(r10, r11)     // Catch: java.lang.Throwable -> L8b
                return
            L8b:
                r8 = move-exception
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder$ExceptionType r9 = com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.ExceptionType.AP
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.a(r9, r8)
            L91:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gi.a.c.b(java.lang.String, java.lang.String, com.alibaba.mtl.appmonitor.model.DimensionValueSet, double):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        
            if (com.alibaba.appmonitor.sample.a.d().f(r7, r12, r13, r14 != null ? r14.getMap() : null) != false) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void c(java.lang.String r12, java.lang.String r13, com.alibaba.mtl.appmonitor.model.DimensionValueSet r14, com.alibaba.mtl.appmonitor.model.MeasureValueSet r15) {
            /*
                r0 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                r6 = 4
                boolean r7 = gi.a.f13613c     // Catch: java.lang.Throwable -> L87
                java.lang.String r8 = "monitorPoint"
                java.lang.String r9 = "module"
                if (r7 == 0) goto L77
                fh.c r7 = fh.c.E     // Catch: java.lang.Throwable -> L87
                com.alibaba.appmonitor.event.EventType r7 = com.alibaba.appmonitor.event.EventType.STAT     // Catch: java.lang.Throwable -> L87
                boolean r10 = r7.isOpen()     // Catch: java.lang.Throwable -> L87
                if (r10 == 0) goto L77
                boolean r10 = gi.a.c()     // Catch: java.lang.Throwable -> L87
                if (r10 != 0) goto L31
                com.alibaba.appmonitor.sample.a r10 = com.alibaba.appmonitor.sample.a.d()     // Catch: java.lang.Throwable -> L87
                if (r14 == 0) goto L2a
                java.util.Map r11 = r14.getMap()     // Catch: java.lang.Throwable -> L87
                goto L2b
            L2a:
                r11 = 0
            L2b:
                boolean r10 = r10.f(r7, r12, r13, r11)     // Catch: java.lang.Throwable -> L87
                if (r10 == 0) goto L77
            L31:
                java.lang.String r10 = "statEvent commit"
                java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L87
                r6[r5] = r9     // Catch: java.lang.Throwable -> L87
                r6[r4] = r12     // Catch: java.lang.Throwable -> L87
                r6[r3] = r8     // Catch: java.lang.Throwable -> L87
                r6[r0] = r13     // Catch: java.lang.Throwable -> L87
                ph.e.f(r10, r6)     // Catch: java.lang.Throwable -> L87
                com.alibaba.appmonitor.sample.a r0 = com.alibaba.appmonitor.sample.a.d()     // Catch: java.lang.Throwable -> L87
                boolean r0 = r0.e(r7, r12, r13)     // Catch: java.lang.Throwable -> L87
                if (r0 == 0) goto L67
                fh.c r0 = fh.c.E     // Catch: java.lang.Throwable -> L87
                android.content.Context r0 = r0.f13359b     // Catch: java.lang.Throwable -> L87
                hi.a r8 = hi.a.f13803j     // Catch: java.lang.Throwable -> L87
                r3 = r0
                com.alibaba.appmonitor.offline.TempStat r0 = new com.alibaba.appmonitor.offline.TempStat     // Catch: java.lang.Throwable -> L87
                java.lang.String r5 = kh.e.a(r3)     // Catch: java.lang.Throwable -> L87
                java.lang.String r6 = kh.e.b(r3)     // Catch: java.lang.Throwable -> L87
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L87
                r8.c(r7, r0)     // Catch: java.lang.Throwable -> L87
                return
            L67:
                com.alibaba.appmonitor.event.a r0 = com.alibaba.appmonitor.event.a.j()     // Catch: java.lang.Throwable -> L87
                int r1 = r7.getEventId()     // Catch: java.lang.Throwable -> L87
                r2 = r12
                r3 = r13
                r5 = r14
                r4 = r15
                r0.e(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L87
                return
            L77:
                java.lang.String r1 = "log discard !"
                java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L87
                r2[r5] = r9     // Catch: java.lang.Throwable -> L87
                r2[r4] = r12     // Catch: java.lang.Throwable -> L87
                r2[r3] = r8     // Catch: java.lang.Throwable -> L87
                r2[r0] = r13     // Catch: java.lang.Throwable -> L87
                ph.e.f(r1, r2)     // Catch: java.lang.Throwable -> L87
                return
            L87:
                r0 = move-exception
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder$ExceptionType r1 = com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.ExceptionType.AP
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.a(r1, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gi.a.c.c(java.lang.String, java.lang.String, com.alibaba.mtl.appmonitor.model.DimensionValueSet, com.alibaba.mtl.appmonitor.model.MeasureValueSet):void");
        }

        public static void d(String str, String str2, String str3) {
            try {
                if (a.f13613c) {
                    fh.c cVar = fh.c.E;
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (a.c() || com.alibaba.appmonitor.sample.a.d().f(eventType, str, str2, null)) {
                            ph.e.f("statEvent end. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                            com.alibaba.appmonitor.event.a aVarJ = com.alibaba.appmonitor.event.a.j();
                            aVarJ.getClass();
                            Metric metric = MetricRepo.getRepo().getMetric(str, str2);
                            String transactionId = metric != null ? metric.getTransactionId() : null;
                            if (transactionId != null) {
                                aVarJ.g(transactionId, str3, true);
                                return;
                            }
                            return;
                        }
                    }
                }
                ph.e.f("log discard !", " module ", str, "monitorPoint", str2, " measureName", str3);
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }
    }

    public static synchronized void a() {
        try {
            ph.e.f("AppMonitorDelegate", "start destory");
            if (f13613c) {
                boolean z10 = gi.c.f13616d;
                for (EventType eventType : EventType.values()) {
                    com.alibaba.appmonitor.event.a.j().k(eventType.getEventId());
                }
                HashMap<Integer, ScheduledFuture> map = gi.c.f13618f;
                Iterator<Integer> it = map.keySet().iterator();
                while (it.hasNext()) {
                    ScheduledFuture scheduledFuture = map.get(it.next());
                    if (scheduledFuture != null && !scheduledFuture.isDone()) {
                        scheduledFuture.cancel(true);
                    }
                }
                gi.c.f13616d = false;
                gi.c.f13617e = null;
                map.clear();
                ScheduledFuture scheduledFuture2 = com.alibaba.analytics.c.f8890d;
                if (scheduledFuture2 != null && !scheduledFuture2.isDone()) {
                    com.alibaba.analytics.c.f8890d.cancel(true);
                }
                com.alibaba.analytics.c.f8888b = false;
                com.alibaba.analytics.c.f8889c = null;
                Application application = f13612b;
                if (application != null) {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext == null) {
                        String[] strArr = kh.e.f14457a;
                    } else {
                        kh.e.b bVar = kh.e.f14461e;
                        if (bVar != null) {
                            applicationContext.unregisterReceiver(bVar);
                        }
                    }
                }
                f13613c = false;
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    public static synchronized void b(Application application) {
        int i10 = 1;
        synchronized (a.class) {
            try {
                ph.e.f("AppMonitorDelegate", "start init");
                try {
                    if (!f13613c) {
                        f13612b = application;
                        if (!com.alibaba.analytics.c.f8888b) {
                            ph.e.f("CleanTask", "init TimeoutEventManager");
                            com.alibaba.analytics.c.f8889c = new com.alibaba.analytics.c(i10);
                            o oVarB = o.b();
                            ScheduledFuture scheduledFuture = com.alibaba.analytics.c.f8890d;
                            com.alibaba.analytics.c cVar = com.alibaba.analytics.c.f8889c;
                            oVarB.getClass();
                            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                                scheduledFuture.cancel(false);
                            }
                            com.alibaba.analytics.c.f8890d = o.a().scheduleAtFixedRate(cVar, 1000L, 300000L, TimeUnit.MILLISECONDS);
                            com.alibaba.analytics.c.f8888b = true;
                        }
                        gi.c.a();
                        int i11 = gi.b.f13615a;
                        f13613c = true;
                    }
                } catch (Throwable unused) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean c() {
        if (com.alibaba.analytics.core.config.d.f8894a) {
            return false;
        }
        return f13611a;
    }

    public static void d(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z10) {
        try {
            if (f13613c) {
                if (m.d(str) || m.d(str2)) {
                    ph.e.f("AppMonitorDelegate", "register stat event. module: ", str, " monitorPoint: ", str2);
                    if (c()) {
                        throw new AppMonitorException("register error. module and monitorPoint can't be null");
                    }
                    return;
                }
                Metric metric = new Metric(str, str2, measureSet, dimensionSet, z10);
                MetricRepo.getRepo().add(metric);
                hi.a aVar = hi.a.f13803j;
                List<Metric> list = aVar.f13807d;
                list.add(metric);
                int size = list.size();
                hi.a.RunnableC0132a runnableC0132a = aVar.f13811h;
                if (size >= 100) {
                    o.b().getClass();
                    aVar.f13809f = o.c(null, runnableC0132a, 0L);
                } else {
                    o oVarB = o.b();
                    ScheduledFuture scheduledFuture = aVar.f13809f;
                    oVarB.getClass();
                    aVar.f13809f = o.c(scheduledFuture, runnableC0132a, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    public static void e(EventType eventType, int i10) {
        try {
            if (!f13613c || eventType == null) {
                return;
            }
            gi.c.b(eventType.getEventId(), i10);
            if (i10 > 0) {
                eventType.setOpen(true);
            } else {
                eventType.setOpen(false);
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    public static synchronized void f() {
        synchronized (a.class) {
            try {
                ph.e.f("AppMonitorDelegate", "triggerUpload");
                if (f13613c) {
                    fh.c cVar = fh.c.E;
                    boolean z10 = gi.c.f13616d;
                    for (EventType eventType : EventType.values()) {
                        com.alibaba.appmonitor.event.a.j().k(eventType.getEventId());
                    }
                }
            } catch (Throwable th2) {
                ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }
    }
}
