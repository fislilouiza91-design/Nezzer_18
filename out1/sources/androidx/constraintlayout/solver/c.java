package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.d.b;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f1187p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f1188q = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f1191c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f1194f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k1.a f1200l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f1203o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1189a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1190b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1192d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1193e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1195g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f1196h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1197i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1198j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1199k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SolverVariable[] f1201m = new SolverVariable[f1188q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1202n = 0;

    public interface a {
        SolverVariable a(boolean[] zArr);
    }

    public c() {
        this.f1194f = null;
        this.f1194f = new b[32];
        s();
        k1.a aVar = new k1.a();
        aVar.f14298a = new k1.c();
        aVar.f14299b = new k1.c();
        aVar.f14300c = new SolverVariable[32];
        this.f1200l = aVar;
        d dVar = new d(aVar);
        dVar.f1204f = new SolverVariable[128];
        dVar.f1205g = new SolverVariable[128];
        dVar.f1206h = 0;
        dVar.f1207i = dVar.new b();
        this.f1191c = dVar;
        this.f1203o = new b(aVar);
    }

    public static int n(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).f1218i;
        if (solverVariable != null) {
            return (int) (solverVariable.f1164e + 0.5f);
        }
        return 0;
    }

    public final SolverVariable a(SolverVariable.Type type) {
        k1.c cVar = this.f1200l.f14299b;
        int i10 = cVar.f14302b;
        Object obj = null;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = cVar.f14301a;
            Object obj2 = objArr[i11];
            objArr[i11] = null;
            cVar.f14302b = i11;
            obj = obj2;
        }
        SolverVariable solverVariable = (SolverVariable) obj;
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type);
            solverVariable.f1168i = type;
        } else {
            solverVariable.c();
            solverVariable.f1168i = type;
        }
        int i12 = this.f1202n;
        int i13 = f1188q;
        if (i12 >= i13) {
            int i14 = i13 * 2;
            f1188q = i14;
            this.f1201m = (SolverVariable[]) Arrays.copyOf(this.f1201m, i14);
        }
        SolverVariable[] solverVariableArr = this.f1201m;
        int i15 = this.f1202n;
        this.f1202n = i15 + 1;
        solverVariableArr[i15] = solverVariable;
        return solverVariable;
    }

    public final void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        b bVarL = l();
        if (solverVariable2 == solverVariable3) {
            bVarL.f1185d.f(solverVariable, 1.0f);
            bVarL.f1185d.f(solverVariable4, 1.0f);
            bVarL.f1185d.f(solverVariable2, -2.0f);
        } else if (f10 == 0.5f) {
            bVarL.f1185d.f(solverVariable, 1.0f);
            bVarL.f1185d.f(solverVariable2, -1.0f);
            bVarL.f1185d.f(solverVariable3, -1.0f);
            bVarL.f1185d.f(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                bVarL.f1183b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            bVarL.f1185d.f(solverVariable, -1.0f);
            bVarL.f1185d.f(solverVariable2, 1.0f);
            bVarL.f1183b = i10;
        } else if (f10 >= 1.0f) {
            bVarL.f1185d.f(solverVariable4, -1.0f);
            bVarL.f1185d.f(solverVariable3, 1.0f);
            bVarL.f1183b = -i11;
        } else {
            float f11 = 1.0f - f10;
            bVarL.f1185d.f(solverVariable, f11 * 1.0f);
            bVarL.f1185d.f(solverVariable2, f11 * (-1.0f));
            bVarL.f1185d.f(solverVariable3, (-1.0f) * f10);
            bVarL.f1185d.f(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                bVarL.f1183b = (i11 * f10) + ((-i10) * f11);
            }
        }
        if (i12 != 8) {
            bVarL.b(this, i12);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    public final void c(b bVar) {
        boolean z10;
        boolean z11;
        SolverVariable solverVariableF;
        ArrayList<SolverVariable> arrayList;
        boolean z12 = true;
        if (this.f1198j + 1 >= this.f1199k || this.f1197i + 1 >= this.f1193e) {
            o();
        }
        if (bVar.f1186e) {
            z10 = false;
        } else {
            if (this.f1194f.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int currentSize = bVar.f1185d.getCurrentSize();
                    int i10 = 0;
                    while (true) {
                        arrayList = bVar.f1184c;
                        if (i10 >= currentSize) {
                            break;
                        }
                        SolverVariable solverVariableA = bVar.f1185d.a(i10);
                        if (solverVariableA.f1162c != -1 || solverVariableA.f1165f) {
                            arrayList.add(solverVariableA);
                        }
                        i10++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            SolverVariable solverVariable = arrayList.get(i11);
                            if (solverVariable.f1165f) {
                                bVar.h(this, solverVariable, true);
                            } else {
                                bVar.i(this, this.f1194f[solverVariable.f1162c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
                if (bVar.f1182a != null && bVar.f1185d.getCurrentSize() == 0) {
                    bVar.f1186e = true;
                    this.f1189a = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f10 = bVar.f1183b;
            if (f10 < 0.0f) {
                bVar.f1183b = f10 * (-1.0f);
                bVar.f1185d.b();
            }
            int currentSize2 = bVar.f1185d.getCurrentSize();
            SolverVariable solverVariable2 = null;
            SolverVariable solverVariable3 = null;
            float f11 = 0.0f;
            boolean z14 = false;
            float f12 = 0.0f;
            boolean z15 = false;
            for (int i12 = 0; i12 < currentSize2; i12++) {
                float fH = bVar.f1185d.h(i12);
                SolverVariable solverVariableA2 = bVar.f1185d.a(i12);
                if (solverVariableA2.f1168i == SolverVariable.Type.UNRESTRICTED) {
                    if (solverVariable2 == null) {
                        if (solverVariableA2.f1171l <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        solverVariable2 = solverVariableA2;
                        f11 = fH;
                    } else if (f11 > fH) {
                        if (solverVariableA2.f1171l <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        solverVariable2 = solverVariableA2;
                        f11 = fH;
                    } else if (!z14 && solverVariableA2.f1171l <= 1) {
                        solverVariable2 = solverVariableA2;
                        f11 = fH;
                        z14 = true;
                    }
                } else if (solverVariable2 == null && fH < 0.0f) {
                    if (solverVariable3 == null) {
                        if (solverVariableA2.f1171l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        solverVariable3 = solverVariableA2;
                        f12 = fH;
                    } else if (f12 > fH) {
                        if (solverVariableA2.f1171l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        solverVariable3 = solverVariableA2;
                        f12 = fH;
                    } else if (!z15 && solverVariableA2.f1171l <= 1) {
                        solverVariable3 = solverVariableA2;
                        f12 = fH;
                        z15 = true;
                    }
                }
            }
            if (solverVariable2 == null) {
                solverVariable2 = solverVariable3;
            }
            if (solverVariable2 == null) {
                z11 = true;
            } else {
                bVar.g(solverVariable2);
                z11 = false;
            }
            if (bVar.f1185d.getCurrentSize() == 0) {
                bVar.f1186e = true;
            }
            if (z11) {
                if (this.f1197i + 1 >= this.f1193e) {
                    o();
                }
                SolverVariable solverVariableA3 = a(SolverVariable.Type.SLACK);
                int i13 = this.f1190b + 1;
                this.f1190b = i13;
                this.f1197i++;
                solverVariableA3.f1161b = i13;
                k1.a aVar = this.f1200l;
                aVar.f14300c[i13] = solverVariableA3;
                bVar.f1182a = solverVariableA3;
                int i14 = this.f1198j;
                h(bVar);
                if (this.f1198j == i14 + 1) {
                    b bVar2 = this.f1203o;
                    bVar2.getClass();
                    bVar2.f1182a = null;
                    bVar2.f1185d.clear();
                    for (int i15 = 0; i15 < bVar.f1185d.getCurrentSize(); i15++) {
                        bVar2.f1185d.c(bVar.f1185d.a(i15), bVar.f1185d.h(i15), true);
                    }
                    r(this.f1203o);
                    if (solverVariableA3.f1162c == -1) {
                        if (bVar.f1182a == solverVariableA3 && (solverVariableF = bVar.f(null, solverVariableA3)) != null) {
                            bVar.g(solverVariableF);
                        }
                        if (!bVar.f1186e) {
                            bVar.f1182a.e(this, bVar);
                        }
                        aVar.f14298a.a(bVar);
                        this.f1198j--;
                    }
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            SolverVariable solverVariable4 = bVar.f1182a;
            if (solverVariable4 == null) {
                return;
            }
            if (solverVariable4.f1168i != SolverVariable.Type.UNRESTRICTED && bVar.f1183b < 0.0f) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        h(bVar);
    }

    public final void d(SolverVariable solverVariable, int i10) {
        int i11 = solverVariable.f1162c;
        if (i11 == -1) {
            solverVariable.d(this, i10);
            for (int i12 = 0; i12 < this.f1190b + 1; i12++) {
                SolverVariable solverVariable2 = this.f1200l.f14300c[i12];
            }
            return;
        }
        if (i11 == -1) {
            b bVarL = l();
            bVarL.f1182a = solverVariable;
            float f10 = i10;
            solverVariable.f1164e = f10;
            bVarL.f1183b = f10;
            bVarL.f1186e = true;
            c(bVarL);
            return;
        }
        b bVar = this.f1194f[i11];
        if (bVar.f1186e) {
            bVar.f1183b = i10;
            return;
        }
        if (bVar.f1185d.getCurrentSize() == 0) {
            bVar.f1186e = true;
            bVar.f1183b = i10;
            return;
        }
        b bVarL2 = l();
        if (i10 < 0) {
            bVarL2.f1183b = i10 * (-1);
            bVarL2.f1185d.f(solverVariable, 1.0f);
        } else {
            bVarL2.f1183b = i10;
            bVarL2.f1185d.f(solverVariable, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        if (i11 == 8 && solverVariable2.f1165f && solverVariable.f1162c == -1) {
            solverVariable.d(this, solverVariable2.f1164e + i10);
            return;
        }
        b bVarL = l();
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            bVarL.f1183b = i10;
        }
        if (z10) {
            bVarL.f1185d.f(solverVariable, 1.0f);
            bVarL.f1185d.f(solverVariable2, -1.0f);
        } else {
            bVarL.f1185d.f(solverVariable, -1.0f);
            bVarL.f1185d.f(solverVariable2, 1.0f);
        }
        if (i11 != 8) {
            bVarL.b(this, i11);
        }
        c(bVarL);
    }

    public final void f(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        b bVarL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.f1163d = 0;
        bVarL.c(solverVariable, solverVariable2, solverVariableM, i10);
        if (i11 != 8) {
            bVarL.f1185d.f(j(i11), (int) (bVarL.f1185d.d(solverVariableM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        b bVarL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.f1163d = 0;
        bVarL.d(solverVariable, solverVariable2, solverVariableM, i10);
        if (i11 != 8) {
            bVarL.f1185d.f(j(i11), (int) (bVarL.f1185d.d(solverVariableM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i10;
        if (bVar.f1186e) {
            bVar.f1182a.d(this, bVar.f1183b);
        } else {
            b[] bVarArr = this.f1194f;
            int i11 = this.f1198j;
            bVarArr[i11] = bVar;
            SolverVariable solverVariable = bVar.f1182a;
            solverVariable.f1162c = i11;
            this.f1198j = i11 + 1;
            solverVariable.e(this, bVar);
        }
        if (this.f1189a) {
            int i12 = 0;
            while (i12 < this.f1198j) {
                if (this.f1194f[i12] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f1194f[i12];
                if (bVar2 != null && bVar2.f1186e) {
                    bVar2.f1182a.d(this, bVar2.f1183b);
                    this.f1200l.f14298a.a(bVar2);
                    this.f1194f[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f1198j;
                        if (i13 >= i10) {
                            break;
                        }
                        b[] bVarArr2 = this.f1194f;
                        int i15 = i13 - 1;
                        b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        SolverVariable solverVariable2 = bVar3.f1182a;
                        if (solverVariable2.f1162c == i13) {
                            solverVariable2.f1162c = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f1194f[i14] = null;
                    }
                    this.f1198j = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f1189a = false;
        }
    }

    public final void i() {
        for (int i10 = 0; i10 < this.f1198j; i10++) {
            b bVar = this.f1194f[i10];
            bVar.f1182a.f1164e = bVar.f1183b;
        }
    }

    public final SolverVariable j(int i10) {
        if (this.f1197i + 1 >= this.f1193e) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.ERROR);
        int i11 = this.f1190b + 1;
        this.f1190b = i11;
        this.f1197i++;
        solverVariableA.f1161b = i11;
        solverVariableA.f1163d = i10;
        this.f1200l.f14300c[i11] = solverVariableA;
        d dVar = this.f1191c;
        dVar.f1207i.f1208a = solverVariableA;
        float[] fArr = solverVariableA.f1167h;
        Arrays.fill(fArr, 0.0f);
        fArr[solverVariableA.f1163d] = 1.0f;
        dVar.j(solverVariableA);
        return solverVariableA;
    }

    public final SolverVariable k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f1197i + 1 >= this.f1193e) {
            o();
        }
        if (!(obj instanceof ConstraintAnchor)) {
            return null;
        }
        ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
        SolverVariable solverVariable = constraintAnchor.f1218i;
        if (solverVariable == null) {
            constraintAnchor.k();
            solverVariable = constraintAnchor.f1218i;
        }
        int i10 = solverVariable.f1161b;
        k1.a aVar = this.f1200l;
        if (i10 != -1 && i10 <= this.f1190b && aVar.f14300c[i10] != null) {
            return solverVariable;
        }
        if (i10 != -1) {
            solverVariable.c();
        }
        int i11 = this.f1190b + 1;
        this.f1190b = i11;
        this.f1197i++;
        solverVariable.f1161b = i11;
        solverVariable.f1168i = SolverVariable.Type.UNRESTRICTED;
        aVar.f14300c[i11] = solverVariable;
        return solverVariable;
    }

    public final b l() {
        Object obj;
        k1.a aVar = this.f1200l;
        k1.c cVar = aVar.f14298a;
        int i10 = cVar.f14302b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = cVar.f14301a;
            obj = objArr[i11];
            objArr[i11] = null;
            cVar.f14302b = i11;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(aVar);
        }
        bVar.f1182a = null;
        bVar.f1185d.clear();
        bVar.f1183b = 0.0f;
        bVar.f1186e = false;
        return bVar;
    }

    public final SolverVariable m() {
        if (this.f1197i + 1 >= this.f1193e) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK);
        int i10 = this.f1190b + 1;
        this.f1190b = i10;
        this.f1197i++;
        solverVariableA.f1161b = i10;
        this.f1200l.f14300c[i10] = solverVariableA;
        return solverVariableA;
    }

    public final void o() {
        int i10 = this.f1192d * 2;
        this.f1192d = i10;
        this.f1194f = (b[]) Arrays.copyOf(this.f1194f, i10);
        k1.a aVar = this.f1200l;
        aVar.f14300c = (SolverVariable[]) Arrays.copyOf(aVar.f14300c, this.f1192d);
        int i11 = this.f1192d;
        this.f1196h = new boolean[i11];
        this.f1193e = i11;
        this.f1199k = i11;
    }

    public final void p() throws Exception {
        d dVar = this.f1191c;
        if (dVar.e()) {
            i();
            return;
        }
        if (!this.f1195g) {
            q(dVar);
            return;
        }
        for (int i10 = 0; i10 < this.f1198j; i10++) {
            if (!this.f1194f[i10].f1186e) {
                q(dVar);
                return;
            }
        }
        i();
    }

    public final void q(d dVar) throws Exception {
        for (int i10 = 0; i10 < this.f1198j; i10++) {
            b bVar = this.f1194f[i10];
            if (bVar.f1182a.f1168i != SolverVariable.Type.UNRESTRICTED) {
                float f10 = 0.0f;
                if (bVar.f1183b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f11 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (i12 < this.f1198j) {
                            b bVar2 = this.f1194f[i12];
                            if (bVar2.f1182a.f1168i != SolverVariable.Type.UNRESTRICTED && !bVar2.f1186e && bVar2.f1183b < f10) {
                                int currentSize = bVar2.f1185d.getCurrentSize();
                                int i16 = 0;
                                while (i16 < currentSize) {
                                    SolverVariable solverVariableA = bVar2.f1185d.a(i16);
                                    float fD = bVar2.f1185d.d(solverVariableA);
                                    if (fD > f10) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f12 = solverVariableA.f1166g[i17] / fD;
                                            if ((f12 < f11 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = solverVariableA.f1161b;
                                                i13 = i12;
                                                f11 = f12;
                                            }
                                        }
                                    }
                                    i16++;
                                    f10 = 0.0f;
                                }
                            }
                            i12++;
                            f10 = 0.0f;
                        }
                        if (i13 != -1) {
                            b bVar3 = this.f1194f[i13];
                            bVar3.f1182a.f1162c = -1;
                            bVar3.g(this.f1200l.f14300c[i14]);
                            SolverVariable solverVariable = bVar3.f1182a;
                            solverVariable.f1162c = i13;
                            solverVariable.e(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f1197i / 2) {
                            z10 = true;
                        }
                        f10 = 0.0f;
                    }
                    break;
                }
            }
        }
        r(dVar);
        i();
    }

    public final void r(b bVar) {
        for (int i10 = 0; i10 < this.f1197i; i10++) {
            this.f1196h[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f1197i * 2) {
                return;
            }
            SolverVariable solverVariable = bVar.f1182a;
            if (solverVariable != null) {
                this.f1196h[solverVariable.f1161b] = true;
            }
            SolverVariable solverVariableA = bVar.a(this.f1196h);
            if (solverVariableA != null) {
                boolean[] zArr = this.f1196h;
                int i12 = solverVariableA.f1161b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (solverVariableA != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f1198j; i14++) {
                    b bVar2 = this.f1194f[i14];
                    if (bVar2.f1182a.f1168i != SolverVariable.Type.UNRESTRICTED && !bVar2.f1186e && bVar2.f1185d.i(solverVariableA)) {
                        float fD = bVar2.f1185d.d(solverVariableA);
                        if (fD < 0.0f) {
                            float f11 = (-bVar2.f1183b) / fD;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar3 = this.f1194f[i13];
                    bVar3.f1182a.f1162c = -1;
                    bVar3.g(solverVariableA);
                    SolverVariable solverVariable2 = bVar3.f1182a;
                    solverVariable2.f1162c = i13;
                    solverVariable2.e(this, bVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void s() {
        for (int i10 = 0; i10 < this.f1198j; i10++) {
            b bVar = this.f1194f[i10];
            if (bVar != null) {
                this.f1200l.f14298a.a(bVar);
            }
            this.f1194f[i10] = null;
        }
    }

    public final void t() {
        k1.a aVar;
        int i10 = 0;
        while (true) {
            aVar = this.f1200l;
            SolverVariable[] solverVariableArr = aVar.f14300c;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.c();
            }
            i10++;
        }
        k1.c cVar = aVar.f14299b;
        SolverVariable[] solverVariableArr2 = this.f1201m;
        int length = this.f1202n;
        cVar.getClass();
        if (length > solverVariableArr2.length) {
            length = solverVariableArr2.length;
        }
        for (int i11 = 0; i11 < length; i11++) {
            SolverVariable solverVariable2 = solverVariableArr2[i11];
            int i12 = cVar.f14302b;
            Object[] objArr = cVar.f14301a;
            if (i12 < objArr.length) {
                objArr[i12] = solverVariable2;
                cVar.f14302b = i12 + 1;
            }
        }
        this.f1202n = 0;
        Arrays.fill(aVar.f14300c, (Object) null);
        this.f1190b = 0;
        d dVar = this.f1191c;
        dVar.f1206h = 0;
        dVar.f1183b = 0.0f;
        this.f1197i = 1;
        for (int i13 = 0; i13 < this.f1198j; i13++) {
            b bVar = this.f1194f[i13];
        }
        s();
        this.f1198j = 0;
        this.f1203o = new b(aVar);
    }
}
