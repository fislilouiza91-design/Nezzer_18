package com.aidc.immortal;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s.a f6284a;

    public r(s.a aVar) {
        this.f6284a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11 = s.f6285a;
        synchronized (s.a.class) {
            if (s.a.f6286f) {
                z10 = true;
            } else {
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("process");
                    dimensionSetCreate.addDimension("deviceLevel");
                    dimensionSetCreate.addDimension("state");
                    dimensionSetCreate.addDimension("switch");
                    dimensionSetCreate.addDimension("syncSwitch");
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure("liveTime");
                    AppMonitor.register(BaseMonitor.MODULE, "processStat", measureSetCreate, dimensionSetCreate, true);
                    s.a.f6286f = true;
                } catch (Exception e10) {
                    KLog.d("StatMonitor", "[ProcessStat][register]fail.", e10, new Object[0]);
                }
                z10 = s.a.f6286f;
            }
        }
        if (z10) {
            KLog.c("StatMonitor", "[commit]", null, "ProcessStat", this.f6284a.toString());
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setValue("process", "channel");
                dimensionValueSetCreate.setValue("deviceLevel", String.valueOf(this.f6284a.f6287a));
                dimensionValueSetCreate.setValue("state", this.f6284a.f6289c);
                dimensionValueSetCreate.setValue("switch", String.valueOf(this.f6284a.f6290d));
                dimensionValueSetCreate.setValue("syncSwitch", String.valueOf(this.f6284a.f6291e));
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                measureValueSetCreate.setValue("liveTime", this.f6284a.f6288b);
                AppMonitor.Stat.commit(BaseMonitor.MODULE, "processStat", dimensionValueSetCreate, measureValueSetCreate);
            } catch (Exception e11) {
                KLog.d("StatMonitor", "[ProcessStat][commit]fail.", e11, new Object[0]);
            }
        }
    }
}
