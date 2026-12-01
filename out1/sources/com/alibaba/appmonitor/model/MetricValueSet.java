package com.alibaba.appmonitor.model;

import androidx.fragment.app.h0;
import com.alibaba.appmonitor.event.Event;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.pool.Reusable;
import ii.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MetricValueSet implements Reusable {
    private Map<Metric, Event> events = h0.a();

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        Iterator<Event> it = this.events.values().iterator();
        while (it.hasNext()) {
            a.f14043b.b(it.next());
        }
        this.events.clear();
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        if (this.events == null) {
            this.events = h0.a();
        }
    }

    public Event getEvent(Integer num, String str, String str2, String str3, Class<? extends Event> cls) {
        Metric metric;
        boolean z10;
        Event event;
        boolean z11 = false;
        if (num.intValue() == EventType.STAT.getEventId()) {
            metric = MetricRepo.getRepo().getMetric(str, str2);
            z10 = false;
        } else {
            metric = (Metric) a.f14043b.c(Metric.class, str, str2, str3);
            z10 = true;
        }
        if (metric == null) {
            return null;
        }
        if (this.events.containsKey(metric)) {
            event = this.events.get(metric);
            z11 = z10;
        } else {
            synchronized (MetricValueSet.class) {
                event = (Event) a.f14043b.c(cls, num, str, str2, str3);
                this.events.put(metric, event);
            }
        }
        if (z11) {
            a.f14043b.b(metric);
        }
        return event;
    }

    public List<Event> getEvents() {
        return new ArrayList(this.events.values());
    }
}
