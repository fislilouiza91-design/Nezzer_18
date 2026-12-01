package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004lifecycle.Lifecycle;
import com.taobao.analysis.v3.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public abstract class l0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentManager f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f3150c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Fragment f3151d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3152e;

    public l0(@NonNull FragmentManager fragmentManager, int i12) {
        this.f3148a = fragmentManager;
        this.f3149b = i12;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f3150c == null) {
            FragmentManager fragmentManager = this.f3148a;
            this.f3150c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        this.f3150c.f(fragment);
        if (fragment.equals(this.f3151d)) {
            this.f3151d = null;
        }
    }

    @NonNull
    public abstract Fragment e(int i12);

    public long f(int i12) {
        return i12;
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(@NonNull ViewGroup viewGroup) {
        b bVar = this.f3150c;
        if (bVar != null) {
            if (!this.f3152e) {
                try {
                    this.f3152e = true;
                    bVar.q();
                    this.f3152e = false;
                } catch (Throwable th2) {
                    this.f3152e = false;
                    throw th2;
                }
            }
            this.f3150c = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i12) {
        b bVar = this.f3150c;
        FragmentManager fragmentManager = this.f3148a;
        if (bVar == null) {
            this.f3150c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        long jF = f(i12);
        Fragment fragmentB = fragmentManager.B("android:switcher:" + viewGroup.getId() + Constants.Symbol.COLON + jF);
        if (fragmentB != null) {
            b bVar2 = this.f3150c;
            bVar2.getClass();
            bVar2.c(new p0.a(fragmentB, 7));
        } else {
            fragmentB = e(i12);
            this.f3150c.g(viewGroup.getId(), fragmentB, "android:switcher:" + viewGroup.getId() + Constants.Symbol.COLON + jF, 1);
        }
        if (fragmentB != this.f3151d) {
            fragmentB.setMenuVisibility(false);
            if (this.f3149b == 1) {
                this.f3150c.l(fragmentB, Lifecycle.State.STARTED);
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
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3151d;
        if (fragment != fragment2) {
            FragmentManager fragmentManager = this.f3148a;
            int i13 = this.f3149b;
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (i13 == 1) {
                    if (this.f3150c == null) {
                        this.f3150c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                    }
                    this.f3150c.l(this.f3151d, Lifecycle.State.STARTED);
                } else {
                    this.f3151d.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (i13 == 1) {
                if (this.f3150c == null) {
                    this.f3150c = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                }
                this.f3150c.l(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f3151d = fragment;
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
