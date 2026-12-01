package com.alibaba.appmonitor.offline;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("stat_temp")
public class TempStat extends TempEvent {

    @Column("dimension_values")
    private String dimension_values;

    @Column("measure_values")
    private String measure_values;

    public TempStat() {
    }

    public DimensionValueSet getDimensionValue() {
        if (TextUtils.isEmpty(this.dimension_values)) {
            return null;
        }
        return (DimensionValueSet) JSON.parseObject(this.dimension_values, DimensionValueSet.class);
    }

    public MeasureValueSet getMeasureVauleSet() {
        if (TextUtils.isEmpty(this.measure_values)) {
            return null;
        }
        return (MeasureValueSet) JSON.parseObject(this.measure_values, MeasureValueSet.class);
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TempStat{module='");
        sb2.append(this.module);
        sb2.append("'monitorPoint='");
        sb2.append(this.monitorPoint);
        sb2.append("'dimension_values='");
        sb2.append(this.dimension_values);
        sb2.append("', measure_values='");
        return a0.b(sb2, this.measure_values, "'}");
    }

    public TempStat(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet, String str3, String str4) {
        super(str, str2, str3, str4);
        this.dimension_values = JSON.toJSONString(dimensionValueSet);
        this.measure_values = JSON.toJSONString(measureValueSet);
    }
}
