package com.facebook;

import android.content.Context;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.FlowCenter;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {
    public static final /* synthetic */ int b = 0;
    public static volatile hu1.f c;
    public final /* synthetic */ int a;

    public static void a(String str, HashMap map, HashMap map2) {
        su1.e eVar = c;
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = eVar.a;
        try {
            if (atomicBoolean.get()) {
                Double dValueOf = (Double) map.get("upstream");
                Double dValueOf2 = (Double) map.get("downstream");
                if (dValueOf == null) {
                    dValueOf = Double.valueOf(0.0d);
                }
                if (dValueOf2 == null) {
                    dValueOf2 = Double.valueOf(0.0d);
                }
                boolean z = FlowCenter.isMainProcess;
                Method method = FlowCenter.class.getMethod("getInstance", new Class[0]);
                Class cls = Long.TYPE;
                FlowCenter.class.getMethod("commitFlow", Context.class, String.class, Boolean.TYPE, String.class, cls, cls).invoke(method.invoke(FlowCenter.class, new Object[0]), su1.a.d, "arup", Boolean.FALSE, "arup", Long.valueOf(dValueOf.longValue()), Long.valueOf(dValueOf2.longValue()));
            }
        } catch (Throwable th) {
            if ((th instanceof ClassNotFoundException) || (th instanceof NoSuchMethodException)) {
                atomicBoolean.compareAndSet(true, false);
            } else {
                th.printStackTrace();
            }
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setMap(map2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            for (Map.Entry entry : map.entrySet()) {
                measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
            }
            AppMonitor.Stat.commit("ARUP", str, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "WVPerformanceConfig{jsErrorRatio='1.00', isOpenFSP=false, isOpenH5PP=true, isOpenUserPP=true, isOpenH5_2=true, fSPFilterAnimation='true', openHA=true, onlyBkpg=false, isFilterIllegalUrl=true, closeUCHA=false}";
            default:
                return super.toString();
        }
    }
}
