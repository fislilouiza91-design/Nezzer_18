package androidx.constraintlayout.solver;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1185d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SolverVariable f1182a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1183b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<SolverVariable> f1184c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1186e = false;

    public interface a {
        SolverVariable a(int i10);

        void b();

        void c(SolverVariable solverVariable, float f10, boolean z10);

        void clear();

        float d(SolverVariable solverVariable);

        float e(b bVar, boolean z10);

        void f(SolverVariable solverVariable, float f10);

        float g(SolverVariable solverVariable, boolean z10);

        int getCurrentSize();

        float h(int i10);

        boolean i(SolverVariable solverVariable);

        void j(float f10);
    }

    public b() {
    }

    @Override // androidx.constraintlayout.solver.c.a
    public SolverVariable a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(c cVar, int i10) {
        this.f1185d.f(cVar.j(i10), 1.0f);
        this.f1185d.f(cVar.j(i10), -1.0f);
    }

    public final void c(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f1183b = i10;
        }
        if (z10) {
            this.f1185d.f(solverVariable, 1.0f);
            this.f1185d.f(solverVariable2, -1.0f);
            this.f1185d.f(solverVariable3, -1.0f);
        } else {
            this.f1185d.f(solverVariable, -1.0f);
            this.f1185d.f(solverVariable2, 1.0f);
            this.f1185d.f(solverVariable3, 1.0f);
        }
    }

    public final void d(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f1183b = i10;
        }
        if (z10) {
            this.f1185d.f(solverVariable, 1.0f);
            this.f1185d.f(solverVariable2, -1.0f);
            this.f1185d.f(solverVariable3, 1.0f);
        } else {
            this.f1185d.f(solverVariable, -1.0f);
            this.f1185d.f(solverVariable2, 1.0f);
            this.f1185d.f(solverVariable3, -1.0f);
        }
    }

    public boolean e() {
        return this.f1182a == null && this.f1183b == 0.0f && this.f1185d.getCurrentSize() == 0;
    }

    public final SolverVariable f(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int currentSize = this.f1185d.getCurrentSize();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < currentSize; i10++) {
            float fH = this.f1185d.h(i10);
            if (fH < 0.0f) {
                SolverVariable solverVariableA = this.f1185d.a(i10);
                if ((zArr == null || !zArr[solverVariableA.f1161b]) && solverVariableA != solverVariable && (((type = solverVariableA.f1168i) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fH < f10)) {
                    f10 = fH;
                    solverVariable2 = solverVariableA;
                }
            }
        }
        return solverVariable2;
    }

    public final void g(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f1182a;
        if (solverVariable2 != null) {
            this.f1185d.f(solverVariable2, -1.0f);
            this.f1182a.f1162c = -1;
            this.f1182a = null;
        }
        float fG = this.f1185d.g(solverVariable, true) * (-1.0f);
        this.f1182a = solverVariable;
        if (fG == 1.0f) {
            return;
        }
        this.f1183b /= fG;
        this.f1185d.j(fG);
    }

    public final void h(c cVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable.f1165f) {
            float fD = this.f1185d.d(solverVariable);
            this.f1183b = (solverVariable.f1164e * fD) + this.f1183b;
            this.f1185d.g(solverVariable, z10);
            if (z10) {
                solverVariable.b(this);
            }
            if (this.f1185d.getCurrentSize() == 0) {
                this.f1186e = true;
                cVar.f1189a = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z10) {
        float fE = this.f1185d.e(bVar, z10);
        this.f1183b = (bVar.f1183b * fE) + this.f1183b;
        if (z10) {
            bVar.f1182a.b(this);
        }
        if (this.f1182a == null || this.f1185d.getCurrentSize() != 0) {
            return;
        }
        this.f1186e = true;
        cVar.f1189a = true;
    }

    public String toString() {
        boolean z10;
        String strB = android.taobao.windvane.jsbridge.api.d.b(this.f1182a == null ? SplashScreen.track.spmD : CodeInputView.EMPTY_TEXT + this.f1182a, " = ");
        if (this.f1183b != 0.0f) {
            StringBuilder sbA = m0.b.a(strB);
            sbA.append(this.f1183b);
            strB = sbA.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int currentSize = this.f1185d.getCurrentSize();
        for (int i10 = 0; i10 < currentSize; i10++) {
            SolverVariable solverVariableA = this.f1185d.a(i10);
            if (solverVariableA != null) {
                float fH = this.f1185d.h(i10);
                if (fH != 0.0f) {
                    String string = solverVariableA.toString();
                    if (z10) {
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
                    z10 = true;
                }
            }
        }
        return !z10 ? android.taobao.windvane.jsbridge.api.d.b(strB, "0.0") : strB;
    }

    public b(k1.a aVar) {
        this.f1185d = new androidx.constraintlayout.solver.a(this, aVar);
    }
}
