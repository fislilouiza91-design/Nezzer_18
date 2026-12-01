package androidx.constraintlayout.motion.widget;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q implements Comparable<q> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f1058o = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1.c f1059a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1066h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1060b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1067i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1068j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedHashMap<String, ConstraintAttribute> f1069k = new LinkedHashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1070l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double[] f1071m = new double[18];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f1072n = new double[18];

    public static boolean b(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public static void h(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (((f13 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
        fArr[1] = (((f15 * 1.0f) + f18) * f11) + ((1.0f - f11) * f18) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.b.a aVar) {
        this.f1059a = j1.c.c(aVar.f1539c.f1583c);
        androidx.constraintlayout.widget.b.c cVar = aVar.f1539c;
        this.f1068j = cVar.f1584d;
        this.f1067i = cVar.f1587g;
        this.f1060b = cVar.f1585e;
        float f10 = aVar.f1538b.f1592e;
        for (String str : aVar.f1542f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f1542f.get(str);
            if (constraintAttribute.f1430b != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f1069k.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull q qVar) {
        return Float.compare(this.f1062d, qVar.f1062d);
    }

    public final void d(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f1063e;
        float f11 = this.f1064f;
        float f12 = this.f1065g;
        float f13 = this.f1066h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        fArr[i10] = (f12 / 2.0f) + f10 + 0.0f;
        fArr[i10 + 1] = (f13 / 2.0f) + f11 + 0.0f;
    }
}
