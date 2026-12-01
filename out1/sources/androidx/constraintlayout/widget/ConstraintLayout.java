package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.i;
import androidx.constraintlayout.solver.widgets.analyzer.k;
import androidx.constraintlayout.solver.widgets.analyzer.m;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.h;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final int DESIGN_INFO_ID = 0;
    public static final String VERSION = "ConstraintLayout-2.0.4";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ConstraintHelper> f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.constraintlayout.widget.b f1445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap<String, Integer> f1447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseArray<ConstraintWidget> f1448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1450l;
    SparseArray<View> mChildrenByIds;
    protected androidx.constraintlayout.widget.a mConstraintLayoutSpec;
    protected boolean mDirtyHierarchy;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected androidx.constraintlayout.solver.widgets.d mLayoutWidget;
    b mMeasurer;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1490a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f1490a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1490a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1490a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1490a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class b implements androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f1491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1497g;

        public b(ConstraintLayout constraintLayout) {
            this.f1491a = constraintLayout;
        }

        public static boolean a(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        @SuppressLint({"WrongCall"})
        public final void b(ConstraintWidget constraintWidget, androidx.constraintlayout.solver.widgets.analyzer.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int iMax;
            int iMax2;
            int i10;
            boolean z10;
            int baseline;
            int i11;
            int childMeasureSpec;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.f1225c0 == 8 && !constraintWidget.f1258z) {
                aVar.f1295e = 0;
                aVar.f1296f = 0;
                aVar.f1297g = 0;
                return;
            }
            if (constraintWidget.P == null) {
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1291a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f1292b;
            int i12 = aVar.f1293c;
            int i13 = aVar.f1294d;
            int i14 = this.f1492b + this.f1493c;
            int i15 = this.f1494d;
            View view = constraintWidget.f1223b0;
            int[] iArr = a.f1490a;
            int i16 = iArr[dimensionBehaviour.ordinal()];
            ConstraintAnchor constraintAnchor = constraintWidget.F;
            ConstraintAnchor constraintAnchor2 = constraintWidget.D;
            if (i16 != 1) {
                if (i16 == 2) {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1496f, i15, -2);
                } else if (i16 == 3) {
                    int i17 = this.f1496f;
                    int i18 = constraintAnchor2 != null ? constraintAnchor2.f1216g : 0;
                    if (constraintAnchor != null) {
                        i18 += constraintAnchor.f1216g;
                    }
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i17, i15 + i18, -1);
                } else if (i16 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1496f, i15, -2);
                    boolean z11 = constraintWidget.f1242l == 1;
                    int i19 = aVar.f1300j;
                    if (i19 == 1 || i19 == 2) {
                        boolean z12 = view.getMeasuredHeight() == constraintWidget.o();
                        if (aVar.f1300j == 2 || !z11 || ((z11 && z12) || (view instanceof Placeholder) || constraintWidget.A())) {
                            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.r(), 1073741824);
                        }
                    }
                }
                iMakeMeasureSpec = childMeasureSpec;
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            }
            int i20 = iArr[dimensionBehaviour2.ordinal()];
            if (i20 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
            } else if (i20 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1497g, i14, -2);
            } else if (i20 == 3) {
                int i21 = this.f1497g;
                int i22 = constraintAnchor2 != null ? constraintWidget.E.f1216g : 0;
                if (constraintAnchor != null) {
                    i22 += constraintWidget.G.f1216g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i21, i14 + i22, -1);
            } else if (i20 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1497g, i14, -2);
                boolean z13 = constraintWidget.f1244m == 1;
                int i23 = aVar.f1300j;
                if (i23 == 1 || i23 == 2) {
                    boolean z14 = view.getMeasuredWidth() == constraintWidget.r();
                    if (aVar.f1300j == 2 || !z13 || ((z13 && z14) || (view instanceof Placeholder) || constraintWidget.B())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.o(), 1073741824);
                    }
                }
            }
            androidx.constraintlayout.solver.widgets.d dVar = (androidx.constraintlayout.solver.widgets.d) constraintWidget.P;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (dVar != null && g.b(constraintLayout.f1444f, 256) && view.getMeasuredWidth() == constraintWidget.r() && view.getMeasuredWidth() < dVar.r() && view.getMeasuredHeight() == constraintWidget.o() && view.getMeasuredHeight() < dVar.o() && view.getBaseline() == constraintWidget.W && !constraintWidget.z() && a(constraintWidget.B, iMakeMeasureSpec, constraintWidget.r()) && a(constraintWidget.C, iMakeMeasureSpec2, constraintWidget.o())) {
                aVar.f1295e = constraintWidget.r();
                aVar.f1296f = constraintWidget.o();
                aVar.f1297g = constraintWidget.W;
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z15 = dimensionBehaviour == dimensionBehaviour3;
            boolean z16 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z17 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z18 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z19 = z15 && constraintWidget.S > 0.0f;
            boolean z20 = z16 && constraintWidget.S > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i24 = aVar.f1300j;
            if (i24 != 1 && i24 != 2 && z15 && constraintWidget.f1242l == 0 && z16 && constraintWidget.f1244m == 0) {
                z10 = false;
                baseline = 0;
                i11 = -1;
                iMax = 0;
                iMax2 = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof h)) {
                    ((VirtualLayout) view).onMeasure((h) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.B = iMakeMeasureSpec;
                constraintWidget.C = iMakeMeasureSpec2;
                constraintWidget.f1232g = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i25 = constraintWidget.f1247o;
                iMax = i25 > 0 ? Math.max(i25, measuredWidth) : measuredWidth;
                int i26 = constraintWidget.f1248p;
                if (i26 > 0) {
                    iMax = Math.min(i26, iMax);
                }
                int i27 = constraintWidget.f1250r;
                iMax2 = i27 > 0 ? Math.max(i27, measuredHeight) : measuredHeight;
                boolean z21 = z18;
                int i28 = constraintWidget.f1251s;
                if (i28 > 0) {
                    iMax2 = Math.min(i28, iMax2);
                }
                if (!g.b(constraintLayout.f1444f, 1)) {
                    if (z19 && z17) {
                        iMax = (int) ((iMax2 * constraintWidget.S) + 0.5f);
                    } else if (z20 && z21) {
                        iMax2 = (int) ((iMax / constraintWidget.S) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight == iMax2) {
                    baseline = baseline2;
                    z10 = false;
                } else {
                    if (measuredWidth != iMax) {
                        i10 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        i10 = 1073741824;
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i10);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    constraintWidget.B = iMakeMeasureSpec;
                    constraintWidget.C = iMakeMeasureSpec2;
                    z10 = false;
                    constraintWidget.f1232g = false;
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMax = measuredWidth2;
                    iMax2 = measuredHeight2;
                }
                i11 = -1;
            }
            boolean z22 = baseline != i11;
            if (iMax != aVar.f1293c || iMax2 != aVar.f1294d) {
                z10 = true;
            }
            aVar.f1299i = z10;
            if (layoutParams.X) {
                z22 = true;
            }
            if (z22 && baseline != -1 && constraintWidget.W != baseline) {
                aVar.f1299i = true;
            }
            aVar.f1295e = iMax;
            aVar.f1296f = iMax2;
            aVar.f1298h = z22;
            aVar.f1297g = baseline;
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.f1439a = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.f1440b = 0;
        this.f1441c = 0;
        this.f1442d = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1443e = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mDirtyHierarchy = true;
        this.f1444f = 257;
        this.f1445g = null;
        this.mConstraintLayoutSpec = null;
        this.f1446h = -1;
        this.f1447i = new HashMap<>();
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.f1448j = new SparseArray<>();
        this.mMeasurer = new b(this);
        this.f1449k = 0;
        this.f1450l = 0;
        b(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x02ea -> B:156:0x02eb). Please report as a decompilation issue!!! */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        float f10;
        int i10;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        ConstraintWidget constraintWidget6;
        int i11;
        float f11;
        View view2;
        ConstraintWidget constraintWidget7;
        int i12;
        float fAbs;
        int i13;
        ConstraintWidget constraintWidget8 = constraintWidget;
        layoutParams.a();
        constraintWidget8.f1225c0 = view.getVisibility();
        if (layoutParams.f1452a0) {
            constraintWidget8.f1258z = true;
            constraintWidget8.f1225c0 = 8;
        }
        constraintWidget8.f1223b0 = view;
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).resolveRtl(constraintWidget8, this.mLayoutWidget.f1346r0);
        }
        int i14 = -1;
        if (layoutParams.Y) {
            f fVar = (f) constraintWidget8;
            int i15 = layoutParams.f1468i0;
            int i16 = layoutParams.f1470j0;
            float f12 = layoutParams.f1472k0;
            if (f12 != -1.0f) {
                if (f12 > -1.0f) {
                    fVar.f1373n0 = f12;
                    fVar.f1374o0 = -1;
                    fVar.f1375p0 = -1;
                    return;
                }
                return;
            }
            if (i15 != -1) {
                if (i15 > -1) {
                    fVar.f1373n0 = -1.0f;
                    fVar.f1374o0 = i15;
                    fVar.f1375p0 = -1;
                    return;
                }
                return;
            }
            if (i16 == -1 || i16 <= -1) {
                return;
            }
            fVar.f1373n0 = -1.0f;
            fVar.f1374o0 = -1;
            fVar.f1375p0 = i16;
            return;
        }
        int i17 = layoutParams.f1454b0;
        int i18 = layoutParams.f1456c0;
        int i19 = layoutParams.f1458d0;
        int i20 = layoutParams.f1460e0;
        int i21 = layoutParams.f1462f0;
        int i22 = layoutParams.f1464g0;
        float f13 = layoutParams.f1466h0;
        int i23 = layoutParams.f1475m;
        if (i23 != -1) {
            ConstraintWidget constraintWidget9 = sparseArray.get(i23);
            if (constraintWidget9 != null) {
                float f14 = layoutParams.f1477o;
                int i24 = layoutParams.f1476n;
                ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
                constraintWidget.v(type, constraintWidget9, type, i24, 0);
                constraintWidget8 = constraintWidget;
                constraintWidget8.f1256x = f14;
            }
            constraintWidget6 = constraintWidget8;
            f10 = 0.0f;
            i10 = 0;
        } else {
            if (i17 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i17);
                if (constraintWidget10 != null) {
                    ConstraintAnchor.Type type2 = ConstraintAnchor.Type.LEFT;
                    f10 = 0.0f;
                    i10 = 0;
                    constraintWidget.v(type2, constraintWidget10, type2, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i21);
                } else {
                    f10 = 0.0f;
                    i10 = 0;
                }
            } else {
                f10 = 0.0f;
                i10 = 0;
                if (i18 != -1 && (constraintWidget2 = sparseArray.get(i18)) != null) {
                    constraintWidget.v(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i21);
                }
            }
            if (i19 != -1) {
                ConstraintWidget constraintWidget11 = sparseArray.get(i19);
                if (constraintWidget11 != null) {
                    constraintWidget.v(ConstraintAnchor.Type.RIGHT, constraintWidget11, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i22);
                }
            } else if (i20 != -1 && (constraintWidget3 = sparseArray.get(i20)) != null) {
                ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.v(type3, constraintWidget3, type3, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i22);
            }
            int i25 = layoutParams.f1465h;
            if (i25 != -1) {
                ConstraintWidget constraintWidget12 = sparseArray.get(i25);
                if (constraintWidget12 != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.TOP;
                    constraintWidget.v(type4, constraintWidget12, type4, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f1483u);
                }
            } else {
                int i26 = layoutParams.f1467i;
                if (i26 != -1 && (constraintWidget4 = sparseArray.get(i26)) != null) {
                    constraintWidget.v(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f1483u);
                }
            }
            int i27 = layoutParams.f1469j;
            if (i27 != -1) {
                ConstraintWidget constraintWidget13 = sparseArray.get(i27);
                if (constraintWidget13 != null) {
                    constraintWidget.v(ConstraintAnchor.Type.BOTTOM, constraintWidget13, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f1485w);
                }
            } else {
                int i28 = layoutParams.f1471k;
                if (i28 != -1 && (constraintWidget5 = sparseArray.get(i28)) != null) {
                    ConstraintAnchor.Type type5 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget6 = constraintWidget;
                    constraintWidget6.v(type5, constraintWidget5, type5, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f1485w);
                }
                i11 = layoutParams.f1473l;
                if (i11 != -1) {
                    view2 = this.mChildrenByIds.get(i11);
                    constraintWidget7 = sparseArray.get(layoutParams.f1473l);
                    if (constraintWidget7 != null && view2 != null && (view2.getLayoutParams() instanceof LayoutParams)) {
                        LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                        layoutParams.X = true;
                        layoutParams2.X = true;
                        ConstraintAnchor.Type type6 = ConstraintAnchor.Type.BASELINE;
                        constraintWidget6.m(type6).b(constraintWidget7.m(type6), i10, -1, true);
                        constraintWidget6.f1257y = true;
                        layoutParams2.f1474l0.f1257y = true;
                        constraintWidget6.m(ConstraintAnchor.Type.TOP).j();
                        constraintWidget6.m(ConstraintAnchor.Type.BOTTOM).j();
                    }
                }
                if (f13 >= f10) {
                    constraintWidget6.Z = f13;
                }
                f11 = layoutParams.A;
                if (f11 >= f10) {
                    constraintWidget6.f1221a0 = f11;
                }
            }
            constraintWidget6 = constraintWidget;
            i11 = layoutParams.f1473l;
            if (i11 != -1) {
                view2 = this.mChildrenByIds.get(i11);
                constraintWidget7 = sparseArray.get(layoutParams.f1473l);
                if (constraintWidget7 != null) {
                    LayoutParams layoutParams3 = (LayoutParams) view2.getLayoutParams();
                    layoutParams.X = true;
                    layoutParams3.X = true;
                    ConstraintAnchor.Type type7 = ConstraintAnchor.Type.BASELINE;
                    constraintWidget6.m(type7).b(constraintWidget7.m(type7), i10, -1, true);
                    constraintWidget6.f1257y = true;
                    layoutParams3.f1474l0.f1257y = true;
                    constraintWidget6.m(ConstraintAnchor.Type.TOP).j();
                    constraintWidget6.m(ConstraintAnchor.Type.BOTTOM).j();
                }
            }
            if (f13 >= f10) {
                constraintWidget6.Z = f13;
            }
            f11 = layoutParams.A;
            if (f11 >= f10) {
                constraintWidget6.f1221a0 = f11;
            }
        }
        if (z10 && ((i13 = layoutParams.P) != -1 || layoutParams.Q != -1)) {
            int i29 = layoutParams.Q;
            constraintWidget6.U = i13;
            constraintWidget6.V = i29;
        }
        if (layoutParams.V) {
            constraintWidget6.J(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.L(((ViewGroup.MarginLayoutParams) layoutParams).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                constraintWidget6.J(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
            if (layoutParams.S) {
                constraintWidget6.J(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.J(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.m(ConstraintAnchor.Type.LEFT).f1216g = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            constraintWidget6.m(ConstraintAnchor.Type.RIGHT).f1216g = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            constraintWidget6.J(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.L(i10);
        }
        if (layoutParams.W) {
            constraintWidget6.K(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.I(((ViewGroup.MarginLayoutParams) layoutParams).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                constraintWidget6.K(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
            if (layoutParams.T) {
                constraintWidget6.K(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.K(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.m(ConstraintAnchor.Type.TOP).f1216g = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            constraintWidget6.m(ConstraintAnchor.Type.BOTTOM).f1216g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        } else {
            constraintWidget6.K(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.I(i10);
        }
        String str = layoutParams.B;
        if (str == null || str.length() == 0) {
            constraintWidget6.S = 0.0f;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i12 = 0;
            } else {
                String strSubstring = str.substring(i10, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i14 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i14 = 1;
                }
                i12 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i12);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = 0.0f;
                    }
                } else {
                    String strSubstring3 = str.substring(i12, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = 0.0f;
                    } else {
                        float f15 = Float.parseFloat(strSubstring3);
                        float f16 = Float.parseFloat(strSubstring4);
                        if (f15 <= f10 || f16 <= f10) {
                            fAbs = 0.0f;
                        } else {
                            fAbs = i14 == 1 ? Math.abs(f16 / f15) : Math.abs(f15 / f16);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > f10) {
                constraintWidget6.S = fAbs;
                constraintWidget6.T = i14;
            }
        }
        float f17 = layoutParams.D;
        float[] fArr = constraintWidget6.f1233g0;
        fArr[i10] = f17;
        fArr[1] = layoutParams.E;
        constraintWidget6.f1229e0 = layoutParams.F;
        constraintWidget6.f1231f0 = layoutParams.G;
        int i30 = layoutParams.H;
        int i31 = layoutParams.J;
        int i32 = layoutParams.L;
        float f18 = layoutParams.N;
        constraintWidget6.f1242l = i30;
        constraintWidget6.f1247o = i31;
        if (i32 == Integer.MAX_VALUE) {
            i32 = 0;
        }
        constraintWidget6.f1248p = i32;
        constraintWidget6.f1249q = f18;
        if (f18 > 0.0f && f18 < 1.0f && i30 == 0) {
            constraintWidget6.f1242l = 2;
        }
        int i33 = layoutParams.I;
        int i34 = layoutParams.K;
        int i35 = layoutParams.M;
        float f19 = layoutParams.O;
        constraintWidget6.f1244m = i33;
        constraintWidget6.f1250r = i34;
        if (i35 != Integer.MAX_VALUE) {
            i10 = i35;
        }
        constraintWidget6.f1251s = i10;
        constraintWidget6.f1252t = f19;
        if (f19 <= 0.0f || f19 >= 1.0f || i33 != 0) {
            return;
        }
        constraintWidget6.f1244m = 2;
    }

    public final void b(AttributeSet attributeSet, int i10, int i11) {
        androidx.constraintlayout.solver.widgets.d dVar = this.mLayoutWidget;
        dVar.f1223b0 = this;
        b bVar = this.mMeasurer;
        dVar.f1345q0 = bVar;
        dVar.f1344p0.f1308f = bVar;
        this.mChildrenByIds.put(getId(), this);
        this.f1445g = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.g0, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 9) {
                    this.f1440b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1440b);
                } else if (index == 10) {
                    this.f1441c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1441c);
                } else if (index == 7) {
                    this.f1442d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1442d);
                } else if (index == 8) {
                    this.f1443e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1443e);
                } else if (index == 90) {
                    this.f1444f = typedArrayObtainStyledAttributes.getInt(index, this.f1444f);
                } else if (index == 39) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.f1445g = bVar2;
                        bVar2.j(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.f1445g = null;
                    }
                    this.f1446h = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        androidx.constraintlayout.solver.widgets.d dVar2 = this.mLayoutWidget;
        dVar2.f1354z0 = this.f1444f;
        androidx.constraintlayout.solver.c.f1187p = dVar2.U(512);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f1439a;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).updatePreDraw(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(k1.b bVar) {
        this.mLayoutWidget.f1347s0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f1447i;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f1447i.get(str);
    }

    public int getMaxHeight() {
        return this.f1443e;
    }

    public int getMaxWidth() {
        return this.f1442d;
    }

    public int getMinHeight() {
        return this.f1441c;
    }

    public int getMinWidth() {
        return this.f1440b;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f1354z0;
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f1474l0;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i10) {
        if (i10 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, i10);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f1474l0;
            if ((childAt.getVisibility() != 8 || layoutParams.Y || layoutParams.Z || zIsInEditMode) && !layoutParams.f1452a0) {
                int iS = constraintWidget.s();
                int iT = constraintWidget.t();
                int iR = constraintWidget.r() + iS;
                int iO = constraintWidget.o() + iT;
                childAt.layout(iS, iT, iR, iO);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iS, iT, iR, iO);
                }
            }
        }
        ArrayList<ConstraintHelper> arrayList = this.f1439a;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.get(i15).updatePostLayout(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        ConstraintWidget constraintWidget;
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        if (!this.mDirtyHierarchy) {
            int i13 = this.f1449k;
            if (i13 == i10 && this.f1450l == i11) {
                int iR = this.mLayoutWidget.r();
                int iO = this.mLayoutWidget.o();
                androidx.constraintlayout.solver.widgets.d dVar = this.mLayoutWidget;
                resolveMeasuredDimension(i10, i11, iR, iO, dVar.A0, dVar.B0);
                return;
            }
            if (i13 == i10 && View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.f1450l) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i11) >= this.mLayoutWidget.o()) {
                this.f1449k = i10;
                this.f1450l = i11;
                int iR2 = this.mLayoutWidget.r();
                int iO2 = this.mLayoutWidget.o();
                androidx.constraintlayout.solver.widgets.d dVar2 = this.mLayoutWidget;
                resolveMeasuredDimension(i10, i11, iR2, iO2, dVar2.A0, dVar2.B0);
                return;
            }
        }
        this.f1449k = i10;
        this.f1450l = i11;
        this.mLayoutWidget.f1346r0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i14 = 0;
            while (true) {
                if (i14 >= childCount2) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i14).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i14++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i15 = 0; i15 < childCount3; i15++) {
                    ConstraintWidget viewWidget = getViewWidget(getChildAt(i15));
                    if (viewWidget != null) {
                        viewWidget.C();
                    }
                }
                if (zIsInEditMode) {
                    for (int i16 = 0; i16 < childCount3; i16++) {
                        View childAt = getChildAt(i16);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                constraintWidget = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                constraintWidget = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((LayoutParams) viewFindViewById.getLayoutParams()).f1474l0;
                            }
                            constraintWidget.f1227d0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f1446h != -1) {
                    for (int i17 = 0; i17 < childCount3; i17++) {
                        View childAt2 = getChildAt(i17);
                        if (childAt2.getId() == this.f1446h && (childAt2 instanceof Constraints)) {
                            this.f1445g = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                androidx.constraintlayout.widget.b bVar = this.f1445g;
                if (bVar != null) {
                    bVar.c(this);
                }
                this.mLayoutWidget.f14494n0.clear();
                ArrayList<ConstraintHelper> arrayList = this.f1439a;
                int size = arrayList.size();
                if (size > 0) {
                    for (int i18 = 0; i18 < size; i18++) {
                        arrayList.get(i18).updatePreLayout(this);
                    }
                }
                for (int i19 = 0; i19 < childCount3; i19++) {
                    View childAt3 = getChildAt(i19);
                    if (childAt3 instanceof Placeholder) {
                        ((Placeholder) childAt3).updatePreLayout(this);
                    }
                }
                SparseArray<ConstraintWidget> sparseArray = this.f1448j;
                sparseArray.clear();
                sparseArray.put(0, this.mLayoutWidget);
                sparseArray.put(getId(), this.mLayoutWidget);
                for (int i20 = 0; i20 < childCount3; i20++) {
                    View childAt4 = getChildAt(i20);
                    sparseArray.put(childAt4.getId(), getViewWidget(childAt4));
                }
                for (int i21 = 0; i21 < childCount3; i21++) {
                    View childAt5 = getChildAt(i21);
                    ConstraintWidget viewWidget2 = getViewWidget(childAt5);
                    if (viewWidget2 != null) {
                        LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                        androidx.constraintlayout.solver.widgets.d dVar3 = this.mLayoutWidget;
                        dVar3.f14494n0.add(viewWidget2);
                        ConstraintWidget constraintWidget2 = viewWidget2.P;
                        if (constraintWidget2 != null) {
                            ((l1.c) constraintWidget2).f14494n0.remove(viewWidget2);
                            viewWidget2.C();
                        }
                        viewWidget2.P = dVar3;
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, layoutParams, sparseArray);
                    }
                }
            }
            if (z10) {
                androidx.constraintlayout.solver.widgets.d dVar4 = this.mLayoutWidget;
                dVar4.f1343o0.c(dVar4);
            }
        }
        resolveSystem(this.mLayoutWidget, this.f1444f, i10, i11);
        int iR3 = this.mLayoutWidget.r();
        int iO3 = this.mLayoutWidget.o();
        androidx.constraintlayout.solver.widgets.d dVar5 = this.mLayoutWidget;
        resolveMeasuredDimension(i10, i11, iR3, iO3, dVar5.A0, dVar5.B0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof f)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            f fVar = new f();
            layoutParams.f1474l0 = fVar;
            layoutParams.Y = true;
            fVar.P(layoutParams.R);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.validateParams();
            ((LayoutParams) view.getLayoutParams()).Z = true;
            ArrayList<ConstraintHelper> arrayList = this.f1439a;
            if (!arrayList.contains(constraintHelper)) {
                arrayList.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.f14494n0.remove(viewWidget);
        viewWidget.C();
        this.f1439a.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        b bVar = this.mMeasurer;
        int i14 = bVar.f1495e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + bVar.f1494d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0);
        int i15 = iResolveSizeAndState & AHEWidgetNode.MEASURED_SIZE_MASK;
        int i16 = iResolveSizeAndState2 & AHEWidgetNode.MEASURED_SIZE_MASK;
        int iMin = Math.min(this.f1442d, i15);
        int iMin2 = Math.min(this.f1443e, i16);
        if (z10) {
            iMin |= AHEWidgetNode.MEASURED_STATE_TOO_SMALL;
        }
        if (z11) {
            iMin2 |= AHEWidgetNode.MEASURED_STATE_TOO_SMALL;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ed A[LOOP:11: B:158:0x02e7->B:160:0x02ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x0330  */
    /* JADX WARN: Code duplicated, block: B:165:0x034c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0352  */
    /* JADX WARN: Code duplicated, block: B:168:0x0356  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098  */
    /* JADX WARN: Code duplicated, block: B:170:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0362  */
    /* JADX WARN: Code duplicated, block: B:172:0x0364  */
    /* JADX WARN: Code duplicated, block: B:174:0x0367  */
    /* JADX WARN: Code duplicated, block: B:175:0x0369  */
    /* JADX WARN: Code duplicated, block: B:177:0x036e  */
    /* JADX WARN: Code duplicated, block: B:185:0x037d  */
    /* JADX WARN: Code duplicated, block: B:187:0x038e  */
    /* JADX WARN: Code duplicated, block: B:189:0x039a  */
    /* JADX WARN: Code duplicated, block: B:19:0x009d  */
    /* JADX WARN: Code duplicated, block: B:214:0x03db  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:241:0x0414  */
    /* JADX WARN: Code duplicated, block: B:245:0x0429  */
    /* JADX WARN: Code duplicated, block: B:247:0x0431  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:251:0x0443  */
    /* JADX WARN: Code duplicated, block: B:253:0x0446 A[LOOP:5: B:252:0x0444->B:253:0x0446, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x0461  */
    /* JADX WARN: Code duplicated, block: B:258:0x0466  */
    /* JADX WARN: Code duplicated, block: B:260:0x0470  */
    /* JADX WARN: Code duplicated, block: B:262:0x0473  */
    /* JADX WARN: Code duplicated, block: B:265:0x0479  */
    /* JADX WARN: Code duplicated, block: B:266:0x047b  */
    /* JADX WARN: Code duplicated, block: B:269:0x0496  */
    /* JADX WARN: Code duplicated, block: B:271:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:272:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:274:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:280:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:282:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:293:0x052c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0530  */
    /* JADX WARN: Code duplicated, block: B:307:0x0550 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:315:0x0567 A[PHI: r18
      0x0567: PHI (r18v3 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>) = 
      (r18v1 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
      (r18v1 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
      (r18v1 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
      (r18v4 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
     binds: [B:305:0x054d, B:314:0x0565, B:311:0x0560, B:300:0x053f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:318:0x057e  */
    /* JADX WARN: Code duplicated, block: B:321:0x0590  */
    /* JADX WARN: Code duplicated, block: B:323:0x0595  */
    /* JADX WARN: Code duplicated, block: B:328:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:330:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:336:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:339:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:343:0x05f9 A[LOOP:7: B:291:0x0529->B:343:0x05f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:347:0x060a  */
    /* JADX WARN: Code duplicated, block: B:349:0x0613  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:352:0x061e  */
    /* JADX WARN: Code duplicated, block: B:353:0x0623  */
    /* JADX WARN: Code duplicated, block: B:355:0x0627  */
    /* JADX WARN: Code duplicated, block: B:358:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x0605 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa A[PHI: r6
      0x00fa: PHI (r6v3 boolean) = (r6v2 boolean), (r6v63 boolean) binds: [B:18:0x009b, B:358:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x0131  */
    public void resolveSystem(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11, int i12) {
        int i13;
        int i14;
        androidx.constraintlayout.solver.widgets.analyzer.b bVar;
        androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b;
        int size;
        int iR;
        int iO;
        boolean zB;
        boolean z10;
        char c10;
        char c11;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean zS;
        int i15;
        ArrayList<ConstraintWidget> arrayList;
        int size2;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr;
        boolean z14;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        boolean z15;
        boolean z16;
        int iMax;
        int iMax2;
        boolean z17;
        int i16;
        boolean z18;
        boolean z19;
        int i17;
        boolean z20;
        boolean z21;
        int i18;
        ArrayList<ConstraintWidget> arrayList2;
        int i19;
        ConstraintWidget constraintWidget;
        ArrayList<ConstraintWidget> arrayList3;
        int iR2;
        int iO2;
        int i20;
        int i21;
        int iR3;
        boolean z22;
        int iO3;
        ConstraintWidget constraintWidget2;
        int iR4;
        boolean z23;
        int iO4;
        boolean zA;
        int iR5;
        int iO5;
        boolean z24;
        int size3;
        androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b2;
        int i22;
        ConstraintLayout constraintLayout;
        int childCount;
        int i23;
        int size4;
        int i24;
        View childAt;
        ConstraintWidget constraintWidget3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourN;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourN2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        int i25;
        boolean z25;
        k kVar;
        m mVar;
        int iMin;
        boolean z26;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar;
        boolean z27;
        androidx.constraintlayout.solver.widgets.d dVar2;
        int i26;
        int i27;
        boolean z28;
        boolean z29;
        int i28;
        boolean z30;
        boolean z31;
        int i29;
        ConstraintWidget constraintWidget4;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        boolean z32;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        boolean z33;
        boolean z34;
        boolean z35;
        int mode = View.MeasureSpec.getMode(i11);
        int size5 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size6 = View.MeasureSpec.getSize(i12);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i30 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        b bVar2 = this.mMeasurer;
        bVar2.f1492b = iMax3;
        bVar2.f1493c = iMax4;
        bVar2.f1494d = paddingWidth;
        bVar2.f1495e = i30;
        bVar2.f1496f = i11;
        bVar2.f1497g = i12;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 > 0 || iMax6 > 0) {
            if (!isRtl()) {
            }
            i13 = size5 - paddingWidth;
            i14 = size6 - i30;
            setSelfDimensionBehaviour(dVar, mode, i13, mode2, i14);
            dVar.f1348t0 = iMax6;
            dVar.f1349u0 = iMax3;
            bVar = dVar.f1343o0;
            bVar.getClass();
            interfaceC0010b = dVar.f1345q0;
            size = dVar.f14494n0.size();
            iR = dVar.r();
            iO = dVar.o();
            zB = g.b(i10, 128);
            if (!zB || g.b(i10, 64)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        constraintWidget4 = dVar.f14494n0.get(i29);
                        c11 = 0;
                        dimensionBehaviourArr2 = constraintWidget4.O;
                        c10 = 1;
                        dimensionBehaviour4 = dimensionBehaviourArr2[0];
                        z32 = z10;
                        dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour4 == dimensionBehaviour5) {
                            z33 = true;
                        } else {
                            z33 = false;
                        }
                        if (dimensionBehaviourArr2[1] == dimensionBehaviour5) {
                            z34 = true;
                        } else {
                            z34 = false;
                        }
                        if (z33 || !z34 || constraintWidget4.S <= 0.0f) {
                            z35 = false;
                        } else {
                            z35 = true;
                        }
                        if ((constraintWidget4.x() || !z35) && !((constraintWidget4.y() && z35) || (constraintWidget4 instanceof h) || constraintWidget4.x() || constraintWidget4.y())) {
                            i29++;
                            z10 = z32;
                        } else {
                            z11 = false;
                        }
                    } else {
                        c10 = 1;
                        c11 = 0;
                        z11 = z10;
                    }
                }
            } else {
                c10 = 1;
                c11 = 0;
                z11 = z10;
            }
            z12 = z11 & ((mode != 1073741824 && mode2 == 1073741824) || zB);
            if (z12) {
                int iMin2 = Math.min(dVar.f1255w[c11], i13);
                iMin = Math.min(dVar.f1255w[c10], i14);
                if (mode == 1073741824 || dVar.r() == iMin2) {
                    z26 = true;
                } else {
                    dVar.L(iMin2);
                    z26 = true;
                    dVar.f1344p0.f1304b = true;
                }
                if (mode2 == 1073741824 && dVar.o() != iMin) {
                    dVar.I(iMin);
                    dVar.f1344p0.f1304b = z26;
                }
                eVar = dVar.f1344p0;
                if (mode == 1073741824 || mode2 != 1073741824) {
                    z13 = z12;
                    z27 = eVar.f1304b;
                    dVar2 = eVar.f1303a;
                    if (z27) {
                        for (ConstraintWidget constraintWidget5 : dVar2.f14494n0) {
                            constraintWidget5.l();
                            constraintWidget5.f1220a = false;
                            k kVar2 = constraintWidget5.f1226d;
                            kVar2.f1281e.f1274j = false;
                            kVar2.f1283g = false;
                            kVar2.n();
                            m mVar2 = constraintWidget5.f1228e;
                            mVar2.f1281e.f1274j = false;
                            mVar2.f1283g = false;
                            mVar2.m();
                        }
                        i26 = 0;
                        dVar2.l();
                        dVar2.f1220a = false;
                        k kVar3 = dVar2.f1226d;
                        kVar3.f1281e.f1274j = false;
                        kVar3.f1283g = false;
                        kVar3.n();
                        m mVar3 = dVar2.f1228e;
                        mVar3.f1281e.f1274j = false;
                        mVar3.f1283g = false;
                        mVar3.m();
                        eVar.c();
                    } else {
                        i26 = 0;
                    }
                    eVar.b(eVar.f1306d);
                    dVar2.U = i26;
                    dVar2.V = i26;
                    dVar2.f1226d.f1284h.d(i26);
                    dVar2.f1228e.f1284h.d(i26);
                    i27 = 1073741824;
                    if (mode == 1073741824) {
                        zS = dVar.S(i26, zB);
                        i15 = 1;
                    } else {
                        zS = true;
                        i15 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zS &= dVar.S(1, zB);
                        i15++;
                    }
                } else {
                    boolean z36 = eVar.f1304b;
                    androidx.constraintlayout.solver.widgets.d dVar3 = eVar.f1303a;
                    if (z36 || eVar.f1305c) {
                        for (ConstraintWidget constraintWidget6 : dVar3.f14494n0) {
                            constraintWidget6.l();
                            constraintWidget6.f1220a = false;
                            constraintWidget6.f1226d.n();
                            constraintWidget6.f1228e.m();
                        }
                        i28 = 0;
                        dVar3.l();
                        dVar3.f1220a = false;
                        dVar3.f1226d.n();
                        dVar3.f1228e.m();
                        eVar.f1305c = false;
                    } else {
                        i28 = 0;
                    }
                    eVar.b(eVar.f1306d);
                    dVar3.U = i28;
                    dVar3.V = i28;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN3 = dVar3.n(i28);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourN4 = dVar3.n(1);
                    if (eVar.f1304b) {
                        eVar.c();
                    }
                    int iS = dVar3.s();
                    int iT = dVar3.t();
                    z13 = z12;
                    dVar3.f1226d.f1284h.d(iS);
                    dVar3.f1228e.f1284h.d(iT);
                    eVar.g();
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    ArrayList<WidgetRun> arrayList4 = eVar.f1307e;
                    if (dimensionBehaviourN3 == dimensionBehaviour6 || dimensionBehaviourN4 == dimensionBehaviour6) {
                        if (zB) {
                            Iterator<WidgetRun> it = arrayList4.iterator();
                            while (it.hasNext()) {
                                if (!it.next().k()) {
                                    zB = false;
                                    break;
                                }
                            }
                        }
                        if (zB && dimensionBehaviourN3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                            dVar3.J(ConstraintWidget.DimensionBehaviour.FIXED);
                            dVar3.L(eVar.d(dVar3, 0));
                            dVar3.f1226d.f1281e.d(dVar3.r());
                        }
                        if (zB && dimensionBehaviourN4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                            dVar3.K(ConstraintWidget.DimensionBehaviour.FIXED);
                            dVar3.I(eVar.d(dVar3, 1));
                            dVar3.f1228e.f1281e.d(dVar3.o());
                        }
                    } else {
                        arrayList4 = arrayList4;
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dVar3.O[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if (dimensionBehaviour7 == dimensionBehaviour8 || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        int iR6 = dVar3.r() + iS;
                        dVar3.f1226d.f1285i.d(iR6);
                        dVar3.f1226d.f1281e.d(iR6 - iS);
                        eVar.g();
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dVar3.O[1];
                        if (dimensionBehaviour9 == dimensionBehaviour8 || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                            int iO6 = dVar3.o() + iT;
                            dVar3.f1228e.f1285i.d(iO6);
                            dVar3.f1228e.f1281e.d(iO6 - iT);
                        }
                        eVar.g();
                        z30 = true;
                    } else {
                        z30 = false;
                    }
                    for (WidgetRun widgetRun : arrayList4) {
                        if (widgetRun.f1278b != dVar3 || widgetRun.f1283g) {
                            widgetRun.e();
                        }
                    }
                    Iterator<WidgetRun> it2 = arrayList4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z31 = true;
                            break;
                        }
                        WidgetRun next = it2.next();
                        if (z30 || next.f1278b != dVar3) {
                            if (!next.f1284h.f1274j || ((!next.f1285i.f1274j && !(next instanceof i)) || (!next.f1281e.f1274j && !(next instanceof androidx.constraintlayout.solver.widgets.analyzer.c) && !(next instanceof i)))) {
                                z31 = false;
                                break;
                            }
                        }
                    }
                    dVar3.J(dimensionBehaviourN3);
                    dVar3.K(dimensionBehaviourN4);
                    zS = z31;
                    i27 = 1073741824;
                    i15 = 2;
                }
                if (zS) {
                    if (mode == i27) {
                        z28 = true;
                    } else {
                        z28 = false;
                    }
                    if (mode2 == i27) {
                        z29 = true;
                    } else {
                        z29 = false;
                    }
                    dVar.M(z28, z29);
                }
            } else {
                z13 = z12;
                zS = false;
                i15 = 0;
            }
            if (zS || i15 != 2) {
                int i31 = dVar.f1354z0;
                if (size > 0) {
                    size3 = dVar.f14494n0.size();
                    boolean zU = dVar.U(64);
                    interfaceC0010b2 = dVar.f1345q0;
                    i22 = 0;
                    while (i22 < size3) {
                        constraintWidget3 = dVar.f14494n0.get(i22);
                        if (!(constraintWidget3 instanceof f) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a) || constraintWidget3.A || (zU && (kVar = constraintWidget3.f1226d) != null && (mVar = constraintWidget3.f1228e) != null && kVar.f1281e.f1274j && mVar.f1281e.f1274j)) {
                            i25 = size3;
                        } else {
                            dimensionBehaviourN = constraintWidget3.n(0);
                            dimensionBehaviourN2 = constraintWidget3.n(1);
                            dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            i25 = size3;
                            if (dimensionBehaviourN == dimensionBehaviour3 || constraintWidget3.f1242l == 1 || dimensionBehaviourN2 != dimensionBehaviour3 || constraintWidget3.f1244m == 1) {
                                z25 = false;
                            } else {
                                z25 = true;
                            }
                            if (!z25 && dVar.U(1) && !(constraintWidget3 instanceof h)) {
                                if (dimensionBehaviourN == dimensionBehaviour3 && constraintWidget3.f1242l == 0 && dimensionBehaviourN2 != dimensionBehaviour3 && !constraintWidget3.x()) {
                                    z25 = true;
                                }
                                if (dimensionBehaviourN2 == dimensionBehaviour3 && constraintWidget3.f1244m == 0 && dimensionBehaviourN != dimensionBehaviour3 && !constraintWidget3.x()) {
                                    z25 = true;
                                }
                                if ((dimensionBehaviourN != dimensionBehaviour3 || dimensionBehaviourN2 == dimensionBehaviour3) && constraintWidget3.S > 0.0f) {
                                }
                            }
                            if (z25) {
                                bVar.a(interfaceC0010b2, constraintWidget3, 0);
                            }
                        }
                        i22++;
                        size3 = i25;
                    }
                    constraintLayout = ((b) interfaceC0010b2).f1491a;
                    childCount = constraintLayout.getChildCount();
                    for (i23 = 0; i23 < childCount; i23++) {
                        childAt = constraintLayout.getChildAt(i23);
                        if (childAt instanceof Placeholder) {
                            ((Placeholder) childAt).updatePostMeasure(constraintLayout);
                        }
                    }
                    size4 = constraintLayout.f1439a.size();
                    if (size4 > 0) {
                        for (i24 = 0; i24 < size4; i24++) {
                            ((ConstraintHelper) constraintLayout.f1439a.get(i24)).updatePostMeasure(constraintLayout);
                        }
                    }
                }
                bVar.c(dVar);
                arrayList = bVar.f1288a;
                size2 = arrayList.size();
                if (size > 0) {
                    bVar.b(dVar, iR, iO);
                }
                if (size2 > 0) {
                    dimensionBehaviourArr = dVar.O;
                    z14 = false;
                    dimensionBehaviour = dimensionBehaviourArr[0];
                    dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (dimensionBehaviourArr[1] == dimensionBehaviour2) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int iR7 = dVar.r();
                    androidx.constraintlayout.solver.widgets.d dVar4 = bVar.f1290c;
                    iMax = Math.max(iR7, dVar4.X);
                    iMax2 = Math.max(dVar.o(), dVar4.Y);
                    z17 = false;
                    i16 = 0;
                    while (i16 < size2) {
                        constraintWidget2 = arrayList.get(i16);
                        if (constraintWidget2 instanceof h) {
                            iR4 = constraintWidget2.r();
                            z23 = z16;
                            iO4 = constraintWidget2.o();
                            zA = z17 | bVar.a(interfaceC0010b, constraintWidget2, 1);
                            iR5 = constraintWidget2.r();
                            iO5 = constraintWidget2.o();
                            if (iR5 != iR4) {
                                constraintWidget2.L(iR5);
                                if (z15 && constraintWidget2.s() + constraintWidget2.Q > iMax) {
                                    iMax = Math.max(iMax, constraintWidget2.m(ConstraintAnchor.Type.RIGHT).e() + constraintWidget2.s() + constraintWidget2.Q);
                                }
                                z24 = true;
                            }
                            if (iO5 != iO4) {
                                z24 = zA;
                                constraintWidget2.I(iO5);
                                if (z23 && constraintWidget2.t() + constraintWidget2.R > iMax2) {
                                    iMax2 = Math.max(iMax2, constraintWidget2.m(ConstraintAnchor.Type.BOTTOM).e() + constraintWidget2.t() + constraintWidget2.R);
                                }
                                z24 = true;
                            }
                            z24 = zA;
                            z17 = ((h) constraintWidget2).f1387v0 | z24;
                        } else {
                            z23 = z16;
                        }
                        i16++;
                        z16 = z23;
                    }
                    z18 = z16;
                    z19 = z17;
                    i17 = 0;
                    while (i17 < 2) {
                        z21 = z19;
                        i18 = 0;
                        while (i18 < size2) {
                            constraintWidget = arrayList.get(i18);
                            if (((constraintWidget instanceof l1.a) || (constraintWidget instanceof h)) && !(constraintWidget instanceof f)) {
                                arrayList3 = arrayList;
                                if (constraintWidget.f1225c0 == 8 && ((!z13 || !constraintWidget.f1226d.f1281e.f1274j || !constraintWidget.f1228e.f1281e.f1274j) && !(constraintWidget instanceof h))) {
                                    iR2 = constraintWidget.r();
                                    iO2 = constraintWidget.o();
                                    i20 = size2;
                                    int i32 = constraintWidget.W;
                                    i21 = i18;
                                    boolean zA2 = bVar.a(interfaceC0010b, constraintWidget, i17 == 1 ? 2 : 1) | z21;
                                    iR3 = constraintWidget.r();
                                    z22 = zA2;
                                    iO3 = constraintWidget.o();
                                    if (iR3 != iR2) {
                                        constraintWidget.L(iR3);
                                        if (z15 && constraintWidget.s() + constraintWidget.Q > iMax) {
                                            iMax = Math.max(iMax, constraintWidget.m(ConstraintAnchor.Type.RIGHT).e() + constraintWidget.s() + constraintWidget.Q);
                                        }
                                        z22 = true;
                                    }
                                    if (iO3 != iO2) {
                                        constraintWidget.I(iO3);
                                        if (z18 && constraintWidget.t() + constraintWidget.R > iMax2) {
                                            iMax2 = Math.max(iMax2, constraintWidget.m(ConstraintAnchor.Type.BOTTOM).e() + constraintWidget.t() + constraintWidget.R);
                                        }
                                        z22 = true;
                                    }
                                    if (constraintWidget.f1257y || i32 == constraintWidget.W) {
                                        z21 = z22;
                                    } else {
                                        z21 = true;
                                    }
                                }
                                i18 = i21 + 1;
                                size2 = i20;
                                arrayList = arrayList3;
                            } else {
                                arrayList3 = arrayList;
                            }
                            i20 = size2;
                            i21 = i18;
                            i18 = i21 + 1;
                            size2 = i20;
                            arrayList = arrayList3;
                        }
                        arrayList2 = arrayList;
                        i19 = size2;
                        if (z21) {
                            z19 = z21;
                            break;
                        }
                        bVar.b(dVar, iR, iO);
                        i17++;
                        size2 = i19;
                        arrayList = arrayList2;
                        z19 = false;
                    }
                    if (z19) {
                        bVar.b(dVar, iR, iO);
                        if (dVar.r() < iMax) {
                            dVar.L(iMax);
                            z14 = true;
                        }
                        if (dVar.o() < iMax2) {
                            dVar.I(iMax2);
                            z20 = true;
                        } else {
                            z20 = z14;
                        }
                        if (z20) {
                            bVar.b(dVar, iR, iO);
                        }
                    }
                }
                dVar.f1354z0 = i31;
                androidx.constraintlayout.solver.c.f1187p = dVar.U(512);
            }
            return;
        }
        iMax5 = Math.max(0, getPaddingLeft());
        iMax6 = iMax5;
        i13 = size5 - paddingWidth;
        i14 = size6 - i30;
        setSelfDimensionBehaviour(dVar, mode, i13, mode2, i14);
        dVar.f1348t0 = iMax6;
        dVar.f1349u0 = iMax3;
        bVar = dVar.f1343o0;
        bVar.getClass();
        interfaceC0010b = dVar.f1345q0;
        size = dVar.f14494n0.size();
        iR = dVar.r();
        iO = dVar.o();
        zB = g.b(i10, 128);
        if (zB) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (z10) {
            i29 = 0;
            while (true) {
                if (i29 < size) {
                    constraintWidget4 = dVar.f14494n0.get(i29);
                    c11 = 0;
                    dimensionBehaviourArr2 = constraintWidget4.O;
                    c10 = 1;
                    dimensionBehaviour4 = dimensionBehaviourArr2[0];
                    z32 = z10;
                    dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5) {
                        z33 = true;
                    } else {
                        z33 = false;
                    }
                    if (dimensionBehaviourArr2[1] == dimensionBehaviour5) {
                        z34 = true;
                    } else {
                        z34 = false;
                    }
                    if (z33) {
                        z35 = false;
                    } else {
                        z35 = false;
                    }
                    if (constraintWidget4.x()) {
                        i29++;
                        z10 = z32;
                    } else {
                        i29++;
                        z10 = z32;
                    }
                    z11 = false;
                } else {
                    c10 = 1;
                    c11 = 0;
                    z11 = z10;
                }
            }
        } else {
            c10 = 1;
            c11 = 0;
            z11 = z10;
        }
        z12 = z11 & ((mode != 1073741824 && mode2 == 1073741824) || zB);
        if (z12) {
            int iMin3 = Math.min(dVar.f1255w[c11], i13);
            iMin = Math.min(dVar.f1255w[c10], i14);
            if (mode == 1073741824) {
                z26 = true;
            } else {
                z26 = true;
            }
            if (mode2 == 1073741824) {
                dVar.I(iMin);
                dVar.f1344p0.f1304b = z26;
            }
            eVar = dVar.f1344p0;
            if (mode == 1073741824) {
                z13 = z12;
                z27 = eVar.f1304b;
                dVar2 = eVar.f1303a;
                if (z27) {
                    while (r5.hasNext()) {
                        constraintWidget5.l();
                        constraintWidget5.f1220a = false;
                        k kVar4 = constraintWidget5.f1226d;
                        kVar4.f1281e.f1274j = false;
                        kVar4.f1283g = false;
                        kVar4.n();
                        m mVar4 = constraintWidget5.f1228e;
                        mVar4.f1281e.f1274j = false;
                        mVar4.f1283g = false;
                        mVar4.m();
                    }
                    i26 = 0;
                    dVar2.l();
                    dVar2.f1220a = false;
                    k kVar5 = dVar2.f1226d;
                    kVar5.f1281e.f1274j = false;
                    kVar5.f1283g = false;
                    kVar5.n();
                    m mVar5 = dVar2.f1228e;
                    mVar5.f1281e.f1274j = false;
                    mVar5.f1283g = false;
                    mVar5.m();
                    eVar.c();
                } else {
                    i26 = 0;
                }
                eVar.b(eVar.f1306d);
                dVar2.U = i26;
                dVar2.V = i26;
                dVar2.f1226d.f1284h.d(i26);
                dVar2.f1228e.f1284h.d(i26);
                i27 = 1073741824;
                if (mode == 1073741824) {
                    zS = dVar.S(i26, zB);
                    i15 = 1;
                } else {
                    zS = true;
                    i15 = 0;
                }
                if (mode2 == 1073741824) {
                    zS &= dVar.S(1, zB);
                    i15++;
                }
            } else {
                z13 = z12;
                z27 = eVar.f1304b;
                dVar2 = eVar.f1303a;
                if (z27) {
                    while (r5.hasNext()) {
                        constraintWidget5.l();
                        constraintWidget5.f1220a = false;
                        k kVar6 = constraintWidget5.f1226d;
                        kVar6.f1281e.f1274j = false;
                        kVar6.f1283g = false;
                        kVar6.n();
                        m mVar6 = constraintWidget5.f1228e;
                        mVar6.f1281e.f1274j = false;
                        mVar6.f1283g = false;
                        mVar6.m();
                    }
                    i26 = 0;
                    dVar2.l();
                    dVar2.f1220a = false;
                    k kVar7 = dVar2.f1226d;
                    kVar7.f1281e.f1274j = false;
                    kVar7.f1283g = false;
                    kVar7.n();
                    m mVar7 = dVar2.f1228e;
                    mVar7.f1281e.f1274j = false;
                    mVar7.f1283g = false;
                    mVar7.m();
                    eVar.c();
                } else {
                    i26 = 0;
                }
                eVar.b(eVar.f1306d);
                dVar2.U = i26;
                dVar2.V = i26;
                dVar2.f1226d.f1284h.d(i26);
                dVar2.f1228e.f1284h.d(i26);
                i27 = 1073741824;
                if (mode == 1073741824) {
                    zS = dVar.S(i26, zB);
                    i15 = 1;
                } else {
                    zS = true;
                    i15 = 0;
                }
                if (mode2 == 1073741824) {
                    zS &= dVar.S(1, zB);
                    i15++;
                }
            }
            if (zS) {
                if (mode == i27) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                if (mode2 == i27) {
                    z29 = true;
                } else {
                    z29 = false;
                }
                dVar.M(z28, z29);
            }
        } else {
            z13 = z12;
            zS = false;
            i15 = 0;
        }
        if (zS) {
        }
        int i33 = dVar.f1354z0;
        if (size > 0) {
            size3 = dVar.f14494n0.size();
            boolean zU2 = dVar.U(64);
            interfaceC0010b2 = dVar.f1345q0;
            i22 = 0;
            while (i22 < size3) {
                constraintWidget3 = dVar.f14494n0.get(i22);
                if (!(constraintWidget3 instanceof f)) {
                    i25 = size3;
                } else {
                    dimensionBehaviourN = constraintWidget3.n(0);
                    dimensionBehaviourN2 = constraintWidget3.n(1);
                    dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    i25 = size3;
                    if (dimensionBehaviourN == dimensionBehaviour3) {
                        z25 = false;
                    } else {
                        z25 = false;
                    }
                    if (!z25) {
                        if (dimensionBehaviourN == dimensionBehaviour3) {
                            z25 = true;
                        }
                        if (dimensionBehaviourN2 == dimensionBehaviour3) {
                            z25 = true;
                        }
                        z25 = dimensionBehaviourN != dimensionBehaviour3 ? true : true;
                    }
                    if (z25) {
                        bVar.a(interfaceC0010b2, constraintWidget3, 0);
                    }
                }
                i22++;
                size3 = i25;
            }
            constraintLayout = ((b) interfaceC0010b2).f1491a;
            childCount = constraintLayout.getChildCount();
            while (i23 < childCount) {
                childAt = constraintLayout.getChildAt(i23);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).updatePostMeasure(constraintLayout);
                }
            }
            size4 = constraintLayout.f1439a.size();
            if (size4 > 0) {
                while (i24 < size4) {
                    ((ConstraintHelper) constraintLayout.f1439a.get(i24)).updatePostMeasure(constraintLayout);
                }
            }
        }
        bVar.c(dVar);
        arrayList = bVar.f1288a;
        size2 = arrayList.size();
        if (size > 0) {
            bVar.b(dVar, iR, iO);
        }
        if (size2 > 0) {
            dimensionBehaviourArr = dVar.O;
            z14 = false;
            dimensionBehaviour = dimensionBehaviourArr[0];
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (dimensionBehaviourArr[1] == dimensionBehaviour2) {
                z16 = true;
            } else {
                z16 = false;
            }
            int iR8 = dVar.r();
            androidx.constraintlayout.solver.widgets.d dVar5 = bVar.f1290c;
            iMax = Math.max(iR8, dVar5.X);
            iMax2 = Math.max(dVar.o(), dVar5.Y);
            z17 = false;
            i16 = 0;
            while (i16 < size2) {
                constraintWidget2 = arrayList.get(i16);
                if (constraintWidget2 instanceof h) {
                    z23 = z16;
                } else {
                    iR4 = constraintWidget2.r();
                    z23 = z16;
                    iO4 = constraintWidget2.o();
                    zA = z17 | bVar.a(interfaceC0010b, constraintWidget2, 1);
                    iR5 = constraintWidget2.r();
                    iO5 = constraintWidget2.o();
                    if (iR5 != iR4) {
                        constraintWidget2.L(iR5);
                        if (z15) {
                            iMax = Math.max(iMax, constraintWidget2.m(ConstraintAnchor.Type.RIGHT).e() + constraintWidget2.s() + constraintWidget2.Q);
                        }
                        z24 = true;
                    }
                    if (iO5 != iO4) {
                        z24 = zA;
                        constraintWidget2.I(iO5);
                        if (z23) {
                            iMax2 = Math.max(iMax2, constraintWidget2.m(ConstraintAnchor.Type.BOTTOM).e() + constraintWidget2.t() + constraintWidget2.R);
                        }
                        z24 = true;
                    }
                    z24 = zA;
                    z17 = ((h) constraintWidget2).f1387v0 | z24;
                }
                i16++;
                z16 = z23;
            }
            z18 = z16;
            z19 = z17;
            i17 = 0;
            while (i17 < 2) {
                z21 = z19;
                i18 = 0;
                while (i18 < size2) {
                    constraintWidget = arrayList.get(i18);
                    if (constraintWidget instanceof l1.a) {
                        arrayList3 = arrayList;
                        if (constraintWidget.f1225c0 == 8) {
                            i20 = size2;
                            i21 = i18;
                        } else {
                            iR2 = constraintWidget.r();
                            iO2 = constraintWidget.o();
                            i20 = size2;
                            int i34 = constraintWidget.W;
                            i21 = i18;
                            boolean zA3 = bVar.a(interfaceC0010b, constraintWidget, i17 == 1 ? 2 : 1) | z21;
                            iR3 = constraintWidget.r();
                            z22 = zA3;
                            iO3 = constraintWidget.o();
                            if (iR3 != iR2) {
                                constraintWidget.L(iR3);
                                if (z15) {
                                    iMax = Math.max(iMax, constraintWidget.m(ConstraintAnchor.Type.RIGHT).e() + constraintWidget.s() + constraintWidget.Q);
                                }
                                z22 = true;
                            }
                            if (iO3 != iO2) {
                                constraintWidget.I(iO3);
                                if (z18) {
                                    iMax2 = Math.max(iMax2, constraintWidget.m(ConstraintAnchor.Type.BOTTOM).e() + constraintWidget.t() + constraintWidget.R);
                                }
                                z22 = true;
                            }
                            if (constraintWidget.f1257y) {
                                z21 = z22;
                            } else {
                                z21 = z22;
                            }
                        }
                    } else {
                        arrayList3 = arrayList;
                        if (constraintWidget.f1225c0 == 8) {
                            i20 = size2;
                            i21 = i18;
                        } else {
                            iR2 = constraintWidget.r();
                            iO2 = constraintWidget.o();
                            i20 = size2;
                            int i35 = constraintWidget.W;
                            i21 = i18;
                            boolean zA4 = bVar.a(interfaceC0010b, constraintWidget, i17 == 1 ? 2 : 1) | z21;
                            iR3 = constraintWidget.r();
                            z22 = zA4;
                            iO3 = constraintWidget.o();
                            if (iR3 != iR2) {
                                constraintWidget.L(iR3);
                                if (z15) {
                                    iMax = Math.max(iMax, constraintWidget.m(ConstraintAnchor.Type.RIGHT).e() + constraintWidget.s() + constraintWidget.Q);
                                }
                                z22 = true;
                            }
                            if (iO3 != iO2) {
                                constraintWidget.I(iO3);
                                if (z18) {
                                    iMax2 = Math.max(iMax2, constraintWidget.m(ConstraintAnchor.Type.BOTTOM).e() + constraintWidget.t() + constraintWidget.R);
                                }
                                z22 = true;
                            }
                            if (constraintWidget.f1257y) {
                                z21 = z22;
                            } else {
                                z21 = z22;
                            }
                        }
                    }
                    i18 = i21 + 1;
                    size2 = i20;
                    arrayList = arrayList3;
                }
                arrayList2 = arrayList;
                i19 = size2;
                if (z21) {
                    z19 = z21;
                    break;
                }
                bVar.b(dVar, iR, iO);
                i17++;
                size2 = i19;
                arrayList = arrayList2;
                z19 = false;
            }
            if (z19) {
                bVar.b(dVar, iR, iO);
                if (dVar.r() < iMax) {
                    dVar.L(iMax);
                    z14 = true;
                }
                if (dVar.o() < iMax2) {
                    dVar.I(iMax2);
                    z20 = true;
                } else {
                    z20 = z14;
                }
                if (z20) {
                    bVar.b(dVar, iR, iO);
                }
            }
        }
        dVar.f1354z0 = i33;
        androidx.constraintlayout.solver.c.f1187p = dVar.U(512);
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.f1445g = bVar;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1447i == null) {
                this.f1447i = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f1447i.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f1443e) {
            return;
        }
        this.f1443e = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f1442d) {
            return;
        }
        this.f1442d = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f1441c) {
            return;
        }
        this.f1441c = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f1440b) {
            return;
        }
        this.f1440b = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(c cVar) {
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f1444f = i10;
        androidx.constraintlayout.solver.widgets.d dVar = this.mLayoutWidget;
        dVar.f1354z0 = i10;
        androidx.constraintlayout.solver.c.f1187p = dVar.U(512);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r2v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
      (r2v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void setSelfDimensionBehaviour(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11, int i12, int i13) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        b bVar = this.mMeasurer;
        int i14 = bVar.f1495e;
        int i15 = bVar.f1494d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f1440b);
            }
        } else if (i10 == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f1440b) : 0;
        } else if (i10 != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
        } else {
            i11 = Math.min(this.f1442d - i15, i11);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i12 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f1441c);
            }
        } else if (i12 == 0) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f1441c);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f1443e - i14, i13);
        }
        if (i11 != dVar.r() || i13 != dVar.o()) {
            dVar.f1344p0.f1305c = true;
        }
        dVar.U = 0;
        dVar.V = 0;
        int i16 = this.f1442d - i15;
        int[] iArr = dVar.f1255w;
        iArr[0] = i16;
        iArr[1] = this.f1443e - i14;
        dVar.X = 0;
        dVar.Y = 0;
        dVar.J(dimensionBehaviour);
        dVar.L(i11);
        dVar.K(dimensionBehaviour2);
        dVar.I(i13);
        int i17 = this.f1440b - i15;
        if (i17 < 0) {
            dVar.X = 0;
        } else {
            dVar.X = i17;
        }
        int i18 = this.f1441c - i14;
        if (i18 < 0) {
            dVar.Y = 0;
        } else {
            dVar.Y = i18;
        }
    }

    public void setState(int i10, int i11, int i12) {
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.b(i11, i12, i10);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.f1439a = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.f1440b = 0;
        this.f1441c = 0;
        this.f1442d = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1443e = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mDirtyHierarchy = true;
        this.f1444f = 257;
        this.f1445g = null;
        this.mConstraintLayoutSpec = null;
        this.f1446h = -1;
        this.f1447i = new HashMap<>();
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.f1448j = new SparseArray<>();
        this.mMeasurer = new b(this);
        this.f1449k = 0;
        this.f1450l = 0;
        b(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildrenByIds = new SparseArray<>();
        this.f1439a = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.f1440b = 0;
        this.f1441c = 0;
        this.f1442d = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1443e = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mDirtyHierarchy = true;
        this.f1444f = 257;
        this.f1445g = null;
        this.mConstraintLayoutSpec = null;
        this.f1446h = -1;
        this.f1447i = new HashMap<>();
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.f1448j = new SparseArray<>();
        this.mMeasurer = new b(this);
        this.f1449k = 0;
        this.f1450l = 0;
        b(attributeSet, i10, 0);
    }

    @TargetApi(JSONToken.SET)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mChildrenByIds = new SparseArray<>();
        this.f1439a = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.f1440b = 0;
        this.f1441c = 0;
        this.f1442d = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1443e = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mDirtyHierarchy = true;
        this.f1444f = 257;
        this.f1445g = null;
        this.mConstraintLayoutSpec = null;
        this.f1446h = -1;
        this.f1447i = new HashMap<>();
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.f1448j = new SparseArray<>();
        this.mMeasurer = new b(this);
        this.f1449k = 0;
        this.f1450l = 0;
        b(attributeSet, i10, i11);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public final int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1451a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f1452a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1453b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f1454b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1455c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f1456c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1457d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f1458d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1459e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f1460e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1461f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f1462f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1463g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f1464g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1465h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public float f1466h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1467i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f1468i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1469j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f1470j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1471k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public float f1472k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1473l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public ConstraintWidget f1474l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1475m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1476n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f1477o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1478p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1479q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1480r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1481s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f1482t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f1483u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f1484v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f1485w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f1486x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f1487y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f1488z;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f1489a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1489a = sparseIntArray;
                sparseIntArray.append(64, 8);
                sparseIntArray.append(65, 9);
                sparseIntArray.append(67, 10);
                sparseIntArray.append(68, 11);
                sparseIntArray.append(74, 12);
                sparseIntArray.append(73, 13);
                sparseIntArray.append(46, 14);
                sparseIntArray.append(45, 15);
                sparseIntArray.append(43, 16);
                sparseIntArray.append(47, 2);
                sparseIntArray.append(49, 3);
                sparseIntArray.append(48, 4);
                sparseIntArray.append(82, 49);
                sparseIntArray.append(83, 50);
                sparseIntArray.append(53, 5);
                sparseIntArray.append(54, 6);
                sparseIntArray.append(55, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(69, 17);
                sparseIntArray.append(70, 18);
                sparseIntArray.append(52, 19);
                sparseIntArray.append(51, 20);
                sparseIntArray.append(86, 21);
                sparseIntArray.append(89, 22);
                sparseIntArray.append(87, 23);
                sparseIntArray.append(84, 24);
                sparseIntArray.append(88, 25);
                sparseIntArray.append(85, 26);
                sparseIntArray.append(60, 29);
                sparseIntArray.append(75, 30);
                sparseIntArray.append(50, 44);
                sparseIntArray.append(62, 45);
                sparseIntArray.append(77, 46);
                sparseIntArray.append(61, 47);
                sparseIntArray.append(76, 48);
                sparseIntArray.append(41, 27);
                sparseIntArray.append(40, 28);
                sparseIntArray.append(78, 31);
                sparseIntArray.append(56, 32);
                sparseIntArray.append(80, 33);
                sparseIntArray.append(79, 34);
                sparseIntArray.append(81, 35);
                sparseIntArray.append(58, 36);
                sparseIntArray.append(57, 37);
                sparseIntArray.append(59, 38);
                sparseIntArray.append(63, 39);
                sparseIntArray.append(72, 40);
                sparseIntArray.append(66, 41);
                sparseIntArray.append(44, 42);
                sparseIntArray.append(42, 43);
                sparseIntArray.append(71, 51);
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f1451a = -1;
            this.f1453b = -1;
            this.f1455c = -1.0f;
            this.f1457d = -1;
            this.f1459e = -1;
            this.f1461f = -1;
            this.f1463g = -1;
            this.f1465h = -1;
            this.f1467i = -1;
            this.f1469j = -1;
            this.f1471k = -1;
            this.f1473l = -1;
            this.f1475m = -1;
            this.f1476n = 0;
            this.f1477o = 0.0f;
            this.f1478p = -1;
            this.f1479q = -1;
            this.f1480r = -1;
            this.f1481s = -1;
            this.f1482t = -1;
            this.f1483u = -1;
            this.f1484v = -1;
            this.f1485w = -1;
            this.f1486x = -1;
            this.f1487y = -1;
            this.f1488z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f1452a0 = false;
            this.f1454b0 = -1;
            this.f1456c0 = -1;
            this.f1458d0 = -1;
            this.f1460e0 = -1;
            this.f1462f0 = -1;
            this.f1464g0 = -1;
            this.f1466h0 = 0.5f;
            this.f1474l0 = new ConstraintWidget();
            this.f1451a = layoutParams.f1451a;
            this.f1453b = layoutParams.f1453b;
            this.f1455c = layoutParams.f1455c;
            this.f1457d = layoutParams.f1457d;
            this.f1459e = layoutParams.f1459e;
            this.f1461f = layoutParams.f1461f;
            this.f1463g = layoutParams.f1463g;
            this.f1465h = layoutParams.f1465h;
            this.f1467i = layoutParams.f1467i;
            this.f1469j = layoutParams.f1469j;
            this.f1471k = layoutParams.f1471k;
            this.f1473l = layoutParams.f1473l;
            this.f1475m = layoutParams.f1475m;
            this.f1476n = layoutParams.f1476n;
            this.f1477o = layoutParams.f1477o;
            this.f1478p = layoutParams.f1478p;
            this.f1479q = layoutParams.f1479q;
            this.f1480r = layoutParams.f1480r;
            this.f1481s = layoutParams.f1481s;
            this.f1482t = layoutParams.f1482t;
            this.f1483u = layoutParams.f1483u;
            this.f1484v = layoutParams.f1484v;
            this.f1485w = layoutParams.f1485w;
            this.f1486x = layoutParams.f1486x;
            this.f1487y = layoutParams.f1487y;
            this.f1488z = layoutParams.f1488z;
            this.A = layoutParams.A;
            this.B = layoutParams.B;
            this.C = layoutParams.C;
            this.D = layoutParams.D;
            this.E = layoutParams.E;
            this.F = layoutParams.F;
            this.G = layoutParams.G;
            this.S = layoutParams.S;
            this.T = layoutParams.T;
            this.H = layoutParams.H;
            this.I = layoutParams.I;
            this.J = layoutParams.J;
            this.L = layoutParams.L;
            this.K = layoutParams.K;
            this.M = layoutParams.M;
            this.N = layoutParams.N;
            this.O = layoutParams.O;
            this.P = layoutParams.P;
            this.Q = layoutParams.Q;
            this.R = layoutParams.R;
            this.V = layoutParams.V;
            this.W = layoutParams.W;
            this.X = layoutParams.X;
            this.Y = layoutParams.Y;
            this.f1454b0 = layoutParams.f1454b0;
            this.f1456c0 = layoutParams.f1456c0;
            this.f1458d0 = layoutParams.f1458d0;
            this.f1460e0 = layoutParams.f1460e0;
            this.f1462f0 = layoutParams.f1462f0;
            this.f1464g0 = layoutParams.f1464g0;
            this.f1466h0 = layoutParams.f1466h0;
            this.U = layoutParams.U;
            this.f1474l0 = layoutParams.f1474l0;
        }

        public final void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.V = false;
                if (i10 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.W = false;
                if (i11 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f1455c == -1.0f && this.f1451a == -1 && this.f1453b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.f1474l0 instanceof f)) {
                this.f1474l0 = new f();
            }
            ((f) this.f1474l0).P(this.R);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0087  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(JSONToken.COLON)
        public final void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f1458d0 = -1;
            this.f1460e0 = -1;
            this.f1454b0 = -1;
            this.f1456c0 = -1;
            this.f1462f0 = this.f1482t;
            this.f1464g0 = this.f1484v;
            float f10 = this.f1488z;
            this.f1466h0 = f10;
            int i17 = this.f1451a;
            this.f1468i0 = i17;
            int i18 = this.f1453b;
            this.f1470j0 = i18;
            float f11 = this.f1455c;
            this.f1472k0 = f11;
            if (z11) {
                int i19 = this.f1478p;
                if (i19 != -1) {
                    this.f1458d0 = i19;
                } else {
                    int i20 = this.f1479q;
                    if (i20 != -1) {
                        this.f1460e0 = i20;
                    } else {
                        i11 = this.f1480r;
                        if (i11 != -1) {
                            this.f1456c0 = i11;
                            z10 = true;
                        }
                        i12 = this.f1481s;
                        if (i12 != -1) {
                            this.f1454b0 = i12;
                            z10 = true;
                        }
                        i13 = this.f1486x;
                        if (i13 != -1) {
                            this.f1464g0 = i13;
                        }
                        i14 = this.f1487y;
                        if (i14 != -1) {
                            this.f1462f0 = i14;
                        }
                        if (z10) {
                            this.f1466h0 = 1.0f - f10;
                        }
                        if (this.Y && this.R == 1) {
                            if (f11 != -1.0f) {
                                this.f1472k0 = 1.0f - f11;
                                this.f1468i0 = -1;
                                this.f1470j0 = -1;
                            } else if (i17 != -1) {
                                this.f1470j0 = i17;
                                this.f1468i0 = -1;
                                this.f1472k0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f1468i0 = i18;
                                this.f1470j0 = -1;
                                this.f1472k0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f1480r;
                if (i11 != -1) {
                    this.f1456c0 = i11;
                    z10 = true;
                }
                i12 = this.f1481s;
                if (i12 != -1) {
                    this.f1454b0 = i12;
                    z10 = true;
                }
                i13 = this.f1486x;
                if (i13 != -1) {
                    this.f1464g0 = i13;
                }
                i14 = this.f1487y;
                if (i14 != -1) {
                    this.f1462f0 = i14;
                }
                if (z10) {
                    this.f1466h0 = 1.0f - f10;
                }
                if (this.Y) {
                    if (f11 != -1.0f) {
                        this.f1472k0 = 1.0f - f11;
                        this.f1468i0 = -1;
                        this.f1470j0 = -1;
                    } else if (i17 != -1) {
                        this.f1470j0 = i17;
                        this.f1468i0 = -1;
                        this.f1472k0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f1468i0 = i18;
                        this.f1470j0 = -1;
                        this.f1472k0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f1478p;
                if (i21 != -1) {
                    this.f1456c0 = i21;
                }
                int i22 = this.f1479q;
                if (i22 != -1) {
                    this.f1454b0 = i22;
                }
                int i23 = this.f1480r;
                if (i23 != -1) {
                    this.f1458d0 = i23;
                }
                int i24 = this.f1481s;
                if (i24 != -1) {
                    this.f1460e0 = i24;
                }
                int i25 = this.f1486x;
                if (i25 != -1) {
                    this.f1462f0 = i25;
                }
                int i26 = this.f1487y;
                if (i26 != -1) {
                    this.f1464g0 = i26;
                }
            }
            if (this.f1480r == -1 && this.f1481s == -1 && this.f1479q == -1 && this.f1478p == -1) {
                int i27 = this.f1461f;
                if (i27 != -1) {
                    this.f1458d0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f1463g;
                    if (i28 != -1) {
                        this.f1460e0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f1457d;
                if (i29 != -1) {
                    this.f1454b0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f1459e;
                if (i30 != -1) {
                    this.f1456c0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            int i10;
            super(context, attributeSet);
            this.f1451a = -1;
            this.f1453b = -1;
            this.f1455c = -1.0f;
            this.f1457d = -1;
            this.f1459e = -1;
            this.f1461f = -1;
            this.f1463g = -1;
            this.f1465h = -1;
            this.f1467i = -1;
            this.f1469j = -1;
            this.f1471k = -1;
            this.f1473l = -1;
            this.f1475m = -1;
            this.f1476n = 0;
            this.f1477o = 0.0f;
            this.f1478p = -1;
            this.f1479q = -1;
            this.f1480r = -1;
            this.f1481s = -1;
            this.f1482t = -1;
            this.f1483u = -1;
            this.f1484v = -1;
            this.f1485w = -1;
            this.f1486x = -1;
            this.f1487y = -1;
            this.f1488z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f1452a0 = false;
            this.f1454b0 = -1;
            this.f1456c0 = -1;
            this.f1458d0 = -1;
            this.f1460e0 = -1;
            this.f1462f0 = -1;
            this.f1464g0 = -1;
            this.f1466h0 = 0.5f;
            this.f1474l0 = new ConstraintWidget();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.g0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f1489a.get(index);
                switch (i12) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1475m);
                        this.f1475m = resourceId;
                        if (resourceId == -1) {
                            this.f1475m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f1476n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1476n);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f1477o) % 360.0f;
                        this.f1477o = f10;
                        if (f10 < 0.0f) {
                            this.f1477o = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f1451a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1451a);
                        break;
                    case 6:
                        this.f1453b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1453b);
                        break;
                    case 7:
                        this.f1455c = typedArrayObtainStyledAttributes.getFloat(index, this.f1455c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1457d);
                        this.f1457d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1457d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1459e);
                        this.f1459e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1459e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1461f);
                        this.f1461f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1461f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1463g);
                        this.f1463g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1463g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1465h);
                        this.f1465h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1465h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case JSONToken.RBRACE /* 13 */:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1467i);
                        this.f1467i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1467i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case JSONToken.LBRACKET /* 14 */:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1469j);
                        this.f1469j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1469j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1471k);
                        this.f1471k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1471k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1473l);
                        this.f1473l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1473l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case JSONToken.COLON /* 17 */:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1478p);
                        this.f1478p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1478p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1479q);
                        this.f1479q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1479q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1480r);
                        this.f1480r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1480r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1481s);
                        this.f1481s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1481s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case JSONToken.SET /* 21 */:
                        this.f1482t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1482t);
                        break;
                    case 22:
                        this.f1483u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1483u);
                        break;
                    case 23:
                        this.f1484v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1484v);
                        break;
                    case 24:
                        this.f1485w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1485w);
                        break;
                    case 25:
                        this.f1486x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1486x);
                        break;
                    case 26:
                        this.f1487y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1487y);
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        break;
                    case 29:
                        this.f1488z = typedArrayObtainStyledAttributes.getFloat(index, this.f1488z);
                        break;
                    case v0.b.HIGH_LIMITED_APP_NUM /* 30 */:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        break;
                    case 31:
                        this.H = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.I = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
                                        String strSubstring2 = this.B.substring(i10, iIndexOf2);
                                        String strSubstring3 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring2.length() > 0 && strSubstring3.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring2);
                                                float f12 = Float.parseFloat(strSubstring3);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f12 / f11);
                                                    } else {
                                                        Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    } else {
                                        String strSubstring4 = this.B.substring(i10);
                                        if (strSubstring4.length() > 0) {
                                            Float.parseFloat(strSubstring4);
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case 51:
                                this.U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f1451a = -1;
            this.f1453b = -1;
            this.f1455c = -1.0f;
            this.f1457d = -1;
            this.f1459e = -1;
            this.f1461f = -1;
            this.f1463g = -1;
            this.f1465h = -1;
            this.f1467i = -1;
            this.f1469j = -1;
            this.f1471k = -1;
            this.f1473l = -1;
            this.f1475m = -1;
            this.f1476n = 0;
            this.f1477o = 0.0f;
            this.f1478p = -1;
            this.f1479q = -1;
            this.f1480r = -1;
            this.f1481s = -1;
            this.f1482t = -1;
            this.f1483u = -1;
            this.f1484v = -1;
            this.f1485w = -1;
            this.f1486x = -1;
            this.f1487y = -1;
            this.f1488z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f1452a0 = false;
            this.f1454b0 = -1;
            this.f1456c0 = -1;
            this.f1458d0 = -1;
            this.f1460e0 = -1;
            this.f1462f0 = -1;
            this.f1464g0 = -1;
            this.f1466h0 = 0.5f;
            this.f1474l0 = new ConstraintWidget();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1451a = -1;
            this.f1453b = -1;
            this.f1455c = -1.0f;
            this.f1457d = -1;
            this.f1459e = -1;
            this.f1461f = -1;
            this.f1463g = -1;
            this.f1465h = -1;
            this.f1467i = -1;
            this.f1469j = -1;
            this.f1471k = -1;
            this.f1473l = -1;
            this.f1475m = -1;
            this.f1476n = 0;
            this.f1477o = 0.0f;
            this.f1478p = -1;
            this.f1479q = -1;
            this.f1480r = -1;
            this.f1481s = -1;
            this.f1482t = -1;
            this.f1483u = -1;
            this.f1484v = -1;
            this.f1485w = -1;
            this.f1486x = -1;
            this.f1487y = -1;
            this.f1488z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f1452a0 = false;
            this.f1454b0 = -1;
            this.f1456c0 = -1;
            this.f1458d0 = -1;
            this.f1460e0 = -1;
            this.f1462f0 = -1;
            this.f1464g0 = -1;
            this.f1466h0 = 0.5f;
            this.f1474l0 = new ConstraintWidget();
        }
    }
}
