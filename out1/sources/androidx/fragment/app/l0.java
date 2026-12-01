package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p002lifecycle.Lifecycle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public abstract class l0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentManager f2620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f2622c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Fragment f2623d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2624e;

    public l0(@NonNull FragmentManager fragmentManager, int i10) {
        this.f2620a = fragmentManager;
        this.f2621b = i10;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f2622c == null) {
            FragmentManager fragmentManager = this.f2620a;
            this.f2622c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        this.f2622c.f(fragment);
        if (fragment.equals(this.f2623d)) {
            this.f2623d = null;
        }
    }

    @NonNull
    public abstract Fragment e(int i10);

    public long f(int i10) {
        return i10;
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(@NonNull ViewGroup viewGroup) {
        b bVar = this.f2622c;
        if (bVar != null) {
            if (!this.f2624e) {
                try {
                    this.f2624e = true;
                    bVar.q();
                    this.f2624e = false;
                } catch (Throwable th2) {
                    this.f2624e = false;
                    throw th2;
                }
            }
            this.f2622c = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        b bVar = this.f2622c;
        FragmentManager fragmentManager = this.f2620a;
        if (bVar == null) {
            this.f2622c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        long jF = f(i10);
        Fragment fragmentB = fragmentManager.B("android:switcher:" + viewGroup.getId() + ":" + jF);
        if (fragmentB != null) {
            b bVar2 = this.f2622c;
            bVar2.getClass();
            bVar2.c(new p0.a(fragmentB, 7));
        } else {
            fragmentB = e(i10);
            this.f2622c.g(viewGroup.getId(), fragmentB, "android:switcher:" + viewGroup.getId() + ":" + jF, 1);
        }
        if (fragmentB != this.f2623d) {
            fragmentB.setMenuVisibility(false);
            if (this.f2621b == 1) {
                this.f2622c.l(fragmentB, Lifecycle.State.STARTED);
                return fragmentB;
            }
            fragmentB.setUserVisibleHint(false);
        }
        return fragmentB;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public final Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f2623d;
        if (fragment != fragment2) {
            FragmentManager fragmentManager = this.f2620a;
            int i11 = this.f2621b;
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (i11 == 1) {
                    if (this.f2622c == null) {
                        this.f2622c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                    }
                    this.f2622c.l(this.f2623d, Lifecycle.State.STARTED);
                } else {
                    this.f2623d.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (i11 == 1) {
                if (this.f2622c == null) {
                    this.f2622c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                }
                this.f2622c.l(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f2623d = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void startUpdate(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
