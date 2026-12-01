package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1.b f1113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1114b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f1115c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1117e;

    public static class a extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    public static class b extends s {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<ConstraintAttribute> f1118f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float[] f1119g;

        public b() {
            throw null;
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public final void b(float f10, int i10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            this.f1113a.d(f10, this.f1119g);
            this.f1118f.valueAt(0).g(view, this.f1119g);
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public final void d(int i10) {
            SparseArray<ConstraintAttribute> sparseArray = this.f1118f;
            int size = sparseArray.size();
            int iD = sparseArray.valueAt(0).d();
            double[] dArr = new double[size];
            this.f1119g = new float[iD];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iD);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                ConstraintAttribute constraintAttributeValueAt = sparseArray.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.c(this.f1119g);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f1119g;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f1113a = j1.b.a(i10, dArr, dArr2);
        }
    }

    public static class c extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class d extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
        }
    }

    public static class e extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    public static class f extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    public static class g extends s {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1120f;

        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
                return;
            }
            if (this.f1120f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f1120f = true;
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

    public static class h extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    public static class i extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    public static class j extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    public static class k extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    public static class l extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    public static class m extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    public static class n extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    public static class o extends s {
        @Override // androidx.constraintlayout.motion.widget.s
        public final void c(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public final float a(float f10) {
        return (float) this.f1113a.b(f10);
    }

    public void b(float f10, int i10) {
        int[] iArr = this.f1114b;
        if (iArr.length < this.f1116d + 1) {
            this.f1114b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f1115c;
            this.f1115c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f1114b;
        int i11 = this.f1116d;
        iArr2[i11] = i10;
        this.f1115c[i11] = f10;
        this.f1116d = i11 + 1;
    }

    public abstract void c(View view, float f10);

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    public void d(int i10) {
        int i11 = this.f1116d;
        if (i11 == 0) {
            return;
        }
        int[] iArr = this.f1114b;
        float[] fArr = this.f1115c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i11 - 1;
        iArr2[1] = 0;
        int i12 = 2;
        while (i12 > 0) {
            int i13 = i12 - 1;
            int i14 = iArr2[i13];
            int i15 = i12 - 2;
            int i16 = iArr2[i15];
            if (i14 < i16) {
                int i17 = iArr[i16];
                int i18 = i14;
                int i19 = i18;
                while (i18 < i16) {
                    int i20 = iArr[i18];
                    if (i20 <= i17) {
                        int i21 = iArr[i19];
                        iArr[i19] = i20;
                        iArr[i18] = i21;
                        float f10 = fArr[i19];
                        fArr[i19] = fArr[i18];
                        fArr[i18] = f10;
                        i19++;
                    }
                    i18++;
                }
                int i22 = iArr[i19];
                iArr[i19] = iArr[i16];
                iArr[i16] = i22;
                float f11 = fArr[i19];
                fArr[i19] = fArr[i16];
                fArr[i16] = f11;
                iArr2[i15] = i19 - 1;
                iArr2[i13] = i14;
                int i23 = i12 + 1;
                iArr2[i12] = i16;
                i12 += 2;
                iArr2[i23] = i19 + 1;
            } else {
                i12 = i15;
            }
        }
        int i24 = 1;
        for (int i25 = 1; i25 < this.f1116d; i25++) {
            int[] iArr3 = this.f1114b;
            if (iArr3[i25 - 1] != iArr3[i25]) {
                i24++;
            }
        }
        double[] dArr = new double[i24];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i24, 1);
        int i26 = 0;
        for (int i27 = 0; i27 < this.f1116d; i27++) {
            if (i27 > 0) {
                int[] iArr4 = this.f1114b;
                if (iArr4[i27] != iArr4[i27 - 1]) {
                    dArr[i26] = ((double) this.f1114b[i27]) * 0.01d;
                    dArr2[i26][0] = this.f1115c[i27];
                    i26++;
                }
            } else {
                dArr[i26] = ((double) this.f1114b[i27]) * 0.01d;
                dArr2[i26][0] = this.f1115c[i27];
                i26++;
            }
        }
        this.f1113a = j1.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f1117e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f1116d; i10++) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(string, "[");
            sbB.append(this.f1114b[i10]);
            sbB.append(" , ");
            sbB.append(decimalFormat.format(this.f1115c[i10]));
            sbB.append("] ");
            string = sbB.toString();
        }
        return string;
    }
}
