package androidx.constraintlayout.solver;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SolverVariable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1160a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1164e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Type f1168i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1161b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1162c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1163d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1165f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1166g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f1167h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f1169j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1170k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1171l = 0;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type) {
        this.f1168i = type;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f1170k;
            if (i10 >= i11) {
                b[] bVarArr = this.f1169j;
                if (i11 >= bVarArr.length) {
                    this.f1169j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f1169j;
                int i12 = this.f1170k;
                bVarArr2[i12] = bVar;
                this.f1170k = i12 + 1;
                return;
            }
            if (this.f1169j[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void b(b bVar) {
        int i10 = this.f1170k;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f1169j[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f1169j;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f1170k--;
                return;
            }
            i11++;
        }
    }

    public final void c() {
        this.f1168i = Type.UNKNOWN;
        this.f1163d = 0;
        this.f1161b = -1;
        this.f1162c = -1;
        this.f1164e = 0.0f;
        this.f1165f = false;
        int i10 = this.f1170k;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1169j[i11] = null;
        }
        this.f1170k = 0;
        this.f1171l = 0;
        this.f1160a = false;
        Arrays.fill(this.f1167h, 0.0f);
    }

    public final void d(c cVar, float f10) {
        this.f1164e = f10;
        this.f1165f = true;
        int i10 = this.f1170k;
        this.f1162c = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1169j[i11].h(cVar, this, false);
        }
        this.f1170k = 0;
    }

    public final void e(c cVar, b bVar) {
        int i10 = this.f1170k;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1169j[i11].i(cVar, bVar, false);
        }
        this.f1170k = 0;
    }

    public final String toString() {
        return CodeInputView.EMPTY_TEXT + this.f1161b;
    }
}
