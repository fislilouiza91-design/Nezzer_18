package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1.b f1121a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1126f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1129i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1122b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1123c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[][] f1124d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1127g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1128h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1130j = Float.NaN;

    public static class a extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setAlpha(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class b extends t {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f1131k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public SparseArray<ConstraintAttribute> f1132l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public SparseArray<float[]> f1133m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float[] f1134n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float[] f1135o;

        public b() {
            throw null;
        }

        @Override // androidx.constraintlayout.motion.widget.t
        public final void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            this.f1121a.d(f10, this.f1134n);
            float[] fArr = this.f1134n;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f1129i;
            if (Float.isNaN(this.f1130j)) {
                float fA = eVar.a(view, this.f1131k);
                this.f1130j = fA;
                if (Float.isNaN(fA)) {
                    this.f1130j = 0.0f;
                }
            }
            float f13 = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.f1130j)) % 1.0d);
            this.f1130j = f13;
            this.f1129i = j10;
            float fA2 = a(f13);
            this.f1128h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f1135o;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f1128h;
                float f14 = this.f1134n[i10];
                this.f1128h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA2) + f12;
                i10++;
            }
            this.f1132l.valueAt(0).g(view, this.f1135o);
            if (f11 != 0.0f) {
                this.f1128h = true;
            }
            return this.f1128h;
        }

        @Override // androidx.constraintlayout.motion.widget.t
        public final void e(int i10) {
            SparseArray<ConstraintAttribute> sparseArray = this.f1132l;
            int size = sparseArray.size();
            int iD = sparseArray.valueAt(0).d();
            double[] dArr = new double[size];
            int i11 = iD + 2;
            this.f1134n = new float[i11];
            this.f1135o = new float[iD];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = sparseArray.keyAt(i12);
                ConstraintAttribute constraintAttributeValueAt = sparseArray.valueAt(i12);
                float[] fArrValueAt = this.f1133m.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.c(this.f1134n);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f1134n;
                    if (i13 < fArr.length) {
                        dArr2[i12][i13] = fArr[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iD] = fArrValueAt[0];
                dArr3[iD + 1] = fArrValueAt[1];
            }
            this.f1121a = j1.b.a(i10, dArr, dArr2);
        }
    }

    public static class c extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setElevation(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class d extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            return this.f1128h;
        }
    }

    public static class e extends t {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1136k;

        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            Method method;
            e eVar2;
            if (view instanceof MotionLayout) {
                float fB = b(f10, j10, view, eVar);
                eVar2 = this;
                ((MotionLayout) view).setProgress(fB);
            } else {
                if (this.f1136k) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f1136k = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        float fB2 = b(f10, j10, view, eVar);
                        eVar2 = this;
                        try {
                            method.invoke(view, Float.valueOf(fB2));
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        eVar2 = this;
                    }
                } else {
                    eVar2 = this;
                }
            }
            return eVar2.f1128h;
        }
    }

    public static class f extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setRotation(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class g extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setRotationX(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class h extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setRotationY(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class i extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setScaleX(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class j extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setScaleY(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class k extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setTranslationX(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class l extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setTranslationY(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public static class m extends t {
        @Override // androidx.constraintlayout.motion.widget.t
        public final boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
            view.setTranslationZ(b(f10, j10, view, eVar));
            return this.f1128h;
        }
    }

    public final float a(float f10) {
        float fAbs;
        switch (this.f1122b) {
            case 1:
                return Math.signum(f10 * 6.2831855f);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * 6.2831855f);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * 6.2831855f);
        }
        return 1.0f - fAbs;
    }

    public final float b(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar) {
        float[] fArr = this.f1127g;
        this.f1121a.d(f10, fArr);
        boolean z10 = true;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f1128h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f1130j)) {
            float fA = eVar.a(view, this.f1126f);
            this.f1130j = fA;
            if (Float.isNaN(fA)) {
                this.f1130j = 0.0f;
            }
        }
        float f12 = (float) (((((j10 - this.f1129i) * 1.0E-9d) * ((double) f11)) + ((double) this.f1130j)) % 1.0d);
        this.f1130j = f12;
        String str = this.f1126f;
        HashMap map = (HashMap) eVar.f927a;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f12;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f12});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f12});
            map.put(view, map3);
        }
        this.f1129i = j10;
        float f13 = fArr[0];
        float fA2 = (a(this.f1130j) * f13) + fArr[2];
        if (f13 == 0.0f && f11 == 0.0f) {
            z10 = false;
        }
        this.f1128h = z10;
        return fA2;
    }

    public void c(int i10, float f10, float f11, int i11, float f12) {
        int i12 = this.f1125e;
        this.f1123c[i12] = i10;
        float[] fArr = this.f1124d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f1122b = Math.max(this.f1122b, i11);
        this.f1125e++;
    }

    public abstract boolean d(float f10, long j10, View view, androidx.constraintlayout.motion.widget.e eVar);

    public void e(int i10) {
        float[][] fArr;
        int i11 = this.f1125e;
        if (i11 == 0) {
            return;
        }
        int[] iArr = this.f1123c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i11 - 1;
        iArr2[1] = 0;
        int i12 = 2;
        while (true) {
            fArr = this.f1124d;
            if (i12 <= 0) {
                break;
            }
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
                        float[] fArr2 = fArr[i19];
                        fArr[i19] = fArr[i18];
                        fArr[i18] = fArr2;
                        i19++;
                    }
                    i18++;
                }
                int i22 = iArr[i19];
                iArr[i19] = iArr[i16];
                iArr[i16] = i22;
                float[] fArr3 = fArr[i19];
                fArr[i19] = fArr[i16];
                fArr[i16] = fArr3;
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
        int i24 = 0;
        for (int i25 = 1; i25 < iArr.length; i25++) {
            if (iArr[i25] != iArr[i25 - 1]) {
                i24++;
            }
        }
        if (i24 == 0) {
            i24 = 1;
        }
        double[] dArr = new double[i24];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i24, 3);
        int i26 = 0;
        for (int i27 = 0; i27 < this.f1125e; i27++) {
            if (i27 <= 0 || iArr[i27] != iArr[i27 - 1]) {
                dArr[i26] = ((double) iArr[i27]) * 0.01d;
                double[] dArr3 = dArr2[i26];
                float[] fArr4 = fArr[i27];
                dArr3[0] = fArr4[0];
                dArr3[1] = fArr4[1];
                dArr3[2] = fArr4[2];
                i26++;
            }
        }
        this.f1121a = j1.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f1126f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f1125e; i10++) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(string, "[");
            sbB.append(this.f1123c[i10]);
            sbB.append(" , ");
            sbB.append(decimalFormat.format(this.f1124d[i10]));
            sbB.append("] ");
            string = sbB.toString();
        }
        return string;
    }
}
