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
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.uc.webview.export.extension.UCCore;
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
    public static final int f3260a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3261b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3262c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3263d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3264e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3265f = 2;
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
            for (int i12 = 0; i12 < size; i12++) {
                objArr[i12] = get(i12).first;
                objArr2[i12] = get(i12).second;
            }
            return new n<>(objArr, objArr2);
        }

        public void put(K k12, V v12) {
            add(Pair.create(k12, v12));
        }
    }

    public static class a implements Printer {
        @Override // android.util.Printer
        public final void println(String str) {
        }
    }

    public static class b extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i12, View view) {
            return Integer.MIN_VALUE;
        }
    }

    public static class c extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i12, View view) {
            return 0;
        }
    }

    public static class e extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
            return i12 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i12, View view) {
            return i12 >> 1;
        }
    }

    public static class f extends h {

        public class a extends k {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3281d;

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final int a(GridLayout gridLayout, View view, h hVar, int i12, boolean z12) {
                return Math.max(0, super.a(gridLayout, view, hVar, i12, z12));
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final void b(int i12, int i13) {
                super.b(i12, i13);
                this.f3281d = Math.max(this.f3281d, i12 + i13);
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final void c() {
                super.c();
                this.f3281d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.k
            public final int d(boolean z12) {
                return Math.max(super.d(z12), this.f3281d);
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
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
        public final int d(int i12, View view) {
            return 0;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f3282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f3283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3284c = true;

        public i(l lVar, m mVar) {
            this.f3282a = lVar;
            this.f3283b = mVar;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f3282a);
            sb2.append(" ");
            sb2.append(!this.f3284c ? "+>" : "->");
            sb2.append(" ");
            sb2.append(this.f3283b);
            return sb2.toString();
        }
    }

    public final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3285a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n<o, k> f3288d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n<l, m> f3290f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public n<l, m> f3292h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int[] f3294j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int[] f3296l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public i[] f3298n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int[] f3300p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f3302r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int[] f3304t;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3286b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3287c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3289e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f3291g = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3293i = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3295k = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f3297m = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f3299o = false;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f3301q = false;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f3303s = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3305u = true;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final m f3306v = new m(0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final m f3307w = new m(-100000);

        public j(boolean z12) {
            this.f3285a = z12;
        }

        public static void k(ArrayList arrayList, l lVar, m mVar, boolean z12) {
            if (lVar.a() == 0) {
                return;
            }
            if (z12) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).f3282a.equals(lVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new i(lVar, mVar));
        }

        public static boolean n(int[] iArr, i iVar) {
            if (!iVar.f3284c) {
                return false;
            }
            l lVar = iVar.f3282a;
            int i12 = lVar.f3312a;
            int i13 = iArr[i12] + iVar.f3283b.f3314a;
            int i14 = lVar.f3313b;
            if (i13 <= iArr[i14]) {
                return false;
            }
            iArr[i14] = i13;
            return true;
        }

        public final String a(ArrayList arrayList) {
            StringBuilder sb2;
            String str = this.f3285a ? "x" : "y";
            StringBuilder sb3 = new StringBuilder();
            Iterator it = arrayList.iterator();
            boolean z12 = true;
            while (it.hasNext()) {
                i iVar = (i) it.next();
                if (z12) {
                    z12 = false;
                } else {
                    sb3.append(AVFSCacheConstants.COMMA_SEP);
                }
                l lVar = iVar.f3282a;
                int i12 = lVar.f3312a;
                int i13 = iVar.f3283b.f3314a;
                int i14 = lVar.f3313b;
                if (i12 < i14) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i14);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append(">=");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(i12);
                    sb2.append("-");
                    sb2.append(str);
                    sb2.append(i14);
                    sb2.append("<=");
                    i13 = -i13;
                }
                sb2.append(i13);
                sb3.append(sb2.toString());
            }
            return sb3.toString();
        }

        public final void b(n<l, m> nVar, boolean z12) {
            for (m mVar : nVar.f3317c) {
                mVar.f3314a = Integer.MIN_VALUE;
            }
            k[] kVarArr = g().f3317c;
            for (int i12 = 0; i12 < kVarArr.length; i12++) {
                int iD = kVarArr[i12].d(z12);
                m mVar2 = nVar.f3317c[nVar.f3315a[i12]];
                int i13 = mVar2.f3314a;
                if (!z12) {
                    iD = -iD;
                }
                mVar2.f3314a = Math.max(i13, iD);
            }
        }

        public final void c(boolean z12) {
            int[] iArr = z12 ? this.f3294j : this.f3296l;
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = gridLayout.getChildAt(i12);
                if (childAt.getVisibility() != 8) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                    boolean z13 = this.f3285a;
                    l lVar = (z13 ? layoutParams.f3280b : layoutParams.f3279a).f3320b;
                    int i13 = z12 ? lVar.f3312a : lVar.f3313b;
                    iArr[i13] = Math.max(iArr[i13], gridLayout.getMargin1(childAt, z13, z12));
                }
            }
        }

        public final n<l, m> d(boolean z12) {
            l lVar;
            Assoc assocOf = Assoc.of(l.class, m.class);
            o[] oVarArr = g().f3316b;
            int length = oVarArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                if (z12) {
                    lVar = oVarArr[i12].f3320b;
                } else {
                    l lVar2 = oVarArr[i12].f3320b;
                    lVar = new l(lVar2.f3313b, lVar2.f3312a);
                }
                assocOf.put(lVar, new m());
            }
            return assocOf.pack();
        }

        public final i[] e() {
            if (this.f3298n == null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (this.f3290f == null) {
                    this.f3290f = d(true);
                }
                if (!this.f3291g) {
                    b(this.f3290f, true);
                    this.f3291g = true;
                }
                n<l, m> nVar = this.f3290f;
                int i12 = 0;
                while (true) {
                    l[] lVarArr = nVar.f3316b;
                    if (i12 >= lVarArr.length) {
                        break;
                    }
                    k(arrayList, lVarArr[i12], nVar.f3317c[i12], false);
                    i12++;
                }
                if (this.f3292h == null) {
                    this.f3292h = d(false);
                }
                if (!this.f3293i) {
                    b(this.f3292h, false);
                    this.f3293i = true;
                }
                n<l, m> nVar2 = this.f3292h;
                int i13 = 0;
                while (true) {
                    l[] lVarArr2 = nVar2.f3316b;
                    if (i13 >= lVarArr2.length) {
                        break;
                    }
                    k(arrayList2, lVarArr2[i13], nVar2.f3317c[i13], false);
                    i13++;
                }
                if (this.f3305u) {
                    int i14 = 0;
                    while (i14 < f()) {
                        int i15 = i14 + 1;
                        k(arrayList, new l(i14, i15), new m(0), true);
                        i14 = i15;
                    }
                }
                int iF = f();
                k(arrayList, new l(0, iF), this.f3306v, false);
                k(arrayList2, new l(iF, 0), this.f3307w, false);
                this.f3298n = (i[]) GridLayout.append(r(arrayList), r(arrayList2));
            }
            if (!this.f3299o) {
                if (this.f3290f == null) {
                    this.f3290f = d(true);
                }
                if (!this.f3291g) {
                    b(this.f3290f, true);
                    this.f3291g = true;
                }
                if (this.f3292h == null) {
                    this.f3292h = d(false);
                }
                if (!this.f3293i) {
                    b(this.f3292h, false);
                    this.f3293i = true;
                }
                this.f3299o = true;
            }
            return this.f3298n;
        }

        public final int f() {
            return Math.max(this.f3286b, i());
        }

        public final n<o, k> g() {
            int i12;
            n<o, k> nVar = this.f3288d;
            GridLayout gridLayout = GridLayout.this;
            boolean z12 = this.f3285a;
            if (nVar == null) {
                Assoc assocOf = Assoc.of(o.class, k.class);
                int childCount = gridLayout.getChildCount();
                for (int i13 = 0; i13 < childCount; i13++) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(gridLayout.getChildAt(i13));
                    o oVar = z12 ? layoutParams.f3280b : layoutParams.f3279a;
                    assocOf.put(oVar, oVar.a(z12).b());
                }
                this.f3288d = assocOf.pack();
            }
            if (!this.f3289e) {
                for (k kVar : this.f3288d.f3317c) {
                    kVar.c();
                }
                int childCount2 = gridLayout.getChildCount();
                for (int i14 = 0; i14 < childCount2; i14++) {
                    View childAt = gridLayout.getChildAt(i14);
                    LayoutParams layoutParams2 = gridLayout.getLayoutParams(childAt);
                    o oVar2 = z12 ? layoutParams2.f3280b : layoutParams2.f3279a;
                    int measurementIncludingMargin = gridLayout.getMeasurementIncludingMargin(childAt, z12);
                    if (oVar2.f3322d == 0.0f) {
                        i12 = 0;
                    } else {
                        if (this.f3304t == null) {
                            this.f3304t = new int[gridLayout.getChildCount()];
                        }
                        i12 = this.f3304t[i14];
                    }
                    int i15 = measurementIncludingMargin + i12;
                    n<o, k> nVar2 = this.f3288d;
                    k kVar2 = nVar2.f3317c[nVar2.f3315a[i14]];
                    kVar2.f3311c = ((oVar2.f3321c == GridLayout.UNDEFINED_ALIGNMENT && oVar2.f3322d == 0.0f) ? 0 : 2) & kVar2.f3311c;
                    int iA = oVar2.a(z12).a(i15, u0.a(gridLayout), childAt);
                    kVar2.b(iA, i15 - iA);
                }
                this.f3289e = true;
            }
            return this.f3288d;
        }

        public final int[] h() {
            boolean z12;
            if (this.f3300p == null) {
                this.f3300p = new int[f() + 1];
            }
            if (!this.f3301q) {
                int[] iArr = this.f3300p;
                boolean z13 = this.f3303s;
                GridLayout gridLayout = GridLayout.this;
                float f12 = 0.0f;
                boolean z14 = this.f3285a;
                if (!z13) {
                    int childCount = gridLayout.getChildCount();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= childCount) {
                            z12 = false;
                            break;
                        }
                        View childAt = gridLayout.getChildAt(i12);
                        if (childAt.getVisibility() != 8) {
                            LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                            if ((z14 ? layoutParams.f3280b : layoutParams.f3279a).f3322d != 0.0f) {
                                z12 = true;
                                break;
                            }
                        }
                        i12++;
                    }
                    this.f3302r = z12;
                    this.f3303s = true;
                }
                if (this.f3302r) {
                    if (this.f3304t == null) {
                        this.f3304t = new int[gridLayout.getChildCount()];
                    }
                    Arrays.fill(this.f3304t, 0);
                    q(e(), iArr, true);
                    int childCount2 = (gridLayout.getChildCount() * this.f3306v.f3314a) + 1;
                    if (childCount2 >= 2) {
                        int childCount3 = gridLayout.getChildCount();
                        for (int i13 = 0; i13 < childCount3; i13++) {
                            View childAt2 = gridLayout.getChildAt(i13);
                            if (childAt2.getVisibility() != 8) {
                                LayoutParams layoutParams2 = gridLayout.getLayoutParams(childAt2);
                                f12 += (z14 ? layoutParams2.f3280b : layoutParams2.f3279a).f3322d;
                            }
                        }
                        int i14 = -1;
                        int i15 = 0;
                        boolean zQ = true;
                        while (i15 < childCount2) {
                            int i16 = (int) ((((long) i15) + ((long) childCount2)) / 2);
                            m();
                            p(f12, i16);
                            zQ = q(e(), iArr, false);
                            if (zQ) {
                                i15 = i16 + 1;
                                i14 = i16;
                            } else {
                                childCount2 = i16;
                            }
                        }
                        if (i14 > 0 && !zQ) {
                            m();
                            p(f12, i14);
                            q(e(), iArr, true);
                        }
                    }
                } else {
                    q(e(), iArr, true);
                }
                if (!this.f3305u) {
                    int i17 = iArr[0];
                    int length = iArr.length;
                    for (int i18 = 0; i18 < length; i18++) {
                        iArr[i18] = iArr[i18] - i17;
                    }
                }
                this.f3301q = true;
            }
            return this.f3300p;
        }

        public final int i() {
            if (this.f3287c == Integer.MIN_VALUE) {
                GridLayout gridLayout = GridLayout.this;
                int childCount = gridLayout.getChildCount();
                int iMax = -1;
                for (int i12 = 0; i12 < childCount; i12++) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(gridLayout.getChildAt(i12));
                    l lVar = (this.f3285a ? layoutParams.f3280b : layoutParams.f3279a).f3320b;
                    iMax = Math.max(Math.max(Math.max(iMax, lVar.f3312a), lVar.f3313b), lVar.a());
                }
                this.f3287c = Math.max(0, iMax != -1 ? iMax : Integer.MIN_VALUE);
            }
            return this.f3287c;
        }

        public final int j(int i12) {
            int mode = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            if (mode == Integer.MIN_VALUE) {
                this.f3306v.f3314a = 0;
                this.f3307w.f3314a = -size;
                this.f3301q = false;
                return h()[f()];
            }
            if (mode == 0) {
                this.f3306v.f3314a = 0;
                this.f3307w.f3314a = -100000;
                this.f3301q = false;
                return h()[f()];
            }
            if (mode != 1073741824) {
                return 0;
            }
            this.f3306v.f3314a = size;
            this.f3307w.f3314a = -size;
            this.f3301q = false;
            return h()[f()];
        }

        public final void l() {
            this.f3287c = Integer.MIN_VALUE;
            this.f3288d = null;
            this.f3290f = null;
            this.f3292h = null;
            this.f3294j = null;
            this.f3296l = null;
            this.f3298n = null;
            this.f3300p = null;
            this.f3304t = null;
            this.f3303s = false;
            m();
        }

        public final void m() {
            this.f3289e = false;
            this.f3291g = false;
            this.f3293i = false;
            this.f3295k = false;
            this.f3297m = false;
            this.f3299o = false;
            this.f3301q = false;
        }

        public final void o(int i12) {
            if (i12 != Integer.MIN_VALUE && i12 < i()) {
                GridLayout.handleInvalidParams((this.f3285a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            }
            this.f3286b = i12;
        }

        public final void p(float f12, int i12) {
            Arrays.fill(this.f3304t, 0);
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = gridLayout.getChildAt(i13);
                if (childAt.getVisibility() != 8) {
                    LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                    float f13 = (this.f3285a ? layoutParams.f3280b : layoutParams.f3279a).f3322d;
                    if (f13 != 0.0f) {
                        int iRound = Math.round((i12 * f13) / f12);
                        this.f3304t[i13] = iRound;
                        i12 -= iRound;
                        f12 -= f13;
                    }
                }
            }
        }

        public final boolean q(i[] iVarArr, int[] iArr, boolean z12) {
            String str = this.f3285a ? Constants.ViewPager.SCROLL_DIRECTION_HORIZONTAL : Constants.ViewPager.SCROLL_DIRECTION_VERTICAL;
            int iF = f() + 1;
            boolean[] zArr = null;
            loop0: for (int i12 = 0; i12 < iVarArr.length; i12++) {
                Arrays.fill(iArr, 0);
                for (int i13 = 0; i13 < iF; i13++) {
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
                        for (int i14 = 0; i14 < iVarArr.length; i14++) {
                            i iVar2 = iVarArr[i14];
                            if (zArr[i14]) {
                                arrayList.add(iVar2);
                            }
                            if (!iVar2.f3284c) {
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
                        return true;
                    }
                }
                if (!z12) {
                    return false;
                }
                boolean[] zArr2 = new boolean[iVarArr.length];
                for (int i15 = 0; i15 < iF; i15++) {
                    int length = iVarArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        zArr2[i16] = zArr2[i16] | n(iArr, iVarArr[i16]);
                    }
                }
                if (i12 == 0) {
                    zArr = zArr2;
                }
                for (int i17 = 0; i17 < iVarArr.length; i17++) {
                    if (zArr2[i17]) {
                        i iVar3 = iVarArr[i17];
                        l lVar = iVar3.f3282a;
                        if (lVar.f3312a >= lVar.f3313b) {
                            iVar3.f3284c = false;
                            break;
                        }
                    }
                }
            }
            return true;
        }

        public final i[] r(ArrayList arrayList) {
            androidx.gridlayout.widget.b bVar = new androidx.gridlayout.widget.b(this, (i[]) arrayList.toArray(new i[arrayList.size()]));
            int length = bVar.f3327c.length;
            for (int i12 = 0; i12 < length; i12++) {
                bVar.a(i12);
            }
            return bVar.f3325a;
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3311c;

        public k() {
            c();
        }

        public int a(GridLayout gridLayout, View view, h hVar, int i12, boolean z12) {
            return this.f3309a - hVar.a(i12, u0.a(gridLayout), view);
        }

        public void b(int i12, int i13) {
            this.f3309a = Math.max(this.f3309a, i12);
            this.f3310b = Math.max(this.f3310b, i13);
        }

        public void c() {
            this.f3309a = Integer.MIN_VALUE;
            this.f3310b = Integer.MIN_VALUE;
            this.f3311c = 2;
        }

        public int d(boolean z12) {
            if (z12 || !GridLayout.canStretch(this.f3311c)) {
                return this.f3309a + this.f3310b;
            }
            return 100000;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Bounds{before=");
            sb2.append(this.f3309a);
            sb2.append(", after=");
            return android.taobao.windvane.webview.c.a(sb2, this.f3310b, '}');
        }
    }

    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3313b;

        public l(int i12, int i13) {
            this.f3312a = i12;
            this.f3313b = i13;
        }

        public final int a() {
            return this.f3313b - this.f3312a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || l.class != obj.getClass()) {
                return false;
            }
            l lVar = (l) obj;
            return this.f3313b == lVar.f3313b && this.f3312a == lVar.f3312a;
        }

        public final int hashCode() {
            return (this.f3312a * 31) + this.f3313b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f3312a);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            return com.alibaba.fastjson.serializer.b.c(this.f3313b, "]", sb2);
        }
    }

    public static final class n<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f3315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K[] f3316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V[] f3317c;

        public n(K[] kArr, V[] vArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap map = new HashMap();
            for (int i12 = 0; i12 < length; i12++) {
                K k12 = kArr[i12];
                Integer numValueOf = (Integer) map.get(k12);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(map.size());
                    map.put(k12, numValueOf);
                }
                iArr[i12] = numValueOf.intValue();
            }
            this.f3315a = iArr;
            this.f3316b = (K[]) a(kArr, iArr);
            this.f3317c = (V[]) a(vArr, iArr);
        }

        public static <K> K[] a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.max2(iArr, -1) + 1));
            for (int i12 = 0; i12 < length; i12++) {
                kArr2[iArr[i12]] = kArr[i12];
            }
            return kArr2;
        }
    }

    public static class o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final o f3318e = GridLayout.spec(Integer.MIN_VALUE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f3320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f3321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f3322d;

        public o(boolean z12, l lVar, h hVar, float f12) {
            this.f3319a = z12;
            this.f3320b = lVar;
            this.f3321c = hVar;
            this.f3322d = f12;
        }

        public final h a(boolean z12) {
            h hVar = GridLayout.UNDEFINED_ALIGNMENT;
            h hVar2 = this.f3321c;
            if (hVar2 != hVar) {
                return hVar2;
            }
            if (this.f3322d == 0.0f) {
                return z12 ? GridLayout.START : GridLayout.BASELINE;
            }
            return GridLayout.FILL;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || o.class != obj.getClass()) {
                return false;
            }
            o oVar = (o) obj;
            return this.f3321c.equals(oVar.f3321c) && this.f3320b.equals(oVar.f3320b);
        }

        public final int hashCode() {
            return this.f3321c.hashCode() + (this.f3320b.hashCode() * 31);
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

    public GridLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mHorizontalAxis = new j(true);
        this.mVerticalAxis = new j(false);
        this.mOrientation = 0;
        this.mUseDefaultMargins = false;
        this.mAlignmentMode = 1;
        this.mLastLayoutParamsHashCode = 0;
        this.mPrinter = LOG_PRINTER;
        this.mDefaultGap = context.getResources().getDimensionPixelOffset(2131165510);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25108x1);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(f3261b, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(f3262c, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(f3260a, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(f3263d, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(0, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f3264e, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(f3265f, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int adjust(int i12, int i13) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i13 + i12), View.MeasureSpec.getMode(i12));
    }

    public static <T> T[] append(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static boolean canStretch(int i12) {
        return (i12 & 2) != 0;
    }

    public static h getAlignment(int i12, boolean z12) {
        int i13 = (i12 & (z12 ? 7 : 112)) >> (z12 ? 0 : 4);
        if (i13 == 1) {
            return CENTER;
        }
        if (i13 == 3) {
            return z12 ? LEFT : TOP;
        }
        if (i13 == 5) {
            return z12 ? RIGHT : BOTTOM;
        }
        if (i13 == 7) {
            return FILL;
        }
        if (i13 != 8388611) {
            return i13 != 8388613 ? UNDEFINED_ALIGNMENT : END;
        }
        return START;
    }

    public static void h(LayoutParams layoutParams, int i12, int i13, int i14, int i15) {
        l lVar = new l(i12, i13 + i12);
        o oVar = layoutParams.f3279a;
        layoutParams.f3279a = new o(oVar.f3319a, lVar, oVar.f3321c, oVar.f3322d);
        l lVar2 = new l(i14, i15 + i14);
        o oVar2 = layoutParams.f3280b;
        layoutParams.f3280b = new o(oVar2.f3319a, lVar2, oVar2.f3321c, oVar2.f3322d);
    }

    public static void handleInvalidParams(String str) {
        throw new IllegalArgumentException(android.taobao.windvane.jsbridge.api.d.b(str, ". "));
    }

    public static int max2(int[] iArr, int i12) {
        for (int i13 : iArr) {
            i12 = Math.max(i12, i13);
        }
        return i12;
    }

    public static o spec(int i12, int i13, h hVar, float f12) {
        return new o(i12 != Integer.MIN_VALUE, new l(i12, i13 + i12), hVar, f12);
    }

    public final void a(LayoutParams layoutParams, boolean z12) {
        String str = z12 ? "column" : "row";
        l lVar = (z12 ? layoutParams.f3280b : layoutParams.f3279a).f3320b;
        int i12 = lVar.f3312a;
        if (i12 != Integer.MIN_VALUE && i12 < 0) {
            handleInvalidParams(str.concat(" indices must be positive"));
        }
        int i13 = (z12 ? this.mHorizontalAxis : this.mVerticalAxis).f3286b;
        if (i13 != Integer.MIN_VALUE) {
            if (lVar.f3313b > i13) {
                handleInvalidParams(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (lVar.a() > i13) {
                handleInvalidParams(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    public final int b() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                iHashCode = ((LayoutParams) childAt.getLayoutParams()).hashCode() + (iHashCode * 31);
            }
        }
        return iHashCode;
    }

    public final void c() {
        int i12 = this.mLastLayoutParamsHashCode;
        if (i12 != 0) {
            if (i12 != b()) {
                this.mPrinter.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
                e();
                c();
                return;
            }
            return;
        }
        boolean z12 = this.mOrientation == 0;
        int i13 = (z12 ? this.mHorizontalAxis : this.mVerticalAxis).f3286b;
        if (i13 == Integer.MIN_VALUE) {
            i13 = 0;
        }
        int[] iArr = new int[i13];
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i16).getLayoutParams();
            o oVar = z12 ? layoutParams.f3279a : layoutParams.f3280b;
            l lVar = oVar.f3320b;
            int iA = lVar.a();
            boolean z13 = oVar.f3319a;
            if (z13) {
                i14 = lVar.f3312a;
            }
            o oVar2 = z12 ? layoutParams.f3280b : layoutParams.f3279a;
            l lVar2 = oVar2.f3320b;
            int iA2 = lVar2.a();
            boolean z14 = oVar2.f3319a;
            int i17 = lVar2.f3312a;
            if (i13 != 0) {
                iA2 = Math.min(iA2, i13 - (z14 ? Math.min(i17, i13) : 0));
            }
            if (z14) {
                i15 = i17;
            }
            if (i13 != 0) {
                if (!z13 || !z14) {
                    while (true) {
                        int i18 = i15 + iA2;
                        if (i18 <= i13) {
                            int i19 = i15;
                            while (true) {
                                if (i19 >= i18) {
                                    break;
                                } else if (iArr[i19] > i14) {
                                    break;
                                } else {
                                    i19++;
                                }
                            }
                        }
                        if (z14) {
                            i14++;
                        } else if (i18 <= i13) {
                            i15++;
                        } else {
                            i14++;
                            i15 = 0;
                        }
                    }
                }
                Arrays.fill(iArr, Math.min(i15, i13), Math.min(i15 + iA2, i13), i14 + iA);
            }
            if (z12) {
                h(layoutParams, i14, iA, i15, iA2);
            } else {
                h(layoutParams, i15, iA2, i14, iA);
            }
            i15 += iA2;
        }
        this.mLastLayoutParamsHashCode = b();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        a(layoutParams2, true);
        a(layoutParams2, false);
        return true;
    }

    public final int d(View view, boolean z12, boolean z13) {
        int[] iArr;
        if (this.mAlignmentMode == 1) {
            return getMargin1(view, z12, z13);
        }
        j jVar = z12 ? this.mHorizontalAxis : this.mVerticalAxis;
        if (z13) {
            if (jVar.f3294j == null) {
                jVar.f3294j = new int[jVar.f() + 1];
            }
            if (!jVar.f3295k) {
                jVar.c(true);
                jVar.f3295k = true;
            }
            iArr = jVar.f3294j;
        } else {
            if (jVar.f3296l == null) {
                jVar.f3296l = new int[jVar.f() + 1];
            }
            if (!jVar.f3297m) {
                jVar.c(false);
                jVar.f3297m = true;
            }
            iArr = jVar.f3296l;
        }
        LayoutParams layoutParams = getLayoutParams(view);
        l lVar = (z12 ? layoutParams.f3280b : layoutParams.f3279a).f3320b;
        return iArr[z13 ? lVar.f3312a : lVar.f3313b];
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

    public final void f(View view, int i12, int i13, int i14, int i15) {
        view.measure(ViewGroup.getChildMeasureSpec(i12, d(view, true, false) + d(view, true, true), i14), ViewGroup.getChildMeasureSpec(i13, d(view, false, false) + d(view, false, true), i15));
    }

    public final void g(int i12, int i13, boolean z12) {
        int i14;
        int i15;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 8) {
                i14 = i12;
                i15 = i13;
            } else {
                LayoutParams layoutParams = getLayoutParams(childAt);
                if (z12) {
                    i14 = i12;
                    i15 = i13;
                    f(childAt, i14, i15, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                } else {
                    i14 = i12;
                    i15 = i13;
                    boolean z13 = this.mOrientation == 0;
                    o oVar = z13 ? layoutParams.f3280b : layoutParams.f3279a;
                    if (oVar.a(z13) == FILL) {
                        int[] iArrH = (z13 ? this.mHorizontalAxis : this.mVerticalAxis).h();
                        l lVar = oVar.f3320b;
                        int iD = (iArrH[lVar.f3313b] - iArrH[lVar.f3312a]) - (d(childAt, z13, false) + d(childAt, z13, true));
                        if (z13) {
                            f(childAt, i14, i15, iD, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                        } else {
                            f(childAt, i14, i15, ((ViewGroup.MarginLayoutParams) layoutParams).width, iD);
                        }
                    }
                }
            }
            i16++;
            i12 = i14;
            i13 = i15;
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

    public int getMargin1(View view, boolean z12, boolean z13) {
        int i12;
        LayoutParams layoutParams = getLayoutParams(view);
        if (z12) {
            i12 = z13 ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i12 = z13 ? ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        if (i12 != Integer.MIN_VALUE) {
            return i12;
        }
        if (this.mUseDefaultMargins) {
            o oVar = z12 ? layoutParams.f3280b : layoutParams.f3279a;
            j jVar = z12 ? this.mHorizontalAxis : this.mVerticalAxis;
            l lVar = oVar.f3320b;
            if (z12) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                if (ViewCompat.e.d(this) == 1) {
                    z13 = !z13;
                }
            }
            if (!z13) {
                jVar.f();
            }
            if (view.getClass() != Space.class && view.getClass() != android.widget.Space.class) {
                return this.mDefaultGap / 2;
            }
        }
        return 0;
    }

    public final int getMeasurementIncludingMargin(View view, boolean z12) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return d(view, z12, false) + d(view, z12, true) + (z12 ? view.getMeasuredWidth() : view.getMeasuredHeight());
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
        return this.mHorizontalAxis.f3305u;
    }

    public boolean isRowOrderPreserved() {
        return this.mVerticalAxis.f3305u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int i16;
        int i17;
        GridLayout gridLayout = this;
        gridLayout.c();
        int i18 = i14 - i12;
        int paddingLeft = gridLayout.getPaddingLeft();
        int paddingTop = gridLayout.getPaddingTop();
        int paddingRight = gridLayout.getPaddingRight();
        int paddingBottom = gridLayout.getPaddingBottom();
        j jVar = gridLayout.mHorizontalAxis;
        int i19 = (i18 - paddingLeft) - paddingRight;
        jVar.f3306v.f3314a = i19;
        jVar.f3307w.f3314a = -i19;
        jVar.f3301q = false;
        jVar.h();
        j jVar2 = gridLayout.mVerticalAxis;
        int i22 = ((i15 - i13) - paddingTop) - paddingBottom;
        jVar2.f3306v.f3314a = i22;
        jVar2.f3307w.f3314a = -i22;
        jVar2.f3301q = false;
        jVar2.h();
        int[] iArrH = gridLayout.mHorizontalAxis.h();
        int[] iArrH2 = gridLayout.mVerticalAxis.h();
        int childCount = gridLayout.getChildCount();
        int i23 = 0;
        while (i23 < childCount) {
            View childAt = gridLayout.getChildAt(i23);
            if (childAt.getVisibility() == 8) {
                i16 = i18;
                i17 = paddingLeft;
            } else {
                LayoutParams layoutParams = gridLayout.getLayoutParams(childAt);
                o oVar = layoutParams.f3280b;
                o oVar2 = layoutParams.f3279a;
                l lVar = oVar.f3320b;
                l lVar2 = oVar2.f3320b;
                int i24 = iArrH[lVar.f3312a];
                int i25 = iArrH2[lVar2.f3312a];
                int i26 = iArrH[lVar.f3313b] - i24;
                int i27 = iArrH2[lVar2.f3313b] - i25;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                h hVarA = oVar.a(true);
                h hVarA2 = oVar2.a(false);
                n<o, k> nVarG = gridLayout.mHorizontalAxis.g();
                k kVar = nVarG.f3317c[nVarG.f3315a[i23]];
                n<o, k> nVarG2 = gridLayout.mVerticalAxis.g();
                k kVar2 = nVarG2.f3317c[nVarG2.f3315a[i23]];
                int iD = hVarA.d(i26 - kVar.d(true), childAt);
                int iD2 = hVarA2.d(i27 - kVar2.d(true), childAt);
                int iD3 = gridLayout.d(childAt, true, true);
                int iD4 = gridLayout.d(childAt, false, true);
                int iD5 = gridLayout.d(childAt, true, false);
                int i28 = iD3 + iD5;
                int iD6 = iD4 + gridLayout.d(childAt, false, false);
                i16 = i18;
                int iA = kVar.a(gridLayout, childAt, hVarA, measuredWidth + i28, true);
                i17 = paddingLeft;
                int iA2 = kVar2.a(this, childAt, hVarA2, measuredHeight + iD6, false);
                int iE = hVarA.e(measuredWidth, i26 - i28);
                int iE2 = hVarA2.e(measuredHeight, i27 - iD6);
                int i29 = i24 + iD + iA;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                int i32 = ViewCompat.e.d(this) == 1 ? (((i16 - iE) - paddingRight) - iD5) - i29 : i17 + iD3 + i29;
                int i33 = paddingTop + i25 + iD2 + iA2 + iD4;
                if (iE != childAt.getMeasuredWidth() || iE2 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iE, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(iE2, UCCore.VERIFY_POLICY_QUICK));
                }
                childAt.layout(i32, i33, iE + i32, iE2 + i33);
            }
            i23++;
            gridLayout = this;
            i18 = i16;
            paddingLeft = i17;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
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
        int iAdjust = adjust(i12, -paddingRight);
        int iAdjust2 = adjust(i13, -paddingBottom);
        g(iAdjust, iAdjust2, true);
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
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iJ + paddingRight, getSuggestedMinimumWidth()), i12, 0), View.resolveSizeAndState(Math.max(iJ2 + paddingBottom, getSuggestedMinimumHeight()), i13, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        e();
    }

    public void setAlignmentMode(int i12) {
        this.mAlignmentMode = i12;
        requestLayout();
    }

    public void setColumnCount(int i12) {
        this.mHorizontalAxis.o(i12);
        e();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z12) {
        j jVar = this.mHorizontalAxis;
        jVar.f3305u = z12;
        jVar.l();
        e();
        requestLayout();
    }

    public void setOrientation(int i12) {
        if (this.mOrientation != i12) {
            this.mOrientation = i12;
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

    public void setRowCount(int i12) {
        this.mVerticalAxis.o(i12);
        e();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z12) {
        j jVar = this.mVerticalAxis;
        jVar.f3305u = z12;
        jVar.l();
        e();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z12) {
        this.mUseDefaultMargins = z12;
        requestLayout();
    }

    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3314a;

        public m() {
            this.f3314a = Integer.MIN_VALUE;
        }

        public final String toString() {
            return Integer.toString(this.f3314a);
        }

        public m(int i12) {
            this.f3314a = i12;
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    public static o spec(int i12, h hVar, float f12) {
        return spec(i12, 1, hVar, f12);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static o spec(int i12, int i13, float f12) {
        return spec(i12, i13, UNDEFINED_ALIGNMENT, f12);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            o oVar = o.f3318e;
            layoutParams3.f3279a = oVar;
            layoutParams3.f3280b = oVar;
            layoutParams3.f3279a = layoutParams2.f3279a;
            layoutParams3.f3280b = layoutParams2.f3280b;
            return layoutParams3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            o oVar2 = o.f3318e;
            layoutParams4.f3279a = oVar2;
            layoutParams4.f3280b = oVar2;
            return layoutParams4;
        }
        LayoutParams layoutParams5 = new LayoutParams(layoutParams);
        o oVar3 = o.f3318e;
        layoutParams5.f3279a = oVar3;
        layoutParams5.f3280b = oVar3;
        return layoutParams5;
    }

    public static o spec(int i12, float f12) {
        return spec(i12, 1, f12);
    }

    public static o spec(int i12, int i13, h hVar) {
        return spec(i12, i13, hVar, 0.0f);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f3266c = (-2147483647) - Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f3267d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f3268e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f3269f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f3270g = 5;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f3271h = 6;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f3272i = 7;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f3273j = 8;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f3274k = 9;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f3275l = 11;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f3276m = 12;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f3277n = 13;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f3278o = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f3279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f3280b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams() {
            super(-2, -2);
            o oVar = o.f3318e;
            this.f3279a = oVar;
            this.f3280b = oVar;
            setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.f3279a = oVar;
            this.f3280b = oVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f3280b.equals(layoutParams.f3280b) && this.f3279a.equals(layoutParams.f3279a);
        }

        public final int hashCode() {
            return this.f3280b.hashCode() + (this.f3279a.hashCode() * 31);
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i12, int i13) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i12, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i13, -2);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            o oVar = o.f3318e;
            this.f3279a = oVar;
            this.f3280b = oVar;
            int[] iArr = com.aliexpress.app.d.f25113y1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(f3267d, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f3268e, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f3269f, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f3270g, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f3271h, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr);
                try {
                    int i12 = typedArrayObtainStyledAttributes2.getInt(f3278o, 0);
                    int i13 = typedArrayObtainStyledAttributes2.getInt(f3272i, Integer.MIN_VALUE);
                    int i14 = f3273j;
                    int i15 = f3266c;
                    this.f3280b = GridLayout.spec(i13, typedArrayObtainStyledAttributes2.getInt(i14, i15), GridLayout.getAlignment(i12, true), typedArrayObtainStyledAttributes2.getFloat(f3274k, 0.0f));
                    this.f3279a = GridLayout.spec(typedArrayObtainStyledAttributes2.getInt(f3275l, Integer.MIN_VALUE), typedArrayObtainStyledAttributes2.getInt(f3276m, i15), GridLayout.getAlignment(i12, false), typedArrayObtainStyledAttributes2.getFloat(f3277n, 0.0f));
                } finally {
                    typedArrayObtainStyledAttributes2.recycle();
                }
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
    }

    public static o spec(int i12, h hVar) {
        return spec(i12, 1, hVar);
    }

    public static o spec(int i12, int i13) {
        return spec(i12, i13, UNDEFINED_ALIGNMENT);
    }

    public static o spec(int i12) {
        return spec(i12, 1);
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
        public final int d(int i12, View view) {
            return i12;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
            return i12;
        }
    }

    public static class g extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(int i12, int i13, View view) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(int i12, View view) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int e(int i12, int i13) {
            return i13;
        }
    }

    public static abstract class h {
        public abstract int a(int i12, int i13, View view);

        public k b() {
            return new k();
        }

        public abstract String c();

        public abstract int d(int i12, View view);

        public final String toString() {
            return "Alignment:" + c();
        }

        public int e(int i12, int i13) {
            return i12;
        }
    }
}
