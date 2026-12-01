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
    public c f946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintAttribute f947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f949d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f950e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<o> f951f = new ArrayList<>();

    public static class a extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    public static class b extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f952g = new float[1];

        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            float fA = a(f10);
            float[] fArr = this.f952g;
            fArr[0] = fA;
            this.f947b.g(view, fArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j1.f f953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public j1.b f958f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double[] f959g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double[] f960h;
    }

    public static class d extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class e extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
        }
    }

    public static class f extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f961g;

        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
                return;
            }
            if (this.f961g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f961g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    public static class g extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.h$h, reason: collision with other inner class name */
    public static class C0009h extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    public static class i extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    public static class j extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    public static class k extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    public static class l extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    public static class m extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    public static class n extends h {
        @Override // androidx.constraintlayout.motion.widget.h
        public final void c(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f965d;

        public o(float f10, float f11, float f12, int i10) {
            this.f962a = i10;
            this.f963b = f12;
            this.f964c = f11;
            this.f965d = f10;
        }
    }

    public final float a(float f10) {
        c cVar = this.f946a;
        j1.b bVar = cVar.f958f;
        if (bVar != null) {
            bVar.c(f10, cVar.f959g);
        } else {
            double[] dArr = cVar.f959g;
            dArr[0] = cVar.f957e[0];
            dArr[1] = cVar.f954b[0];
        }
        return (float) ((cVar.f953a.d(f10) * cVar.f959g[1]) + cVar.f959g[0]);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0034. Please report as an issue. */
    public final float b(float f10) {
        double dB;
        double dSignum;
        double dB2;
        c cVar = this.f946a;
        j1.b bVar = cVar.f958f;
        double d10 = 0.0d;
        if (bVar != null) {
            double d11 = f10;
            bVar.f(d11, cVar.f960h);
            cVar.f958f.c(d11, cVar.f959g);
        } else {
            double[] dArr = cVar.f960h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d12 = f10;
        j1.f fVar = cVar.f953a;
        double d13 = fVar.d(d12);
        double dB3 = 2.0d;
        switch (fVar.f14133d) {
            case 1:
                break;
            case 2:
                dB = fVar.b(d12) * 4.0d;
                dSignum = Math.signum((((fVar.c(d12) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                d10 = dB * dSignum;
                break;
            case 3:
                dB2 = fVar.b(d12);
                d10 = dB2 * dB3;
                break;
            case 4:
                dB2 = -fVar.b(d12);
                d10 = dB2 * dB3;
                break;
            case 5:
                dB3 = fVar.b(d12) * (-6.283185307179586d);
                dB2 = Math.sin(fVar.c(d12) * 6.283185307179586d);
                d10 = dB2 * dB3;
                break;
            case 6:
                dB = fVar.b(d12) * 4.0d;
                dSignum = (((fVar.c(d12) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                d10 = dB * dSignum;
                break;
            default:
                dB = fVar.b(d12) * 6.283185307179586d;
                dSignum = Math.cos(fVar.c(d12) * 6.283185307179586d);
                d10 = dB * dSignum;
                break;
        }
        double[] dArr2 = cVar.f960h;
        return (float) ((d10 * cVar.f959g[1]) + (d13 * dArr2[1]) + dArr2[0]);
    }

    public abstract void c(View view, float f10);

    @TargetApi(19)
    public final void d() {
        int i10;
        ArrayList<o> arrayList = this.f951f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new androidx.constraintlayout.motion.widget.g());
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 2);
        int i11 = this.f949d;
        c cVar = new c();
        j1.f fVar = new j1.f();
        fVar.f14130a = new float[0];
        fVar.f14131b = new double[0];
        cVar.f953a = fVar;
        new HashMap();
        fVar.f14133d = i11;
        cVar.f954b = new float[size];
        cVar.f955c = new double[size];
        cVar.f956d = new float[size];
        cVar.f957e = new float[size];
        float[] fArr = new float[size];
        this.f946a = cVar;
        int i12 = 0;
        for (o oVar : arrayList) {
            float f10 = oVar.f965d;
            dArr[i12] = ((double) f10) * 0.01d;
            double[] dArr3 = dArr2[i12];
            float f11 = oVar.f963b;
            dArr3[0] = f11;
            float f12 = oVar.f964c;
            dArr3[1] = f12;
            c cVar2 = this.f946a;
            cVar2.f955c[i12] = ((double) oVar.f962a) / 100.0d;
            cVar2.f956d[i12] = f10;
            cVar2.f957e[i12] = f12;
            cVar2.f954b[i12] = f11;
            i12++;
        }
        c cVar3 = this.f946a;
        double[] dArr4 = cVar3.f955c;
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, dArr4.length, 2);
        float[] fArr2 = cVar3.f954b;
        cVar3.f959g = new double[fArr2.length + 1];
        cVar3.f960h = new double[fArr2.length + 1];
        double d10 = dArr4[0];
        float[] fArr3 = cVar3.f956d;
        j1.f fVar2 = cVar3.f953a;
        if (d10 > 0.0d) {
            fVar2.a(0.0d, fArr3[0]);
        }
        int length = dArr4.length - 1;
        if (dArr4[length] < 1.0d) {
            fVar2.a(1.0d, fArr3[length]);
        }
        for (int i13 = 0; i13 < dArr5.length; i13++) {
            dArr5[i13][0] = cVar3.f957e[i13];
            for (int i14 = 0; i14 < fArr2.length; i14++) {
                dArr5[i14][1] = fArr2[i14];
            }
            fVar2.a(dArr4[i13], fArr3[i13]);
        }
        double d11 = 0.0d;
        int i15 = 0;
        while (true) {
            float[] fArr4 = fVar2.f14130a;
            if (i15 >= fArr4.length) {
                break;
            }
            d11 += (double) fArr4[i15];
            i15++;
        }
        double d12 = 0.0d;
        int i16 = 1;
        while (true) {
            float[] fArr5 = fVar2.f14130a;
            if (i16 >= fArr5.length) {
                break;
            }
            int i17 = i16 - 1;
            float f13 = (fArr5[i17] + fArr5[i16]) / 2.0f;
            double[] dArr6 = fVar2.f14131b;
            d12 = ((dArr6[i16] - dArr6[i17]) * ((double) f13)) + d12;
            i16++;
        }
        int i18 = 0;
        while (true) {
            float[] fArr6 = fVar2.f14130a;
            if (i18 >= fArr6.length) {
                break;
            }
            int i19 = i18;
            fArr6[i19] = (float) (((double) fArr6[i18]) * (d11 / d12));
            i18 = i19 + 1;
        }
        fVar2.f14132c[0] = 0.0d;
        int i20 = 1;
        while (true) {
            float[] fArr7 = fVar2.f14130a;
            if (i20 >= fArr7.length) {
                break;
            }
            int i21 = i20 - 1;
            float f14 = (fArr7[i21] + fArr7[i20]) / 2.0f;
            double[] dArr7 = fVar2.f14131b;
            double d13 = dArr7[i20] - dArr7[i21];
            double[] dArr8 = fVar2.f14132c;
            dArr8[i20] = (d13 * ((double) f14)) + dArr8[i21];
            i20++;
        }
        if (dArr4.length > 1) {
            i10 = 0;
            cVar3.f958f = j1.b.a(0, dArr4, dArr5);
        } else {
            i10 = 0;
            cVar3.f958f = null;
        }
        j1.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f948c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (o oVar : this.f951f) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(string, "[");
            sbB.append(oVar.f962a);
            sbB.append(" , ");
            sbB.append(decimalFormat.format(oVar.f963b));
            sbB.append("] ");
            string = sbB.toString();
        }
        return string;
    }
}
