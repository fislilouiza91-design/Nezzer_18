package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureValue;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StatEvent extends Event {
    private Metric metric;
    private Map<DimensionValueSet, a> values;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9299a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9300b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f9301c = new ArrayList();

        public a() {
        }

        public final void a(MeasureValueSet measureValueSet) throws IllegalAccessException, InstantiationException {
            if (measureValueSet != null) {
                StatEvent statEvent = StatEvent.this;
                Metric metric = statEvent.metric;
                ArrayList arrayList = this.f9301c;
                if (metric != null && statEvent.metric.isCommitDetail()) {
                    arrayList.add(b(measureValueSet));
                    return;
                }
                if (!arrayList.isEmpty()) {
                    ((MeasureValueSet) arrayList.get(0)).merge(measureValueSet);
                    return;
                }
                MeasureValueSet measureValueSetB = b(measureValueSet);
                if (statEvent.metric != null && statEvent.metric.getMeasureSet() != null) {
                    measureValueSetB.setBuckets(statEvent.metric.getMeasureSet().getMeasures());
                }
                arrayList.add(measureValueSetB);
            }
        }

        public final MeasureValueSet b(MeasureValueSet measureValueSet) throws IllegalAccessException, InstantiationException {
            List measures;
            MeasureValueSet measureValueSetC = ii.a.f14043b.c(MeasureValueSet.class, new Object[0]);
            StatEvent statEvent = StatEvent.this;
            if (statEvent.metric != null && statEvent.metric.getMeasureSet() != null && (measures = statEvent.metric.getMeasureSet().getMeasures()) != null) {
                int size = measures.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Measure measure = (Measure) measures.get(i10);
                    if (measure != null) {
                        MeasureValue measureValueC = ii.a.f14043b.c(MeasureValue.class, new Object[0]);
                        MeasureValue value = measureValueSet.getValue(measure.getName());
                        if (value.getOffset() != null) {
                            measureValueC.setOffset(value.getOffset().doubleValue());
                        }
                        measureValueC.setValue(value.getValue());
                        measureValueSetC.setValue(measure.getName(), measureValueC);
                    }
                }
            }
            return measureValueSetC;
        }

        public final ArrayList c() {
            Map map;
            ArrayList arrayList = this.f9301c;
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                MeasureValueSet measureValueSet = (MeasureValueSet) arrayList.get(i10);
                if (measureValueSet != null && (map = measureValueSet.getMap()) != null && !map.isEmpty()) {
                    HashMap map2 = new HashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        HashMap map3 = new HashMap();
                        String str = (String) entry.getKey();
                        MeasureValue measureValue = (MeasureValue) entry.getValue();
                        map3.put("value", Double.valueOf(measureValue.getValue()));
                        if (measureValue.getOffset() != null) {
                            map3.put("offset", measureValue.getOffset());
                        }
                        Map buckets = measureValue.getBuckets();
                        if (buckets != null) {
                            map3.put("buckets", buckets);
                        }
                        map2.put(str, map3);
                    }
                    arrayList2.add(map2);
                }
            }
            return arrayList2;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        try {
            super.clean();
            this.metric = null;
            Iterator<DimensionValueSet> it = this.values.keySet().iterator();
            while (it.hasNext()) {
                ii.a.f14043b.b(it.next());
            }
            this.values.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void commit(DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        a aVar;
        if (dimensionValueSet == null) {
            try {
                dimensionValueSet = (DimensionValueSet) ii.a.f14043b.c(DimensionValueSet.class, new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.values.containsKey(dimensionValueSet)) {
            aVar = this.values.get(dimensionValueSet);
        } else {
            DimensionValueSet dimensionValueSetC = ii.a.f14043b.c(DimensionValueSet.class, new Object[0]);
            dimensionValueSetC.addValues(dimensionValueSet);
            a aVar2 = new a();
            this.values.put(dimensionValueSetC, aVar2);
            aVar = aVar2;
        }
        Metric metric = this.metric;
        if (metric != null ? metric.valid(dimensionValueSet, measureValueSet) : false) {
            aVar.f9299a++;
            aVar.a(measureValueSet);
        } else {
            aVar.f9300b++;
            Metric metric2 = this.metric;
            if (metric2 != null && metric2.isCommitDetail()) {
                aVar.a(measureValueSet);
            }
        }
        super.commit(null);
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        try {
            jSONObjectDumpToJSONObject = super.dumpToJSONObject();
            Metric metric = this.metric;
            if (metric != null) {
                jSONObjectDumpToJSONObject.put("isCommitDetail", String.valueOf(metric.isCommitDetail()));
            }
            JSONArray jSONArray = (JSONArray) ii.a.f14043b.c(ReuseJSONArray.class, new Object[0]);
            Map<DimensionValueSet, a> map = this.values;
            if (map != null) {
                for (Map.Entry<DimensionValueSet, a> entry : map.entrySet()) {
                    JSONObject jSONObject = (JSONObject) ii.a.f14043b.c(ReuseJSONObject.class, new Object[0]);
                    DimensionValueSet key = entry.getKey();
                    a value = entry.getValue();
                    Integer numValueOf = Integer.valueOf(value.f9299a);
                    Integer numValueOf2 = Integer.valueOf(value.f9300b);
                    jSONObject.put("count", (Object) numValueOf);
                    jSONObject.put("noise", (Object) numValueOf2);
                    jSONObject.put("dimensions", (Object) (key != null ? new HashMap(key.getMap()) : null));
                    jSONObject.put("measures", (Object) value.c());
                    jSONArray.add(jSONObject);
                }
            }
            jSONObjectDumpToJSONObject.put("values", (Object) jSONArray);
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObjectDumpToJSONObject;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        super.fill(objArr);
        if (this.values == null) {
            this.values = new HashMap();
        }
        this.metric = MetricRepo.getRepo().getMetric(this.module, this.monitorPoint);
    }

    public Metric getMetric() {
        return this.metric;
    }

    public void setMetric(Metric metric) {
        this.metric = metric;
    }
}
