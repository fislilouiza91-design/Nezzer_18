package gi;

import com.alibaba.appmonitor.event.EventType;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f13616d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ConcurrentHashMap f13617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap<Integer, ScheduledFuture> f13618f = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13621c = System.currentTimeMillis();

    public c(int i10, int i11) {
        this.f13620b = i10;
        this.f13619a = i11;
    }

    public static void a() {
        if (f13616d) {
            return;
        }
        ph.e.f("CommitTask", "init StatisticsAlarmEvent");
        f13617e = new ConcurrentHashMap();
        for (EventType eventType : EventType.values()) {
            if (eventType.isOpen()) {
                int eventId = eventType.getEventId();
                c cVar = new c(eventId, eventType.getForegroundStatisticsInterval() * 1000);
                f13617e.put(Integer.valueOf(eventId), cVar);
                HashMap<Integer, ScheduledFuture> map = f13618f;
                ScheduledFuture scheduledFuture = map.get(Integer.valueOf(eventId));
                o oVarB = o.b();
                long j10 = cVar.f13619a;
                oVarB.getClass();
                map.put(Integer.valueOf(eventId), o.c(scheduledFuture, cVar, j10));
            }
        }
        f13616d = true;
    }

    public static void b(int i10, int i11) {
        synchronized (f13617e) {
            try {
                c cVar = (c) f13617e.get(Integer.valueOf(i10));
                if (cVar == null) {
                    if (i11 > 0) {
                        c cVar2 = new c(i10, i11 * 1000);
                        f13617e.put(Integer.valueOf(i10), cVar2);
                        HashMap<Integer, ScheduledFuture> map = f13618f;
                        ScheduledFuture scheduledFuture = map.get(Integer.valueOf(i10));
                        o oVarB = o.b();
                        long j10 = cVar2.f13619a;
                        oVarB.getClass();
                        map.put(Integer.valueOf(i10), o.c(scheduledFuture, cVar2, j10));
                    }
                } else if (i11 > 0) {
                    int i12 = i11 * 1000;
                    if (cVar.f13619a != i12) {
                        cVar.f13619a = i12;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j11 = ((long) cVar.f13619a) - (jCurrentTimeMillis - cVar.f13621c);
                        if (j11 < 0) {
                            j11 = 0;
                        }
                        HashMap<Integer, ScheduledFuture> map2 = f13618f;
                        ScheduledFuture scheduledFuture2 = map2.get(Integer.valueOf(i10));
                        o.b().getClass();
                        o.c(scheduledFuture2, cVar, j11);
                        map2.put(Integer.valueOf(i10), scheduledFuture2);
                        cVar.f13621c = jCurrentTimeMillis;
                    }
                } else {
                    f13617e.remove(Integer.valueOf(i10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f13620b;
        ph.e.f("CommitTask", "check&commit event", Integer.valueOf(i10));
        com.alibaba.appmonitor.event.a.j().k(i10);
        if (f13617e.containsValue(this)) {
            this.f13621c = System.currentTimeMillis();
            HashMap<Integer, ScheduledFuture> map = f13618f;
            ScheduledFuture scheduledFuture = map.get(Integer.valueOf(i10));
            o oVarB = o.b();
            long j10 = this.f13619a;
            oVarB.getClass();
            map.put(Integer.valueOf(i10), o.c(scheduledFuture, this, j10));
        }
    }
}
