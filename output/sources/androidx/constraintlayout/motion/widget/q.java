package androidx.constraintlayout.motion.widget;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q implements Comparable<q> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f1586o = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1.c f1587a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1594h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1588b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1595i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1596j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedHashMap<String, ConstraintAttribute> f1597k = new LinkedHashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1598l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double[] f1599m = new double[18];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f1600n = new double[18];

    public static boolean b(float f12, float f13) {
        if (Float.isNaN(f12) || Float.isNaN(f13)) {
            return Float.isNaN(f12) != Float.isNaN(f13);
        }
        return Math.abs(f12 - f13) > 1.0E-6f;
    }

    public static void h(float f12, float f13, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f18 = (float) dArr[i12];
            double d12 = dArr2[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                f14 = f18;
            } else if (i13 == 2) {
                f16 = f18;
            } else if (i13 == 3) {
                f15 = f18;
            } else if (i13 == 4) {
                f17 = f18;
            }
        }
        float f19 = f14 - ((0.0f * f15) / 2.0f);
        float f22 = f16 - ((0.0f * f17) / 2.0f);
        fArr[0] = (((f15 * 1.0f) + f19) * f12) + ((1.0f - f12) * f19) + 0.0f;
        fArr[1] = (((f17 * 1.0f) + f22) * f13) + ((1.0f - f13) * f22) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.b.a aVar) {
        this.f1587a = j1.c.c(aVar.f2067c.f2111c);
        androidx.constraintlayout.widget.b.c cVar = aVar.f2067c;
        this.f1596j = cVar.f2112d;
        this.f1595i = cVar.f2115g;
        this.f1588b = cVar.f2113e;
        float f12 = aVar.f2066b.f2120e;
        for (String str : aVar.f2070f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f2070f.get(str);
            if (constraintAttribute.f1958b != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f1597k.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull q qVar) {
        return Float.compare(this.f1590d, qVar.f1590d);
    }

    public final void d(int[] iArr, double[] dArr, float[] fArr, int i12) {
        float f12 = this.f1591e;
        float f13 = this.f1592f;
        float f14 = this.f1593g;
        float f15 = this.f1594h;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            float f16 = (float) dArr[i13];
            int i14 = iArr[i13];
            if (i14 == 1) {
                f12 = f16;
            } else if (i14 == 2) {
                f13 = f16;
            } else if (i14 == 3) {
                f14 = f16;
            } else if (i14 == 4) {
                f15 = f16;
            }
        }
        fArr[i12] = (f14 / 2.0f) + f12 + 0.0f;
        fArr[i12 + 1] = (f15 / 2.0f) + f13 + 0.0f;
    }
}
