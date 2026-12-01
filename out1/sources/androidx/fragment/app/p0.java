package androidx.fragment.app;

import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p002lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f2654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f2662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f2666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f2667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<String> f2668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2669p;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fragment f2671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2674e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2675f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2676g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Lifecycle.State f2677h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Lifecycle.State f2678i;

        public a() {
        }

        public a(Fragment fragment, int i10) {
            this.f2670a = i10;
            this.f2671b = fragment;
            this.f2672c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f2677h = state;
            this.f2678i = state;
        }

        public a(int i10, Fragment fragment, int i11) {
            this.f2670a = i10;
            this.f2671b = fragment;
            this.f2672c = true;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f2677h = state;
            this.f2678i = state;
        }
    }

    @NonNull
    public final void b(@NonNull Fragment fragment, @IdRes int i10) {
        g(i10, fragment, null, 1);
    }

    public final void c(a aVar) {
        this.f2654a.add(aVar);
        aVar.f2673d = this.f2655b;
        aVar.f2674e = this.f2656c;
        aVar.f2675f = this.f2657d;
        aVar.f2676g = this.f2658e;
    }

    @NonNull
    public final void d(@Nullable String str) {
        if (!this.f2661h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f2660g = true;
        this.f2662i = str;
    }

    public abstract int e();

    @NonNull
    public void f(@NonNull Fragment fragment) {
        c(new a(fragment, 6));
    }

    public void g(int i10, Fragment fragment, @Nullable String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.d(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                throw new IllegalStateException(b.b.a(fragment.mTag, " now ", str, sb2));
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        c(new a(fragment, i11));
    }

    @NonNull
    public void h(@NonNull Fragment fragment) {
        c(new a(fragment, 4));
    }

    @NonNull
    public void i(@NonNull Fragment fragment) {
        c(new a(fragment, 3));
    }

    @NonNull
    public final void j(@IdRes int i10, @NonNull Fragment fragment, @Nullable String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        g(i10, fragment, str, 2);
    }

    @NonNull
    public final void k(@AnimRes @AnimatorRes int i10, @AnimRes @AnimatorRes int i11, @AnimRes @AnimatorRes int i12, @AnimRes @AnimatorRes int i13) {
        this.f2655b = i10;
        this.f2656c = i11;
        this.f2657d = i12;
        this.f2658e = i13;
    }

    @NonNull
    public void l(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        a aVar = new a();
        aVar.f2670a = 10;
        aVar.f2671b = fragment;
        aVar.f2672c = false;
        aVar.f2677h = fragment.mMaxState;
        aVar.f2678i = state;
        c(aVar);
    }

    @NonNull
    public p0 m(@NonNull Fragment fragment) {
        c(new a(fragment, 5));
        return this;
    }
}
