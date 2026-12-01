package com.aliexpress.android.home.base.ui.widget.badgeview;

import android.graphics.PointF;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(PointF pointF, float f12, Double d12, List<PointF> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469440334")) {
            iSurgeon.surgeon$dispatch("469440334", new Object[]{pointF, Float.valueOf(f12), d12, list});
            return;
        }
        double dAtan = (float) Math.atan(d12.doubleValue());
        double d13 = f12;
        float fCos = (float) (Math.cos(dAtan) * d13);
        float fSin = (float) (Math.sin(dAtan) * d13);
        list.add(new PointF(pointF.x + fCos, pointF.y + fSin));
        list.add(new PointF(pointF.x - fCos, pointF.y - fSin));
    }

    public static float b(PointF pointF, PointF pointF2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "132177385") ? ((Float) iSurgeon.surgeon$dispatch("132177385", new Object[]{pointF, pointF2})).floatValue() : (float) Math.sqrt(Math.pow(pointF.y - pointF2.y, 2.0d) + Math.pow(pointF.x - pointF2.x, 2.0d));
    }

    public static int c(PointF pointF, PointF pointF2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890936445")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-890936445", new Object[]{pointF, pointF2})).intValue();
        }
        float f12 = pointF.x;
        float f13 = pointF2.x;
        if (f12 > f13) {
            float f14 = pointF.y;
            float f15 = pointF2.y;
            if (f14 > f15) {
                return 4;
            }
            return f14 < f15 ? 1 : -1;
        }
        if (f12 >= f13) {
            return -1;
        }
        float f16 = pointF.y;
        float f17 = pointF2.y;
        if (f16 > f17) {
            return 3;
        }
        return f16 < f17 ? 2 : -1;
    }

    public static double d(int i12, double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229971537")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1229971537", new Object[]{Double.valueOf(d12), Integer.valueOf(i12)})).doubleValue();
        }
        if (d12 < 0.0d) {
            d12 += 1.5707963267948966d;
        }
        return (((double) (i12 - 1)) * 1.5707963267948966d) + d12;
    }

    public static double e(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "374529921") ? ((Double) iSurgeon.surgeon$dispatch("374529921", new Object[]{Double.valueOf(d12)})).doubleValue() : (d12 / 6.283185307179586d) * 360.0d;
    }
}
