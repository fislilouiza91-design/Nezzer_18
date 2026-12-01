package androidx.constraintlayout.solver;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.a f1174c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1172a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1175d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1176e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1177f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f1178g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1179h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1180i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1181j = false;

    public a(b bVar, k1.a aVar) {
        this.f1173b = bVar;
        this.f1174c = aVar;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable a(int i10) {
        int i11 = this.f1179h;
        for (int i12 = 0; i11 != -1 && i12 < this.f1172a; i12++) {
            if (i12 == i10) {
                return this.f1174c.f14300c[this.f1176e[i11]];
            }
            i11 = this.f1177f[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void b() {
        int i10 = this.f1179h;
        for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
            float[] fArr = this.f1178g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f1177f[i10];
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c(SolverVariable solverVariable, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i10 = this.f1179h;
            b bVar = this.f1173b;
            if (i10 == -1) {
                this.f1179h = 0;
                this.f1178g[0] = f10;
                this.f1176e[0] = solverVariable.f1161b;
                this.f1177f[0] = -1;
                solverVariable.f1171l++;
                solverVariable.a(bVar);
                this.f1172a++;
                if (this.f1181j) {
                    return;
                }
                int i11 = this.f1180i + 1;
                this.f1180i = i11;
                int[] iArr = this.f1176e;
                if (i11 >= iArr.length) {
                    this.f1181j = true;
                    this.f1180i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f1172a; i13++) {
                int i14 = this.f1176e[i10];
                int i15 = solverVariable.f1161b;
                if (i14 == i15) {
                    float[] fArr = this.f1178g;
                    float f11 = fArr[i10] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i10] = f11;
                    if (f11 == 0.0f) {
                        if (i10 == this.f1179h) {
                            this.f1179h = this.f1177f[i10];
                        } else {
                            int[] iArr2 = this.f1177f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.b(bVar);
                        }
                        if (this.f1181j) {
                            this.f1180i = i10;
                        }
                        solverVariable.f1171l--;
                        this.f1172a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f1177f[i10];
            }
            int length = this.f1180i;
            int i16 = length + 1;
            if (this.f1181j) {
                int[] iArr3 = this.f1176e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f1176e;
            if (length >= iArr4.length && this.f1172a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f1176e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f1176e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f1175d * 2;
                this.f1175d = i18;
                this.f1181j = false;
                this.f1180i = length - 1;
                this.f1178g = Arrays.copyOf(this.f1178g, i18);
                this.f1176e = Arrays.copyOf(this.f1176e, this.f1175d);
                this.f1177f = Arrays.copyOf(this.f1177f, this.f1175d);
            }
            this.f1176e[length] = solverVariable.f1161b;
            this.f1178g[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f1177f;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f1177f[length] = this.f1179h;
                this.f1179h = length;
            }
            solverVariable.f1171l++;
            solverVariable.a(bVar);
            this.f1172a++;
            if (!this.f1181j) {
                this.f1180i++;
            }
            int i19 = this.f1180i;
            int[] iArr8 = this.f1176e;
            if (i19 >= iArr8.length) {
                this.f1181j = true;
                this.f1180i = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i10 = this.f1179h;
        for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
            SolverVariable solverVariable = this.f1174c.f14300c[this.f1176e[i10]];
            if (solverVariable != null) {
                solverVariable.b(this.f1173b);
            }
            i10 = this.f1177f[i10];
        }
        this.f1179h = -1;
        this.f1180i = -1;
        this.f1181j = false;
        this.f1172a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(SolverVariable solverVariable) {
        int i10 = this.f1179h;
        for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
            if (this.f1176e[i10] == solverVariable.f1161b) {
                return this.f1178g[i10];
            }
            i10 = this.f1177f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float e(b bVar, boolean z10) {
        float fD = d(bVar.f1182a);
        g(bVar.f1182a, z10);
        b.a aVar = bVar.f1185d;
        int currentSize = aVar.getCurrentSize();
        for (int i10 = 0; i10 < currentSize; i10++) {
            SolverVariable solverVariableA = aVar.a(i10);
            c(solverVariableA, aVar.d(solverVariableA) * fD, z10);
        }
        return fD;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void f(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            g(solverVariable, true);
            return;
        }
        int i10 = this.f1179h;
        b bVar = this.f1173b;
        if (i10 == -1) {
            this.f1179h = 0;
            this.f1178g[0] = f10;
            this.f1176e[0] = solverVariable.f1161b;
            this.f1177f[0] = -1;
            solverVariable.f1171l++;
            solverVariable.a(bVar);
            this.f1172a++;
            if (this.f1181j) {
                return;
            }
            int i11 = this.f1180i + 1;
            this.f1180i = i11;
            int[] iArr = this.f1176e;
            if (i11 >= iArr.length) {
                this.f1181j = true;
                this.f1180i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f1172a; i13++) {
            int i14 = this.f1176e[i10];
            int i15 = solverVariable.f1161b;
            if (i14 == i15) {
                this.f1178g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f1177f[i10];
        }
        int length = this.f1180i;
        int i16 = length + 1;
        if (this.f1181j) {
            int[] iArr2 = this.f1176e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f1176e;
        if (length >= iArr3.length && this.f1172a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f1176e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f1176e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f1175d * 2;
            this.f1175d = i18;
            this.f1181j = false;
            this.f1180i = length - 1;
            this.f1178g = Arrays.copyOf(this.f1178g, i18);
            this.f1176e = Arrays.copyOf(this.f1176e, this.f1175d);
            this.f1177f = Arrays.copyOf(this.f1177f, this.f1175d);
        }
        this.f1176e[length] = solverVariable.f1161b;
        this.f1178g[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f1177f;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f1177f[length] = this.f1179h;
            this.f1179h = length;
        }
        solverVariable.f1171l++;
        solverVariable.a(bVar);
        int i19 = this.f1172a + 1;
        this.f1172a = i19;
        if (!this.f1181j) {
            this.f1180i++;
        }
        int[] iArr7 = this.f1176e;
        if (i19 >= iArr7.length) {
            this.f1181j = true;
        }
        if (this.f1180i >= iArr7.length) {
            this.f1181j = true;
            this.f1180i = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float g(SolverVariable solverVariable, boolean z10) {
        int i10 = this.f1179h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f1172a) {
            if (this.f1176e[i10] == solverVariable.f1161b) {
                if (i10 == this.f1179h) {
                    this.f1179h = this.f1177f[i10];
                } else {
                    int[] iArr = this.f1177f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.b(this.f1173b);
                }
                solverVariable.f1171l--;
                this.f1172a--;
                this.f1176e[i10] = -1;
                if (this.f1181j) {
                    this.f1180i = i10;
                }
                return this.f1178g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f1177f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int getCurrentSize() {
        return this.f1172a;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(int i10) {
        int i11 = this.f1179h;
        for (int i12 = 0; i11 != -1 && i12 < this.f1172a; i12++) {
            if (i12 == i10) {
                return this.f1178g[i11];
            }
            i11 = this.f1177f[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean i(SolverVariable solverVariable) {
        int i10 = this.f1179h;
        if (i10 != -1) {
            for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
                if (this.f1176e[i10] == solverVariable.f1161b) {
                    return true;
                }
                i10 = this.f1177f[i10];
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void j(float f10) {
        int i10 = this.f1179h;
        for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
            float[] fArr = this.f1178g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f1177f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f1179h;
        String string = CodeInputView.EMPTY_TEXT;
        for (int i11 = 0; i10 != -1 && i11 < this.f1172a; i11++) {
            StringBuilder sbA = m0.b.a(android.taobao.windvane.jsbridge.api.d.b(string, " -> "));
            sbA.append(this.f1178g[i10]);
            sbA.append(" : ");
            StringBuilder sbA2 = m0.b.a(sbA.toString());
            sbA2.append(this.f1174c.f14300c[this.f1176e[i10]]);
            string = sbA2.toString();
            i10 = this.f1177f[i10];
        }
        return string;
    }
}
