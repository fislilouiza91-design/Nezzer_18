package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.a f1702c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1700a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1703d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1704e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1705f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f1706g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1707h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1708i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1709j = false;

    public a(b bVar, k1.a aVar) {
        this.f1701b = bVar;
        this.f1702c = aVar;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable a(int i12) {
        int i13 = this.f1707h;
        for (int i14 = 0; i13 != -1 && i14 < this.f1700a; i14++) {
            if (i14 == i12) {
                return this.f1702c.f57408c[this.f1704e[i13]];
            }
            i13 = this.f1705f[i13];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void b() {
        int i12 = this.f1707h;
        for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
            float[] fArr = this.f1706g;
            fArr[i12] = fArr[i12] * (-1.0f);
            i12 = this.f1705f[i12];
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c(SolverVariable solverVariable, float f12, boolean z12) {
        if (f12 <= -0.001f || f12 >= 0.001f) {
            int i12 = this.f1707h;
            b bVar = this.f1701b;
            if (i12 == -1) {
                this.f1707h = 0;
                this.f1706g[0] = f12;
                this.f1704e[0] = solverVariable.f1689b;
                this.f1705f[0] = -1;
                solverVariable.f1699l++;
                solverVariable.a(bVar);
                this.f1700a++;
                if (this.f1709j) {
                    return;
                }
                int i13 = this.f1708i + 1;
                this.f1708i = i13;
                int[] iArr = this.f1704e;
                if (i13 >= iArr.length) {
                    this.f1709j = true;
                    this.f1708i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i14 = -1;
            for (int i15 = 0; i12 != -1 && i15 < this.f1700a; i15++) {
                int i16 = this.f1704e[i12];
                int i17 = solverVariable.f1689b;
                if (i16 == i17) {
                    float[] fArr = this.f1706g;
                    float f13 = fArr[i12] + f12;
                    if (f13 > -0.001f && f13 < 0.001f) {
                        f13 = 0.0f;
                    }
                    fArr[i12] = f13;
                    if (f13 == 0.0f) {
                        if (i12 == this.f1707h) {
                            this.f1707h = this.f1705f[i12];
                        } else {
                            int[] iArr2 = this.f1705f;
                            iArr2[i14] = iArr2[i12];
                        }
                        if (z12) {
                            solverVariable.b(bVar);
                        }
                        if (this.f1709j) {
                            this.f1708i = i12;
                        }
                        solverVariable.f1699l--;
                        this.f1700a--;
                        return;
                    }
                    return;
                }
                if (i16 < i17) {
                    i14 = i12;
                }
                i12 = this.f1705f[i12];
            }
            int length = this.f1708i;
            int i18 = length + 1;
            if (this.f1709j) {
                int[] iArr3 = this.f1704e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i18;
            }
            int[] iArr4 = this.f1704e;
            if (length >= iArr4.length && this.f1700a < iArr4.length) {
                int i19 = 0;
                while (true) {
                    int[] iArr5 = this.f1704e;
                    if (i19 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i19] == -1) {
                        length = i19;
                        break;
                    }
                    i19++;
                }
            }
            int[] iArr6 = this.f1704e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i22 = this.f1703d * 2;
                this.f1703d = i22;
                this.f1709j = false;
                this.f1708i = length - 1;
                this.f1706g = Arrays.copyOf(this.f1706g, i22);
                this.f1704e = Arrays.copyOf(this.f1704e, this.f1703d);
                this.f1705f = Arrays.copyOf(this.f1705f, this.f1703d);
            }
            this.f1704e[length] = solverVariable.f1689b;
            this.f1706g[length] = f12;
            if (i14 != -1) {
                int[] iArr7 = this.f1705f;
                iArr7[length] = iArr7[i14];
                iArr7[i14] = length;
            } else {
                this.f1705f[length] = this.f1707h;
                this.f1707h = length;
            }
            solverVariable.f1699l++;
            solverVariable.a(bVar);
            this.f1700a++;
            if (!this.f1709j) {
                this.f1708i++;
            }
            int i23 = this.f1708i;
            int[] iArr8 = this.f1704e;
            if (i23 >= iArr8.length) {
                this.f1709j = true;
                this.f1708i = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i12 = this.f1707h;
        for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
            SolverVariable solverVariable = this.f1702c.f57408c[this.f1704e[i12]];
            if (solverVariable != null) {
                solverVariable.b(this.f1701b);
            }
            i12 = this.f1705f[i12];
        }
        this.f1707h = -1;
        this.f1708i = -1;
        this.f1709j = false;
        this.f1700a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(SolverVariable solverVariable) {
        int i12 = this.f1707h;
        for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
            if (this.f1704e[i12] == solverVariable.f1689b) {
                return this.f1706g[i12];
            }
            i12 = this.f1705f[i12];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float e(b bVar, boolean z12) {
        float fD = d(bVar.f1710a);
        g(bVar.f1710a, z12);
        b.a aVar = bVar.f1713d;
        int currentSize = aVar.getCurrentSize();
        for (int i12 = 0; i12 < currentSize; i12++) {
            SolverVariable solverVariableA = aVar.a(i12);
            c(solverVariableA, aVar.d(solverVariableA) * fD, z12);
        }
        return fD;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void f(SolverVariable solverVariable, float f12) {
        if (f12 == 0.0f) {
            g(solverVariable, true);
            return;
        }
        int i12 = this.f1707h;
        b bVar = this.f1701b;
        if (i12 == -1) {
            this.f1707h = 0;
            this.f1706g[0] = f12;
            this.f1704e[0] = solverVariable.f1689b;
            this.f1705f[0] = -1;
            solverVariable.f1699l++;
            solverVariable.a(bVar);
            this.f1700a++;
            if (this.f1709j) {
                return;
            }
            int i13 = this.f1708i + 1;
            this.f1708i = i13;
            int[] iArr = this.f1704e;
            if (i13 >= iArr.length) {
                this.f1709j = true;
                this.f1708i = iArr.length - 1;
                return;
            }
            return;
        }
        int i14 = -1;
        for (int i15 = 0; i12 != -1 && i15 < this.f1700a; i15++) {
            int i16 = this.f1704e[i12];
            int i17 = solverVariable.f1689b;
            if (i16 == i17) {
                this.f1706g[i12] = f12;
                return;
            }
            if (i16 < i17) {
                i14 = i12;
            }
            i12 = this.f1705f[i12];
        }
        int length = this.f1708i;
        int i18 = length + 1;
        if (this.f1709j) {
            int[] iArr2 = this.f1704e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i18;
        }
        int[] iArr3 = this.f1704e;
        if (length >= iArr3.length && this.f1700a < iArr3.length) {
            int i19 = 0;
            while (true) {
                int[] iArr4 = this.f1704e;
                if (i19 >= iArr4.length) {
                    break;
                }
                if (iArr4[i19] == -1) {
                    length = i19;
                    break;
                }
                i19++;
            }
        }
        int[] iArr5 = this.f1704e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i22 = this.f1703d * 2;
            this.f1703d = i22;
            this.f1709j = false;
            this.f1708i = length - 1;
            this.f1706g = Arrays.copyOf(this.f1706g, i22);
            this.f1704e = Arrays.copyOf(this.f1704e, this.f1703d);
            this.f1705f = Arrays.copyOf(this.f1705f, this.f1703d);
        }
        this.f1704e[length] = solverVariable.f1689b;
        this.f1706g[length] = f12;
        if (i14 != -1) {
            int[] iArr6 = this.f1705f;
            iArr6[length] = iArr6[i14];
            iArr6[i14] = length;
        } else {
            this.f1705f[length] = this.f1707h;
            this.f1707h = length;
        }
        solverVariable.f1699l++;
        solverVariable.a(bVar);
        int i23 = this.f1700a + 1;
        this.f1700a = i23;
        if (!this.f1709j) {
            this.f1708i++;
        }
        int[] iArr7 = this.f1704e;
        if (i23 >= iArr7.length) {
            this.f1709j = true;
        }
        if (this.f1708i >= iArr7.length) {
            this.f1709j = true;
            this.f1708i = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float g(SolverVariable solverVariable, boolean z12) {
        int i12 = this.f1707h;
        if (i12 == -1) {
            return 0.0f;
        }
        int i13 = 0;
        int i14 = -1;
        while (i12 != -1 && i13 < this.f1700a) {
            if (this.f1704e[i12] == solverVariable.f1689b) {
                if (i12 == this.f1707h) {
                    this.f1707h = this.f1705f[i12];
                } else {
                    int[] iArr = this.f1705f;
                    iArr[i14] = iArr[i12];
                }
                if (z12) {
                    solverVariable.b(this.f1701b);
                }
                solverVariable.f1699l--;
                this.f1700a--;
                this.f1704e[i12] = -1;
                if (this.f1709j) {
                    this.f1708i = i12;
                }
                return this.f1706g[i12];
            }
            i13++;
            i14 = i12;
            i12 = this.f1705f[i12];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int getCurrentSize() {
        return this.f1700a;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(int i12) {
        int i13 = this.f1707h;
        for (int i14 = 0; i13 != -1 && i14 < this.f1700a; i14++) {
            if (i14 == i12) {
                return this.f1706g[i13];
            }
            i13 = this.f1705f[i13];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean i(SolverVariable solverVariable) {
        int i12 = this.f1707h;
        if (i12 != -1) {
            for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
                if (this.f1704e[i12] == solverVariable.f1689b) {
                    return true;
                }
                i12 = this.f1705f[i12];
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void j(float f12) {
        int i12 = this.f1707h;
        for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
            float[] fArr = this.f1706g;
            fArr[i12] = fArr[i12] / f12;
            i12 = this.f1705f[i12];
        }
    }

    public final String toString() {
        int i12 = this.f1707h;
        String string = "";
        for (int i13 = 0; i12 != -1 && i13 < this.f1700a; i13++) {
            StringBuilder sbA = m0.b.a(android.taobao.windvane.jsbridge.api.d.b(string, " -> "));
            sbA.append(this.f1706g[i12]);
            sbA.append(" : ");
            StringBuilder sbA2 = m0.b.a(sbA.toString());
            sbA2.append(this.f1702c.f57408c[this.f1704e[i12]]);
            string = sbA2.toString();
            i12 = this.f1705f[i12];
        }
        return string;
    }
}
