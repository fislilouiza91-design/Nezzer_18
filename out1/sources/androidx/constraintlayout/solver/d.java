package androidx.constraintlayout.solver;

import android.taobao.windvane.extra.uc.v;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends androidx.constraintlayout.solver.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SolverVariable[] f1204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable[] f1205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f1207i;

    public class a implements Comparator<SolverVariable> {
        @Override // java.util.Comparator
        public final int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f1161b - solverVariable2.f1161b;
        }
    }

    public class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SolverVariable f1208a;

        public b() {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f1208a.f1161b - ((SolverVariable) obj).f1161b;
        }

        public final String toString() {
            String string = "[ ";
            if (this.f1208a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbA = m0.b.a(string);
                    sbA.append(this.f1208a.f1167h[i10]);
                    sbA.append(" ");
                    string = sbA.toString();
                }
            }
            StringBuilder sbB = v.b(string, "] ");
            sbB.append(this.f1208a);
            return sbB.toString();
        }
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.c.a
    public final SolverVariable a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f1206h; i11++) {
            SolverVariable[] solverVariableArr = this.f1204f;
            SolverVariable solverVariable = solverVariableArr[i11];
            if (!zArr[solverVariable.f1161b]) {
                b bVar = this.f1207i;
                bVar.f1208a = solverVariable;
                int i12 = 8;
                if (i10 != -1) {
                    SolverVariable solverVariable2 = solverVariableArr[i10];
                    while (i12 >= 0) {
                        float f10 = solverVariable2.f1167h[i12];
                        float f11 = bVar.f1208a.f1167h[i12];
                        if (f11 != f10) {
                            if (f11 >= f10) {
                                break;
                            }
                            i10 = i11;
                            break;
                            break;
                        }
                        i12--;
                    }
                } else {
                    while (i12 >= 0) {
                        float f12 = bVar.f1208a.f1167h[i12];
                        if (f12 > 0.0f) {
                            break;
                        }
                        if (f12 < 0.0f) {
                            i10 = i11;
                            break;
                        }
                        i12--;
                    }
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f1204f[i10];
    }

    @Override // androidx.constraintlayout.solver.b
    public final boolean e() {
        return this.f1206h == 0;
    }

    @Override // androidx.constraintlayout.solver.b
    public final void i(c cVar, androidx.constraintlayout.solver.b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f1182a;
        if (solverVariable == null) {
            return;
        }
        androidx.constraintlayout.solver.b.a aVar = bVar.f1185d;
        int currentSize = aVar.getCurrentSize();
        for (int i10 = 0; i10 < currentSize; i10++) {
            SolverVariable solverVariableA = aVar.a(i10);
            float fH = aVar.h(i10);
            b bVar2 = this.f1207i;
            bVar2.f1208a = solverVariableA;
            boolean z11 = solverVariableA.f1160a;
            float[] fArr = solverVariable.f1167h;
            if (z11) {
                boolean z12 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = bVar2.f1208a.f1167h;
                    float f10 = (fArr[i11] * fH) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar2.f1208a.f1167h[i11] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    d.this.k(bVar2.f1208a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * fH;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar2.f1208a.f1167h[i12] = f12;
                    } else {
                        bVar2.f1208a.f1167h[i12] = 0.0f;
                    }
                }
                j(solverVariableA);
            }
            this.f1183b = (bVar.f1183b * fH) + this.f1183b;
        }
        k(solverVariable);
    }

    public final void j(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f1206h + 1;
        SolverVariable[] solverVariableArr = this.f1204f;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f1204f = solverVariableArr2;
            this.f1205g = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f1204f;
        int i12 = this.f1206h;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f1206h = i13;
        if (i13 > 1 && solverVariableArr3[i12].f1161b > solverVariable.f1161b) {
            int i14 = 0;
            while (true) {
                i10 = this.f1206h;
                if (i14 >= i10) {
                    break;
                }
                this.f1205g[i14] = this.f1204f[i14];
                i14++;
            }
            Arrays.sort(this.f1205g, 0, i10, new a());
            for (int i15 = 0; i15 < this.f1206h; i15++) {
                this.f1204f[i15] = this.f1205g[i15];
            }
        }
        solverVariable.f1160a = true;
        solverVariable.a(this);
    }

    public final void k(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f1206h) {
            if (this.f1204f[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f1206h;
                    if (i10 >= i11 - 1) {
                        this.f1206h = i11 - 1;
                        solverVariable.f1160a = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f1204f;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b
    public final String toString() {
        String str = " goal -> (" + this.f1183b + ") : ";
        for (int i10 = 0; i10 < this.f1206h; i10++) {
            SolverVariable solverVariable = this.f1204f[i10];
            b bVar = this.f1207i;
            bVar.f1208a = solverVariable;
            str = str + bVar + " ";
        }
        return str;
    }
}
