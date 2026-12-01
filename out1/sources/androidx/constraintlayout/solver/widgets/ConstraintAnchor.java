package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ConstraintAnchor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintWidget f1213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Type f1214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConstraintAnchor f1215f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable f1218i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<ConstraintAnchor> f1210a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1216g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1217h = -1;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1219a;

        static {
            int[] iArr = new int[Type.values().length];
            f1219a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1219a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1219a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1219a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1219a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1219a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1219a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1219a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1219a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f1213d = constraintWidget;
        this.f1214e = type;
    }

    public final void a(ConstraintAnchor constraintAnchor, int i10) {
        b(constraintAnchor, i10, -1, false);
    }

    public final boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            j();
            return true;
        }
        if (!z10 && !i(constraintAnchor)) {
            return false;
        }
        this.f1215f = constraintAnchor;
        if (constraintAnchor.f1210a == null) {
            constraintAnchor.f1210a = new HashSet<>();
        }
        HashSet<ConstraintAnchor> hashSet = this.f1215f.f1210a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i10 > 0) {
            this.f1216g = i10;
        } else {
            this.f1216g = 0;
        }
        this.f1217h = i11;
        return true;
    }

    public final void c(int i10, n nVar, ArrayList arrayList) {
        HashSet<ConstraintAnchor> hashSet = this.f1210a;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.solver.widgets.analyzer.h.a(it.next().f1213d, i10, arrayList, nVar);
            }
        }
    }

    public final int d() {
        if (this.f1212c) {
            return this.f1211b;
        }
        return 0;
    }

    public final int e() {
        ConstraintAnchor constraintAnchor;
        if (this.f1213d.f1225c0 == 8) {
            return 0;
        }
        int i10 = this.f1217h;
        return (i10 <= -1 || (constraintAnchor = this.f1215f) == null || constraintAnchor.f1213d.f1225c0 != 8) ? this.f1216g : i10;
    }

    public final ConstraintAnchor f() {
        int[] iArr = a.f1219a;
        Type type = this.f1214e;
        int i10 = iArr[type.ordinal()];
        ConstraintWidget constraintWidget = this.f1213d;
        switch (i10) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return constraintWidget.F;
            case 3:
                return constraintWidget.D;
            case 4:
                return constraintWidget.G;
            case 5:
                return constraintWidget.E;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final boolean g() {
        HashSet<ConstraintAnchor> hashSet = this.f1210a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f1215f != null;
    }

    public final boolean i(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type type = this.f1214e;
        ConstraintWidget constraintWidget = constraintAnchor.f1213d;
        Type type2 = constraintAnchor.f1214e;
        if (type2 == type) {
            return type != Type.BASELINE || (constraintWidget.f1257y && this.f1213d.f1257y);
        }
        switch (a.f1219a[type.ordinal()]) {
            case 1:
                return (type2 == Type.BASELINE || type2 == Type.CENTER_X || type2 == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = type2 == Type.LEFT || type2 == Type.RIGHT;
                if (constraintWidget instanceof f) {
                    return z10 || type2 == Type.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = type2 == Type.TOP || type2 == Type.BOTTOM;
                if (constraintWidget instanceof f) {
                    return z11 || type2 == Type.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final void j() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f1215f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f1210a) != null) {
            hashSet.remove(this);
            if (this.f1215f.f1210a.size() == 0) {
                this.f1215f.f1210a = null;
            }
        }
        this.f1210a = null;
        this.f1215f = null;
        this.f1216g = 0;
        this.f1217h = -1;
        this.f1212c = false;
        this.f1211b = 0;
    }

    public final void k() {
        SolverVariable solverVariable = this.f1218i;
        if (solverVariable == null) {
            this.f1218i = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable.c();
        }
    }

    public final void l(int i10) {
        this.f1211b = i10;
        this.f1212c = true;
    }

    public final String toString() {
        return this.f1213d.f1227d0 + ":" + this.f1214e.toString();
    }
}
