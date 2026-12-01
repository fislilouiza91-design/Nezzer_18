package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintAttribute f1475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1477d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1478e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<o> f1479f = new ArrayList<>();

    public static class a extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setAlpha(a(f12));
        }
    }

    public static class b extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f1480g = new float[1];

        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            float fA = a(f12);
            float[] fArr = this.f1480g;
            fArr[0] = fA;
            this.f1475b.g(view, fArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j1.f f1481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f1482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f1483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f1484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f1485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public j1.b f1486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double[] f1487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double[] f1488h;
    }

    public static class d extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setElevation(a(f12));
        }
    }

    public static class e extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
        }
    }

    public static class f extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1489g;

        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f12));
                return;
            }
            if (this.f1489g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f1489g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f12)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    public static class g extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setRotation(a(f12));
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.h$h, reason: collision with other inner class name */
    public static class C0020h extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setRotationX(a(f12));
        }
    }

    public static class i extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setRotationY(a(f12));
        }
    }

    public static class j extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setScaleX(a(f12));
        }
    }

    public static class k extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setScaleY(a(f12));
        }
    }

    public static class l extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setTranslationX(a(f12));
        }
    }

    public static class m extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setTranslationY(a(f12));
        }
    }

    public static class n extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f12) {
            view.setTranslationZ(a(f12));
        }
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f1491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f1492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f1493d;

        public o(float f12, float f13, float f14, int i12) {
            this.f1490a = i12;
            this.f1491b = f14;
            this.f1492c = f13;
            this.f1493d = f12;
        }
    }

    public final float a(float f12) {
        c cVar = this.f1474a;
        j1.b bVar = cVar.f1486f;
        if (bVar != null) {
            bVar.c(f12, cVar.f1487g);
        } else {
            double[] dArr = cVar.f1487g;
            dArr[0] = cVar.f1485e[0];
            dArr[1] = cVar.f1482b[0];
        }
        return (float) ((cVar.f1481a.d(f12) * cVar.f1487g[1]) + cVar.f1487g[0]);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0034. Please report as an issue. */
    public final float b(float f12) {
        double dB;
        double dSignum;
        double dB2;
        c cVar = this.f1474a;
        j1.b bVar = cVar.f1486f;
        double d12 = 0.0d;
        if (bVar != null) {
            double d13 = f12;
            bVar.f(d13, cVar.f1488h);
            cVar.f1486f.c(d13, cVar.f1487g);
        } else {
            double[] dArr = cVar.f1488h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d14 = f12;
        j1.f fVar = cVar.f1481a;
        double d15 = fVar.d(d14);
        double dB3 = 2.0d;
        switch (fVar.f56849d) {
            case 1:
                break;
            case 2:
                dB = fVar.b(d14) * 4.0d;
                dSignum = Math.signum((((fVar.c(d14) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                d12 = dB * dSignum;
                break;
            case 3:
                dB2 = fVar.b(d14);
                d12 = dB2 * dB3;
                break;
            case 4:
                dB2 = -fVar.b(d14);
                d12 = dB2 * dB3;
                break;
            case 5:
                dB3 = fVar.b(d14) * (-6.283185307179586d);
                dB2 = Math.sin(fVar.c(d14) * 6.283185307179586d);
                d12 = dB2 * dB3;
                break;
            case 6:
                dB = fVar.b(d14) * 4.0d;
                dSignum = (((fVar.c(d14) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                d12 = dB * dSignum;
                break;
            default:
                dB = fVar.b(d14) * 6.283185307179586d;
                dSignum = Math.cos(fVar.c(d14) * 6.283185307179586d);
                d12 = dB * dSignum;
                break;
        }
        double[] dArr2 = cVar.f1488h;
        return (float) ((d12 * cVar.f1487g[1]) + (d15 * dArr2[1]) + dArr2[0]);
    }

    public abstract void c(View view, float f12);

    @TargetApi(19)
    public final void d() {
        int i12;
        ArrayList<o> arrayList = this.f1479f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new androidx.constraintlayout.motion.widget.g());
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 2);
        int i13 = this.f1477d;
        c cVar = new c();
        j1.f fVar = new j1.f();
        fVar.f56846a = new float[0];
        fVar.f56847b = new double[0];
        cVar.f1481a = fVar;
        new HashMap();
        fVar.f56849d = i13;
        cVar.f1482b = new float[size];
        cVar.f1483c = new double[size];
        cVar.f1484d = new float[size];
        cVar.f1485e = new float[size];
        float[] fArr = new float[size];
        this.f1474a = cVar;
        int i14 = 0;
        for (o oVar : arrayList) {
            float f12 = oVar.f1493d;
            dArr[i14] = ((double) f12) * 0.01d;
            double[] dArr3 = dArr2[i14];
            float f13 = oVar.f1491b;
            dArr3[0] = f13;
            float f14 = oVar.f1492c;
            dArr3[1] = f14;
            c cVar2 = this.f1474a;
            cVar2.f1483c[i14] = ((double) oVar.f1490a) / 100.0d;
            cVar2.f1484d[i14] = f12;
            cVar2.f1485e[i14] = f14;
            cVar2.f1482b[i14] = f13;
            i14++;
        }
        c cVar3 = this.f1474a;
        double[] dArr4 = cVar3.f1483c;
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, dArr4.length, 2);
        float[] fArr2 = cVar3.f1482b;
        cVar3.f1487g = new double[fArr2.length + 1];
        cVar3.f1488h = new double[fArr2.length + 1];
        double d12 = dArr4[0];
        float[] fArr3 = cVar3.f1484d;
        j1.f fVar2 = cVar3.f1481a;
        if (d12 > 0.0d) {
            fVar2.a(0.0d, fArr3[0]);
        }
        int length = dArr4.length - 1;
        if (dArr4[length] < 1.0d) {
            fVar2.a(1.0d, fArr3[length]);
        }
        for (int i15 = 0; i15 < dArr5.length; i15++) {
            dArr5[i15][0] = cVar3.f1485e[i15];
            for (int i16 = 0; i16 < fArr2.length; i16++) {
                dArr5[i16][1] = fArr2[i16];
            }
            fVar2.a(dArr4[i15], fArr3[i15]);
        }
        double d13 = 0.0d;
        int i17 = 0;
        while (true) {
            float[] fArr4 = fVar2.f56846a;
            if (i17 >= fArr4.length) {
                break;
            }
            d13 += (double) fArr4[i17];
            i17++;
        }
        double d14 = 0.0d;
        int i18 = 1;
        while (true) {
            float[] fArr5 = fVar2.f56846a;
            if (i18 >= fArr5.length) {
                break;
            }
            int i19 = i18 - 1;
            float f15 = (fArr5[i19] + fArr5[i18]) / 2.0f;
            double[] dArr6 = fVar2.f56847b;
            d14 = ((dArr6[i18] - dArr6[i19]) * ((double) f15)) + d14;
            i18++;
        }
        int i22 = 0;
        while (true) {
            float[] fArr6 = fVar2.f56846a;
            if (i22 >= fArr6.length) {
                break;
            }
            int i23 = i22;
            fArr6[i23] = (float) (((double) fArr6[i22]) * (d13 / d14));
            i22 = i23 + 1;
        }
        fVar2.f56848c[0] = 0.0d;
        int i24 = 1;
        while (true) {
            float[] fArr7 = fVar2.f56846a;
            if (i24 >= fArr7.length) {
                break;
            }
            int i25 = i24 - 1;
            float f16 = (fArr7[i25] + fArr7[i24]) / 2.0f;
            double[] dArr7 = fVar2.f56847b;
            double d15 = dArr7[i24] - dArr7[i25];
            double[] dArr8 = fVar2.f56848c;
            dArr8[i24] = (d15 * ((double) f16)) + dArr8[i25];
            i24++;
        }
        if (dArr4.length > 1) {
            i12 = 0;
            cVar3.f1486f = j1.b.a(0, dArr4, dArr5);
        } else {
            i12 = 0;
            cVar3.f1486f = null;
        }
        j1.b.a(i12, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f1476c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (o oVar : this.f1479f) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(string, "[");
            sbB.append(oVar.f1490a);
            sbB.append(" , ");
            sbB.append(decimalFormat.format(oVar.f1491b));
            sbB.append("] ");
            string = sbB.toString();
        }
        return string;
    }
}
