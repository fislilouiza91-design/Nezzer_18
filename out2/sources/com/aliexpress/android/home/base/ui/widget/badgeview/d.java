package com.aliexpress.android.home.base.ui.widget.badgeview;

import android.graphics.PointF;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(PointF pointF, float f, Double d, List<PointF> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469440334")) {
            iSurgeon.surgeon$dispatch("469440334", new Object[]{pointF, Float.valueOf(f), d, list});
            return;
        }
        double dAtan = (float) Math.atan(d.doubleValue());
        double d2 = f;
        float fCos = (float) (Math.cos(dAtan) * d2);
        float fSin = (float) (Math.sin(dAtan) * d2);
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
        float f = pointF.x;
        float f2 = pointF2.x;
        if (f > f2) {
            float f3 = pointF.y;
            float f4 = pointF2.y;
            if (f3 > f4) {
                return 4;
            }
            return f3 < f4 ? 1 : -1;
        }
        if (f >= f2) {
            return -1;
        }
        float f5 = pointF.y;
        float f6 = pointF2.y;
        if (f5 > f6) {
            return 3;
        }
        return f5 < f6 ? 2 : -1;
    }

    public static double d(int i, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229971537")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1229971537", new Object[]{Double.valueOf(d), Integer.valueOf(i)})).doubleValue();
        }
        if (d < 0.0d) {
            d += 1.5707963267948966d;
        }
        return (((double) (i - 1)) * 1.5707963267948966d) + d;
    }

    public static double e(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "374529921") ? ((Double) iSurgeon.surgeon$dispatch("374529921", new Object[]{Double.valueOf(d)})).doubleValue() : (d / 6.283185307179586d) * 360.0d;
    }
}
