package com.alibaba.appmonitor.event;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.model.MetricValueSet;
import com.alibaba.appmonitor.model.UTDimensionValueSet;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import fh.c;
import gi.d;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import nh.b;
import ph.e;
import ph.m;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f9303g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f9306c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f9307d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f9308e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SimpleDateFormat f9309f = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f9305b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9304a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.alibaba.appmonitor.event.a$a, reason: collision with other inner class name */
    public class RunnableC0085a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ HashMap f9310a;

        public RunnableC0085a(HashMap map) {
            this.f9310a = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Integer eventId;
            for (Map.Entry entry : this.f9310a.entrySet()) {
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = new StringBuilder();
                UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) entry.getKey();
                List<Event> list = (List) entry.getValue();
                if (list.size() != 0 && (eventId = uTDimensionValueSet.getEventId()) != null) {
                    EventType eventType = EventType.getEventType(eventId.intValue());
                    ii.a aVar = ii.a.f14043b;
                    int i10 = 0;
                    UTEvent uTEvent = (UTEvent) aVar.c(UTEvent.class, new Object[0]);
                    uTEvent.eventId = eventId.intValue();
                    uTEvent.args.putAll(gi.a.f13614d);
                    if (uTDimensionValueSet.getMap() != null) {
                        uTEvent.args.putAll(uTDimensionValueSet.getMap());
                        uTEvent.args.remove("commitDay");
                    }
                    HashMap map = new HashMap();
                    map.put("meta", d.a());
                    ReuseJSONArray reuseJSONArray = (ReuseJSONArray) aVar.c(ReuseJSONArray.class, new Object[0]);
                    for (Event event : list) {
                        reuseJSONArray.add(event.dumpToJSONObject());
                        if (i10 == 0) {
                            sb2.append(event.module);
                            sb3.append(event.monitorPoint);
                        } else {
                            sb2.append(",");
                            sb2.append(event.module);
                            sb3.append(",");
                            sb3.append(event.monitorPoint);
                        }
                        i10++;
                        ii.a.f14043b.b(event);
                    }
                    map.put(AHEScrollableLayout.MSG_PROPERTY_data, reuseJSONArray);
                    uTEvent.args.put(eventType.getAggregateEventArgsKey(), JSON.toJSONString(map));
                    String string = sb2.toString();
                    String string2 = sb3.toString();
                    uTEvent.args.put(LogField.ARG1.toString(), string);
                    uTEvent.args.put(LogField.ARG2.toString(), string2);
                    uTEvent.arg1 = string;
                    uTEvent.arg2 = string2;
                    b.f14890f.b(new Log(uTEvent.page, String.valueOf(uTEvent.eventId), uTEvent.arg1, uTEvent.arg2, uTEvent.arg3, uTEvent.args));
                    ii.a.f14043b.b(uTEvent);
                    ii.a.f14043b.b(reuseJSONArray);
                }
                ii.a.f14043b.b(uTDimensionValueSet);
            }
        }
    }

    public static synchronized a j() {
        try {
            if (f9303g == null) {
                f9303g = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9303g;
    }

    public final void a(int i10, String str, String str2, String str3, String str4, String str5, Long l10, String str6, String str7) {
        AlarmEvent alarmEvent = (AlarmEvent) i(h(i10, l10, str6, str7), str, str2, str3, AlarmEvent.class);
        if (alarmEvent != null) {
            alarmEvent.incrFail(l10);
            alarmEvent.addError(str4, str5);
        }
        c cVar = c.E;
        d(EventType.getEventType(i10), this.f9306c);
    }

    public final void b(int i10, String str, String str2, String str3, Long l10, String str4, String str5) {
        AlarmEvent alarmEvent = (AlarmEvent) i(h(i10, l10, str4, str5), str, str2, str3, AlarmEvent.class);
        if (alarmEvent != null) {
            alarmEvent.incrSuccess(l10);
        }
        c cVar = c.E;
        d(EventType.getEventType(i10), this.f9306c);
    }

    public final void c(String str, Integer num, String str2, String str3, String str4) {
        DurationEvent durationEvent;
        Metric metric = MetricRepo.getRepo().getMetric(str2, str3);
        if (metric == null || metric.getMeasureSet() == null) {
            e.i("log discard!,metric is null,please call AppMonitor.register() once before Transaction.begin(measure)", new Object[0]);
            return;
        }
        if (metric.getMeasureSet().getMeasure(str4) != null) {
            synchronized (DurationEvent.class) {
                try {
                    durationEvent = (DurationEvent) this.f9304a.get(str);
                    if (durationEvent == null) {
                        durationEvent = (DurationEvent) ii.a.f14043b.c(DurationEvent.class, num, str2, str3);
                        this.f9304a.put(str, durationEvent);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            durationEvent.start(str4);
        }
    }

    public final void d(EventType eventType, AtomicInteger atomicInteger) {
        if (atomicInteger.incrementAndGet() >= eventType.getTriggerCount()) {
            e.f("EventRepo", eventType.toString(), " event size exceed trigger count.");
            k(eventType.getEventId());
        }
    }

    public final void e(int i10, String str, String str2, MeasureValueSet measureValueSet, DimensionValueSet dimensionValueSet) {
        Metric metric = MetricRepo.getRepo().getMetric(str, str2);
        if (metric == null) {
            e.i("metric is null,stat commit failed,please call AppMonitor.register() once before AppMonitor.STAT.commit()", new Object[0]);
            return;
        }
        if (metric.getDimensionSet() != null) {
            metric.getDimensionSet().setConstantValue(dimensionValueSet);
        }
        if (metric.getMeasureSet() != null) {
            metric.getMeasureSet().setConstantValue(measureValueSet);
        }
        StatEvent statEvent = (StatEvent) i(h(i10, null, null, null), str, str2, null, StatEvent.class);
        if (statEvent != null) {
            statEvent.commit(dimensionValueSet, measureValueSet);
        }
        c cVar = c.E;
        d(EventType.getEventType(i10), this.f9308e);
    }

    public final void f(int i10, String str, String str2, String str3, double d10, Long l10, String str4, String str5) {
        CountEvent countEvent = (CountEvent) i(h(i10, l10, str4, str5), str, str2, str3, CountEvent.class);
        if (countEvent != null) {
            countEvent.addValue(d10, l10);
        }
        c cVar = c.E;
        d(EventType.getEventType(i10), this.f9307d);
    }

    public final void g(String str, String str2, boolean z10) {
        ConcurrentHashMap concurrentHashMap = this.f9304a;
        DurationEvent durationEvent = (DurationEvent) concurrentHashMap.get(str);
        if (durationEvent == null || !durationEvent.end(str2)) {
            return;
        }
        concurrentHashMap.remove(str);
        if (z10) {
            Metric metric = MetricRepo.getRepo().getMetric(durationEvent.module, durationEvent.monitorPoint);
            if (metric != null) {
                metric.resetTransactionId();
            }
        }
        e(durationEvent.eventId, durationEvent.module, durationEvent.monitorPoint, durationEvent.getMeasureValues(), durationEvent.getDimensionValues());
        ii.a.f14043b.b(durationEvent);
    }

    public final UTDimensionValueSet h(int i10, Long l10, String str, String str2) {
        UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) ii.a.f14043b.c(UTDimensionValueSet.class, new Object[0]);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Context context = c.E.f13359b;
            uTDimensionValueSet.setValue(LogField.ACCESS.toString(), kh.e.a(context));
            uTDimensionValueSet.setValue(LogField.ACCESS_SUBTYPE.toString(), kh.e.b(context));
        } else {
            uTDimensionValueSet.setValue(LogField.ACCESS.toString(), str);
            uTDimensionValueSet.setValue(LogField.ACCESS_SUBTYPE.toString(), str2);
        }
        String string = LogField.USERID.toString();
        c cVar = c.E;
        uTDimensionValueSet.setValue(string, cVar.f13366i);
        uTDimensionValueSet.setValue(LogField.USERNICK.toString(), cVar.f13364g);
        uTDimensionValueSet.setValue(LogField.EVENTID.toString(), String.valueOf(i10));
        if (l10 == null) {
            l10 = Long.valueOf(System.currentTimeMillis() / 1000);
        }
        uTDimensionValueSet.setValue("commitDay", this.f9309f.format(new Date(l10.longValue() * 1000)));
        return uTDimensionValueSet;
    }

    public final Event i(UTDimensionValueSet uTDimensionValueSet, String str, String str2, String str3, Class<? extends Event> cls) {
        Integer eventId;
        MetricValueSet metricValueSet;
        if (m.d(str) || m.d(str2) || (eventId = uTDimensionValueSet.getEventId()) == null) {
            return null;
        }
        synchronized (this.f9305b) {
            try {
                metricValueSet = (MetricValueSet) this.f9305b.get(uTDimensionValueSet);
                if (metricValueSet == null) {
                    metricValueSet = (MetricValueSet) ii.a.f14043b.c(MetricValueSet.class, new Object[0]);
                    this.f9305b.put(uTDimensionValueSet, metricValueSet);
                    e.f("EventRepo", "put in Map utDimensionValues", uTDimensionValueSet);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return metricValueSet.getEvent(eventId, str, str2, str3, cls);
    }

    public final void k(int i10) {
        AtomicInteger atomicInteger;
        HashMap map = new HashMap();
        synchronized (this.f9305b) {
            try {
                Iterator it = this.f9305b.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) entry.getKey();
                    MetricValueSet metricValueSet = (MetricValueSet) entry.getValue();
                    if (uTDimensionValueSet.getEventId().intValue() == i10) {
                        if (metricValueSet != null) {
                            map.put(uTDimensionValueSet, metricValueSet.getEvents());
                        } else {
                            e.f("error", "utDimensionValues", uTDimensionValueSet);
                        }
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (65501 == i10) {
            atomicInteger = this.f9306c;
        } else if (65502 == i10) {
            atomicInteger = this.f9307d;
        } else {
            atomicInteger = 65503 == i10 ? this.f9308e : null;
        }
        atomicInteger.set(0);
        o oVarB = o.b();
        RunnableC0085a runnableC0085a = new RunnableC0085a(map);
        oVarB.getClass();
        o.d(runnableC0085a);
    }
}
