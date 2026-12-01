package com.facebook;

import android.content.Context;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.FlowCenter;
import com.taobao.tao.log.TLogConstant;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f42928b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile hu1.f f42929c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42930a;

    public static void a(String str, HashMap map, HashMap map2) {
        hu1.f fVar = f42929c;
        if (fVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = ((su1.e) fVar).f68538a;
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
                boolean z12 = FlowCenter.isMainProcess;
                Method method = FlowCenter.class.getMethod("getInstance", new Class[0]);
                Class cls = Long.TYPE;
                FlowCenter.class.getMethod("commitFlow", Context.class, String.class, Boolean.TYPE, String.class, cls, cls).invoke(method.invoke(FlowCenter.class, new Object[0]), su1.a.f68529d, TLogConstant.TOKEN_TYPE_ARUP, Boolean.FALSE, TLogConstant.TOKEN_TYPE_ARUP, Long.valueOf(dValueOf.longValue()), Long.valueOf(dValueOf2.longValue()));
            }
        } catch (Throwable th2) {
            if ((th2 instanceof ClassNotFoundException) || (th2 instanceof NoSuchMethodException)) {
                atomicBoolean.compareAndSet(true, false);
            } else {
                th2.printStackTrace();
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
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public String toString() {
        switch (this.f42930a) {
            case 3:
                return "WVPerformanceConfig{jsErrorRatio='1.00', isOpenFSP=false, isOpenH5PP=true, isOpenUserPP=true, isOpenH5_2=true, fSPFilterAnimation='true', openHA=true, onlyBkpg=false, isFilterIllegalUrl=true, closeUCHA=false}";
            default:
                return super.toString();
        }
    }
}
