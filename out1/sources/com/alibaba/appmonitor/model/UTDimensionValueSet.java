package com.alibaba.appmonitor.model;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import ii.a;
import java.util.Map;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class UTDimensionValueSet extends DimensionValueSet {
    public static UTDimensionValueSet create(Map<String, String> map) {
        return (UTDimensionValueSet) a.f14043b.c(UTDimensionValueSet.class, map);
    }

    public void clean() {
        super.clean();
    }

    public void fill(Object... objArr) {
        super.fill(objArr);
    }

    public Integer getEventId() {
        String str;
        Map map = ((DimensionValueSet) this).map;
        int i10 = 0;
        if (map != null && (str = (String) map.get(LogField.EVENTID.toString())) != null) {
            try {
                if (!m.d(str)) {
                    i10 = Integer.parseInt(str);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return Integer.valueOf(i10);
    }
}
