package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SolverVariable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1688a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1692e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Type f1696i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1689b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1690c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1691d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1693f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1694g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f1695h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f1697j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1698k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1699l = 0;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type) {
        this.f1696i = type;
    }

    public final void a(b bVar) {
        int i12 = 0;
        while (true) {
            int i13 = this.f1698k;
            if (i12 >= i13) {
                b[] bVarArr = this.f1697j;
                if (i13 >= bVarArr.length) {
                    this.f1697j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f1697j;
                int i14 = this.f1698k;
                bVarArr2[i14] = bVar;
                this.f1698k = i14 + 1;
                return;
            }
            if (this.f1697j[i12] == bVar) {
                return;
            } else {
                i12++;
            }
        }
    }

    public final void b(b bVar) {
        int i12 = this.f1698k;
        int i13 = 0;
        while (i13 < i12) {
            if (this.f1697j[i13] == bVar) {
                while (i13 < i12 - 1) {
                    b[] bVarArr = this.f1697j;
                    int i14 = i13 + 1;
                    bVarArr[i13] = bVarArr[i14];
                    i13 = i14;
                }
                this.f1698k--;
                return;
            }
            i13++;
        }
    }

    public final void c() {
        this.f1696i = Type.UNKNOWN;
        this.f1691d = 0;
        this.f1689b = -1;
        this.f1690c = -1;
        this.f1692e = 0.0f;
        this.f1693f = false;
        int i12 = this.f1698k;
        for (int i13 = 0; i13 < i12; i13++) {
            this.f1697j[i13] = null;
        }
        this.f1698k = 0;
        this.f1699l = 0;
        this.f1688a = false;
        Arrays.fill(this.f1695h, 0.0f);
    }

    public final void d(c cVar, float f12) {
        this.f1692e = f12;
        this.f1693f = true;
        int i12 = this.f1698k;
        this.f1690c = -1;
        for (int i13 = 0; i13 < i12; i13++) {
            this.f1697j[i13].h(cVar, this, false);
        }
        this.f1698k = 0;
    }

    public final void e(c cVar, b bVar) {
        int i12 = this.f1698k;
        for (int i13 = 0; i13 < i12; i13++) {
            this.f1697j[i13].i(cVar, bVar, false);
        }
        this.f1698k = 0;
    }

    public final String toString() {
        return "" + this.f1689b;
    }
}
