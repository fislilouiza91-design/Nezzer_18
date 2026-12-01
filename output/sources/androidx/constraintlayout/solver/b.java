package androidx.constraintlayout.solver;

import com.taobao.ju.track.constants.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1713d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SolverVariable f1710a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1711b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<SolverVariable> f1712c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1714e = false;

    public interface a {
        SolverVariable a(int i12);

        void b();

        void c(SolverVariable solverVariable, float f12, boolean z12);

        void clear();

        float d(SolverVariable solverVariable);

        float e(b bVar, boolean z12);

        void f(SolverVariable solverVariable, float f12);

        float g(SolverVariable solverVariable, boolean z12);

        int getCurrentSize();

        float h(int i12);

        boolean i(SolverVariable solverVariable);

        void j(float f12);
    }

    public b() {
    }

    @Override // androidx.constraintlayout.solver.c.a
    public SolverVariable a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(c cVar, int i12) {
        this.f1713d.f(cVar.j(i12), 1.0f);
        this.f1713d.f(cVar.j(i12), -1.0f);
    }

    public final void c(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i12) {
        boolean z12 = false;
        if (i12 != 0) {
            if (i12 < 0) {
                i12 *= -1;
                z12 = true;
            }
            this.f1711b = i12;
        }
        if (z12) {
            this.f1713d.f(solverVariable, 1.0f);
            this.f1713d.f(solverVariable2, -1.0f);
            this.f1713d.f(solverVariable3, -1.0f);
        } else {
            this.f1713d.f(solverVariable, -1.0f);
            this.f1713d.f(solverVariable2, 1.0f);
            this.f1713d.f(solverVariable3, 1.0f);
        }
    }

    public final void d(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i12) {
        boolean z12 = false;
        if (i12 != 0) {
            if (i12 < 0) {
                i12 *= -1;
                z12 = true;
            }
            this.f1711b = i12;
        }
        if (z12) {
            this.f1713d.f(solverVariable, 1.0f);
            this.f1713d.f(solverVariable2, -1.0f);
            this.f1713d.f(solverVariable3, 1.0f);
        } else {
            this.f1713d.f(solverVariable, -1.0f);
            this.f1713d.f(solverVariable2, 1.0f);
            this.f1713d.f(solverVariable3, -1.0f);
        }
    }

    public boolean e() {
        return this.f1710a == null && this.f1711b == 0.0f && this.f1713d.getCurrentSize() == 0;
    }

    public final SolverVariable f(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int currentSize = this.f1713d.getCurrentSize();
        SolverVariable solverVariable2 = null;
        float f12 = 0.0f;
        for (int i12 = 0; i12 < currentSize; i12++) {
            float fH = this.f1713d.h(i12);
            if (fH < 0.0f) {
                SolverVariable solverVariableA = this.f1713d.a(i12);
                if ((zArr == null || !zArr[solverVariableA.f1689b]) && solverVariableA != solverVariable && (((type = solverVariableA.f1696i) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fH < f12)) {
                    f12 = fH;
                    solverVariable2 = solverVariableA;
                }
            }
        }
        return solverVariable2;
    }

    public final void g(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f1710a;
        if (solverVariable2 != null) {
            this.f1713d.f(solverVariable2, -1.0f);
            this.f1710a.f1690c = -1;
            this.f1710a = null;
        }
        float fG = this.f1713d.g(solverVariable, true) * (-1.0f);
        this.f1710a = solverVariable;
        if (fG == 1.0f) {
            return;
        }
        this.f1711b /= fG;
        this.f1713d.j(fG);
    }

    public final void h(c cVar, SolverVariable solverVariable, boolean z12) {
        if (solverVariable.f1693f) {
            float fD = this.f1713d.d(solverVariable);
            this.f1711b = (solverVariable.f1692e * fD) + this.f1711b;
            this.f1713d.g(solverVariable, z12);
            if (z12) {
                solverVariable.b(this);
            }
            if (this.f1713d.getCurrentSize() == 0) {
                this.f1714e = true;
                cVar.f1717a = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z12) {
        float fE = this.f1713d.e(bVar, z12);
        this.f1711b = (bVar.f1711b * fE) + this.f1711b;
        if (z12) {
            bVar.f1710a.b(this);
        }
        if (this.f1710a == null || this.f1713d.getCurrentSize() != 0) {
            return;
        }
        this.f1714e = true;
        cVar.f1717a = true;
    }

    public String toString() {
        boolean z12;
        String strB = android.taobao.windvane.jsbridge.api.d.b(this.f1710a == null ? "0" : "" + this.f1710a, " = ");
        if (this.f1711b != 0.0f) {
            StringBuilder sbA = m0.b.a(strB);
            sbA.append(this.f1711b);
            strB = sbA.toString();
            z12 = true;
        } else {
            z12 = false;
        }
        int currentSize = this.f1713d.getCurrentSize();
        for (int i12 = 0; i12 < currentSize; i12++) {
            SolverVariable solverVariableA = this.f1713d.a(i12);
            if (solverVariableA != null) {
                float fH = this.f1713d.h(i12);
                if (fH != 0.0f) {
                    String string = solverVariableA.toString();
                    if (z12) {
                        if (fH > 0.0f) {
                            strB = android.taobao.windvane.jsbridge.api.d.b(strB, " + ");
                        } else {
                            strB = android.taobao.windvane.jsbridge.api.d.b(strB, " - ");
                            fH *= -1.0f;
                        }
                    } else if (fH < 0.0f) {
                        strB = android.taobao.windvane.jsbridge.api.d.b(strB, "- ");
                        fH *= -1.0f;
                    }
                    strB = fH == 1.0f ? android.taobao.windvane.jsbridge.api.d.b(strB, string) : strB + fH + " " + string;
                    z12 = true;
                }
            }
        }
        return !z12 ? android.taobao.windvane.jsbridge.api.d.b(strB, Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE) : strB;
    }

    public b(k1.a aVar) {
        this.f1713d = new androidx.constraintlayout.solver.a(this, aVar);
    }
}
