package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureValue;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DurationEvent extends Event {
    private static final Long DEFAULT_TIMEOUT = 300000L;
    private static final String TAG = "DurationEvent";
    private DimensionValueSet dimensionValues;
    private Long initTime;
    private MeasureValueSet measureValues;
    private Metric metric;
    private Map<String, MeasureValue> undonePeriod;

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        super.clean();
        this.metric = null;
        this.initTime = null;
        Iterator<MeasureValue> it = this.undonePeriod.values().iterator();
        while (it.hasNext()) {
            ii.a.f14043b.b(it.next());
        }
        this.undonePeriod.clear();
        MeasureValueSet measureValueSet = this.measureValues;
        if (measureValueSet != null) {
            ii.a.f14043b.b(measureValueSet);
            this.measureValues = null;
        }
        DimensionValueSet dimensionValueSet = this.dimensionValues;
        if (dimensionValueSet != null) {
            ii.a.f14043b.b(dimensionValueSet);
            this.dimensionValues = null;
        }
    }

    public void commitDimensionValue(DimensionValueSet dimensionValueSet) {
        DimensionValueSet dimensionValueSet2 = this.dimensionValues;
        if (dimensionValueSet2 == null) {
            this.dimensionValues = dimensionValueSet;
        } else {
            dimensionValueSet2.addValues(dimensionValueSet);
        }
    }

    public boolean end(String str) {
        MeasureValue measureValue = this.undonePeriod.get(str);
        if (measureValue != null) {
            double dCurrentTimeMillis = System.currentTimeMillis();
            e.f(TAG, "statEvent consumeTime. module:", this.module, " monitorPoint:", this.monitorPoint, " measureName:", str, " time:", Double.valueOf(dCurrentTimeMillis - measureValue.getValue()));
            measureValue.setValue(dCurrentTimeMillis - measureValue.getValue());
            measureValue.setFinish(true);
            this.measureValues.setValue(str, measureValue);
            if (this.metric.getMeasureSet().valid(this.measureValues)) {
                return true;
            }
        }
        super.commit(null);
        return false;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        super.fill(objArr);
        if (this.undonePeriod == null) {
            this.undonePeriod = new HashMap();
        }
        Metric metric = MetricRepo.getRepo().getMetric(this.module, this.monitorPoint);
        this.metric = metric;
        if (metric.getDimensionSet() != null) {
            this.dimensionValues = ii.a.f14043b.c(DimensionValueSet.class, new Object[0]);
            this.metric.getDimensionSet().setConstantValue(this.dimensionValues);
        }
        this.measureValues = ii.a.f14043b.c(MeasureValueSet.class, new Object[0]);
    }

    public DimensionValueSet getDimensionValues() {
        return this.dimensionValues;
    }

    public MeasureValueSet getMeasureValues() {
        return this.measureValues;
    }

    public boolean isExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List measures = this.metric.getMeasureSet().getMeasures();
        if (measures != null) {
            int size = measures.size();
            for (int i10 = 0; i10 < size; i10++) {
                Measure measure = (Measure) measures.get(i10);
                if (measure != null) {
                    double dDoubleValue = measure.getMax() != null ? measure.getMax().doubleValue() : DEFAULT_TIMEOUT.longValue();
                    MeasureValue measureValue = this.undonePeriod.get(measure.getName());
                    if (measureValue != null && !measureValue.isFinish() && jCurrentTimeMillis - measureValue.getValue() > dDoubleValue) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void start(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.undonePeriod.isEmpty()) {
            this.initTime = Long.valueOf(jCurrentTimeMillis);
        }
        this.undonePeriod.put(str, ii.a.f14043b.c(MeasureValue.class, Double.valueOf(jCurrentTimeMillis), Double.valueOf(jCurrentTimeMillis - this.initTime.longValue())));
        super.commit(null);
    }
}
