package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.taobao.windvane.extra.uc.v;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.view.u0;
import androidx.legacy.widget.Space;
import com.ahe.jscore.sdk.render.common.Constants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GridLayout extends ViewGroup {
    public static final int ALIGN_BOUNDS = 0;
    public static final int ALIGN_MARGINS = 1;
    public static final h BASELINE;
    public static final h BOTTOM;
    static final int CAN_STRETCH = 2;
    public static final h CENTER;
    static final int DEFAULT_CONTAINER_MARGIN = 0;
    static final boolean DEFAULT_ORDER_PRESERVED = true;
    public static final h END;
    public static final h FILL;
    public static final int HORIZONTAL = 0;
    static final int INFLEXIBLE = 0;
    public static final h LEFT;
    static final int MAX_SIZE = 100000;
    public static final h RIGHT;
    public static final h START;
    public static final h TOP;
    public static final int UNDEFINED = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH = 0;
    public static final int VERTICAL = 1;
    int mAlignmentMode;
    int mDefaultGap;
    final j mHorizontalAxis;
    int mLastLayoutParamsHashCode;
    int mOrientation;
    Printer mPrinter;
    boolean mUseDefaultMargins;
    final j mVerticalAxis;
    static final Printer LOG_PRINTER = new LogPrinter(3, GridLayout.class.getName());
    static final Printer NO_PRINTER = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2732a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2733b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2734c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2735d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2736e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f2737f = 2;
    static final h UNDEFINED_ALIGNMENT = new b();

    public static final class Assoc<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private Assoc(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        public static <K, V> Assoc<K, V> of(Class<K> cls, Class<V> cls2) {
            return new Assoc<>(cls, cls2);
        }

        public n<K, V> pack() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = get(i10).first;
                objArr2[i10] = get(i10).second;
            }
            return new n<>(objArr, objArr2);
        }

        public void put(K k10, V v10) {
            add(Pair.create(k10, v10));
        }
    }

    public static class a implements Printer {
        @Override // android.util.Printer
        public final void println(String str) {
        }
    }

    public static class b extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return Integer.MIN_VALUE;
        }
    }

    public static class c extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return 0;
        }
    }

    public static class e extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            return i10 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return i10 >> 1;
        }
    }

    public static class f extends h {

        public class a extends k {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f2753d;

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final int a(GridLayout gridLayout, View view, h hVar, int i10, boolean z10) {
                return Math.max(0, super.a(gridLayout, view, hVar, i10, z10));
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final void b(int i10, int i11) {
                super.b(i10, i11);
                this.f2753d = Math.max(this.f2753d, i10 + i11);
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final void c() {
                super.c();
                this.f2753d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final int d(boolean z10) {
                return Math.max(super.d(z10), this.f2753d);
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final k b() {
            return new a();
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return 0;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f2754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f2755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2756c = GridLayout.DEFAULT_ORDER_PRESERVED;

        public i(l lVar, m mVar) {
            this.f2754a = lVar;
            this.f2755b = mVar;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f2754a);
            sb2.append(" ");
            sb2.append(!this.f2756c ? "+>" : "->");
            sb2.append(" ");
            sb2.append(this.f2755b);
            return sb2.toString();
        }
    }

    public final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2757a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n<o, k> f2760d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n<l, m> f2762f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public n<l, m> f2764h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int[] f2766j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int[] f2768l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public i[] f2770n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int[] f2772p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f2774r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int[] f2776t;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2758b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2759c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2761e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2763g = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2765i = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2767k = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2769m = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f2771o = false;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f2773q = false;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f2775s = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f2777u = GridLayout.DEFAULT_ORDER_PRESERVED;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final m f2778v = new m(0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final m f2779w = new m(-100000);

        public j(boolean z10) {
            this.f2757a = z10;
        }

        public static void k(ArrayList arrayList, l lVar, m mVar, boolean z10) {
            if (lVar.a() == 0) {
                return;
            }
            if (z10) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).f2754a.equals(lVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new i(lVar, mVar));
        }

        public static boolean n(int[] iArr, i iVar) {
            if (!iVar.f2756c) {
                return false;
            }
            l lVar = iVar.f2754a;
            int i10 = lVar.f2784a;
            int i11 = iArr[i10] + iVar.f2755b.f2786a;
            int i12 = lVar.f2785b;
            if (i11 <= iArr[i12]) {
                return false;
            }
            iArr[i12] = i11;
            return GridLayout.DEFAULT_ORDER_PRESERVED;
        }

        public final String a(ArrayList arrayList) {
            StringBuilder sb2;
            String str = this.f2757a ? "x" : "y";
            StringBuilder sb3 = new StringBuilder();
            Iterator it = arrayList.iterator();
            boolean z10 = GridLayout.DEFAULT_ORDER_PRESERVED;
            while (it.hasNext()) {
                i iVar = (i) it.next();
                if (z10) {
                    z10 = false;
                } else {
                    sb3.append(", ");
                }
                l lVar = iVar.f2754a;
                int i10 = lVar.f2784a;
                int i11 = iVar.f2755b.f2786a;
                int i12 = lVar.f2785b;
                if (i10 < i12) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i10);
                    sb2.append(">=");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i10);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append("<=");
                    i11 = -i11;
                }
                sb2.append(i11);
                sb3.append(sb2.toString());
            }
            return sb3.toString();
        }

        public final void b(n<l, m> nVar, boolean z10) {
            for (m mVar : nVar.f2789c) {
                mVar.f2786a = Integer.MIN_VALUE;
            }
            k[] kVarArr = g().f2789c;
            for (int i10 = 0; i10 < kVarArr.length; i10++) {
                int iD = kVarArr[i10].d(z10);
                m mVar2 = nVar.f2789c[nVar.f2787a[i10]];
                int i11 = mVar2.f2786a;
                if (!z10) {
                    iD = -iD;
                }
                mVar2.f2786a = Math.max(i11, iD);
            }
        }

        public final void c(boolean z10) {
            int[] iArr = z10 ? this.f2766j : this.f2768l;
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = gridLayout.getChildAt(i10);
                if (childAt.getVisibility() != 8) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                    boolean z11 = this.f2757a;
                    l lVar = (z11 ? layoutParams.f2752b : layoutParams.f2751a).f2792b;
                    int i11 = z10 ? lVar.f2784a : lVar.f2785b;
                    iArr[i11] = Math.max(iArr[i11], gridLayout.getMargin1(childAt, z11, z10));
                }
            }
        }

        public final n<l, m> d(boolean z10) {
            l lVar;
            Assoc assocOf = Assoc.of(l.class, m.class);
            o[] oVarArr = g().f2788b;
            int length = oVarArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (z10) {
                    lVar = oVarArr[i10].f2792b;
                } else {
                    l lVar2 = oVarArr[i10].f2792b;
                    lVar = new l(lVar2.f2785b, lVar2.f2784a);
                }
                assocOf.put(lVar, new m());
            }
            return assocOf.pack();
        }

        public final i[] e() {
            if (this.f2770n == null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (this.f2762f == null) {
                    this.f2762f = d(GridLayout.DEFAULT_ORDER_PRESERVED);
                }
                if (!this.f2763g) {
                    b(this.f2762f, GridLayout.DEFAULT_ORDER_PRESERVED);
                    this.f2763g = GridLayout.DEFAULT_ORDER_PRESERVED;
                }
                n<l, m> nVar = this.f2762f;
                int i10 = 0;
                while (true) {
                    l[] lVarArr = nVar.f2788b;
                    if (i10 >= lVarArr.length) {
                        break;
                    }
                    k(arrayList, lVarArr[i10], nVar.f2789c[i10], false);
                    i10++;
                }
                if (this.f2764h == null) {
                    this.f2764h = d(false);
                }
                if (!this.f2765i) {
                    b(this.f2764h, false);
                    this.f2765i = GridLayout.DEFAULT_ORDER_PRESERVED;
                }
                n<l, m> nVar2 = this.f2764h;
                int i11 = 0;
                while (true) {
                    l[] lVarArr2 = nVar2.f2788b;
                    if (i11 >= lVarArr2.length) {
                        break;
                    }
                    k(arrayList2, lVarArr2[i11], nVar2.f2789c[i11], false);
                    i11++;
                }
                if (this.f2777u) {
                    int i12 = 0;
                    while (i12 < f()) {
                        int i13 = i12 + 1;
                        k(arrayList, new l(i12, i13), new m(0), GridLayout.DEFAULT_ORDER_PRESERVED);
                        i12 = i13;
                    }
                }
                int iF = f();
                k(arrayList, new l(0, iF), this.f2778v, false);
                k(arrayList2, new l(iF, 0), this.f2779w, false);
                this.f2770n = (i[]) GridLayout.append(r(arrayList), r(arrayList2));
            }
            if (!this.f2771o) {
                if (this.f2762f == null) {
                    this.f2762f = d(GridLayout.DEFAULT_ORDER_PRESERVED);
                }
                if (!this.f2763g) {
                    b(this.f2762f, GridLayout.DEFAULT_ORDER_PRESERVED);
                    this.f2763g = GridLayout.DEFAULT_ORDER_PRESERVED;
                }
                if (this.f2764h == null) {
                    this.f2764h = d(false);
                }
                if (!this.f2765i) {
                    b(this.f2764h, false);
                    this.f2765i = GridLayout.DEFAULT_ORDER_PRESERVED;
                }
                this.f2771o = GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return this.f2770n;
        }

        public final int f() {
            return Math.max(this.f2758b, i());
        }

        public final n<o, k> g() {
            int i10;
            n<o, k> nVar = this.f2760d;
            GridLayout gridLayout = GridLayout.this;
            boolean z10 = this.f2757a;
            if (nVar == null) {
                Assoc assocOf = Assoc.of(o.class, k.class);
                int childCount = gridLayout.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(gridLayout.getChildAt(i11));
                    o oVar = z10 ? layoutParams.f2752b : layoutParams.f2751a;
                    assocOf.put(oVar, oVar.a(z10).b());
                }
                this.f2760d = assocOf.pack();
            }
            if (!this.f2761e) {
                for (k kVar : this.f2760d.f2789c) {
                    kVar.c();
                }
                int childCount2 = gridLayout.getChildCount();
                for (int i12 = 0; i12 < childCount2; i12++) {
                    View childAt = gridLayout.getChildAt(i12);
                    LayoutParams layoutParams2 = gridLayout.getLayoutParams(childAt);
                    o oVar2 = z10 ? layoutParams2.f2752b : layoutParams2.f2751a;
                    int measurementIncludingMargin = gridLayout.getMeasurementIncludingMargin(childAt, z10);
                    if (oVar2.f2794d == 0.0f) {
                        i10 = 0;
                    } else {
                        if (this.f2776t == null) {
                            this.f2776t = new int[gridLayout.getChildCount()];
                        }
                        i10 = this.f2776t[i12];
                    }
                    int i13 = measurementIncludingMargin + i10;
                    n<o, k> nVar2 = this.f2760d;
                    k kVar2 = nVar2.f2789c[nVar2.f2787a[i12]];
                    kVar2.f2783c = ((oVar2.f2793c == GridLayout.UNDEFINED_ALIGNMENT && oVar2.f2794d == 0.0f) ? 0 : 2) & kVar2.f2783c;
                    int iA = oVar2.a(z10).a(i13, u0.a(gridLayout), childAt);
                    kVar2.b(iA, i13 - iA);
                }
                this.f2761e = GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return this.f2760d;
        }

        public final int[] h() {
            boolean z10;
            if (this.f2772p == null) {
                this.f2772p = new int[f() + 1];
            }
            if (!this.f2773q) {
                int[] iArr = this.f2772p;
                boolean z11 = this.f2775s;
                GridLayout gridLayout = GridLayout.this;
                float f10 = 0.0f;
                boolean z12 = this.f2757a;
                if (!z11) {
                    int childCount = gridLayout.getChildCount();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= childCount) {
                            z10 = false;
                            break;
                        }
                        View childAt = gridLayout.getChildAt(i10);
                        if (childAt.getVisibility() != 8) {
                            LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                            if ((z12 ? layoutParams.f2752b : layoutParams.f2751a).f2794d != 0.0f) {
                                z10 = GridLayout.DEFAULT_ORDER_PRESERVED;
                                break;
                            }
                        }
                        i10++;
                    }
                    this.f2774r = z10;
                    this.f2775s = GridLayout.DEFAULT_ORDER_PRESERVED;
                }
                if (this.f2774r) {
                    if (this.f2776t == null) {
                        this.f2776t = new int[gridLayout.getChildCount()];
                    }
                    Arrays.fill(this.f2776t, 0);
                    q(e(), iArr, GridLayout.DEFAULT_ORDER_PRESERVED);
                    int childCount2 = (gridLayout.getChildCount() * this.f2778v.f2786a) + 1;
                    if (childCount2 >= 2) {
                        int childCount3 = gridLayout.getChildCount();
                        for (int i11 = 0; i11 < childCount3; i11++) {
                            View childAt2 = gridLayout.getChildAt(i11);
                            if (childAt2.getVisibility() != 8) {
                                LayoutParams layoutParams2 = gridLayout.getLayoutParams(childAt2);
                                f10 += (z12 ? layoutParams2.f2752b : layoutParams2.f2751a).f2794d;
                            }
                        }
                        int i12 = -1;
                        int i13 = 0;
                        boolean zQ = GridLayout.DEFAULT_ORDER_PRESERVED;
                        while (i13 < childCount2) {
                            int i14 = (int) ((((long) i13) + ((long) childCount2)) / 2);
                            m();
                            p(f10, i14);
                            zQ = q(e(), iArr, false);
                            if (zQ) {
                                i13 = i14 + 1;
                                i12 = i14;
                            } else {
                                childCount2 = i14;
                            }
                        }
                        if (i12 > 0 && !zQ) {
                            m();
                            p(f10, i12);
                            q(e(), iArr, GridLayout.DEFAULT_ORDER_PRESERVED);
                        }
                    }
                } else {
                    q(e(), iArr, GridLayout.DEFAULT_ORDER_PRESERVED);
                }
                if (!this.f2777u) {
                    int i15 = iArr[0];
                    int length = iArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        iArr[i16] = iArr[i16] - i15;
                    }
                }
                this.f2773q = GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return this.f2772p;
        }

        public final int i() {
            if (this.f2759c == Integer.MIN_VALUE) {
                GridLayout gridLayout = GridLayout.this;
                int childCount = gridLayout.getChildCount();
                int iMax = -1;
                for (int i10 = 0; i10 < childCount; i10++) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(gridLayout.getChildAt(i10));
                    l lVar = (this.f2757a ? layoutParams.f2752b : layoutParams.f2751a).f2792b;
                    iMax = Math.max(Math.max(Math.max(iMax, lVar.f2784a), lVar.f2785b), lVar.a());
                }
                this.f2759c = Math.max(0, iMax != -1 ? iMax : Integer.MIN_VALUE);
            }
            return this.f2759c;
        }

        public final int j(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode == Integer.MIN_VALUE) {
                this.f2778v.f2786a = 0;
                this.f2779w.f2786a = -size;
                this.f2773q = false;
                return h()[f()];
            }
            if (mode == 0) {
                this.f2778v.f2786a = 0;
                this.f2779w.f2786a = -100000;
                this.f2773q = false;
                return h()[f()];
            }
            if (mode != 1073741824) {
                return 0;
            }
            this.f2778v.f2786a = size;
            this.f2779w.f2786a = -size;
            this.f2773q = false;
            return h()[f()];
        }

        public final void l() {
            this.f2759c = Integer.MIN_VALUE;
            this.f2760d = null;
            this.f2762f = null;
            this.f2764h = null;
            this.f2766j = null;
            this.f2768l = null;
            this.f2770n = null;
            this.f2772p = null;
            this.f2776t = null;
            this.f2775s = false;
            m();
        }

        public final void m() {
            this.f2761e = false;
            this.f2763g = false;
            this.f2765i = false;
            this.f2767k = false;
            this.f2769m = false;
            this.f2771o = false;
            this.f2773q = false;
        }

        public final void o(int i10) {
            if (i10 != Integer.MIN_VALUE && i10 < i()) {
                GridLayout.handleInvalidParams((this.f2757a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            }
            this.f2758b = i10;
        }

        public final void p(float f10, int i10) {
            Arrays.fill(this.f2776t, 0);
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = gridLayout.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                    float f11 = (this.f2757a ? layoutParams.f2752b : layoutParams.f2751a).f2794d;
                    if (f11 != 0.0f) {
                        int iRound = Math.round((i10 * f11) / f10);
                        this.f2776t[i11] = iRound;
                        i10 -= iRound;
                        f10 -= f11;
                    }
                }
            }
        }

        public final boolean q(i[] iVarArr, int[] iArr, boolean z10) {
            String str = this.f2757a ? Constants.ViewPager.SCROLL_DIRECTION_HORIZONTAL : Constants.ViewPager.SCROLL_DIRECTION_VERTICAL;
            int iF = f() + 1;
            boolean[] zArr = null;
            loop0: for (int i10 = 0; i10 < iVarArr.length; i10++) {
                Arrays.fill(iArr, 0);
                for (int i11 = 0; i11 < iF; i11++) {
                    boolean zN = false;
                    for (i iVar : iVarArr) {
                        zN |= n(iArr, iVar);
                    }
                    if (!zN) {
                        if (zArr == null) {
                            break loop0;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < iVarArr.length; i12++) {
                            i iVar2 = iVarArr[i12];
                            if (zArr[i12]) {
                                arrayList.add(iVar2);
                            }
                            if (!iVar2.f2756c) {
                                arrayList2.add(iVar2);
                            }
                        }
                        Printer printer = GridLayout.this.mPrinter;
                        StringBuilder sbB = v.b(str, " constraints: ");
                        sbB.append(a(arrayList));
                        sbB.append(" are inconsistent; permanently removing: ");
                        sbB.append(a(arrayList2));
                        sbB.append(". ");
                        printer.println(sbB.toString());
                        return GridLayout.DEFAULT_ORDER_PRESERVED;
                    }
                }
                if (!z10) {
                    return false;
                }
                boolean[] zArr2 = new boolean[iVarArr.length];
                for (int i13 = 0; i13 < iF; i13++) {
                    int length = iVarArr.length;
                    for (int i14 = 0; i14 < length; i14++) {
                        zArr2[i14] = zArr2[i14] | n(iArr, iVarArr[i14]);
                    }
                }
                if (i10 == 0) {
                    zArr = zArr2;
                }
                for (int i15 = 0; i15 < iVarArr.length; i15++) {
                    if (zArr2[i15]) {
                        i iVar3 = iVarArr[i15];
                        l lVar = iVar3.f2754a;
                        if (lVar.f2784a >= lVar.f2785b) {
                            iVar3.f2756c = false;
                            break;
                        }
                    }
                }
            }
            return GridLayout.DEFAULT_ORDER_PRESERVED;
        }

        public final i[] r(ArrayList arrayList) {
            androidx.gridlayout.widget.b bVar = new androidx.gridlayout.widget.b(this, (i[]) arrayList.toArray(new i[arrayList.size()]));
            int length = bVar.f2799c.length;
            for (int i10 = 0; i10 < length; i10++) {
                bVar.a(i10);
            }
            return bVar.f2797a;
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2783c;

        public k() {
            c();
        }

        public int a(GridLayout gridLayout, View view, h hVar, int i10, boolean z10) {
            return this.f2781a - hVar.a(i10, u0.a(gridLayout), view);
        }

        public void b(int i10, int i11) {
            this.f2781a = Math.max(this.f2781a, i10);
            this.f2782b = Math.max(this.f2782b, i11);
        }

        public void c() {
            this.f2781a = Integer.MIN_VALUE;
            this.f2782b = Integer.MIN_VALUE;
            this.f2783c = 2;
        }

        public int d(boolean z10) {
            return (z10 || !GridLayout.canStretch(this.f2783c)) ? this.f2781a + this.f2782b : GridLayout.MAX_SIZE;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Bounds{before=");
            sb2.append(this.f2781a);
            sb2.append(", after=");
            return android.taobao.windvane.webview.c.a(sb2, this.f2782b, '}');
        }
    }

    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2785b;

        public l(int i10, int i11) {
            this.f2784a = i10;
            this.f2785b = i11;
        }

        public final int a() {
            return this.f2785b - this.f2784a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            if (obj == null || l.class != obj.getClass()) {
                return false;
            }
            l lVar = (l) obj;
            if (this.f2785b == lVar.f2785b && this.f2784a == lVar.f2784a) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return false;
        }

        public final int hashCode() {
            return (this.f2784a * 31) + this.f2785b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f2784a);
            sb2.append(", ");
            return com.alibaba.fastjson.serializer.b.c(this.f2785b, "]", sb2);
        }
    }

    public static final class n<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f2787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K[] f2788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V[] f2789c;

        public n(K[] kArr, V[] vArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap map = new HashMap();
            for (int i10 = 0; i10 < length; i10++) {
                K k10 = kArr[i10];
                Integer numValueOf = (Integer) map.get(k10);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(map.size());
                    map.put(k10, numValueOf);
                }
                iArr[i10] = numValueOf.intValue();
            }
            this.f2787a = iArr;
            this.f2788b = (K[]) a(kArr, iArr);
            this.f2789c = (V[]) a(vArr, iArr);
        }

        public static <K> K[] a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.max2(iArr, -1) + 1));
            for (int i10 = 0; i10 < length; i10++) {
                kArr2[iArr[i10]] = kArr[i10];
            }
            return kArr2;
        }
    }

    public static class o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final o f2790e = GridLayout.spec(Integer.MIN_VALUE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f2792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f2793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f2794d;

        public o(boolean z10, l lVar, h hVar, float f10) {
            this.f2791a = z10;
            this.f2792b = lVar;
            this.f2793c = hVar;
            this.f2794d = f10;
        }

        public final h a(boolean z10) {
            h hVar = GridLayout.UNDEFINED_ALIGNMENT;
            h hVar2 = this.f2793c;
            if (hVar2 != hVar) {
                return hVar2;
            }
            if (this.f2794d == 0.0f) {
                return z10 ? GridLayout.START : GridLayout.BASELINE;
            }
            return GridLayout.FILL;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            if (obj == null || o.class != obj.getClass()) {
                return false;
            }
            o oVar = (o) obj;
            if (this.f2793c.equals(oVar.f2793c) && this.f2792b.equals(oVar.f2792b)) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return false;
        }

        public final int hashCode() {
            return this.f2793c.hashCode() + (this.f2792b.hashCode() * 31);
        }
    }

    static {
        c cVar = new c();
        d dVar = new d();
        TOP = cVar;
        BOTTOM = dVar;
        START = cVar;
        END = dVar;
        LEFT = new androidx.gridlayout.widget.a(cVar, dVar);
        RIGHT = new androidx.gridlayout.widget.a(dVar, cVar);
        CENTER = new e();
        BASELINE = new f();
        FILL = new g();
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mHorizontalAxis = new j(DEFAULT_ORDER_PRESERVED);
        this.mVerticalAxis = new j(false);
        this.mOrientation = 0;
        this.mUseDefaultMargins = false;
        this.mAlignmentMode = 1;
        this.mLastLayoutParamsHashCode = 0;
        this.mPrinter = LOG_PRINTER;
        this.mDefaultGap = context.getResources().getDimensionPixelOffset(2131165510);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.x1);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(f2733b, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(f2734c, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(f2732a, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(f2735d, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(0, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f2736e, DEFAULT_ORDER_PRESERVED));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f2737f, DEFAULT_ORDER_PRESERVED));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int adjust(int i10, int i11) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11 + i10), View.MeasureSpec.getMode(i10));
    }

    public static <T> T[] append(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static boolean canStretch(int i10) {
        if ((i10 & 2) != 0) {
            return DEFAULT_ORDER_PRESERVED;
        }
        return false;
    }

    public static h getAlignment(int i10, boolean z10) {
        int i11 = (i10 & (z10 ? 7 : 112)) >> (z10 ? 0 : 4);
        if (i11 == 1) {
            return CENTER;
        }
        if (i11 == 3) {
            return z10 ? LEFT : TOP;
        }
        if (i11 == 5) {
            return z10 ? RIGHT : BOTTOM;
        }
        if (i11 == 7) {
            return FILL;
        }
        if (i11 != 8388611) {
            return i11 != 8388613 ? UNDEFINED_ALIGNMENT : END;
        }
        return START;
    }

    public static void h(LayoutParams layoutParams, int i10, int i11, int i12, int i13) {
        l lVar = new l(i10, i11 + i10);
        o oVar = layoutParams.f2751a;
        layoutParams.f2751a = new o(oVar.f2791a, lVar, oVar.f2793c, oVar.f2794d);
        l lVar2 = new l(i12, i13 + i12);
        o oVar2 = layoutParams.f2752b;
        layoutParams.f2752b = new o(oVar2.f2791a, lVar2, oVar2.f2793c, oVar2.f2794d);
    }

    public static void handleInvalidParams(String str) {
        throw new IllegalArgumentException(android.taobao.windvane.jsbridge.api.d.b(str, ". "));
    }

    public static int max2(int[] iArr, int i10) {
        for (int i11 : iArr) {
            i10 = Math.max(i10, i11);
        }
        return i10;
    }

    public static o spec(int i10, int i11, h hVar, float f10) {
        return new o(i10 != Integer.MIN_VALUE ? DEFAULT_ORDER_PRESERVED : false, new l(i10, i11 + i10), hVar, f10);
    }

    public final void a(LayoutParams layoutParams, boolean z10) {
        String str = z10 ? "column" : "row";
        l lVar = (z10 ? layoutParams.f2752b : layoutParams.f2751a).f2792b;
        int i10 = lVar.f2784a;
        if (i10 != Integer.MIN_VALUE && i10 < 0) {
            handleInvalidParams(str.concat(" indices must be positive"));
        }
        int i11 = (z10 ? this.mHorizontalAxis : this.mVerticalAxis).f2758b;
        if (i11 != Integer.MIN_VALUE) {
            if (lVar.f2785b > i11) {
                handleInvalidParams(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (lVar.a() > i11) {
                handleInvalidParams(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    public final int b() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                iHashCode = ((LayoutParams) childAt.getLayoutParams()).hashCode() + (iHashCode * 31);
            }
        }
        return iHashCode;
    }

    public final void c() {
        int i10 = this.mLastLayoutParamsHashCode;
        if (i10 != 0) {
            if (i10 != b()) {
                this.mPrinter.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
                e();
                c();
                return;
            }
            return;
        }
        boolean z10 = this.mOrientation == 0 ? DEFAULT_ORDER_PRESERVED : false;
        int i11 = (z10 ? this.mHorizontalAxis : this.mVerticalAxis).f2758b;
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        int[] iArr = new int[i11];
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i14).getLayoutParams();
            o oVar = z10 ? layoutParams.f2751a : layoutParams.f2752b;
            l lVar = oVar.f2792b;
            int iA = lVar.a();
            boolean z11 = oVar.f2791a;
            if (z11) {
                i12 = lVar.f2784a;
            }
            o oVar2 = z10 ? layoutParams.f2752b : layoutParams.f2751a;
            l lVar2 = oVar2.f2792b;
            int iA2 = lVar2.a();
            boolean z12 = oVar2.f2791a;
            int i15 = lVar2.f2784a;
            if (i11 != 0) {
                iA2 = Math.min(iA2, i11 - (z12 ? Math.min(i15, i11) : 0));
            }
            if (z12) {
                i13 = i15;
            }
            if (i11 != 0) {
                if (!z11 || !z12) {
                    while (true) {
                        int i16 = i13 + iA2;
                        if (i16 <= i11) {
                            int i17 = i13;
                            while (true) {
                                if (i17 >= i16) {
                                    break;
                                } else if (iArr[i17] > i12) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                        if (z12) {
                            i12++;
                        } else if (i16 <= i11) {
                            i13++;
                        } else {
                            i12++;
                            i13 = 0;
                        }
                    }
                }
                Arrays.fill(iArr, Math.min(i13, i11), Math.min(i13 + iA2, i11), i12 + iA);
            }
            if (z10) {
                h(layoutParams, i12, iA, i13, iA2);
            } else {
                h(layoutParams, i13, iA2, i12, iA);
            }
            i13 += iA2;
        }
        this.mLastLayoutParamsHashCode = b();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        a(layoutParams2, DEFAULT_ORDER_PRESERVED);
        a(layoutParams2, false);
        return DEFAULT_ORDER_PRESERVED;
    }

    public final int d(View view, boolean z10, boolean z11) {
        int[] iArr;
        if (this.mAlignmentMode == 1) {
            return getMargin1(view, z10, z11);
        }
        j jVar = z10 ? this.mHorizontalAxis : this.mVerticalAxis;
        if (z11) {
            if (jVar.f2766j == null) {
                jVar.f2766j = new int[jVar.f() + 1];
            }
            if (!jVar.f2767k) {
                jVar.c(DEFAULT_ORDER_PRESERVED);
                jVar.f2767k = DEFAULT_ORDER_PRESERVED;
            }
            iArr = jVar.f2766j;
        } else {
            if (jVar.f2768l == null) {
                jVar.f2768l = new int[jVar.f() + 1];
            }
            if (!jVar.f2769m) {
                jVar.c(false);
                jVar.f2769m = DEFAULT_ORDER_PRESERVED;
            }
            iArr = jVar.f2768l;
        }
        LayoutParams layoutParams = getLayoutParams(view);
        l lVar = (z10 ? layoutParams.f2752b : layoutParams.f2751a).f2792b;
        return iArr[z11 ? lVar.f2784a : lVar.f2785b];
    }

    public final void e() {
        this.mLastLayoutParamsHashCode = 0;
        j jVar = this.mHorizontalAxis;
        if (jVar != null) {
            jVar.l();
        }
        j jVar2 = this.mVerticalAxis;
        if (jVar2 != null) {
            jVar2.l();
        }
        j jVar3 = this.mHorizontalAxis;
        if (jVar3 == null || this.mVerticalAxis == null) {
            return;
        }
        jVar3.m();
        this.mVerticalAxis.m();
    }

    public final void f(View view, int i10, int i11, int i12, int i13) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, d(view, DEFAULT_ORDER_PRESERVED, false) + d(view, DEFAULT_ORDER_PRESERVED, DEFAULT_ORDER_PRESERVED), i12), ViewGroup.getChildMeasureSpec(i11, d(view, false, false) + d(view, false, DEFAULT_ORDER_PRESERVED), i13));
    }

    public final void g(int i10, int i11, boolean z10) {
        int i12;
        int i13;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                i12 = i10;
                i13 = i11;
            } else {
                LayoutParams layoutParams = getLayoutParams(childAt);
                if (z10) {
                    i12 = i10;
                    i13 = i11;
                    f(childAt, i12, i13, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                } else {
                    i12 = i10;
                    i13 = i11;
                    boolean z11 = this.mOrientation == 0 ? DEFAULT_ORDER_PRESERVED : false;
                    o oVar = z11 ? layoutParams.f2752b : layoutParams.f2751a;
                    if (oVar.a(z11) == FILL) {
                        int[] iArrH = (z11 ? this.mHorizontalAxis : this.mVerticalAxis).h();
                        l lVar = oVar.f2792b;
                        int iD = (iArrH[lVar.f2785b] - iArrH[lVar.f2784a]) - (d(childAt, z11, false) + d(childAt, z11, DEFAULT_ORDER_PRESERVED));
                        if (z11) {
                            f(childAt, i12, i13, iD, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                        } else {
                            f(childAt, i12, i13, ((ViewGroup.MarginLayoutParams) layoutParams).width, iD);
                        }
                    }
                }
            }
            i14++;
            i10 = i12;
            i11 = i13;
        }
    }

    public int getAlignmentMode() {
        return this.mAlignmentMode;
    }

    public int getColumnCount() {
        return this.mHorizontalAxis.f();
    }

    public final LayoutParams getLayoutParams(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    public int getMargin1(View view, boolean z10, boolean z11) {
        int i10;
        LayoutParams layoutParams = getLayoutParams(view);
        if (z10) {
            i10 = z11 ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i10 = z11 ? ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.mUseDefaultMargins) {
            o oVar = z10 ? layoutParams.f2752b : layoutParams.f2751a;
            j jVar = z10 ? this.mHorizontalAxis : this.mVerticalAxis;
            l lVar = oVar.f2792b;
            if (z10) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                if (ViewCompat.e.d(this) == 1) {
                    z11 = !z11 ? DEFAULT_ORDER_PRESERVED : false;
                }
            }
            if (!z11) {
                jVar.f();
            }
            if (view.getClass() != Space.class && view.getClass() != android.widget.Space.class) {
                return this.mDefaultGap / 2;
            }
        }
        return 0;
    }

    public final int getMeasurementIncludingMargin(View view, boolean z10) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return d(view, z10, false) + d(view, z10, DEFAULT_ORDER_PRESERVED) + (z10 ? view.getMeasuredWidth() : view.getMeasuredHeight());
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public Printer getPrinter() {
        return this.mPrinter;
    }

    public int getRowCount() {
        return this.mVerticalAxis.f();
    }

    public boolean getUseDefaultMargins() {
        return this.mUseDefaultMargins;
    }

    public boolean isColumnOrderPreserved() {
        return this.mHorizontalAxis.f2777u;
    }

    public boolean isRowOrderPreserved() {
        return this.mVerticalAxis.f2777u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        GridLayout gridLayout = this;
        gridLayout.c();
        int i16 = i12 - i10;
        int paddingLeft = gridLayout.getPaddingLeft();
        int paddingTop = gridLayout.getPaddingTop();
        int paddingRight = gridLayout.getPaddingRight();
        int paddingBottom = gridLayout.getPaddingBottom();
        j jVar = gridLayout.mHorizontalAxis;
        int i17 = (i16 - paddingLeft) - paddingRight;
        jVar.f2778v.f2786a = i17;
        jVar.f2779w.f2786a = -i17;
        jVar.f2773q = false;
        jVar.h();
        j jVar2 = gridLayout.mVerticalAxis;
        int i18 = ((i13 - i11) - paddingTop) - paddingBottom;
        jVar2.f2778v.f2786a = i18;
        jVar2.f2779w.f2786a = -i18;
        jVar2.f2773q = false;
        jVar2.h();
        int[] iArrH = gridLayout.mHorizontalAxis.h();
        int[] iArrH2 = gridLayout.mVerticalAxis.h();
        int childCount = gridLayout.getChildCount();
        int i19 = 0;
        while (i19 < childCount) {
            View childAt = gridLayout.getChildAt(i19);
            if (childAt.getVisibility() == 8) {
                i14 = i16;
                i15 = paddingLeft;
            } else {
                LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                o oVar = layoutParams.f2752b;
                o oVar2 = layoutParams.f2751a;
                l lVar = oVar.f2792b;
                l lVar2 = oVar2.f2792b;
                int i20 = iArrH[lVar.f2784a];
                int i21 = iArrH2[lVar2.f2784a];
                int i22 = iArrH[lVar.f2785b] - i20;
                int i23 = iArrH2[lVar2.f2785b] - i21;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                h hVarA = oVar.a(DEFAULT_ORDER_PRESERVED);
                h hVarA2 = oVar2.a(false);
                n<o, k> nVarG = gridLayout.mHorizontalAxis.g();
                k kVar = nVarG.f2789c[nVarG.f2787a[i19]];
                n<o, k> nVarG2 = gridLayout.mVerticalAxis.g();
                k kVar2 = nVarG2.f2789c[nVarG2.f2787a[i19]];
                int iD = hVarA.d(i22 - kVar.d(DEFAULT_ORDER_PRESERVED), childAt);
                int iD2 = hVarA2.d(i23 - kVar2.d(DEFAULT_ORDER_PRESERVED), childAt);
                int iD3 = gridLayout.d(childAt, DEFAULT_ORDER_PRESERVED, DEFAULT_ORDER_PRESERVED);
                int iD4 = gridLayout.d(childAt, false, DEFAULT_ORDER_PRESERVED);
                int iD5 = gridLayout.d(childAt, DEFAULT_ORDER_PRESERVED, false);
                int i24 = iD3 + iD5;
                int iD6 = iD4 + gridLayout.d(childAt, false, false);
                i14 = i16;
                int iA = kVar.a(gridLayout, childAt, hVarA, measuredWidth + i24, DEFAULT_ORDER_PRESERVED);
                i15 = paddingLeft;
                int iA2 = kVar2.a(this, childAt, hVarA2, measuredHeight + iD6, false);
                int iE = hVarA.e(measuredWidth, i22 - i24);
                int iE2 = hVarA2.e(measuredHeight, i23 - iD6);
                int i25 = i20 + iD + iA;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                int i26 = ViewCompat.e.d(this) == 1 ? (((i14 - iE) - paddingRight) - iD5) - i25 : i15 + iD3 + i25;
                int i27 = paddingTop + i21 + iD2 + iA2 + iD4;
                if (iE != childAt.getMeasuredWidth() || iE2 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iE, 1073741824), View.MeasureSpec.makeMeasureSpec(iE2, 1073741824));
                }
                childAt.layout(i26, i27, iE + i26, iE2 + i27);
            }
            i19++;
            gridLayout = this;
            i16 = i14;
            paddingLeft = i15;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iJ;
        int iJ2;
        c();
        j jVar = this.mHorizontalAxis;
        if (jVar != null && this.mVerticalAxis != null) {
            jVar.m();
            this.mVerticalAxis.m();
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int iAdjust = adjust(i10, -paddingRight);
        int iAdjust2 = adjust(i11, -paddingBottom);
        g(iAdjust, iAdjust2, DEFAULT_ORDER_PRESERVED);
        if (this.mOrientation == 0) {
            iJ = this.mHorizontalAxis.j(iAdjust);
            g(iAdjust, iAdjust2, false);
            iJ2 = this.mVerticalAxis.j(iAdjust2);
        } else {
            int iJ3 = this.mVerticalAxis.j(iAdjust2);
            g(iAdjust, iAdjust2, false);
            iJ = this.mHorizontalAxis.j(iAdjust);
            iJ2 = iJ3;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iJ + paddingRight, getSuggestedMinimumWidth()), i10, 0), View.resolveSizeAndState(Math.max(iJ2 + paddingBottom, getSuggestedMinimumHeight()), i11, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        e();
    }

    public void setAlignmentMode(int i10) {
        this.mAlignmentMode = i10;
        requestLayout();
    }

    public void setColumnCount(int i10) {
        this.mHorizontalAxis.o(i10);
        e();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z10) {
        j jVar = this.mHorizontalAxis;
        jVar.f2777u = z10;
        jVar.l();
        e();
        requestLayout();
    }

    public void setOrientation(int i10) {
        if (this.mOrientation != i10) {
            this.mOrientation = i10;
            e();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = NO_PRINTER;
        }
        this.mPrinter = printer;
    }

    public void setRowCount(int i10) {
        this.mVerticalAxis.o(i10);
        e();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z10) {
        j jVar = this.mVerticalAxis;
        jVar.f2777u = z10;
        jVar.l();
        e();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z10) {
        this.mUseDefaultMargins = z10;
        requestLayout();
    }

    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2786a;

        public m() {
            this.f2786a = Integer.MIN_VALUE;
        }

        public final String toString() {
            return Integer.toString(this.f2786a);
        }

        public m(int i10) {
            this.f2786a = i10;
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    public static o spec(int i10, h hVar, float f10) {
        return spec(i10, 1, hVar, f10);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static o spec(int i10, int i11, float f10) {
        return spec(i10, i11, UNDEFINED_ALIGNMENT, f10);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            o oVar = o.f2790e;
            layoutParams3.f2751a = oVar;
            layoutParams3.f2752b = oVar;
            layoutParams3.f2751a = layoutParams2.f2751a;
            layoutParams3.f2752b = layoutParams2.f2752b;
            return layoutParams3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            o oVar2 = o.f2790e;
            layoutParams4.f2751a = oVar2;
            layoutParams4.f2752b = oVar2;
            return layoutParams4;
        }
        LayoutParams layoutParams5 = new LayoutParams(layoutParams);
        o oVar3 = o.f2790e;
        layoutParams5.f2751a = oVar3;
        layoutParams5.f2752b = oVar3;
        return layoutParams5;
    }

    public static o spec(int i10, float f10) {
        return spec(i10, 1, f10);
    }

    public static o spec(int i10, int i11, h hVar) {
        return spec(i10, i11, hVar, 0.0f);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f2738c = (-2147483647) - Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f2739d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f2740e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f2741f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f2742g = 5;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f2743h = 6;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f2744i = 7;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f2745j = 8;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f2746k = 9;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f2747l = 11;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f2748m = 12;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f2749n = 13;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f2750o = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f2751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f2752b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams() {
            super(-2, -2);
            o oVar = o.f2790e;
            this.f2751a = oVar;
            this.f2752b = oVar;
            setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.f2751a = oVar;
            this.f2752b = oVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            if (this.f2752b.equals(layoutParams.f2752b) && this.f2751a.equals(layoutParams.f2751a)) {
                return GridLayout.DEFAULT_ORDER_PRESERVED;
            }
            return false;
        }

        public final int hashCode() {
            return this.f2752b.hashCode() + (this.f2751a.hashCode() * 31);
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i10, int i11) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i10, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i11, -2);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            o oVar = o.f2790e;
            this.f2751a = oVar;
            this.f2752b = oVar;
            int[] iArr = com.aliexpress.app.d.y1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(f2739d, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f2740e, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f2741f, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f2742g, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f2743h, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr);
                try {
                    int i10 = typedArrayObtainStyledAttributes2.getInt(f2750o, 0);
                    int i11 = typedArrayObtainStyledAttributes2.getInt(f2744i, Integer.MIN_VALUE);
                    int i12 = f2745j;
                    int i13 = f2738c;
                    this.f2752b = GridLayout.spec(i11, typedArrayObtainStyledAttributes2.getInt(i12, i13), GridLayout.getAlignment(i10, GridLayout.DEFAULT_ORDER_PRESERVED), typedArrayObtainStyledAttributes2.getFloat(f2746k, 0.0f));
                    this.f2751a = GridLayout.spec(typedArrayObtainStyledAttributes2.getInt(f2747l, Integer.MIN_VALUE), typedArrayObtainStyledAttributes2.getInt(f2748m, i13), GridLayout.getAlignment(i10, false), typedArrayObtainStyledAttributes2.getFloat(f2749n, 0.0f));
                } finally {
                    typedArrayObtainStyledAttributes2.recycle();
                }
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
    }

    public static o spec(int i10, h hVar) {
        return spec(i10, 1, hVar);
    }

    public static o spec(int i10, int i11) {
        return spec(i10, i11, UNDEFINED_ALIGNMENT);
    }

    public static o spec(int i10) {
        return spec(i10, 1);
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public static class d extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "TRAILING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return i10;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            return i10;
        }
    }

    public static class g extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i10, int i11, View view) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i10, View view) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int e(int i10, int i11) {
            return i11;
        }
    }

    public static abstract class h {
        public abstract int a(int i10, int i11, View view);

        public k b() {
            return new k();
        }

        public abstract String c();

        public abstract int d(int i10, View view);

        public final String toString() {
            return "Alignment:" + c();
        }

        public int e(int i10, int i11) {
            return i10;
        }
    }
}
