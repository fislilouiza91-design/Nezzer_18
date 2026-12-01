package hi;

import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.extra.uc.m;
import androidx.p004work.WorkRequest;
import com.alibaba.analytics.core.config.f;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.offline.TempAlarm;
import com.alibaba.appmonitor.offline.TempCounter;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.appmonitor.offline.TempStat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ph.e;
import ph.o;
import ph.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements q.a, lh.b, f.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f13803j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<TempEvent> f13804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<TempEvent> f13805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<TempEvent> f13806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Metric> f13807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ScheduledFuture f13809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ScheduledFuture f13810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RunnableC0132a f13811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f13812i;

    /* JADX INFO: renamed from: hi.a$a, reason: collision with other inner class name */
    public class RunnableC0132a implements Runnable {
        public RunnableC0132a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.g();
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Class<? extends hh.b> cls;
            int i10 = 3;
            int i11 = 2;
            char c10 = 0;
            int i12 = 1;
            e.d();
            EventType[] eventTypeArrValues = EventType.values();
            int length = eventTypeArrValues.length;
            for (int i13 = 0; i13 < length; i13 += i12) {
                EventType eventType = eventTypeArrValues[i13];
                while (true) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    int iH = f.g().h("offline_duration");
                    long j10 = jCurrentTimeMillis - (((long) (iH <= 0 ? 21600000 : iH <= 3600 ? 3600000 : iH * 1000)) / 1000);
                    hh.a aVar = fh.c.E.f13375r;
                    if (EventType.ALARM == eventType) {
                        cls = TempAlarm.class;
                    } else if (EventType.COUNTER == eventType) {
                        cls = TempCounter.class;
                    } else {
                        cls = EventType.STAT == eventType ? TempStat.class : TempEvent.class;
                    }
                    List<? extends hh.b> listG = aVar.g(cls, androidx.credentials.e.b(j10, "commit_time<"), "access,sub_access,module,monitor_point", 500);
                    Integer numValueOf = Integer.valueOf(listG.size());
                    Object[] objArr = new Object[4];
                    objArr[c10] = "type";
                    objArr[i12] = eventType;
                    objArr[i11] = "events.size()";
                    objArr[i10] = numValueOf;
                    e.f(null, objArr);
                    if (listG.size() == 0) {
                        break;
                    }
                    int i14 = 0;
                    while (i14 < listG.size()) {
                        int i15 = c.f13814a[eventType.ordinal()];
                        if (i15 == i12) {
                            TempAlarm tempAlarm = (TempAlarm) listG.get(i14);
                            if (tempAlarm.isSuccessEvent()) {
                                com.alibaba.appmonitor.event.a.j().b(eventType.getEventId(), tempAlarm.module, tempAlarm.monitorPoint, tempAlarm.arg, Long.valueOf(tempAlarm.commitTime), tempAlarm.access, tempAlarm.accessSubType);
                            } else {
                                com.alibaba.appmonitor.event.a.j().a(eventType.getEventId(), tempAlarm.module, tempAlarm.monitorPoint, tempAlarm.arg, tempAlarm.errCode, tempAlarm.errMsg, Long.valueOf(tempAlarm.commitTime), tempAlarm.access, tempAlarm.accessSubType);
                            }
                        } else if (i15 == i11) {
                            TempCounter tempCounter = (TempCounter) listG.get(i14);
                            com.alibaba.appmonitor.event.a.j().f(eventType.getEventId(), tempCounter.module, tempCounter.monitorPoint, tempCounter.arg, tempCounter.value, Long.valueOf(tempCounter.commitTime), tempCounter.access, tempCounter.accessSubType);
                        } else if (i15 == i10) {
                            TempStat tempStat = (TempStat) listG.get(i14);
                            com.alibaba.appmonitor.event.a.j().e(eventType.getEventId(), tempStat.module, tempStat.monitorPoint, tempStat.getMeasureVauleSet(), tempStat.getDimensionValue());
                        }
                        i14++;
                        i10 = 3;
                        i11 = 2;
                        i12 = 1;
                    }
                    fh.c.E.f13375r.f(listG);
                    i10 = 3;
                    i11 = 2;
                    c10 = 0;
                    i12 = 1;
                }
            }
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13814a;

        static {
            int[] iArr = new int[EventType.values().length];
            f13814a = iArr;
            try {
                iArr[EventType.ALARM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13814a[EventType.COUNTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13814a[EventType.STAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            a.e(TempAlarm.class);
            a.e(TempCounter.class);
            a.e(TempStat.class);
        }
    }

    static {
        int i10;
        a aVar = new a();
        aVar.f13804a = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        aVar.f13805b = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        aVar.f13806c = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        aVar.f13807d = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
        aVar.f13808e = -2L;
        aVar.f13809f = null;
        aVar.f13810g = null;
        aVar.f13811h = aVar.new RunnableC0132a();
        aVar.f13812i = new b();
        List<q.a> list = q.f15341b;
        if (!list.contains(aVar)) {
            list.add(aVar);
        }
        lh.a.f14607c.f14609b.add(aVar);
        f.g().i("offline_duration", aVar);
        o oVarB = o.b();
        d dVar = new d();
        oVarB.getClass();
        o.d(dVar);
        int iH = f.g().h("offline_duration");
        if (iH <= 0) {
            i10 = 21600000;
        } else {
            i10 = iH <= 3600 ? 3600000 : iH * 1000;
        }
        long j10 = i10;
        if (aVar.f13808e != j10) {
            aVar.f13808e = j10;
            o oVarB2 = o.b();
            ScheduledFuture scheduledFuture = aVar.f13810g;
            b bVar = aVar.f13812i;
            long j11 = aVar.f13808e;
            oVarB2.getClass();
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(false);
            }
            aVar.f13810g = o.a().scheduleAtFixedRate(bVar, 1000L, j11, TimeUnit.MILLISECONDS);
        }
        f13803j = aVar;
    }

    public static void d(List list) {
        ArrayList arrayList;
        if (list != null && list.size() > 0) {
            synchronized (list) {
                arrayList = new ArrayList(list);
                list.clear();
            }
            fh.c.E.f13375r.k(arrayList);
        }
    }

    public static void e(Class cls) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -7);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        fh.c cVar = fh.c.E;
        cVar.f13375r.e(cls, androidx.credentials.e.b(timeInMillis, "commit_time< "), null);
        if (cVar.f13375r.d(cls) > 50000) {
            cVar.f13375r.e(cls, i.b(" _id in ( select _id from ", cVar.f13375r.j(cls), "  ORDER BY  _id ASC LIMIT 10000 )"), null);
        }
    }

    public static Metric f(String str, String str2) {
        List<? extends hh.b> listG = fh.c.E.f13375r.g(Metric.class, m.a("module=\"", str, "\" and monitor_point=\"", str2, "\""), null, 1);
        if (listG == null || listG.size() <= 0) {
            return null;
        }
        return (Metric) listG.get(0);
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        int i10;
        if ("offline_duration".equalsIgnoreCase(str)) {
            int iH = f.g().h("offline_duration");
            if (iH <= 0) {
                i10 = 21600000;
            } else {
                i10 = iH <= 3600 ? 3600000 : iH * 1000;
            }
            long j10 = i10;
            if (this.f13808e != j10) {
                this.f13808e = j10;
                o oVarB = o.b();
                ScheduledFuture scheduledFuture = this.f13810g;
                b bVar = this.f13812i;
                long j11 = this.f13808e;
                oVarB.getClass();
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    scheduledFuture.cancel(false);
                }
                this.f13810g = o.a().scheduleAtFixedRate(bVar, 1000L, j11, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // lh.b
    public final void b() {
        e.d();
        g();
    }

    public final void c(EventType eventType, TempEvent tempEvent) {
        EventType eventType2 = EventType.ALARM;
        List<TempEvent> list = this.f13806c;
        List<TempEvent> list2 = this.f13805b;
        List<TempEvent> list3 = this.f13804a;
        if (eventType2 == eventType) {
            list3.add(tempEvent);
        } else if (EventType.COUNTER == eventType) {
            list2.add(tempEvent);
        } else if (EventType.STAT == eventType) {
            list.add(tempEvent);
        }
        int size = list3.size();
        RunnableC0132a runnableC0132a = this.f13811h;
        if (size >= 100 || list2.size() >= 100 || list.size() >= 100) {
            o.b().getClass();
            this.f13809f = o.c(null, runnableC0132a, 0L);
            return;
        }
        ScheduledFuture scheduledFuture = this.f13809f;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            o oVarB = o.b();
            ScheduledFuture scheduledFuture2 = this.f13809f;
            oVarB.getClass();
            this.f13809f = o.c(scheduledFuture2, runnableC0132a, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    public final void g() {
        e.d();
        d(this.f13804a);
        d(this.f13805b);
        d(this.f13806c);
        List<Metric> list = this.f13807d;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                try {
                    Metric metric = list.get(i10);
                    Metric metricF = f(metric.getModule(), metric.getMonitorPoint());
                    if (metricF != null) {
                        metric._id = metricF._id;
                        arrayList.add(metric);
                    } else {
                        arrayList2.add(metric);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            list.clear();
        }
        if (arrayList.size() > 0) {
            fh.c.E.f13375r.l(arrayList);
        }
        if (arrayList2.size() > 0) {
            fh.c.E.f13375r.k(arrayList2);
        }
    }

    @Override // ph.q.a
    public final void onBackground() {
        e.f("TempEventMgr", "onBackground", Boolean.TRUE);
        o oVarB = o.b();
        RunnableC0132a runnableC0132a = this.f13811h;
        oVarB.getClass();
        this.f13809f = o.c(null, runnableC0132a, 0L);
    }

    @Override // ph.q.a
    public final void onForeground() {
    }
}
