package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WindowInsetsCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final WindowInsetsCompat f1910b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1911a;

    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public @interface InsetsType {
        }

        public static int a(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "type needs to be >= FIRST and <= LAST, type="));
        }
    }

    @RequiresApi(JSONToken.SET)
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Field f1912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Field f1913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Field f1914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final boolean f1915d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f1912a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f1913b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f1914c = declaredField3;
                declaredField3.setAccessible(true);
                f1915d = true;
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
        }
    }

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static class d extends c {
        public d() {
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void c(int i10, @NonNull o1.b bVar) {
            this.f1922c.setInsets(l.a(i10), bVar.d());
        }

        public d(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsCompat f1923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o1.b[] f1924b;

        public e() {
            this(new WindowInsetsCompat());
        }

        public final void a() {
            o1.b[] bVarArr = this.f1924b;
            if (bVarArr != null) {
                o1.b bVarF = bVarArr[0];
                o1.b bVarF2 = bVarArr[1];
                WindowInsetsCompat windowInsetsCompat = this.f1923a;
                if (bVarF2 == null) {
                    bVarF2 = windowInsetsCompat.f1911a.f(2);
                }
                if (bVarF == null) {
                    bVarF = windowInsetsCompat.f1911a.f(1);
                }
                g(o1.b.a(bVarF, bVarF2));
                o1.b bVar = this.f1924b[Type.a(16)];
                if (bVar != null) {
                    f(bVar);
                }
                o1.b bVar2 = this.f1924b[Type.a(32)];
                if (bVar2 != null) {
                    d(bVar2);
                }
                o1.b bVar3 = this.f1924b[Type.a(64)];
                if (bVar3 != null) {
                    h(bVar3);
                }
            }
        }

        @NonNull
        public WindowInsetsCompat b() {
            throw null;
        }

        public void c(int i10, @NonNull o1.b bVar) {
            if (this.f1924b == null) {
                this.f1924b = new o1.b[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f1924b[Type.a(i11)] = bVar;
                }
            }
        }

        public void e(@NonNull o1.b bVar) {
            throw null;
        }

        public void g(@NonNull o1.b bVar) {
            throw null;
        }

        public e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f1923a = windowInsetsCompat;
        }

        public void d(@NonNull o1.b bVar) {
        }

        public void f(@NonNull o1.b bVar) {
        }

        public void h(@NonNull o1.b bVar) {
        }
    }

    @RequiresApi(20)
    public static class f extends k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static boolean f1925h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Method f1926i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Class<?> f1927j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f1928k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static Field f1929l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final WindowInsets f1930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public o1.b[] f1931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o1.b f1932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WindowInsetsCompat f1933f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public o1.b f1934g;

        public f(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f1932e = null;
            this.f1930c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        private o1.b r(int i10, boolean z10) {
            o1.b bVarA = o1.b.f14914e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVarA = o1.b.a(bVarA, s(i11, z10));
                }
            }
            return bVarA;
        }

        private o1.b t() {
            WindowInsetsCompat windowInsetsCompat = this.f1933f;
            return windowInsetsCompat != null ? windowInsetsCompat.f1911a.h() : o1.b.f14914e;
        }

        @Nullable
        private o1.b u(@NonNull View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f1925h) {
                v();
            }
            Method method = f1926i;
            if (method != null && f1927j != null && f1928k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke != null) {
                        Rect rect = (Rect) f1928k.get(f1929l.get(objInvoke));
                        if (rect != null) {
                            return o1.b.b(rect.left, rect.top, rect.right, rect.bottom);
                        }
                    }
                } catch (ReflectiveOperationException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void v() {
            try {
                f1926i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f1927j = cls;
                f1928k = cls.getDeclaredField("mVisibleInsets");
                f1929l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f1928k.setAccessible(true);
                f1929l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
            f1925h = true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public void d(@NonNull View view) {
            o1.b bVarU = u(view);
            if (bVarU == null) {
                bVarU = o1.b.f14914e;
            }
            w(bVarU);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f1934g, ((f) obj).f1934g);
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public o1.b f(int i10) {
            return r(i10, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public final o1.b j() {
            if (this.f1932e == null) {
                WindowInsets windowInsets = this.f1930c;
                this.f1932e = o1.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f1932e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public WindowInsetsCompat l(int i10, int i11, int i12, int i13) {
            e cVar;
            WindowInsetsCompat windowInsetsCompatH = WindowInsetsCompat.h(this.f1930c, null);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 30) {
                cVar = new d(windowInsetsCompatH);
            } else {
                cVar = i14 >= 29 ? new c(windowInsetsCompatH) : new b(windowInsetsCompatH);
            }
            cVar.g(WindowInsetsCompat.e(j(), i10, i11, i12, i13));
            cVar.e(WindowInsetsCompat.e(h(), i10, i11, i12, i13));
            return cVar.b();
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public boolean n() {
            return this.f1930c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public void o(o1.b[] bVarArr) {
            this.f1931d = bVarArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public void p(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f1933f = windowInsetsCompat;
        }

        @NonNull
        public o1.b s(int i10, boolean z10) {
            o1.b bVarH;
            int i11;
            if (i10 == 1) {
                return z10 ? o1.b.b(0, Math.max(t().f14916b, j().f14916b), 0, 0) : o1.b.b(0, j().f14916b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    o1.b bVarT = t();
                    o1.b bVarH2 = h();
                    return o1.b.b(Math.max(bVarT.f14915a, bVarH2.f14915a), 0, Math.max(bVarT.f14917c, bVarH2.f14917c), Math.max(bVarT.f14918d, bVarH2.f14918d));
                }
                o1.b bVarJ = j();
                WindowInsetsCompat windowInsetsCompat = this.f1933f;
                bVarH = windowInsetsCompat != null ? windowInsetsCompat.f1911a.h() : null;
                int iMin = bVarJ.f14918d;
                if (bVarH != null) {
                    iMin = Math.min(iMin, bVarH.f14918d);
                }
                return o1.b.b(bVarJ.f14915a, 0, bVarJ.f14917c, iMin);
            }
            o1.b bVar = o1.b.f14914e;
            if (i10 == 8) {
                o1.b[] bVarArr = this.f1931d;
                bVarH = bVarArr != null ? bVarArr[Type.a(8)] : null;
                if (bVarH != null) {
                    return bVarH;
                }
                o1.b bVarJ2 = j();
                o1.b bVarT2 = t();
                int i12 = bVarJ2.f14918d;
                if (i12 > bVarT2.f14918d) {
                    return o1.b.b(0, 0, 0, i12);
                }
                o1.b bVar2 = this.f1934g;
                return (bVar2 == null || bVar2.equals(bVar) || (i11 = this.f1934g.f14918d) <= bVarT2.f14918d) ? bVar : o1.b.b(0, 0, 0, i11);
            }
            if (i10 == 16) {
                return i();
            }
            if (i10 == 32) {
                return g();
            }
            if (i10 == 64) {
                return k();
            }
            if (i10 != 128) {
                return bVar;
            }
            WindowInsetsCompat windowInsetsCompat2 = this.f1933f;
            m mVarE = windowInsetsCompat2 != null ? windowInsetsCompat2.f1911a.e() : e();
            if (mVarE == null) {
                return bVar;
            }
            int i13 = Build.VERSION.SDK_INT;
            return o1.b.b(i13 >= 28 ? m.a.d(mVarE.f1964a) : 0, i13 >= 28 ? m.a.f(mVarE.f1964a) : 0, i13 >= 28 ? m.a.e(mVarE.f1964a) : 0, i13 >= 28 ? m.a.c(mVarE.f1964a) : 0);
        }

        public void w(@NonNull o1.b bVar) {
            this.f1934g = bVar;
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class g extends f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public o1.b f1935m;

        public g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f1935m = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public WindowInsetsCompat b() {
            return WindowInsetsCompat.h(this.f1930c.consumeStableInsets(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public WindowInsetsCompat c() {
            return WindowInsetsCompat.h(this.f1930c.consumeSystemWindowInsets(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public final o1.b h() {
            if (this.f1935m == null) {
                WindowInsets windowInsets = this.f1930c;
                this.f1935m = o1.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f1935m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public boolean m() {
            return this.f1930c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public void q(@Nullable o1.b bVar) {
            this.f1935m = bVar;
        }
    }

    @RequiresApi(28)
    public static class h extends g {
        public h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public WindowInsetsCompat a() {
            return WindowInsetsCompat.h(this.f1930c.consumeDisplayCutout(), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @Nullable
        public m e() {
            DisplayCutout displayCutoutA = aa0.s.a(this.f1930c);
            if (displayCutoutA == null) {
                return null;
            }
            return new m(displayCutoutA);
        }

        @Override // androidx.core.view.WindowInsetsCompat.f, androidx.core.view.WindowInsetsCompat.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f1930c, hVar.f1930c) && Objects.equals(this.f1934g, hVar.f1934g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        public int hashCode() {
            return this.f1930c.hashCode();
        }
    }

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static class j extends i {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @NonNull
        public static final WindowInsetsCompat f1939q = WindowInsetsCompat.h(WindowInsets.CONSUMED, null);

        public j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.f, androidx.core.view.WindowInsetsCompat.k
        public final void d(@NonNull View view) {
        }

        @Override // androidx.core.view.WindowInsetsCompat.f, androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public o1.b f(int i10) {
            return o1.b.c(this.f1930c.getInsets(l.a(i10)));
        }
    }

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static final class l {
        public static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f1910b = j.f1939q;
        } else {
            f1910b = k.f1940b;
        }
    }

    @RequiresApi(20)
    public WindowInsetsCompat(@NonNull WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f1911a = new j(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f1911a = new i(this, windowInsets);
        } else if (i10 >= 28) {
            this.f1911a = new h(this, windowInsets);
        } else {
            this.f1911a = new g(this, windowInsets);
        }
    }

    public static o1.b e(@NonNull o1.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f14915a - i10);
        int iMax2 = Math.max(0, bVar.f14916b - i11);
        int iMax3 = Math.max(0, bVar.f14917c - i12);
        int iMax4 = Math.max(0, bVar.f14918d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : o1.b.b(iMax, iMax2, iMax3, iMax4);
    }

    @NonNull
    @RequiresApi(20)
    public static WindowInsetsCompat h(@NonNull WindowInsets windowInsets, @Nullable View view) {
        windowInsets.getClass();
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (ViewCompat.g.b(view)) {
                WindowInsetsCompat windowInsetsCompatA = Build.VERSION.SDK_INT >= 23 ? ViewCompat.j.a(view) : ViewCompat.i.j(view);
                k kVar = windowInsetsCompat.f1911a;
                kVar.p(windowInsetsCompatA);
                kVar.d(view.getRootView());
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public final int a() {
        return this.f1911a.j().f14918d;
    }

    @Deprecated
    public final int b() {
        return this.f1911a.j().f14915a;
    }

    @Deprecated
    public final int c() {
        return this.f1911a.j().f14917c;
    }

    @Deprecated
    public final int d() {
        return this.f1911a.j().f14916b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return androidx.core.util.b.a(this.f1911a, ((WindowInsetsCompat) obj).f1911a);
    }

    @NonNull
    @Deprecated
    public final WindowInsetsCompat f(int i10, int i11, int i12, int i13) {
        e cVar;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 30) {
            cVar = new d(this);
        } else {
            cVar = i14 >= 29 ? new c(this) : new b(this);
        }
        cVar.g(o1.b.b(i10, i11, i12, i13));
        return cVar.b();
    }

    @Nullable
    @RequiresApi(20)
    public final WindowInsets g() {
        k kVar = this.f1911a;
        if (kVar instanceof f) {
            return ((f) kVar).f1930c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f1911a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    @RequiresApi(api = 20)
    public static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Field f1916e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f1917f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Constructor<WindowInsets> f1918g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static boolean f1919h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WindowInsets f1920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public o1.b f1921d;

        public b() {
            this.f1920c = i();
        }

        @Nullable
        private static WindowInsets i() {
            if (!f1917f) {
                try {
                    f1916e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f1917f = true;
            }
            Field field = f1916e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!f1919h) {
                try {
                    f1918g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                f1919h = true;
            }
            Constructor<WindowInsets> constructor = f1918g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        @NonNull
        public WindowInsetsCompat b() {
            a();
            WindowInsetsCompat windowInsetsCompatH = WindowInsetsCompat.h(this.f1920c, null);
            o1.b[] bVarArr = this.f1924b;
            k kVar = windowInsetsCompatH.f1911a;
            kVar.o(bVarArr);
            kVar.q(this.f1921d);
            return windowInsetsCompatH;
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void e(@Nullable o1.b bVar) {
            this.f1921d = bVar;
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void g(@NonNull o1.b bVar) {
            WindowInsets windowInsets = this.f1920c;
            if (windowInsets != null) {
                this.f1920c = windowInsets.replaceSystemWindowInsets(bVar.f14915a, bVar.f14916b, bVar.f14917c, bVar.f14918d);
            }
        }

        public b(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f1920c = windowInsetsCompat.g();
        }
    }

    @RequiresApi(api = 29)
    public static class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets.Builder f1922c;

        public c() {
            this.f1922c = o1.b();
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        @NonNull
        public WindowInsetsCompat b() {
            a();
            WindowInsetsCompat windowInsetsCompatH = WindowInsetsCompat.h(this.f1922c.build(), null);
            windowInsetsCompatH.f1911a.o(this.f1924b);
            return windowInsetsCompatH;
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void d(@NonNull o1.b bVar) {
            this.f1922c.setMandatorySystemGestureInsets(bVar.d());
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void e(@NonNull o1.b bVar) {
            this.f1922c.setStableInsets(bVar.d());
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void f(@NonNull o1.b bVar) {
            this.f1922c.setSystemGestureInsets(bVar.d());
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void g(@NonNull o1.b bVar) {
            this.f1922c.setSystemWindowInsets(bVar.d());
        }

        @Override // androidx.core.view.WindowInsetsCompat.e
        public void h(@NonNull o1.b bVar) {
            this.f1922c.setTappableElementInsets(bVar.d());
        }

        public c(@NonNull WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builderB;
            super(windowInsetsCompat);
            WindowInsets windowInsetsG = windowInsetsCompat.g();
            if (windowInsetsG != null) {
                builderB = p1.a(windowInsetsG);
            } else {
                builderB = o1.b();
            }
            this.f1922c = builderB;
        }
    }

    public WindowInsetsCompat() {
        this.f1911a = new k(this);
    }

    @RequiresApi(29)
    public static class i extends h {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public o1.b f1936n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o1.b f1937o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o1.b f1938p;

        public i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f1936n = null;
            this.f1937o = null;
            this.f1938p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public o1.b g() {
            if (this.f1937o == null) {
                this.f1937o = o1.b.c(this.f1930c.getMandatorySystemGestureInsets());
            }
            return this.f1937o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public o1.b i() {
            if (this.f1936n == null) {
                this.f1936n = o1.b.c(this.f1930c.getSystemGestureInsets());
            }
            return this.f1936n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public o1.b k() {
            if (this.f1938p == null) {
                this.f1938p = o1.b.c(this.f1930c.getTappableElementInsets());
            }
            return this.f1938p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f, androidx.core.view.WindowInsetsCompat.k
        @NonNull
        public WindowInsetsCompat l(int i10, int i11, int i12, int i13) {
            return WindowInsetsCompat.h(this.f1930c.inset(i10, i11, i12, i13), null);
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.k
        public void q(@Nullable o1.b bVar) {
        }
    }

    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public static final WindowInsetsCompat f1940b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsCompat f1941a;

        static {
            e cVar;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                cVar = new d();
            } else {
                cVar = i10 >= 29 ? new c() : new b();
            }
            f1940b = cVar.b().f1911a.a().f1911a.b().f1911a.c();
        }

        public k(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f1941a = windowInsetsCompat;
        }

        @NonNull
        public WindowInsetsCompat a() {
            return this.f1941a;
        }

        @NonNull
        public WindowInsetsCompat b() {
            return this.f1941a;
        }

        @NonNull
        public WindowInsetsCompat c() {
            return this.f1941a;
        }

        public void d(@NonNull View view) {
        }

        @Nullable
        public m e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return n() == kVar.n() && m() == kVar.m() && androidx.core.util.b.a(j(), kVar.j()) && androidx.core.util.b.a(h(), kVar.h()) && androidx.core.util.b.a(e(), kVar.e());
        }

        @NonNull
        public o1.b f(int i10) {
            return o1.b.f14914e;
        }

        @NonNull
        public o1.b g() {
            return j();
        }

        @NonNull
        public o1.b h() {
            return o1.b.f14914e;
        }

        public int hashCode() {
            return androidx.core.util.b.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
        }

        @NonNull
        public o1.b i() {
            return j();
        }

        @NonNull
        public o1.b j() {
            return o1.b.f14914e;
        }

        @NonNull
        public o1.b k() {
            return j();
        }

        @NonNull
        public WindowInsetsCompat l(int i10, int i11, int i12, int i13) {
            return f1940b;
        }

        public boolean m() {
            return false;
        }

        public boolean n() {
            return false;
        }

        public void p(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        public void o(o1.b[] bVarArr) {
        }

        public void q(o1.b bVar) {
        }
    }
}
