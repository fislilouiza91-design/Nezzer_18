package androidx.constraintlayout.solver.widgets;

import android.view.View;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.k;
import androidx.constraintlayout.solver.widgets.analyzer.m;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ConstraintWidget {
    public final ConstraintAnchor D;
    public final ConstraintAnchor E;
    public final ConstraintAnchor F;
    public final ConstraintAnchor G;
    public final ConstraintAnchor H;
    public final ConstraintAnchor I;
    public final ConstraintAnchor J;
    public final ConstraintAnchor K;
    public final ConstraintAnchor[] L;
    public final ArrayList<ConstraintAnchor> M;
    public final boolean[] N;
    public DimensionBehaviour[] O;
    public ConstraintWidget P;
    public int Q;
    public int R;
    public float S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f1221a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.c f1222b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f1223b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.c f1224c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1225c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f1227d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f1229e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f1231f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final float[] f1233g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ConstraintWidget[] f1235h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ConstraintWidget[] f1237i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ConstraintWidget f1239j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ConstraintWidget f1241k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f1243l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f1245m0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1258z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1220a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f1226d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f1228e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f1230f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1232g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1234h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1236i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1238j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1240k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1242l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1244m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f1246n = new int[2];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1247o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1248p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1249q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1250r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1251s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1252t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1253u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1254v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int[] f1255w = {ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1256x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1257y = false;
    public boolean A = false;
    public int B = 0;
    public int C = 0;

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1260b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f1260b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1260b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1260b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1260b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f1259a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1259a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1259a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1259a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1259a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1259a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1259a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1259a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1259a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.D = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.E = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.F = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.G = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.H = constraintAnchor5;
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.I = constraintAnchor6;
        ConstraintAnchor constraintAnchor7 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.J = constraintAnchor7;
        ConstraintAnchor constraintAnchor8 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.K = constraintAnchor8;
        this.L = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor8};
        ArrayList<ConstraintAnchor> arrayList = new ArrayList<>();
        this.M = arrayList;
        this.N = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.O = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.Z = 0.5f;
        this.f1221a0 = 0.5f;
        this.f1225c0 = 0;
        this.f1227d0 = null;
        this.f1229e0 = 0;
        this.f1231f0 = 0;
        this.f1233g0 = new float[]{-1.0f, -1.0f};
        this.f1235h0 = new ConstraintWidget[]{null, null};
        this.f1237i0 = new ConstraintWidget[]{null, null};
        this.f1239j0 = null;
        this.f1241k0 = null;
        this.f1243l0 = -1;
        this.f1245m0 = -1;
        arrayList.add(constraintAnchor);
        arrayList.add(constraintAnchor2);
        arrayList.add(constraintAnchor3);
        arrayList.add(constraintAnchor4);
        arrayList.add(constraintAnchor6);
        arrayList.add(constraintAnchor7);
        arrayList.add(constraintAnchor8);
        arrayList.add(constraintAnchor5);
    }

    public boolean A() {
        if (this.f1234h) {
            return true;
        }
        return this.D.f1212c && this.F.f1212c;
    }

    public boolean B() {
        if (this.f1236i) {
            return true;
        }
        return this.E.f1212c && this.G.f1212c;
    }

    public void C() {
        this.D.j();
        this.E.j();
        this.F.j();
        this.G.j();
        this.H.j();
        this.I.j();
        this.J.j();
        this.K.j();
        this.P = null;
        this.f1256x = 0.0f;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.5f;
        this.f1221a0 = 0.5f;
        DimensionBehaviour[] dimensionBehaviourArr = this.O;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f1223b0 = null;
        this.f1225c0 = 0;
        this.f1229e0 = 0;
        this.f1231f0 = 0;
        float[] fArr = this.f1233g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f1238j = -1;
        this.f1240k = -1;
        int[] iArr = this.f1255w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f1242l = 0;
        this.f1244m = 0;
        this.f1249q = 1.0f;
        this.f1252t = 1.0f;
        this.f1248p = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1251s = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1247o = 0;
        this.f1250r = 0;
        this.f1253u = -1;
        this.f1254v = 1.0f;
        boolean[] zArr = this.f1230f;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.N;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f1232g = true;
    }

    public final void D() {
        ConstraintWidget constraintWidget = this.P;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            ((d) constraintWidget).getClass();
        }
        ArrayList<ConstraintAnchor> arrayList = this.M;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).j();
        }
    }

    public void E(k1.a aVar) {
        this.D.k();
        this.E.k();
        this.F.k();
        this.G.k();
        this.H.k();
        this.K.k();
        this.I.k();
        this.J.k();
    }

    public final void F(int i10) {
        this.W = i10;
        this.f1257y = i10 > 0;
    }

    public final void G(int i10, int i11) {
        this.D.l(i10);
        this.F.l(i11);
        this.U = i10;
        this.Q = i11 - i10;
        this.f1234h = true;
    }

    public final void H(int i10, int i11) {
        this.E.l(i10);
        this.G.l(i11);
        this.V = i10;
        this.R = i11 - i10;
        if (this.f1257y) {
            this.H.l(i10 + this.W);
        }
        this.f1236i = true;
    }

    public final void I(int i10) {
        this.R = i10;
        int i11 = this.Y;
        if (i10 < i11) {
            this.R = i11;
        }
    }

    public final void J(DimensionBehaviour dimensionBehaviour) {
        this.O[0] = dimensionBehaviour;
    }

    public final void K(DimensionBehaviour dimensionBehaviour) {
        this.O[1] = dimensionBehaviour;
    }

    public final void L(int i10) {
        this.Q = i10;
        int i11 = this.X;
        if (i10 < i11) {
            this.Q = i11;
        }
    }

    public void M(boolean z10, boolean z11) {
        int i10;
        int i11;
        k kVar = this.f1226d;
        boolean z12 = z10 & kVar.f1283g;
        m mVar = this.f1228e;
        boolean z13 = z11 & mVar.f1283g;
        int i12 = kVar.f1284h.f1271g;
        int i13 = mVar.f1284h.f1271g;
        int i14 = kVar.f1285i.f1271g;
        int i15 = mVar.f1285i.f1271g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i15 = 0;
            i12 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (z12) {
            this.U = i12;
        }
        if (z13) {
            this.V = i13;
        }
        if (this.f1225c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        if (z12) {
            if (this.O[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.Q)) {
                i17 = i11;
            }
            this.Q = i17;
            int i19 = this.X;
            if (i17 < i19) {
                this.Q = i19;
            }
        }
        if (z13) {
            if (this.O[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.R)) {
                i18 = i10;
            }
            this.R = i18;
            int i20 = this.Y;
            if (i18 < i20) {
                this.R = i20;
            }
        }
    }

    public void N(androidx.constraintlayout.solver.c cVar, boolean z10) {
        int i10;
        int i11;
        m mVar;
        k kVar;
        ConstraintAnchor constraintAnchor = this.D;
        cVar.getClass();
        int iN = androidx.constraintlayout.solver.c.n(constraintAnchor);
        int iN2 = androidx.constraintlayout.solver.c.n(this.E);
        int iN3 = androidx.constraintlayout.solver.c.n(this.F);
        int iN4 = androidx.constraintlayout.solver.c.n(this.G);
        if (z10 && (kVar = this.f1226d) != null) {
            DependencyNode dependencyNode = kVar.f1284h;
            if (dependencyNode.f1274j) {
                DependencyNode dependencyNode2 = kVar.f1285i;
                if (dependencyNode2.f1274j) {
                    iN = dependencyNode.f1271g;
                    iN3 = dependencyNode2.f1271g;
                }
            }
        }
        if (z10 && (mVar = this.f1228e) != null) {
            DependencyNode dependencyNode3 = mVar.f1284h;
            if (dependencyNode3.f1274j) {
                DependencyNode dependencyNode4 = mVar.f1285i;
                if (dependencyNode4.f1274j) {
                    iN2 = dependencyNode3.f1271g;
                    iN4 = dependencyNode4.f1271g;
                }
            }
        }
        int i12 = iN4 - iN2;
        if (iN3 - iN < 0 || i12 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i13 = iN3 - iN;
        int i14 = iN4 - iN2;
        this.U = iN;
        this.V = iN2;
        if (this.f1225c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.O;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i13 < (i11 = this.Q)) {
            i13 = i11;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i14 < (i10 = this.R)) {
            i14 = i10;
        }
        this.Q = i13;
        this.R = i14;
        int i15 = this.Y;
        if (i14 < i15) {
            this.R = i15;
        }
        int i16 = this.X;
        if (i13 < i16) {
            this.Q = i16;
        }
    }

    public final void d(d dVar, androidx.constraintlayout.solver.c cVar, HashSet<ConstraintWidget> hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            g.a(dVar, cVar, this);
            hashSet.remove(this);
            e(cVar, dVar.U(64));
        }
        if (i10 == 0) {
            HashSet<ConstraintAnchor> hashSet2 = this.D.f1210a;
            if (hashSet2 != null) {
                Iterator<ConstraintAnchor> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f1213d.d(dVar, cVar, hashSet, i10, true);
                }
            }
            HashSet<ConstraintAnchor> hashSet3 = this.F.f1210a;
            if (hashSet3 != null) {
                Iterator<ConstraintAnchor> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f1213d.d(dVar, cVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> hashSet4 = this.E.f1210a;
        if (hashSet4 != null) {
            Iterator<ConstraintAnchor> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f1213d.d(dVar, cVar, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> hashSet5 = this.G.f1210a;
        if (hashSet5 != null) {
            Iterator<ConstraintAnchor> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f1213d.d(dVar, cVar, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> hashSet6 = this.H.f1210a;
        if (hashSet6 != null) {
            Iterator<ConstraintAnchor> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f1213d.d(dVar, cVar, hashSet, i10, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:254:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:261:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:265:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:268:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:271:0x03db  */
    /* JADX WARN: Code duplicated, block: B:273:0x03de  */
    /* JADX WARN: Code duplicated, block: B:276:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:295:0x0441  */
    /* JADX WARN: Code duplicated, block: B:312:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:328:0x0545  */
    /* JADX WARN: Code duplicated, block: B:331:0x0556  */
    /* JADX WARN: Code duplicated, block: B:333:0x0559  */
    /* JADX WARN: Code duplicated, block: B:370:0x0614  */
    /* JADX WARN: Code duplicated, block: B:372:0x061a  */
    /* JADX WARN: Code duplicated, block: B:374:0x0621  */
    /* JADX WARN: Code duplicated, block: B:375:0x064a  */
    /* JADX WARN: Code duplicated, block: B:378:0x0678  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ac  */
    public void e(androidx.constraintlayout.solver.c cVar, boolean z10) {
        char c10;
        boolean z11;
        boolean z12;
        boolean[] zArr;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintAnchor constraintAnchor;
        boolean[] zArr2;
        boolean z13;
        boolean z14;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i10;
        int i11;
        int i12;
        boolean z15;
        int i13;
        boolean z16;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z17;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        DimensionBehaviour dimensionBehaviour3;
        SolverVariable solverVariable3;
        DimensionBehaviour dimensionBehaviour4;
        ConstraintAnchor constraintAnchor4;
        boolean z18;
        boolean z19;
        int i14;
        int i15;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        int i16;
        int i17;
        char c11;
        boolean z20;
        SolverVariable solverVariable7;
        m mVar;
        boolean z21;
        k kVar;
        int i18;
        int i19;
        boolean zX;
        boolean zY;
        k kVar2;
        m mVar2;
        boolean z22;
        androidx.constraintlayout.solver.c cVar2 = cVar;
        ConstraintAnchor constraintAnchor5 = this.D;
        SolverVariable solverVariableK = cVar2.k(constraintAnchor5);
        ConstraintAnchor constraintAnchor6 = this.F;
        SolverVariable solverVariableK2 = cVar2.k(constraintAnchor6);
        ConstraintAnchor constraintAnchor7 = this.E;
        SolverVariable solverVariableK3 = cVar2.k(constraintAnchor7);
        ConstraintAnchor constraintAnchor8 = this.G;
        SolverVariable solverVariableK4 = cVar2.k(constraintAnchor8);
        ConstraintAnchor constraintAnchor9 = this.H;
        SolverVariable solverVariableK5 = cVar2.k(constraintAnchor9);
        ConstraintWidget constraintWidget3 = this.P;
        if (constraintWidget3 != null) {
            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget3.O;
            DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            c10 = 1;
            DimensionBehaviour dimensionBehaviour6 = DimensionBehaviour.WRAP_CONTENT;
            z12 = dimensionBehaviour5 == dimensionBehaviour6;
            z11 = dimensionBehaviourArr[1] == dimensionBehaviour6;
        } else {
            c10 = 1;
            z11 = false;
            z12 = false;
        }
        int i20 = this.f1225c0;
        boolean[] zArr3 = this.N;
        boolean z23 = z11;
        if (i20 == 8) {
            ArrayList<ConstraintAnchor> arrayList = this.M;
            int size = arrayList.size();
            zArr = zArr3;
            int i21 = 0;
            while (true) {
                if (i21 >= size) {
                    if (zArr[0] || zArr[c10]) {
                        break;
                        break;
                    }
                    return;
                }
                int i22 = size;
                HashSet<ConstraintAnchor> hashSet = arrayList.get(i21).f1210a;
                if (hashSet != null && hashSet.size() > 0) {
                    break;
                }
                i21++;
                size = i22;
            }
        } else {
            zArr = zArr3;
        }
        boolean z24 = this.f1234h;
        if (z24 || this.f1236i) {
            if (z24) {
                cVar2.d(solverVariableK, this.U);
                cVar2.d(solverVariableK2, this.U + this.Q);
                if (z12 && (constraintWidget2 = this.P) != null) {
                    d dVar = (d) constraintWidget2;
                    dVar.R(constraintAnchor5);
                    WeakReference<ConstraintAnchor> weakReference = dVar.F0;
                    if (weakReference == null || weakReference.get() == null || constraintAnchor6.d() > dVar.F0.get().d()) {
                        dVar.F0 = new WeakReference<>(constraintAnchor6);
                    }
                }
            }
            if (this.f1236i) {
                cVar2.d(solverVariableK3, this.V);
                cVar2.d(solverVariableK4, this.V + this.R);
                HashSet<ConstraintAnchor> hashSet2 = constraintAnchor9.f1210a;
                if (hashSet2 != null && hashSet2.size() > 0) {
                    cVar2.d(solverVariableK5, this.V + this.W);
                }
                if (z23 && (constraintWidget = this.P) != null) {
                    d dVar2 = (d) constraintWidget;
                    dVar2.R(constraintAnchor7);
                    WeakReference<ConstraintAnchor> weakReference2 = dVar2.E0;
                    if (weakReference2 == null || weakReference2.get() == null || constraintAnchor8.d() > dVar2.E0.get().d()) {
                        dVar2.E0 = new WeakReference<>(constraintAnchor8);
                    }
                }
            }
            if (this.f1234h && this.f1236i) {
                this.f1234h = false;
                this.f1236i = false;
                return;
            }
        }
        boolean[] zArr4 = this.f1230f;
        if (!z10 || (kVar2 = this.f1226d) == null || (mVar2 = this.f1228e) == null) {
            constraintAnchor = constraintAnchor9;
            zArr2 = zArr4;
        } else {
            constraintAnchor = constraintAnchor9;
            DependencyNode dependencyNode = kVar2.f1284h;
            zArr2 = zArr4;
            if (dependencyNode.f1274j && kVar2.f1285i.f1274j && mVar2.f1284h.f1274j && mVar2.f1285i.f1274j) {
                cVar2.d(solverVariableK, dependencyNode.f1271g);
                cVar2.d(solverVariableK2, this.f1226d.f1285i.f1271g);
                cVar2.d(solverVariableK3, this.f1228e.f1284h.f1271g);
                cVar2.d(solverVariableK4, this.f1228e.f1285i.f1271g);
                cVar2.d(solverVariableK5, this.f1228e.f1317k.f1271g);
                if (this.P == null) {
                    z22 = false;
                } else {
                    if (z12 && zArr2[0] && !x()) {
                        cVar2.f(cVar2.k(this.P.F), solverVariableK2, 0, 8);
                    }
                    if (z23 && zArr2[c10] && !y()) {
                        z22 = false;
                        cVar2.f(cVar2.k(this.P.G), solverVariableK4, 0, 8);
                    } else {
                        z22 = false;
                    }
                }
                this.f1234h = z22;
                this.f1236i = z22;
                return;
            }
        }
        if (this.P != null) {
            if (w(0)) {
                ((d) this.P).P(this, 0);
                zX = true;
            } else {
                zX = x();
            }
            if (w(1)) {
                ((d) this.P).P(this, 1);
                zY = true;
            } else {
                zY = y();
            }
            if (!zX && z12 && this.f1225c0 != 8 && constraintAnchor5.f1215f == null && constraintAnchor6.f1215f == null) {
                cVar2.f(cVar2.k(this.P.F), solverVariableK2, 0, 1);
            }
            if (!zY && z23 && this.f1225c0 != 8 && constraintAnchor7.f1215f == null && constraintAnchor8.f1215f == null && constraintAnchor == null) {
                cVar2.f(cVar2.k(this.P.G), solverVariableK4, 0, 1);
            }
            z14 = zY;
            z13 = zX;
        } else {
            constraintAnchor5 = constraintAnchor5;
            z13 = false;
            z14 = false;
        }
        int i23 = this.Q;
        int i24 = this.X;
        if (i23 >= i24) {
            i24 = i23;
        }
        int i25 = this.R;
        boolean[] zArr5 = zArr;
        int i26 = this.Y;
        int i27 = i25 < i26 ? i26 : i25;
        DimensionBehaviour[] dimensionBehaviourArr2 = this.O;
        DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr2[0];
        DimensionBehaviour dimensionBehaviour8 = DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z25 = dimensionBehaviour7 != dimensionBehaviour8;
        DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr2[1];
        boolean z26 = dimensionBehaviour9 != dimensionBehaviour8;
        int i28 = this.T;
        this.f1253u = i28;
        float f10 = this.S;
        this.f1254v = f10;
        int i29 = this.f1242l;
        int i30 = this.f1244m;
        if (f10 > 0.0f) {
            solverVariable = solverVariableK4;
            if (this.f1225c0 != 8) {
                int i31 = (dimensionBehaviour7 == dimensionBehaviour8 && i29 == 0) ? 3 : i29;
                int i32 = (dimensionBehaviour9 == dimensionBehaviour8 && i30 == 0) ? 3 : i30;
                if (dimensionBehaviour7 == dimensionBehaviour8 && dimensionBehaviour9 == dimensionBehaviour8 && i31 == 3) {
                    solverVariable2 = solverVariableK5;
                    i19 = i32;
                    if (i19 == 3) {
                        if (i28 == -1) {
                            if (z25 && !z26) {
                                this.f1253u = 0;
                            } else if (!z25 && z26) {
                                this.f1253u = 1;
                                if (i28 == -1) {
                                    this.f1254v = 1.0f / f10;
                                }
                            }
                        }
                        if (this.f1253u == 0 && (!constraintAnchor7.h() || !constraintAnchor8.h())) {
                            this.f1253u = 1;
                        } else if (this.f1253u == 1 && (!constraintAnchor5.h() || !constraintAnchor6.h())) {
                            this.f1253u = 0;
                        }
                        if (this.f1253u == -1 && (!constraintAnchor7.h() || !constraintAnchor8.h() || !constraintAnchor5.h() || !constraintAnchor6.h())) {
                            if (constraintAnchor7.h() && constraintAnchor8.h()) {
                                this.f1253u = 0;
                            } else if (constraintAnchor5.h() && constraintAnchor6.h()) {
                                this.f1254v = 1.0f / this.f1254v;
                                this.f1253u = 1;
                            }
                        }
                        if (this.f1253u == -1) {
                            int i33 = this.f1247o;
                            if (i33 > 0 && this.f1250r == 0) {
                                this.f1253u = 0;
                            } else if (i33 == 0 && this.f1250r > 0) {
                                this.f1254v = 1.0f / this.f1254v;
                                this.f1253u = 1;
                            }
                        }
                    }
                    i11 = i31;
                    i12 = i19;
                    i10 = i27;
                    z15 = true;
                    int[] iArr = this.f1246n;
                    iArr[0] = i11;
                    iArr[1] = i12;
                    if (z15) {
                        int i34 = this.f1253u;
                        i13 = -1;
                        boolean z27 = i34 != 0 || i34 == -1;
                        if (z15 || !((i18 = this.f1253u) == 1 || i18 == i13)) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        dimensionBehaviour = this.O[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof d)) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            i24 = 0;
                        }
                        constraintAnchor2 = this.K;
                        boolean z28 = !constraintAnchor2.h();
                        constraintAnchor3 = constraintAnchor;
                        boolean z29 = zArr5[0];
                        boolean z30 = zArr5[1];
                        if (this.f1238j != 2 || this.f1234h) {
                            dimensionBehaviour3 = dimensionBehaviour8;
                            solverVariable3 = solverVariableK2;
                            dimensionBehaviour4 = dimensionBehaviour2;
                            constraintAnchor4 = constraintAnchor3;
                            z18 = z13;
                            z19 = z12;
                            z23 = z23;
                            i14 = i11;
                            i15 = i12;
                        } else {
                            if (!z10 || (kVar = this.f1226d) == null) {
                                z21 = z27;
                            } else {
                                DependencyNode dependencyNode2 = kVar.f1284h;
                                z21 = z27;
                                if (dependencyNode2.f1274j && kVar.f1285i.f1274j) {
                                    if (z10) {
                                        cVar2.d(solverVariableK, dependencyNode2.f1271g);
                                        cVar2.d(solverVariableK2, this.f1226d.f1285i.f1271g);
                                        if (this.P != null && z12 && zArr2[0] && !x()) {
                                            cVar2.f(cVar2.k(this.P.F), solverVariableK2, 0, 8);
                                        }
                                    }
                                    dimensionBehaviour3 = dimensionBehaviour8;
                                    solverVariable3 = solverVariableK2;
                                    dimensionBehaviour4 = dimensionBehaviour2;
                                    constraintAnchor4 = constraintAnchor3;
                                    z18 = z13;
                                    z19 = z12;
                                    z23 = z23;
                                    i14 = i11;
                                    i15 = i12;
                                }
                            }
                            ConstraintWidget constraintWidget4 = this.P;
                            SolverVariable solverVariableK6 = constraintWidget4 != null ? cVar2.k(constraintWidget4.F) : null;
                            ConstraintWidget constraintWidget5 = this.P;
                            SolverVariable solverVariableK7 = constraintWidget5 != null ? cVar2.k(constraintWidget5.D) : null;
                            boolean z31 = zArr2[0];
                            DimensionBehaviour[] dimensionBehaviourArr3 = this.O;
                            i14 = i11;
                            i15 = i12;
                            z18 = z13;
                            z19 = z12;
                            solverVariable3 = solverVariableK2;
                            dimensionBehaviour3 = dimensionBehaviour8;
                            constraintAnchor4 = constraintAnchor3;
                            dimensionBehaviour4 = dimensionBehaviour2;
                            cVar2 = cVar;
                            g(cVar2, true, z19, z23, z31, solverVariableK7, solverVariableK6, dimensionBehaviourArr3[0], z17, this.D, this.F, this.U, i24, this.X, this.f1255w[0], this.Z, z21, dimensionBehaviourArr3[1] == dimensionBehaviour8, z18, z14, z29, i14, i15, this.f1247o, this.f1248p, this.f1249q, z28);
                        }
                        if (z10 || (mVar = this.f1228e) == null) {
                            solverVariable4 = r30;
                            solverVariable5 = solverVariable;
                            solverVariable6 = solverVariable2;
                            i16 = 0;
                            i17 = 8;
                            c11 = 1;
                            z20 = true;
                        } else {
                            DependencyNode dependencyNode3 = mVar.f1284h;
                            if (dependencyNode3.f1274j && mVar.f1285i.f1274j) {
                                int i35 = dependencyNode3.f1271g;
                                solverVariable4 = solverVariableK3;
                                cVar2.d(solverVariable4, i35);
                                solverVariable5 = solverVariable;
                                cVar2.d(solverVariable5, this.f1228e.f1285i.f1271g);
                                solverVariable6 = solverVariable2;
                                cVar2.d(solverVariable6, this.f1228e.f1317k.f1271g);
                                ConstraintWidget constraintWidget6 = this.P;
                                if (constraintWidget6 == null || z14 || !z23) {
                                    i16 = 0;
                                    i17 = 8;
                                    c11 = 1;
                                } else {
                                    c11 = 1;
                                    if (zArr2[1]) {
                                        i16 = 0;
                                        i17 = 8;
                                        cVar2.f(cVar2.k(constraintWidget6.G), solverVariable5, 0, 8);
                                    } else {
                                        i16 = 0;
                                        i17 = 8;
                                    }
                                }
                                z20 = false;
                            } else {
                                solverVariable4 = r30;
                                solverVariable5 = solverVariable;
                                solverVariable6 = solverVariable2;
                                i16 = 0;
                                i17 = 8;
                                c11 = 1;
                                z20 = true;
                            }
                        }
                        if (this.f1240k == 2) {
                            z20 = false;
                        }
                        if (z20 || this.f1236i) {
                            solverVariable7 = solverVariable4;
                        } else {
                            boolean z32 = this.O[c11] == dimensionBehaviour4 && (this instanceof d);
                            int i36 = z32 ? 0 : i10;
                            ConstraintWidget constraintWidget7 = this.P;
                            SolverVariable solverVariableK8 = constraintWidget7 != null ? cVar2.k(constraintWidget7.G) : null;
                            ConstraintWidget constraintWidget8 = this.P;
                            SolverVariable solverVariableK9 = constraintWidget8 != null ? cVar2.k(constraintWidget8.E) : null;
                            int i37 = this.W;
                            if (i37 > 0 || this.f1225c0 == i17) {
                                ConstraintAnchor constraintAnchor10 = constraintAnchor4;
                                if (constraintAnchor10.f1215f != null) {
                                    cVar2.e(solverVariable6, solverVariable4, i37, i17);
                                    cVar2.e(solverVariable6, cVar2.k(constraintAnchor10.f1215f), i16, i17);
                                    if (z23) {
                                        cVar2.f(solverVariableK8, cVar2.k(constraintAnchor8), i16, 5);
                                    }
                                    z28 = false;
                                } else if (this.f1225c0 == i17) {
                                    cVar2.e(solverVariable6, solverVariable4, i16, i17);
                                } else {
                                    cVar2.e(solverVariable6, solverVariable4, i37, i17);
                                }
                            }
                            boolean z33 = zArr2[c11];
                            DimensionBehaviour[] dimensionBehaviourArr4 = this.O;
                            solverVariable7 = solverVariable4;
                            cVar2 = cVar;
                            g(cVar2, false, z23, z19, z33, solverVariableK9, solverVariableK8, dimensionBehaviourArr4[c11], z32, this.E, this.G, this.V, i36, this.Y, this.f1255w[c11], this.f1221a0, z16, dimensionBehaviourArr4[0] == dimensionBehaviour3, z14, z18, z30, i15, i14, this.f1250r, this.f1251s, this.f1252t, z28);
                        }
                        if (z15) {
                            if (this.f1253u == 1) {
                                float f11 = this.f1254v;
                                androidx.constraintlayout.solver.b bVarL = cVar2.l();
                                bVarL.f1185d.f(solverVariable5, -1.0f);
                                bVarL.f1185d.f(solverVariable7, 1.0f);
                                bVarL.f1185d.f(solverVariable3, f11);
                                bVarL.f1185d.f(solverVariableK, -f11);
                                cVar2.c(bVarL);
                            } else {
                                float f12 = this.f1254v;
                                androidx.constraintlayout.solver.b bVarL2 = cVar2.l();
                                bVarL2.f1185d.f(solverVariable3, -1.0f);
                                bVarL2.f1185d.f(solverVariableK, 1.0f);
                                bVarL2.f1185d.f(solverVariable5, f12);
                                bVarL2.f1185d.f(solverVariable7, -f12);
                                cVar2.c(bVarL2);
                            }
                        }
                        if (constraintAnchor2.h()) {
                            ConstraintWidget constraintWidget9 = constraintAnchor2.f1215f.f1213d;
                            float radians = (float) Math.toRadians(this.f1256x + 90.0f);
                            int iE = constraintAnchor2.e();
                            ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                            SolverVariable solverVariableK10 = cVar2.k(m(type));
                            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
                            SolverVariable solverVariableK11 = cVar2.k(m(type2));
                            ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
                            SolverVariable solverVariableK12 = cVar2.k(m(type3));
                            ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                            SolverVariable solverVariableK13 = cVar2.k(m(type4));
                            SolverVariable solverVariableK14 = cVar2.k(constraintWidget9.m(type));
                            SolverVariable solverVariableK15 = cVar2.k(constraintWidget9.m(type2));
                            SolverVariable solverVariableK16 = cVar2.k(constraintWidget9.m(type3));
                            SolverVariable solverVariableK17 = cVar2.k(constraintWidget9.m(type4));
                            androidx.constraintlayout.solver.b bVarL3 = cVar2.l();
                            double d10 = radians;
                            double dSin = Math.sin(d10);
                            double d11 = iE;
                            bVarL3.f1185d.f(solverVariableK15, 0.5f);
                            bVarL3.f1185d.f(solverVariableK17, 0.5f);
                            bVarL3.f1185d.f(solverVariableK11, -0.5f);
                            bVarL3.f1185d.f(solverVariableK13, -0.5f);
                            bVarL3.f1183b = -((float) (dSin * d11));
                            cVar2.c(bVarL3);
                            androidx.constraintlayout.solver.b bVarL4 = cVar2.l();
                            float fCos = (float) (Math.cos(d10) * d11);
                            bVarL4.f1185d.f(solverVariableK14, 0.5f);
                            bVarL4.f1185d.f(solverVariableK16, 0.5f);
                            bVarL4.f1185d.f(solverVariableK10, -0.5f);
                            bVarL4.f1185d.f(solverVariableK12, -0.5f);
                            bVarL4.f1183b = -fCos;
                            cVar2.c(bVarL4);
                        }
                        this.f1234h = false;
                        this.f1236i = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.O[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i24 = 0;
                    }
                    constraintAnchor2 = this.K;
                    boolean z210 = !constraintAnchor2.h();
                    constraintAnchor3 = constraintAnchor;
                    boolean z211 = zArr5[0];
                    boolean z34 = zArr5[1];
                    if (this.f1238j != 2) {
                        dimensionBehaviour3 = dimensionBehaviour8;
                        solverVariable3 = solverVariableK2;
                        dimensionBehaviour4 = dimensionBehaviour2;
                        constraintAnchor4 = constraintAnchor3;
                        z18 = z13;
                        z19 = z12;
                        z23 = z23;
                        i14 = i11;
                        i15 = i12;
                    } else {
                        dimensionBehaviour3 = dimensionBehaviour8;
                        solverVariable3 = solverVariableK2;
                        dimensionBehaviour4 = dimensionBehaviour2;
                        constraintAnchor4 = constraintAnchor3;
                        z18 = z13;
                        z19 = z12;
                        z23 = z23;
                        i14 = i11;
                        i15 = i12;
                    }
                    if (z10) {
                        solverVariable4 = r30;
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i16 = 0;
                        i17 = 8;
                        c11 = 1;
                        z20 = true;
                    } else {
                        solverVariable4 = r30;
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i16 = 0;
                        i17 = 8;
                        c11 = 1;
                        z20 = true;
                    }
                    if (this.f1240k == 2) {
                        z20 = false;
                    }
                    if (z20) {
                        solverVariable7 = solverVariable4;
                    } else {
                        solverVariable7 = solverVariable4;
                    }
                    if (z15) {
                        if (this.f1253u == 1) {
                            float f13 = this.f1254v;
                            androidx.constraintlayout.solver.b bVarL5 = cVar2.l();
                            bVarL5.f1185d.f(solverVariable5, -1.0f);
                            bVarL5.f1185d.f(solverVariable7, 1.0f);
                            bVarL5.f1185d.f(solverVariable3, f13);
                            bVarL5.f1185d.f(solverVariableK, -f13);
                            cVar2.c(bVarL5);
                        } else {
                            float f14 = this.f1254v;
                            androidx.constraintlayout.solver.b bVarL6 = cVar2.l();
                            bVarL6.f1185d.f(solverVariable3, -1.0f);
                            bVarL6.f1185d.f(solverVariableK, 1.0f);
                            bVarL6.f1185d.f(solverVariable5, f14);
                            bVarL6.f1185d.f(solverVariable7, -f14);
                            cVar2.c(bVarL6);
                        }
                    }
                    if (constraintAnchor2.h()) {
                        ConstraintWidget constraintWidget10 = constraintAnchor2.f1215f.f1213d;
                        float radians2 = (float) Math.toRadians(this.f1256x + 90.0f);
                        int iE2 = constraintAnchor2.e();
                        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.LEFT;
                        SolverVariable solverVariableK18 = cVar2.k(m(type5));
                        ConstraintAnchor.Type type6 = ConstraintAnchor.Type.TOP;
                        SolverVariable solverVariableK19 = cVar2.k(m(type6));
                        ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                        SolverVariable solverVariableK110 = cVar2.k(m(type7));
                        ConstraintAnchor.Type type8 = ConstraintAnchor.Type.BOTTOM;
                        SolverVariable solverVariableK111 = cVar2.k(m(type8));
                        SolverVariable solverVariableK112 = cVar2.k(constraintWidget10.m(type5));
                        SolverVariable solverVariableK113 = cVar2.k(constraintWidget10.m(type6));
                        SolverVariable solverVariableK114 = cVar2.k(constraintWidget10.m(type7));
                        SolverVariable solverVariableK115 = cVar2.k(constraintWidget10.m(type8));
                        androidx.constraintlayout.solver.b bVarL7 = cVar2.l();
                        double d12 = radians2;
                        double dSin2 = Math.sin(d12);
                        double d13 = iE2;
                        bVarL7.f1185d.f(solverVariableK113, 0.5f);
                        bVarL7.f1185d.f(solverVariableK115, 0.5f);
                        bVarL7.f1185d.f(solverVariableK19, -0.5f);
                        bVarL7.f1185d.f(solverVariableK111, -0.5f);
                        bVarL7.f1183b = -((float) (dSin2 * d13));
                        cVar2.c(bVarL7);
                        androidx.constraintlayout.solver.b bVarL8 = cVar2.l();
                        float fCos2 = (float) (Math.cos(d12) * d13);
                        bVarL8.f1185d.f(solverVariableK112, 0.5f);
                        bVarL8.f1185d.f(solverVariableK114, 0.5f);
                        bVarL8.f1185d.f(solverVariableK18, -0.5f);
                        bVarL8.f1185d.f(solverVariableK110, -0.5f);
                        bVarL8.f1183b = -fCos2;
                        cVar2.c(bVarL8);
                    }
                    this.f1234h = false;
                    this.f1236i = false;
                }
                solverVariable2 = solverVariableK5;
                i19 = i32;
                if (dimensionBehaviour7 == dimensionBehaviour8 && i31 == 3) {
                    this.f1253u = 0;
                    i24 = (int) (f10 * i25);
                    if (dimensionBehaviour9 != dimensionBehaviour8) {
                        i12 = i19;
                        i10 = i27;
                        i11 = 4;
                    }
                    i11 = i31;
                    i12 = i19;
                    i10 = i27;
                    z15 = true;
                } else {
                    if (dimensionBehaviour9 == dimensionBehaviour8 && i19 == 3) {
                        this.f1253u = 1;
                        if (i28 == -1) {
                            this.f1254v = 1.0f / f10;
                        }
                        i10 = (int) (this.f1254v * i23);
                        i11 = i31;
                        if (dimensionBehaviour7 != dimensionBehaviour8) {
                            i12 = 4;
                        } else {
                            i12 = i19;
                        }
                    } else {
                        i11 = i31;
                        i12 = i19;
                        i10 = i27;
                    }
                    z15 = true;
                }
                int[] iArr2 = this.f1246n;
                iArr2[0] = i11;
                iArr2[1] = i12;
                if (z15) {
                    int i38 = this.f1253u;
                    i13 = -1;
                    if (i38 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.O[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i24 = 0;
                    }
                    constraintAnchor2 = this.K;
                    boolean z212 = !constraintAnchor2.h();
                    constraintAnchor3 = constraintAnchor;
                    boolean z213 = zArr5[0];
                    boolean z35 = zArr5[1];
                    if (this.f1238j != 2) {
                        dimensionBehaviour3 = dimensionBehaviour8;
                        solverVariable3 = solverVariableK2;
                        dimensionBehaviour4 = dimensionBehaviour2;
                        constraintAnchor4 = constraintAnchor3;
                        z18 = z13;
                        z19 = z12;
                        z23 = z23;
                        i14 = i11;
                        i15 = i12;
                    } else {
                        dimensionBehaviour3 = dimensionBehaviour8;
                        solverVariable3 = solverVariableK2;
                        dimensionBehaviour4 = dimensionBehaviour2;
                        constraintAnchor4 = constraintAnchor3;
                        z18 = z13;
                        z19 = z12;
                        z23 = z23;
                        i14 = i11;
                        i15 = i12;
                    }
                    if (z10) {
                        solverVariable4 = r30;
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i16 = 0;
                        i17 = 8;
                        c11 = 1;
                        z20 = true;
                    } else {
                        solverVariable4 = r30;
                        solverVariable5 = solverVariable;
                        solverVariable6 = solverVariable2;
                        i16 = 0;
                        i17 = 8;
                        c11 = 1;
                        z20 = true;
                    }
                    if (this.f1240k == 2) {
                        z20 = false;
                    }
                    if (z20) {
                        solverVariable7 = solverVariable4;
                    } else {
                        solverVariable7 = solverVariable4;
                    }
                    if (z15) {
                        if (this.f1253u == 1) {
                            float f15 = this.f1254v;
                            androidx.constraintlayout.solver.b bVarL9 = cVar2.l();
                            bVarL9.f1185d.f(solverVariable5, -1.0f);
                            bVarL9.f1185d.f(solverVariable7, 1.0f);
                            bVarL9.f1185d.f(solverVariable3, f15);
                            bVarL9.f1185d.f(solverVariableK, -f15);
                            cVar2.c(bVarL9);
                        } else {
                            float f16 = this.f1254v;
                            androidx.constraintlayout.solver.b bVarL10 = cVar2.l();
                            bVarL10.f1185d.f(solverVariable3, -1.0f);
                            bVarL10.f1185d.f(solverVariableK, 1.0f);
                            bVarL10.f1185d.f(solverVariable5, f16);
                            bVarL10.f1185d.f(solverVariable7, -f16);
                            cVar2.c(bVarL10);
                        }
                    }
                    if (constraintAnchor2.h()) {
                        ConstraintWidget constraintWidget11 = constraintAnchor2.f1215f.f1213d;
                        float radians3 = (float) Math.toRadians(this.f1256x + 90.0f);
                        int iE3 = constraintAnchor2.e();
                        ConstraintAnchor.Type type9 = ConstraintAnchor.Type.LEFT;
                        SolverVariable solverVariableK116 = cVar2.k(m(type9));
                        ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
                        SolverVariable solverVariableK117 = cVar2.k(m(type10));
                        ConstraintAnchor.Type type11 = ConstraintAnchor.Type.RIGHT;
                        SolverVariable solverVariableK118 = cVar2.k(m(type11));
                        ConstraintAnchor.Type type12 = ConstraintAnchor.Type.BOTTOM;
                        SolverVariable solverVariableK119 = cVar2.k(m(type12));
                        SolverVariable solverVariableK1110 = cVar2.k(constraintWidget11.m(type9));
                        SolverVariable solverVariableK1111 = cVar2.k(constraintWidget11.m(type10));
                        SolverVariable solverVariableK1112 = cVar2.k(constraintWidget11.m(type11));
                        SolverVariable solverVariableK1113 = cVar2.k(constraintWidget11.m(type12));
                        androidx.constraintlayout.solver.b bVarL11 = cVar2.l();
                        double d14 = radians3;
                        double dSin3 = Math.sin(d14);
                        double d15 = iE3;
                        bVarL11.f1185d.f(solverVariableK1111, 0.5f);
                        bVarL11.f1185d.f(solverVariableK1113, 0.5f);
                        bVarL11.f1185d.f(solverVariableK117, -0.5f);
                        bVarL11.f1185d.f(solverVariableK119, -0.5f);
                        bVarL11.f1183b = -((float) (dSin3 * d15));
                        cVar2.c(bVarL11);
                        androidx.constraintlayout.solver.b bVarL12 = cVar2.l();
                        float fCos3 = (float) (Math.cos(d14) * d15);
                        bVarL12.f1185d.f(solverVariableK1110, 0.5f);
                        bVarL12.f1185d.f(solverVariableK1112, 0.5f);
                        bVarL12.f1185d.f(solverVariableK116, -0.5f);
                        bVarL12.f1185d.f(solverVariableK118, -0.5f);
                        bVarL12.f1183b = -fCos3;
                        cVar2.c(bVarL12);
                    }
                    this.f1234h = false;
                    this.f1236i = false;
                }
                i13 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                dimensionBehaviour = this.O[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i24 = 0;
                }
                constraintAnchor2 = this.K;
                boolean z214 = !constraintAnchor2.h();
                constraintAnchor3 = constraintAnchor;
                boolean z215 = zArr5[0];
                boolean z36 = zArr5[1];
                if (this.f1238j != 2) {
                    dimensionBehaviour3 = dimensionBehaviour8;
                    solverVariable3 = solverVariableK2;
                    dimensionBehaviour4 = dimensionBehaviour2;
                    constraintAnchor4 = constraintAnchor3;
                    z18 = z13;
                    z19 = z12;
                    z23 = z23;
                    i14 = i11;
                    i15 = i12;
                } else {
                    dimensionBehaviour3 = dimensionBehaviour8;
                    solverVariable3 = solverVariableK2;
                    dimensionBehaviour4 = dimensionBehaviour2;
                    constraintAnchor4 = constraintAnchor3;
                    z18 = z13;
                    z19 = z12;
                    z23 = z23;
                    i14 = i11;
                    i15 = i12;
                }
                if (z10) {
                    solverVariable4 = r30;
                    solverVariable5 = solverVariable;
                    solverVariable6 = solverVariable2;
                    i16 = 0;
                    i17 = 8;
                    c11 = 1;
                    z20 = true;
                } else {
                    solverVariable4 = r30;
                    solverVariable5 = solverVariable;
                    solverVariable6 = solverVariable2;
                    i16 = 0;
                    i17 = 8;
                    c11 = 1;
                    z20 = true;
                }
                if (this.f1240k == 2) {
                    z20 = false;
                }
                if (z20) {
                    solverVariable7 = solverVariable4;
                } else {
                    solverVariable7 = solverVariable4;
                }
                if (z15) {
                    if (this.f1253u == 1) {
                        float f17 = this.f1254v;
                        androidx.constraintlayout.solver.b bVarL13 = cVar2.l();
                        bVarL13.f1185d.f(solverVariable5, -1.0f);
                        bVarL13.f1185d.f(solverVariable7, 1.0f);
                        bVarL13.f1185d.f(solverVariable3, f17);
                        bVarL13.f1185d.f(solverVariableK, -f17);
                        cVar2.c(bVarL13);
                    } else {
                        float f18 = this.f1254v;
                        androidx.constraintlayout.solver.b bVarL14 = cVar2.l();
                        bVarL14.f1185d.f(solverVariable3, -1.0f);
                        bVarL14.f1185d.f(solverVariableK, 1.0f);
                        bVarL14.f1185d.f(solverVariable5, f18);
                        bVarL14.f1185d.f(solverVariable7, -f18);
                        cVar2.c(bVarL14);
                    }
                }
                if (constraintAnchor2.h()) {
                    ConstraintWidget constraintWidget12 = constraintAnchor2.f1215f.f1213d;
                    float radians4 = (float) Math.toRadians(this.f1256x + 90.0f);
                    int iE4 = constraintAnchor2.e();
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.LEFT;
                    SolverVariable solverVariableK1114 = cVar2.k(m(type13));
                    ConstraintAnchor.Type type14 = ConstraintAnchor.Type.TOP;
                    SolverVariable solverVariableK1115 = cVar2.k(m(type14));
                    ConstraintAnchor.Type type15 = ConstraintAnchor.Type.RIGHT;
                    SolverVariable solverVariableK1116 = cVar2.k(m(type15));
                    ConstraintAnchor.Type type16 = ConstraintAnchor.Type.BOTTOM;
                    SolverVariable solverVariableK1117 = cVar2.k(m(type16));
                    SolverVariable solverVariableK1118 = cVar2.k(constraintWidget12.m(type13));
                    SolverVariable solverVariableK1119 = cVar2.k(constraintWidget12.m(type14));
                    SolverVariable solverVariableK11110 = cVar2.k(constraintWidget12.m(type15));
                    SolverVariable solverVariableK11111 = cVar2.k(constraintWidget12.m(type16));
                    androidx.constraintlayout.solver.b bVarL15 = cVar2.l();
                    double d16 = radians4;
                    double dSin4 = Math.sin(d16);
                    double d17 = iE4;
                    bVarL15.f1185d.f(solverVariableK1119, 0.5f);
                    bVarL15.f1185d.f(solverVariableK11111, 0.5f);
                    bVarL15.f1185d.f(solverVariableK1115, -0.5f);
                    bVarL15.f1185d.f(solverVariableK1117, -0.5f);
                    bVarL15.f1183b = -((float) (dSin4 * d17));
                    cVar2.c(bVarL15);
                    androidx.constraintlayout.solver.b bVarL16 = cVar2.l();
                    float fCos4 = (float) (Math.cos(d16) * d17);
                    bVarL16.f1185d.f(solverVariableK1118, 0.5f);
                    bVarL16.f1185d.f(solverVariableK11110, 0.5f);
                    bVarL16.f1185d.f(solverVariableK1114, -0.5f);
                    bVarL16.f1185d.f(solverVariableK1116, -0.5f);
                    bVarL16.f1183b = -fCos4;
                    cVar2.c(bVarL16);
                }
                this.f1234h = false;
                this.f1236i = false;
            }
            z15 = false;
            int[] iArr3 = this.f1246n;
            iArr3[0] = i11;
            iArr3[1] = i12;
            if (z15) {
                int i39 = this.f1253u;
                i13 = -1;
                if (i39 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                dimensionBehaviour = this.O[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i24 = 0;
                }
                constraintAnchor2 = this.K;
                boolean z216 = !constraintAnchor2.h();
                constraintAnchor3 = constraintAnchor;
                boolean z217 = zArr5[0];
                boolean z37 = zArr5[1];
                if (this.f1238j != 2) {
                    dimensionBehaviour3 = dimensionBehaviour8;
                    solverVariable3 = solverVariableK2;
                    dimensionBehaviour4 = dimensionBehaviour2;
                    constraintAnchor4 = constraintAnchor3;
                    z18 = z13;
                    z19 = z12;
                    z23 = z23;
                    i14 = i11;
                    i15 = i12;
                } else {
                    dimensionBehaviour3 = dimensionBehaviour8;
                    solverVariable3 = solverVariableK2;
                    dimensionBehaviour4 = dimensionBehaviour2;
                    constraintAnchor4 = constraintAnchor3;
                    z18 = z13;
                    z19 = z12;
                    z23 = z23;
                    i14 = i11;
                    i15 = i12;
                }
                if (z10) {
                    solverVariable4 = r30;
                    solverVariable5 = solverVariable;
                    solverVariable6 = solverVariable2;
                    i16 = 0;
                    i17 = 8;
                    c11 = 1;
                    z20 = true;
                } else {
                    solverVariable4 = r30;
                    solverVariable5 = solverVariable;
                    solverVariable6 = solverVariable2;
                    i16 = 0;
                    i17 = 8;
                    c11 = 1;
                    z20 = true;
                }
                if (this.f1240k == 2) {
                    z20 = false;
                }
                if (z20) {
                    solverVariable7 = solverVariable4;
                } else {
                    solverVariable7 = solverVariable4;
                }
                if (z15) {
                    if (this.f1253u == 1) {
                        float f19 = this.f1254v;
                        androidx.constraintlayout.solver.b bVarL17 = cVar2.l();
                        bVarL17.f1185d.f(solverVariable5, -1.0f);
                        bVarL17.f1185d.f(solverVariable7, 1.0f);
                        bVarL17.f1185d.f(solverVariable3, f19);
                        bVarL17.f1185d.f(solverVariableK, -f19);
                        cVar2.c(bVarL17);
                    } else {
                        float f110 = this.f1254v;
                        androidx.constraintlayout.solver.b bVarL18 = cVar2.l();
                        bVarL18.f1185d.f(solverVariable3, -1.0f);
                        bVarL18.f1185d.f(solverVariableK, 1.0f);
                        bVarL18.f1185d.f(solverVariable5, f110);
                        bVarL18.f1185d.f(solverVariable7, -f110);
                        cVar2.c(bVarL18);
                    }
                }
                if (constraintAnchor2.h()) {
                    ConstraintWidget constraintWidget13 = constraintAnchor2.f1215f.f1213d;
                    float radians5 = (float) Math.toRadians(this.f1256x + 90.0f);
                    int iE5 = constraintAnchor2.e();
                    ConstraintAnchor.Type type17 = ConstraintAnchor.Type.LEFT;
                    SolverVariable solverVariableK11112 = cVar2.k(m(type17));
                    ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
                    SolverVariable solverVariableK11113 = cVar2.k(m(type18));
                    ConstraintAnchor.Type type19 = ConstraintAnchor.Type.RIGHT;
                    SolverVariable solverVariableK11114 = cVar2.k(m(type19));
                    ConstraintAnchor.Type type110 = ConstraintAnchor.Type.BOTTOM;
                    SolverVariable solverVariableK11115 = cVar2.k(m(type110));
                    SolverVariable solverVariableK11116 = cVar2.k(constraintWidget13.m(type17));
                    SolverVariable solverVariableK11117 = cVar2.k(constraintWidget13.m(type18));
                    SolverVariable solverVariableK11118 = cVar2.k(constraintWidget13.m(type19));
                    SolverVariable solverVariableK11119 = cVar2.k(constraintWidget13.m(type110));
                    androidx.constraintlayout.solver.b bVarL19 = cVar2.l();
                    double d18 = radians5;
                    double dSin5 = Math.sin(d18);
                    double d19 = iE5;
                    bVarL19.f1185d.f(solverVariableK11117, 0.5f);
                    bVarL19.f1185d.f(solverVariableK11119, 0.5f);
                    bVarL19.f1185d.f(solverVariableK11113, -0.5f);
                    bVarL19.f1185d.f(solverVariableK11115, -0.5f);
                    bVarL19.f1183b = -((float) (dSin5 * d19));
                    cVar2.c(bVarL19);
                    androidx.constraintlayout.solver.b bVarL110 = cVar2.l();
                    float fCos5 = (float) (Math.cos(d18) * d19);
                    bVarL110.f1185d.f(solverVariableK11116, 0.5f);
                    bVarL110.f1185d.f(solverVariableK11118, 0.5f);
                    bVarL110.f1185d.f(solverVariableK11112, -0.5f);
                    bVarL110.f1185d.f(solverVariableK11114, -0.5f);
                    bVarL110.f1183b = -fCos5;
                    cVar2.c(bVarL110);
                }
                this.f1234h = false;
                this.f1236i = false;
            }
            i13 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            dimensionBehaviour = this.O[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i24 = 0;
            }
            constraintAnchor2 = this.K;
            boolean z218 = !constraintAnchor2.h();
            constraintAnchor3 = constraintAnchor;
            boolean z219 = zArr5[0];
            boolean z38 = zArr5[1];
            if (this.f1238j != 2) {
                dimensionBehaviour3 = dimensionBehaviour8;
                solverVariable3 = solverVariableK2;
                dimensionBehaviour4 = dimensionBehaviour2;
                constraintAnchor4 = constraintAnchor3;
                z18 = z13;
                z19 = z12;
                z23 = z23;
                i14 = i11;
                i15 = i12;
            } else {
                dimensionBehaviour3 = dimensionBehaviour8;
                solverVariable3 = solverVariableK2;
                dimensionBehaviour4 = dimensionBehaviour2;
                constraintAnchor4 = constraintAnchor3;
                z18 = z13;
                z19 = z12;
                z23 = z23;
                i14 = i11;
                i15 = i12;
            }
            if (z10) {
                solverVariable4 = r30;
                solverVariable5 = solverVariable;
                solverVariable6 = solverVariable2;
                i16 = 0;
                i17 = 8;
                c11 = 1;
                z20 = true;
            } else {
                solverVariable4 = r30;
                solverVariable5 = solverVariable;
                solverVariable6 = solverVariable2;
                i16 = 0;
                i17 = 8;
                c11 = 1;
                z20 = true;
            }
            if (this.f1240k == 2) {
                z20 = false;
            }
            if (z20) {
                solverVariable7 = solverVariable4;
            } else {
                solverVariable7 = solverVariable4;
            }
            if (z15) {
                if (this.f1253u == 1) {
                    float f111 = this.f1254v;
                    androidx.constraintlayout.solver.b bVarL111 = cVar2.l();
                    bVarL111.f1185d.f(solverVariable5, -1.0f);
                    bVarL111.f1185d.f(solverVariable7, 1.0f);
                    bVarL111.f1185d.f(solverVariable3, f111);
                    bVarL111.f1185d.f(solverVariableK, -f111);
                    cVar2.c(bVarL111);
                } else {
                    float f112 = this.f1254v;
                    androidx.constraintlayout.solver.b bVarL112 = cVar2.l();
                    bVarL112.f1185d.f(solverVariable3, -1.0f);
                    bVarL112.f1185d.f(solverVariableK, 1.0f);
                    bVarL112.f1185d.f(solverVariable5, f112);
                    bVarL112.f1185d.f(solverVariable7, -f112);
                    cVar2.c(bVarL112);
                }
            }
            if (constraintAnchor2.h()) {
                ConstraintWidget constraintWidget14 = constraintAnchor2.f1215f.f1213d;
                float radians6 = (float) Math.toRadians(this.f1256x + 90.0f);
                int iE6 = constraintAnchor2.e();
                ConstraintAnchor.Type type111 = ConstraintAnchor.Type.LEFT;
                SolverVariable solverVariableK111110 = cVar2.k(m(type111));
                ConstraintAnchor.Type type112 = ConstraintAnchor.Type.TOP;
                SolverVariable solverVariableK111111 = cVar2.k(m(type112));
                ConstraintAnchor.Type type113 = ConstraintAnchor.Type.RIGHT;
                SolverVariable solverVariableK111112 = cVar2.k(m(type113));
                ConstraintAnchor.Type type114 = ConstraintAnchor.Type.BOTTOM;
                SolverVariable solverVariableK111113 = cVar2.k(m(type114));
                SolverVariable solverVariableK111114 = cVar2.k(constraintWidget14.m(type111));
                SolverVariable solverVariableK111115 = cVar2.k(constraintWidget14.m(type112));
                SolverVariable solverVariableK111116 = cVar2.k(constraintWidget14.m(type113));
                SolverVariable solverVariableK111117 = cVar2.k(constraintWidget14.m(type114));
                androidx.constraintlayout.solver.b bVarL113 = cVar2.l();
                double d110 = radians6;
                double dSin6 = Math.sin(d110);
                double d111 = iE6;
                bVarL113.f1185d.f(solverVariableK111115, 0.5f);
                bVarL113.f1185d.f(solverVariableK111117, 0.5f);
                bVarL113.f1185d.f(solverVariableK111111, -0.5f);
                bVarL113.f1185d.f(solverVariableK111113, -0.5f);
                bVarL113.f1183b = -((float) (dSin6 * d111));
                cVar2.c(bVarL113);
                androidx.constraintlayout.solver.b bVarL114 = cVar2.l();
                float fCos6 = (float) (Math.cos(d110) * d111);
                bVarL114.f1185d.f(solverVariableK111114, 0.5f);
                bVarL114.f1185d.f(solverVariableK111116, 0.5f);
                bVarL114.f1185d.f(solverVariableK111110, -0.5f);
                bVarL114.f1185d.f(solverVariableK111112, -0.5f);
                bVarL114.f1183b = -fCos6;
                cVar2.c(bVarL114);
            }
            this.f1234h = false;
            this.f1236i = false;
        }
        solverVariable = solverVariableK4;
        solverVariable2 = solverVariableK5;
        i10 = i27;
        i11 = i29;
        i12 = i30;
        z15 = false;
        int[] iArr4 = this.f1246n;
        iArr4[0] = i11;
        iArr4[1] = i12;
        if (z15) {
            int i310 = this.f1253u;
            i13 = -1;
            if (i310 != 0) {
            }
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            dimensionBehaviour = this.O[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i24 = 0;
            }
            constraintAnchor2 = this.K;
            boolean z2110 = !constraintAnchor2.h();
            constraintAnchor3 = constraintAnchor;
            boolean z2111 = zArr5[0];
            boolean z39 = zArr5[1];
            if (this.f1238j != 2) {
                dimensionBehaviour3 = dimensionBehaviour8;
                solverVariable3 = solverVariableK2;
                dimensionBehaviour4 = dimensionBehaviour2;
                constraintAnchor4 = constraintAnchor3;
                z18 = z13;
                z19 = z12;
                z23 = z23;
                i14 = i11;
                i15 = i12;
            } else {
                dimensionBehaviour3 = dimensionBehaviour8;
                solverVariable3 = solverVariableK2;
                dimensionBehaviour4 = dimensionBehaviour2;
                constraintAnchor4 = constraintAnchor3;
                z18 = z13;
                z19 = z12;
                z23 = z23;
                i14 = i11;
                i15 = i12;
            }
            if (z10) {
                solverVariable4 = r30;
                solverVariable5 = solverVariable;
                solverVariable6 = solverVariable2;
                i16 = 0;
                i17 = 8;
                c11 = 1;
                z20 = true;
            } else {
                solverVariable4 = r30;
                solverVariable5 = solverVariable;
                solverVariable6 = solverVariable2;
                i16 = 0;
                i17 = 8;
                c11 = 1;
                z20 = true;
            }
            if (this.f1240k == 2) {
                z20 = false;
            }
            if (z20) {
                solverVariable7 = solverVariable4;
            } else {
                solverVariable7 = solverVariable4;
            }
            if (z15) {
                if (this.f1253u == 1) {
                    float f113 = this.f1254v;
                    androidx.constraintlayout.solver.b bVarL115 = cVar2.l();
                    bVarL115.f1185d.f(solverVariable5, -1.0f);
                    bVarL115.f1185d.f(solverVariable7, 1.0f);
                    bVarL115.f1185d.f(solverVariable3, f113);
                    bVarL115.f1185d.f(solverVariableK, -f113);
                    cVar2.c(bVarL115);
                } else {
                    float f114 = this.f1254v;
                    androidx.constraintlayout.solver.b bVarL116 = cVar2.l();
                    bVarL116.f1185d.f(solverVariable3, -1.0f);
                    bVarL116.f1185d.f(solverVariableK, 1.0f);
                    bVarL116.f1185d.f(solverVariable5, f114);
                    bVarL116.f1185d.f(solverVariable7, -f114);
                    cVar2.c(bVarL116);
                }
            }
            if (constraintAnchor2.h()) {
                ConstraintWidget constraintWidget15 = constraintAnchor2.f1215f.f1213d;
                float radians7 = (float) Math.toRadians(this.f1256x + 90.0f);
                int iE7 = constraintAnchor2.e();
                ConstraintAnchor.Type type115 = ConstraintAnchor.Type.LEFT;
                SolverVariable solverVariableK111118 = cVar2.k(m(type115));
                ConstraintAnchor.Type type116 = ConstraintAnchor.Type.TOP;
                SolverVariable solverVariableK111119 = cVar2.k(m(type116));
                ConstraintAnchor.Type type117 = ConstraintAnchor.Type.RIGHT;
                SolverVariable solverVariableK1111110 = cVar2.k(m(type117));
                ConstraintAnchor.Type type118 = ConstraintAnchor.Type.BOTTOM;
                SolverVariable solverVariableK1111111 = cVar2.k(m(type118));
                SolverVariable solverVariableK1111112 = cVar2.k(constraintWidget15.m(type115));
                SolverVariable solverVariableK1111113 = cVar2.k(constraintWidget15.m(type116));
                SolverVariable solverVariableK1111114 = cVar2.k(constraintWidget15.m(type117));
                SolverVariable solverVariableK1111115 = cVar2.k(constraintWidget15.m(type118));
                androidx.constraintlayout.solver.b bVarL117 = cVar2.l();
                double d112 = radians7;
                double dSin7 = Math.sin(d112);
                double d113 = iE7;
                bVarL117.f1185d.f(solverVariableK1111113, 0.5f);
                bVarL117.f1185d.f(solverVariableK1111115, 0.5f);
                bVarL117.f1185d.f(solverVariableK111119, -0.5f);
                bVarL117.f1185d.f(solverVariableK1111111, -0.5f);
                bVarL117.f1183b = -((float) (dSin7 * d113));
                cVar2.c(bVarL117);
                androidx.constraintlayout.solver.b bVarL118 = cVar2.l();
                float fCos7 = (float) (Math.cos(d112) * d113);
                bVarL118.f1185d.f(solverVariableK1111112, 0.5f);
                bVarL118.f1185d.f(solverVariableK1111114, 0.5f);
                bVarL118.f1185d.f(solverVariableK111118, -0.5f);
                bVarL118.f1185d.f(solverVariableK1111110, -0.5f);
                bVarL118.f1183b = -fCos7;
                cVar2.c(bVarL118);
            }
            this.f1234h = false;
            this.f1236i = false;
        }
        i13 = -1;
        if (z15) {
            z16 = false;
        } else {
            z16 = false;
        }
        dimensionBehaviour = this.O[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            i24 = 0;
        }
        constraintAnchor2 = this.K;
        boolean z2112 = !constraintAnchor2.h();
        constraintAnchor3 = constraintAnchor;
        boolean z2113 = zArr5[0];
        boolean z310 = zArr5[1];
        if (this.f1238j != 2) {
            dimensionBehaviour3 = dimensionBehaviour8;
            solverVariable3 = solverVariableK2;
            dimensionBehaviour4 = dimensionBehaviour2;
            constraintAnchor4 = constraintAnchor3;
            z18 = z13;
            z19 = z12;
            z23 = z23;
            i14 = i11;
            i15 = i12;
        } else {
            dimensionBehaviour3 = dimensionBehaviour8;
            solverVariable3 = solverVariableK2;
            dimensionBehaviour4 = dimensionBehaviour2;
            constraintAnchor4 = constraintAnchor3;
            z18 = z13;
            z19 = z12;
            z23 = z23;
            i14 = i11;
            i15 = i12;
        }
        if (z10) {
            solverVariable4 = r30;
            solverVariable5 = solverVariable;
            solverVariable6 = solverVariable2;
            i16 = 0;
            i17 = 8;
            c11 = 1;
            z20 = true;
        } else {
            solverVariable4 = r30;
            solverVariable5 = solverVariable;
            solverVariable6 = solverVariable2;
            i16 = 0;
            i17 = 8;
            c11 = 1;
            z20 = true;
        }
        if (this.f1240k == 2) {
            z20 = false;
        }
        if (z20) {
            solverVariable7 = solverVariable4;
        } else {
            solverVariable7 = solverVariable4;
        }
        if (z15) {
            if (this.f1253u == 1) {
                float f115 = this.f1254v;
                androidx.constraintlayout.solver.b bVarL119 = cVar2.l();
                bVarL119.f1185d.f(solverVariable5, -1.0f);
                bVarL119.f1185d.f(solverVariable7, 1.0f);
                bVarL119.f1185d.f(solverVariable3, f115);
                bVarL119.f1185d.f(solverVariableK, -f115);
                cVar2.c(bVarL119);
            } else {
                float f116 = this.f1254v;
                androidx.constraintlayout.solver.b bVarL1110 = cVar2.l();
                bVarL1110.f1185d.f(solverVariable3, -1.0f);
                bVarL1110.f1185d.f(solverVariableK, 1.0f);
                bVarL1110.f1185d.f(solverVariable5, f116);
                bVarL1110.f1185d.f(solverVariable7, -f116);
                cVar2.c(bVarL1110);
            }
        }
        if (constraintAnchor2.h()) {
            ConstraintWidget constraintWidget16 = constraintAnchor2.f1215f.f1213d;
            float radians8 = (float) Math.toRadians(this.f1256x + 90.0f);
            int iE8 = constraintAnchor2.e();
            ConstraintAnchor.Type type119 = ConstraintAnchor.Type.LEFT;
            SolverVariable solverVariableK1111116 = cVar2.k(m(type119));
            ConstraintAnchor.Type type1110 = ConstraintAnchor.Type.TOP;
            SolverVariable solverVariableK1111117 = cVar2.k(m(type1110));
            ConstraintAnchor.Type type1111 = ConstraintAnchor.Type.RIGHT;
            SolverVariable solverVariableK1111118 = cVar2.k(m(type1111));
            ConstraintAnchor.Type type1112 = ConstraintAnchor.Type.BOTTOM;
            SolverVariable solverVariableK1111119 = cVar2.k(m(type1112));
            SolverVariable solverVariableK11111110 = cVar2.k(constraintWidget16.m(type119));
            SolverVariable solverVariableK11111111 = cVar2.k(constraintWidget16.m(type1110));
            SolverVariable solverVariableK11111112 = cVar2.k(constraintWidget16.m(type1111));
            SolverVariable solverVariableK11111113 = cVar2.k(constraintWidget16.m(type1112));
            androidx.constraintlayout.solver.b bVarL1111 = cVar2.l();
            double d114 = radians8;
            double dSin8 = Math.sin(d114);
            double d115 = iE8;
            bVarL1111.f1185d.f(solverVariableK11111111, 0.5f);
            bVarL1111.f1185d.f(solverVariableK11111113, 0.5f);
            bVarL1111.f1185d.f(solverVariableK1111117, -0.5f);
            bVarL1111.f1185d.f(solverVariableK1111119, -0.5f);
            bVarL1111.f1183b = -((float) (dSin8 * d115));
            cVar2.c(bVarL1111);
            androidx.constraintlayout.solver.b bVarL1112 = cVar2.l();
            float fCos8 = (float) (Math.cos(d114) * d115);
            bVarL1112.f1185d.f(solverVariableK11111110, 0.5f);
            bVarL1112.f1185d.f(solverVariableK11111112, 0.5f);
            bVarL1112.f1185d.f(solverVariableK1111116, -0.5f);
            bVarL1112.f1185d.f(solverVariableK1111118, -0.5f);
            bVarL1112.f1183b = -fCos8;
            cVar2.c(bVarL1112);
        }
        this.f1234h = false;
        this.f1236i = false;
    }

    public boolean f() {
        return this.f1225c0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0358  */
    /* JADX WARN: Code duplicated, block: B:197:0x035c  */
    /* JADX WARN: Code duplicated, block: B:198:0x035e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:204:0x0370  */
    /* JADX WARN: Code duplicated, block: B:206:0x038f  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:216:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x03be  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:238:0x03f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:245:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:248:0x0403  */
    /* JADX WARN: Code duplicated, block: B:250:0x0407  */
    /* JADX WARN: Code duplicated, block: B:252:0x040b  */
    /* JADX WARN: Code duplicated, block: B:253:0x040d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0415  */
    /* JADX WARN: Code duplicated, block: B:258:0x041b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x0433 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x0435  */
    /* JADX WARN: Code duplicated, block: B:266:0x043a  */
    /* JADX WARN: Code duplicated, block: B:268:0x043d  */
    /* JADX WARN: Code duplicated, block: B:270:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x044b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0455  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:290:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:320:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0089 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00db  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    /* JADX WARN: Code duplicated, block: B:81:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x013d  */
    /* JADX WARN: Code duplicated, block: B:94:0x017b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0182 A[ADDED_TO_REGION] */
    public final void g(androidx.constraintlayout.solver.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z14, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        int i18;
        boolean z21;
        int iMin;
        int i19;
        int i20;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        SolverVariable solverVariableK;
        SolverVariable solverVariableK2;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable3;
        boolean z22;
        int i21;
        boolean z23;
        boolean z24;
        int i22;
        int i23;
        boolean z25;
        ConstraintWidget constraintWidget;
        int i24;
        boolean z26;
        int iMin2;
        int i25;
        int iE;
        int i26;
        int i27;
        HashSet<ConstraintAnchor> hashSet;
        int i28;
        int i29;
        boolean z27;
        boolean z28;
        cVar = cVar;
        int i30 = i16;
        int i31 = i17;
        SolverVariable solverVariableK3 = cVar.k(constraintAnchor);
        SolverVariable solverVariableK4 = cVar.k(constraintAnchor2);
        SolverVariable solverVariableK5 = cVar.k(constraintAnchor.f1215f);
        SolverVariable solverVariableK6 = cVar.k(constraintAnchor2.f1215f);
        boolean zH = constraintAnchor.h();
        boolean zH2 = constraintAnchor2.h();
        boolean zH3 = this.K.h();
        int i32 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i32++;
        }
        int i33 = i32;
        int i34 = z15 ? 3 : i14;
        int i35 = a.f1260b[dimensionBehaviour.ordinal()];
        if (i35 != 1 && i35 != 2 && i35 != 3 && i35 == 4) {
            i18 = i34;
            z21 = i18 != 4;
            if (this.f1225c0 == 8) {
                iMin = 0;
                z21 = false;
            } else {
                iMin = i11;
            }
            if (z20) {
                if (zH && !zH2 && !zH3) {
                    cVar.d(solverVariableK3, i10);
                } else if (zH && !zH2) {
                    i19 = 8;
                    cVar.e(solverVariableK3, solverVariableK5, constraintAnchor.e(), 8);
                }
                i19 = 8;
            } else {
                i19 = 8;
            }
            if (!z21) {
                if (i33 != 2 || z15 || (i18 != 1 && i18 != 0)) {
                    if (i30 == -2) {
                        i30 = iMin;
                    }
                    if (i31 == -2) {
                        i31 = iMin;
                    }
                    if (iMin > 0 && i18 != 1) {
                        iMin = 0;
                    }
                    if (i30 > 0) {
                        cVar.f(solverVariableK4, solverVariableK3, i30, 8);
                        iMin = Math.max(iMin, i30);
                    }
                    if (i31 > 0) {
                        if (z11 || i18 != 1) {
                            cVar.g(solverVariableK4, solverVariableK3, i31, 8);
                        }
                        iMin = Math.min(iMin, i31);
                    }
                    if (i18 == 1) {
                        if (z11) {
                            cVar.e(solverVariableK4, solverVariableK3, iMin, 8);
                        } else if (z17) {
                            cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                            cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                        } else {
                            cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                            cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                        }
                    } else if (i18 == 2) {
                        type = ConstraintAnchor.Type.TOP;
                        type2 = constraintAnchor.f1214e;
                        if (type2 != type || type2 == ConstraintAnchor.Type.BOTTOM) {
                            solverVariableK = cVar.k(this.P.m(type));
                            solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.BOTTOM));
                        } else {
                            solverVariableK = cVar.k(this.P.m(ConstraintAnchor.Type.LEFT));
                            solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.RIGHT));
                        }
                        androidx.constraintlayout.solver.b bVarL = cVar.l();
                        bVarL.f1185d.f(solverVariableK4, -1.0f);
                        bVarL.f1185d.f(solverVariableK3, 1.0f);
                        bVarL.f1185d.f(solverVariableK2, f11);
                        bVarL.f1185d.f(solverVariableK, -f11);
                        cVar.c(bVarL);
                        i20 = i30;
                    } else {
                        i20 = i30;
                        z13 = true;
                    }
                    if (z20 || z17) {
                        boolean z29 = z13;
                        if (i33 >= 2 && z11 && z29) {
                            cVar.f(solverVariableK3, solverVariable, 0, 8);
                            ConstraintAnchor constraintAnchor4 = this.H;
                            boolean z30 = z10 || constraintAnchor4.f1215f == null;
                            if (!z10 && (constraintAnchor3 = constraintAnchor4.f1215f) != null) {
                                ConstraintWidget constraintWidget2 = constraintAnchor3.f1213d;
                                if (constraintWidget2.S != 0.0f) {
                                    DimensionBehaviour[] dimensionBehaviourArr = constraintWidget2.O;
                                    DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                                    DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                                        z30 = true;
                                        if (dimensionBehaviourArr[1] != dimensionBehaviour3) {
                                            z30 = false;
                                        }
                                    } else {
                                        z30 = false;
                                    }
                                } else {
                                    z30 = false;
                                }
                            }
                            if (z30) {
                                cVar.f(solverVariable2, solverVariableK4, 0, 8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ((!zH && !zH2 && !zH3) || (zH && !zH2)) {
                        solverVariable3 = solverVariableK6;
                    } else {
                        if (zH || !zH2) {
                            solverVariable3 = solverVariableK6;
                            if (zH && zH2) {
                                ConstraintWidget constraintWidget3 = constraintAnchor.f1215f.f1213d;
                                ConstraintWidget constraintWidget4 = constraintAnchor2.f1215f.f1213d;
                                z13 = z13;
                                ConstraintWidget constraintWidget5 = this.P;
                                int i36 = 6;
                                if (z21) {
                                    if (i18 == 0) {
                                        if (i31 != 0 || i20 != 0) {
                                            z27 = true;
                                            z28 = false;
                                            z23 = true;
                                            i23 = 5;
                                            i22 = 5;
                                        } else if (solverVariableK5.f1165f && solverVariable3.f1165f) {
                                            cVar.e(solverVariableK3, solverVariableK5, constraintAnchor.e(), 8);
                                            cVar.e(solverVariableK4, solverVariable3, -constraintAnchor2.e(), 8);
                                            return;
                                        } else {
                                            z27 = false;
                                            z28 = true;
                                            z23 = false;
                                            i23 = 8;
                                            i22 = 8;
                                        }
                                        if ((constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget4 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                            i22 = 4;
                                        }
                                        z22 = z27;
                                        z24 = z28;
                                        i21 = 6;
                                        i18 = i18;
                                    } else if (i18 == 1) {
                                        cVar = cVar;
                                        i18 = i18;
                                        solverVariableK3 = solverVariableK3;
                                        solverVariableK4 = solverVariableK4;
                                        z22 = true;
                                        i21 = 6;
                                        z23 = true;
                                        z24 = false;
                                        i22 = 4;
                                        i23 = 8;
                                    } else {
                                        if (i18 == 3) {
                                            i18 = i18;
                                            if (this.f1253u == -1) {
                                                if (z18) {
                                                    cVar = cVar;
                                                    solverVariable2 = solverVariable2;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = z11 ? 5 : 4;
                                                } else {
                                                    cVar = cVar;
                                                    solverVariable2 = solverVariable2;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = 8;
                                                }
                                                z23 = true;
                                                z24 = true;
                                                i22 = 5;
                                                i23 = 8;
                                            } else if (z15) {
                                                if (i15 == 2 || i15 == 1) {
                                                    i28 = 5;
                                                    i29 = 4;
                                                } else {
                                                    i28 = 8;
                                                    i29 = 5;
                                                }
                                                i23 = i28;
                                                i22 = i29;
                                                solverVariableK3 = solverVariableK3;
                                                solverVariableK4 = solverVariableK4;
                                                z22 = true;
                                                i21 = 6;
                                                z23 = true;
                                                z24 = true;
                                                cVar = cVar;
                                            } else {
                                                if (i31 > 0) {
                                                    cVar = cVar;
                                                    solverVariable2 = solverVariable2;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = 6;
                                                    z23 = true;
                                                    z24 = true;
                                                    i22 = 5;
                                                } else if (i31 != 0 || i20 != 0) {
                                                    cVar = cVar;
                                                    solverVariable2 = solverVariable2;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = 6;
                                                    z23 = true;
                                                    z24 = true;
                                                    i22 = 4;
                                                } else if (z18) {
                                                    solverVariable2 = solverVariable2;
                                                    i23 = (constraintWidget3 == constraintWidget5 || constraintWidget4 == constraintWidget5) ? 5 : 4;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = 6;
                                                    z23 = true;
                                                    z24 = true;
                                                    i22 = 4;
                                                    cVar = cVar;
                                                } else {
                                                    cVar = cVar;
                                                    solverVariable2 = solverVariable2;
                                                    solverVariableK3 = solverVariableK3;
                                                    solverVariableK4 = solverVariableK4;
                                                    solverVariableK5 = solverVariableK5;
                                                    z22 = true;
                                                    i21 = 6;
                                                    z23 = true;
                                                    z24 = true;
                                                    i22 = 8;
                                                }
                                                i23 = 5;
                                            }
                                        } else {
                                            z22 = false;
                                            i21 = 6;
                                            z23 = false;
                                        }
                                        if (z23 || solverVariableK5 != solverVariable3 || constraintWidget3 == constraintWidget5) {
                                            z25 = true;
                                        } else {
                                            z23 = false;
                                            z25 = false;
                                        }
                                        if (z22) {
                                            if (z21 && !z16 && !z18 && solverVariableK5 == solverVariable && solverVariable3 == solverVariable2) {
                                                i21 = 8;
                                                z26 = false;
                                                z25 = false;
                                                i24 = 8;
                                            } else {
                                                i24 = i23;
                                                z26 = z11;
                                            }
                                            SolverVariable solverVariable4 = solverVariableK5;
                                            constraintWidget = constraintWidget4;
                                            cVar.b(solverVariableK3, solverVariable4, constraintAnchor.e(), f10, solverVariable3, solverVariableK4, constraintAnchor2.e(), i21);
                                            solverVariableK5 = solverVariable4;
                                        } else {
                                            constraintWidget = constraintWidget4;
                                            i24 = i23;
                                            z26 = z11;
                                        }
                                        if (this.f1225c0 != 8 && ((hashSet = constraintAnchor2.f1210a) == null || hashSet.size() <= 0)) {
                                            return;
                                        }
                                        if (z23) {
                                            if (z26 || solverVariableK5 == solverVariable3 || z21 || !((constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a))) {
                                                i27 = i24;
                                            } else {
                                                i27 = 6;
                                            }
                                            cVar.f(solverVariableK3, solverVariableK5, constraintAnchor.e(), i27);
                                            cVar.g(solverVariableK4, solverVariable3, -constraintAnchor2.e(), i27);
                                            i24 = i27;
                                        }
                                        if (z26 || !z19 || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a)) {
                                            iMin2 = i22;
                                            i25 = i24;
                                        } else {
                                            iMin2 = 6;
                                            i25 = 6;
                                            z25 = true;
                                        }
                                        if (z25) {
                                            if (z24 && (!z18 || z12)) {
                                                if (constraintWidget3 != constraintWidget5 && constraintWidget != constraintWidget5) {
                                                    i36 = iMin2;
                                                }
                                                if ((constraintWidget3 instanceof f) || (constraintWidget instanceof f)) {
                                                    i36 = 5;
                                                }
                                                if ((constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                    i36 = 5;
                                                }
                                                if (z18) {
                                                    i26 = 5;
                                                } else {
                                                    i26 = i36;
                                                }
                                                iMin2 = Math.max(i26, iMin2);
                                            }
                                            if (z26) {
                                                iMin2 = Math.min(i25, iMin2);
                                                if (z15 && !z18 && (constraintWidget3 == constraintWidget5 || constraintWidget == constraintWidget5)) {
                                                    iMin2 = 4;
                                                }
                                            }
                                            cVar.e(solverVariableK3, solverVariableK5, constraintAnchor.e(), iMin2);
                                            cVar.e(solverVariableK4, solverVariable3, -constraintAnchor2.e(), iMin2);
                                        }
                                        if (z26) {
                                            if (solverVariable == solverVariableK5) {
                                                iE = constraintAnchor.e();
                                            } else {
                                                iE = 0;
                                            }
                                            if (solverVariableK5 != solverVariable) {
                                                cVar.f(solverVariableK3, solverVariable, iE, 5);
                                            }
                                        }
                                        if (z26 && z21 && i12 == 0 && i20 == 0) {
                                            if (z21 || i18 != 3) {
                                                cVar.f(solverVariableK4, solverVariableK3, 0, 5);
                                            } else {
                                                cVar.f(solverVariableK4, solverVariableK3, 0, 8);
                                            }
                                        }
                                    }
                                    solverVariable2 = solverVariable2;
                                    if (z23) {
                                        z25 = true;
                                    } else {
                                        z25 = true;
                                    }
                                    if (z22) {
                                        if (z21) {
                                            i24 = i23;
                                            z26 = z11;
                                        } else {
                                            i24 = i23;
                                            z26 = z11;
                                        }
                                        SolverVariable solverVariable5 = solverVariableK5;
                                        constraintWidget = constraintWidget4;
                                        cVar.b(solverVariableK3, solverVariable5, constraintAnchor.e(), f10, solverVariable3, solverVariableK4, constraintAnchor2.e(), i21);
                                        solverVariableK5 = solverVariable5;
                                    } else {
                                        constraintWidget = constraintWidget4;
                                        i24 = i23;
                                        z26 = z11;
                                    }
                                    if (this.f1225c0 != 8) {
                                    }
                                    if (z23) {
                                        if (z26) {
                                            i27 = i24;
                                        } else {
                                            i27 = i24;
                                        }
                                        cVar.f(solverVariableK3, solverVariableK5, constraintAnchor.e(), i27);
                                        cVar.g(solverVariableK4, solverVariable3, -constraintAnchor2.e(), i27);
                                        i24 = i27;
                                    }
                                    if (z26) {
                                        iMin2 = i22;
                                        i25 = i24;
                                    } else {
                                        iMin2 = i22;
                                        i25 = i24;
                                    }
                                    if (z25) {
                                        if (z24) {
                                            if (constraintWidget3 != constraintWidget5) {
                                                i36 = iMin2;
                                            }
                                            if (constraintWidget3 instanceof f) {
                                                i36 = 5;
                                            } else {
                                                i36 = 5;
                                            }
                                            if (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) {
                                                i36 = 5;
                                            } else {
                                                i36 = 5;
                                            }
                                            if (z18) {
                                                i26 = 5;
                                            } else {
                                                i26 = i36;
                                            }
                                            iMin2 = Math.max(i26, iMin2);
                                        }
                                        if (z26) {
                                            iMin2 = Math.min(i25, iMin2);
                                            if (z15) {
                                                iMin2 = 4;
                                            }
                                        }
                                        cVar.e(solverVariableK3, solverVariableK5, constraintAnchor.e(), iMin2);
                                        cVar.e(solverVariableK4, solverVariable3, -constraintAnchor2.e(), iMin2);
                                    }
                                    if (z26) {
                                        if (solverVariable == solverVariableK5) {
                                            iE = constraintAnchor.e();
                                        } else {
                                            iE = 0;
                                        }
                                        if (solverVariableK5 != solverVariable) {
                                            cVar.f(solverVariableK3, solverVariable, iE, 5);
                                        }
                                    }
                                    if (z26) {
                                        if (z21) {
                                            cVar.f(solverVariableK4, solverVariableK3, 0, 5);
                                        } else {
                                            cVar.f(solverVariableK4, solverVariableK3, 0, 5);
                                        }
                                    }
                                } else {
                                    if (solverVariableK5.f1165f && solverVariable3.f1165f) {
                                        cVar.b(solverVariableK3, solverVariableK5, constraintAnchor.e(), f10, solverVariable3, solverVariableK4, constraintAnchor2.e(), 8);
                                        if (z11 && z13) {
                                            int iE2 = constraintAnchor2.f1215f != null ? constraintAnchor2.e() : 0;
                                            if (solverVariable3 != solverVariable2) {
                                                cVar.f(solverVariable2, solverVariableK4, iE2, 5);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    z22 = true;
                                    i21 = 6;
                                    z23 = true;
                                }
                                z24 = false;
                                i22 = 4;
                                i23 = 5;
                                if (z23) {
                                    z25 = true;
                                } else {
                                    z25 = true;
                                }
                                if (z22) {
                                    if (z21) {
                                        i24 = i23;
                                        z26 = z11;
                                    } else {
                                        i24 = i23;
                                        z26 = z11;
                                    }
                                    SolverVariable solverVariable6 = solverVariableK5;
                                    constraintWidget = constraintWidget4;
                                    cVar.b(solverVariableK3, solverVariable6, constraintAnchor.e(), f10, solverVariable3, solverVariableK4, constraintAnchor2.e(), i21);
                                    solverVariableK5 = solverVariable6;
                                } else {
                                    constraintWidget = constraintWidget4;
                                    i24 = i23;
                                    z26 = z11;
                                }
                                if (this.f1225c0 != 8) {
                                }
                                if (z23) {
                                    if (z26) {
                                        i27 = i24;
                                    } else {
                                        i27 = i24;
                                    }
                                    cVar.f(solverVariableK3, solverVariableK5, constraintAnchor.e(), i27);
                                    cVar.g(solverVariableK4, solverVariable3, -constraintAnchor2.e(), i27);
                                    i24 = i27;
                                }
                                if (z26) {
                                    iMin2 = i22;
                                    i25 = i24;
                                } else {
                                    iMin2 = i22;
                                    i25 = i24;
                                }
                                if (z25) {
                                    if (z24) {
                                        if (constraintWidget3 != constraintWidget5) {
                                            i36 = iMin2;
                                        }
                                        if (constraintWidget3 instanceof f) {
                                            i36 = 5;
                                        } else {
                                            i36 = 5;
                                        }
                                        if (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) {
                                            i36 = 5;
                                        } else {
                                            i36 = 5;
                                        }
                                        if (z18) {
                                            i26 = 5;
                                        } else {
                                            i26 = i36;
                                        }
                                        iMin2 = Math.max(i26, iMin2);
                                    }
                                    if (z26) {
                                        iMin2 = Math.min(i25, iMin2);
                                        if (z15) {
                                            iMin2 = 4;
                                        }
                                    }
                                    cVar.e(solverVariableK3, solverVariableK5, constraintAnchor.e(), iMin2);
                                    cVar.e(solverVariableK4, solverVariable3, -constraintAnchor2.e(), iMin2);
                                }
                                if (z26) {
                                    if (solverVariable == solverVariableK5) {
                                        iE = constraintAnchor.e();
                                    } else {
                                        iE = 0;
                                    }
                                    if (solverVariableK5 != solverVariable) {
                                        cVar.f(solverVariableK3, solverVariable, iE, 5);
                                    }
                                }
                                if (z26) {
                                    if (z21) {
                                        cVar.f(solverVariableK4, solverVariableK3, 0, 5);
                                    } else {
                                        cVar.f(solverVariableK4, solverVariableK3, 0, 5);
                                    }
                                }
                            }
                            if (z26 || !z13) {
                                return;
                            }
                            int iE3 = constraintAnchor2.f1215f != null ? constraintAnchor2.e() : 0;
                            if (solverVariable3 != solverVariable2) {
                                cVar.f(solverVariable2, solverVariableK4, iE3, 5);
                                return;
                            }
                            return;
                        }
                        solverVariable3 = solverVariableK6;
                        cVar.e(solverVariableK4, solverVariable3, -constraintAnchor2.e(), 8);
                        if (z11) {
                            cVar.f(solverVariableK3, solverVariable, 0, 5);
                        }
                    }
                    z26 = z11;
                    if (z26) {
                        return;
                    } else {
                        return;
                    }
                }
                int iMax = Math.max(i30, iMin);
                if (i31 > 0) {
                    iMax = Math.min(i31, iMax);
                }
                cVar.e(solverVariableK4, solverVariableK3, iMax, 8);
                i20 = i30;
                z21 = false;
                if (z20) {
                }
                boolean z210 = z13;
                if (i33 >= 2) {
                }
            }
            if (z14) {
                cVar.e(solverVariableK4, solverVariableK3, 0, 3);
                if (i12 > 0) {
                    cVar.f(solverVariableK4, solverVariableK3, i12, i19);
                }
                if (i13 < Integer.MAX_VALUE) {
                    cVar.g(solverVariableK4, solverVariableK3, i13, i19);
                }
            } else {
                cVar.e(solverVariableK4, solverVariableK3, iMin, i19);
            }
            z13 = z13;
            i20 = i30;
            if (z20) {
            }
            boolean z211 = z13;
            if (i33 >= 2) {
            }
        }
        i18 = i34;
        if (this.f1225c0 == 8) {
            iMin = 0;
            z21 = false;
        } else {
            iMin = i11;
        }
        if (z20) {
            i19 = 8;
        } else if (zH) {
            if (zH) {
                i19 = 8;
            } else {
                i19 = 8;
            }
        } else if (zH) {
            i19 = 8;
        } else {
            i19 = 8;
        }
        if (!z21) {
            if (i33 != 2) {
                if (i30 == -2) {
                    i30 = iMin;
                }
                if (i31 == -2) {
                    i31 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i30 > 0) {
                    cVar.f(solverVariableK4, solverVariableK3, i30, 8);
                    iMin = Math.max(iMin, i30);
                }
                if (i31 > 0) {
                    if (z11) {
                        cVar.g(solverVariableK4, solverVariableK3, i31, 8);
                    } else {
                        cVar.g(solverVariableK4, solverVariableK3, i31, 8);
                    }
                    iMin = Math.min(iMin, i31);
                }
                if (i18 == 1) {
                    if (z11) {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 8);
                    } else if (z17) {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                        cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                    } else {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                        cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                    }
                } else if (i18 == 2) {
                    type = ConstraintAnchor.Type.TOP;
                    type2 = constraintAnchor.f1214e;
                    if (type2 != type) {
                        solverVariableK = cVar.k(this.P.m(type));
                        solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableK = cVar.k(this.P.m(type));
                        solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.BOTTOM));
                    }
                    androidx.constraintlayout.solver.b bVarL2 = cVar.l();
                    bVarL2.f1185d.f(solverVariableK4, -1.0f);
                    bVarL2.f1185d.f(solverVariableK3, 1.0f);
                    bVarL2.f1185d.f(solverVariableK2, f11);
                    bVarL2.f1185d.f(solverVariableK, -f11);
                    cVar.c(bVarL2);
                    i20 = i30;
                    z21 = false;
                } else {
                    i20 = i30;
                    z13 = true;
                }
            } else {
                if (i30 == -2) {
                    i30 = iMin;
                }
                if (i31 == -2) {
                    i31 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i30 > 0) {
                    cVar.f(solverVariableK4, solverVariableK3, i30, 8);
                    iMin = Math.max(iMin, i30);
                }
                if (i31 > 0) {
                    if (z11) {
                        cVar.g(solverVariableK4, solverVariableK3, i31, 8);
                    } else {
                        cVar.g(solverVariableK4, solverVariableK3, i31, 8);
                    }
                    iMin = Math.min(iMin, i31);
                }
                if (i18 == 1) {
                    if (z11) {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 8);
                    } else if (z17) {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                        cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                    } else {
                        cVar.e(solverVariableK4, solverVariableK3, iMin, 5);
                        cVar.g(solverVariableK4, solverVariableK3, iMin, 8);
                    }
                } else if (i18 == 2) {
                    type = ConstraintAnchor.Type.TOP;
                    type2 = constraintAnchor.f1214e;
                    if (type2 != type) {
                        solverVariableK = cVar.k(this.P.m(type));
                        solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableK = cVar.k(this.P.m(type));
                        solverVariableK2 = cVar.k(this.P.m(ConstraintAnchor.Type.BOTTOM));
                    }
                    androidx.constraintlayout.solver.b bVarL3 = cVar.l();
                    bVarL3.f1185d.f(solverVariableK4, -1.0f);
                    bVarL3.f1185d.f(solverVariableK3, 1.0f);
                    bVarL3.f1185d.f(solverVariableK2, f11);
                    bVarL3.f1185d.f(solverVariableK, -f11);
                    cVar.c(bVarL3);
                    i20 = i30;
                    z21 = false;
                } else {
                    i20 = i30;
                    z13 = true;
                }
            }
            if (z20) {
            }
            boolean z212 = z13;
            if (i33 >= 2) {
            }
        }
        if (z14) {
            cVar.e(solverVariableK4, solverVariableK3, 0, 3);
            if (i12 > 0) {
                cVar.f(solverVariableK4, solverVariableK3, i12, i19);
            }
            if (i13 < Integer.MAX_VALUE) {
                cVar.g(solverVariableK4, solverVariableK3, i13, i19);
            }
        } else {
            cVar.e(solverVariableK4, solverVariableK3, iMin, i19);
        }
        z13 = z13;
        i20 = i30;
        if (z20) {
        }
        boolean z213 = z13;
        if (i33 >= 2) {
        }
    }

    public final void h(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z10;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    h(type6, constraintWidget, type2, 0);
                    h(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    m(type5).a(constraintWidget.m(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    h(type7, constraintWidget, type2, 0);
                    h(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    m(type5).a(constraintWidget.m(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorM = m(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorM2 = m(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorM3 = m(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorM4 = m(type11);
            boolean z11 = true;
            if ((constraintAnchorM == null || !constraintAnchorM.h()) && (constraintAnchorM2 == null || !constraintAnchorM2.h())) {
                h(type8, constraintWidget, type8, 0);
                h(type9, constraintWidget, type9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((constraintAnchorM3 == null || !constraintAnchorM3.h()) && (constraintAnchorM4 == null || !constraintAnchorM4.h())) {
                h(type10, constraintWidget, type10, 0);
                h(type11, constraintWidget, type11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                m(type5).a(constraintWidget.m(type5), 0);
                return;
            }
            if (z10) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                m(type12).a(constraintWidget.m(type12), 0);
                return;
            } else {
                if (z11) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    m(type13).a(constraintWidget.m(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorM5 = m(type4);
            ConstraintAnchor constraintAnchorM6 = constraintWidget.m(type2);
            ConstraintAnchor constraintAnchorM7 = m(ConstraintAnchor.Type.RIGHT);
            constraintAnchorM5.a(constraintAnchorM6, 0);
            constraintAnchorM7.a(constraintAnchorM6, 0);
            m(type14).a(constraintAnchorM6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorM8 = constraintWidget.m(type2);
            m(type3).a(constraintAnchorM8, 0);
            m(ConstraintAnchor.Type.BOTTOM).a(constraintAnchorM8, 0);
            m(type15).a(constraintAnchorM8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            m(type16).a(constraintWidget.m(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            m(type17).a(constraintWidget.m(type17), 0);
            m(type14).a(constraintWidget.m(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            m(type18).a(constraintWidget.m(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            m(type19).a(constraintWidget.m(type19), 0);
            m(type15).a(constraintWidget.m(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorM9 = m(type);
        ConstraintAnchor constraintAnchorM10 = constraintWidget.m(type2);
        if (constraintAnchorM9.i(constraintAnchorM10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorM11 = m(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorM12 = m(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorM11 != null) {
                    constraintAnchorM11.j();
                }
                if (constraintAnchorM12 != null) {
                    constraintAnchorM12.j();
                }
                i10 = 0;
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorM13 = m(type20);
                if (constraintAnchorM13 != null) {
                    constraintAnchorM13.j();
                }
                ConstraintAnchor constraintAnchorM14 = m(type5);
                if (constraintAnchorM14.f1215f != constraintAnchorM10) {
                    constraintAnchorM14.j();
                }
                ConstraintAnchor constraintAnchorF = m(type).f();
                ConstraintAnchor constraintAnchorM15 = m(type15);
                if (constraintAnchorM15.h()) {
                    constraintAnchorF.j();
                    constraintAnchorM15.j();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorM16 = m(type5);
                if (constraintAnchorM16.f1215f != constraintAnchorM10) {
                    constraintAnchorM16.j();
                }
                ConstraintAnchor constraintAnchorF2 = m(type).f();
                ConstraintAnchor constraintAnchorM17 = m(type14);
                if (constraintAnchorM17.h()) {
                    constraintAnchorF2.j();
                    constraintAnchorM17.j();
                }
            }
            constraintAnchorM9.a(constraintAnchorM10, i10);
        }
    }

    public final void i(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        if (constraintAnchor.f1213d == this) {
            h(constraintAnchor.f1214e, constraintAnchor2.f1213d, constraintAnchor2.f1214e, i10);
        }
    }

    public void j(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.f1238j = constraintWidget.f1238j;
        this.f1240k = constraintWidget.f1240k;
        this.f1242l = constraintWidget.f1242l;
        this.f1244m = constraintWidget.f1244m;
        int[] iArr = constraintWidget.f1246n;
        int i10 = iArr[0];
        int[] iArr2 = this.f1246n;
        iArr2[0] = i10;
        iArr2[1] = iArr[1];
        this.f1247o = constraintWidget.f1247o;
        this.f1248p = constraintWidget.f1248p;
        this.f1250r = constraintWidget.f1250r;
        this.f1251s = constraintWidget.f1251s;
        this.f1252t = constraintWidget.f1252t;
        this.f1253u = constraintWidget.f1253u;
        this.f1254v = constraintWidget.f1254v;
        int[] iArr3 = constraintWidget.f1255w;
        this.f1255w = Arrays.copyOf(iArr3, iArr3.length);
        this.f1256x = constraintWidget.f1256x;
        this.f1257y = constraintWidget.f1257y;
        this.f1258z = constraintWidget.f1258z;
        this.D.j();
        this.E.j();
        this.F.j();
        this.G.j();
        this.H.j();
        this.I.j();
        this.J.j();
        this.K.j();
        this.O = (DimensionBehaviour[]) Arrays.copyOf(this.O, 2);
        this.P = this.P == null ? null : map.get(constraintWidget.P);
        this.Q = constraintWidget.Q;
        this.R = constraintWidget.R;
        this.S = constraintWidget.S;
        this.T = constraintWidget.T;
        this.U = constraintWidget.U;
        this.V = constraintWidget.V;
        this.W = constraintWidget.W;
        this.X = constraintWidget.X;
        this.Y = constraintWidget.Y;
        this.Z = constraintWidget.Z;
        this.f1221a0 = constraintWidget.f1221a0;
        this.f1223b0 = constraintWidget.f1223b0;
        this.f1225c0 = constraintWidget.f1225c0;
        this.f1227d0 = constraintWidget.f1227d0;
        this.f1229e0 = constraintWidget.f1229e0;
        this.f1231f0 = constraintWidget.f1231f0;
        float[] fArr = constraintWidget.f1233g0;
        float f10 = fArr[0];
        float[] fArr2 = this.f1233g0;
        fArr2[0] = f10;
        fArr2[1] = fArr[1];
        ConstraintWidget[] constraintWidgetArr = constraintWidget.f1235h0;
        ConstraintWidget constraintWidget2 = constraintWidgetArr[0];
        ConstraintWidget[] constraintWidgetArr2 = this.f1235h0;
        constraintWidgetArr2[0] = constraintWidget2;
        constraintWidgetArr2[1] = constraintWidgetArr[1];
        ConstraintWidget[] constraintWidgetArr3 = constraintWidget.f1237i0;
        ConstraintWidget constraintWidget3 = constraintWidgetArr3[0];
        ConstraintWidget[] constraintWidgetArr4 = this.f1237i0;
        constraintWidgetArr4[0] = constraintWidget3;
        constraintWidgetArr4[1] = constraintWidgetArr3[1];
        ConstraintWidget constraintWidget4 = constraintWidget.f1239j0;
        this.f1239j0 = constraintWidget4 == null ? null : map.get(constraintWidget4);
        ConstraintWidget constraintWidget5 = constraintWidget.f1241k0;
        this.f1241k0 = constraintWidget5 != null ? map.get(constraintWidget5) : null;
    }

    public final void k(androidx.constraintlayout.solver.c cVar) {
        cVar.k(this.D);
        cVar.k(this.E);
        cVar.k(this.F);
        cVar.k(this.G);
        if (this.W > 0) {
            cVar.k(this.H);
        }
    }

    public final void l() {
        if (this.f1226d == null) {
            this.f1226d = new k(this);
        }
        if (this.f1228e == null) {
            this.f1228e = new m(this);
        }
    }

    public ConstraintAnchor m(ConstraintAnchor.Type type) {
        switch (a.f1259a[type.ordinal()]) {
            case 1:
                return this.D;
            case 2:
                return this.E;
            case 3:
                return this.F;
            case 4:
                return this.G;
            case 5:
                return this.H;
            case 6:
                return this.K;
            case 7:
                return this.I;
            case 8:
                return this.J;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final DimensionBehaviour n(int i10) {
        if (i10 == 0) {
            return this.O[0];
        }
        if (i10 == 1) {
            return this.O[1];
        }
        return null;
    }

    public final int o() {
        if (this.f1225c0 == 8) {
            return 0;
        }
        return this.R;
    }

    public final ConstraintWidget p(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.G).f1215f) != null && constraintAnchor2.f1215f == constraintAnchor) {
                return constraintAnchor2.f1213d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.F;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1215f;
        if (constraintAnchor4 == null || constraintAnchor4.f1215f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1213d;
    }

    public final ConstraintWidget q(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.E).f1215f) != null && constraintAnchor2.f1215f == constraintAnchor) {
                return constraintAnchor2.f1213d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.D;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1215f;
        if (constraintAnchor4 == null || constraintAnchor4.f1215f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1213d;
    }

    public final int r() {
        if (this.f1225c0 == 8) {
            return 0;
        }
        return this.Q;
    }

    public final int s() {
        ConstraintWidget constraintWidget = this.P;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.U : ((d) constraintWidget).f1348t0 + this.U;
    }

    public final int t() {
        ConstraintWidget constraintWidget = this.P;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.V : ((d) constraintWidget).f1349u0 + this.V;
    }

    public String toString() {
        String strB = CodeInputView.EMPTY_TEXT;
        StringBuilder sbA = m0.b.a(CodeInputView.EMPTY_TEXT);
        if (this.f1227d0 != null) {
            strB = a0.b(new StringBuilder("id: "), this.f1227d0, " ");
        }
        sbA.append(strB);
        sbA.append("(");
        sbA.append(this.U);
        sbA.append(", ");
        sbA.append(this.V);
        sbA.append(") - (");
        sbA.append(this.Q);
        sbA.append(" x ");
        return com.alibaba.fastjson.serializer.b.c(this.R, ")", sbA);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    public final boolean u(int i10) {
        if (i10 == 0) {
            if ((this.D.f1215f != null ? 1 : 0) + (this.F.f1215f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.E.f1215f != null ? 1 : 0) + (this.G.f1215f != null ? 1 : 0) + (this.H.f1215f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public final void v(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
        m(type).b(constraintWidget.m(type2), i10, i11, true);
    }

    public final boolean w(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i11 = i10 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.L;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1215f;
        return (constraintAnchor4 == null || constraintAnchor4.f1215f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i11 + 1]).f1215f) == null || constraintAnchor2.f1215f != constraintAnchor) ? false : true;
    }

    public final boolean x() {
        ConstraintAnchor constraintAnchor = this.D;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
        if (constraintAnchor2 != null && constraintAnchor2.f1215f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.F;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1215f;
        return constraintAnchor4 != null && constraintAnchor4.f1215f == constraintAnchor3;
    }

    public final boolean y() {
        ConstraintAnchor constraintAnchor = this.E;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1215f;
        if (constraintAnchor2 != null && constraintAnchor2.f1215f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.G;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1215f;
        return constraintAnchor4 != null && constraintAnchor4.f1215f == constraintAnchor3;
    }

    public final boolean z() {
        return this.f1232g && this.f1225c0 != 8;
    }
}
