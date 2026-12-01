package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public abstract class n0 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentManager f3170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f3171b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Fragment.SavedState> f3172c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<Fragment> f3173d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Fragment f3174e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3175f;

    @Deprecated
    public n0(@NonNull FragmentManager fragmentManager) {
        this.f3170a = fragmentManager;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ArrayList<Fragment.SavedState> arrayList;
        Fragment fragment = (Fragment) obj;
        b bVar = this.f3171b;
        FragmentManager fragmentManager = this.f3170a;
        if (bVar == null) {
            this.f3171b = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        while (true) {
            arrayList = this.f3172c;
            if (arrayList.size() > i12) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i12, fragment.isAdded() ? fragmentManager.Z(fragment) : null);
        this.f3173d.set(i12, null);
        this.f3171b.i(fragment);
        if (fragment.equals(this.f3174e)) {
            this.f3174e = null;
        }
    }

    @NonNull
    public abstract Fragment e(int i12);

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(@NonNull ViewGroup viewGroup) {
        b bVar = this.f3171b;
        if (bVar != null) {
            if (!this.f3175f) {
                try {
                    this.f3175f = true;
                    bVar.q();
                    this.f3175f = false;
                } catch (Throwable th2) {
                    this.f3175f = false;
                    throw th2;
                }
            }
            this.f3171b = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i12) {
        Fragment.SavedState savedState;
        Fragment fragment;
        ArrayList<Fragment> arrayList = this.f3173d;
        if (arrayList.size() > i12 && (fragment = arrayList.get(i12)) != null) {
            return fragment;
        }
        if (this.f3171b == null) {
            FragmentManager fragmentManager = this.f3170a;
            this.f3171b = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        Fragment fragmentE = e(i12);
        ArrayList<Fragment.SavedState> arrayList2 = this.f3172c;
        if (arrayList2.size() > i12 && (savedState = arrayList2.get(i12)) != null) {
            fragmentE.setInitialSavedState(savedState);
        }
        while (arrayList.size() <= i12) {
            arrayList.add(null);
        }
        fragmentE.setMenuVisibility(false);
        fragmentE.setUserVisibleHint(false);
        arrayList.set(i12, fragmentE);
        this.f3171b.g(viewGroup.getId(), fragmentE, null, 1);
        return fragmentE;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public final void restoreState(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList<Fragment.SavedState> arrayList = this.f3172c;
            arrayList.clear();
            ArrayList<Fragment> arrayList2 = this.f3173d;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i12 = Integer.parseInt(str.substring(1));
                    Fragment fragmentE = this.f3170a.E(bundle, str);
                    if (fragmentE != null) {
                        while (arrayList2.size() <= i12) {
                            arrayList2.add(null);
                        }
                        fragmentE.setMenuVisibility(false);
                        arrayList2.set(i12, fragmentE);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public Parcelable saveState() {
        Bundle bundle;
        ArrayList<Fragment.SavedState> arrayList = this.f3172c;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[arrayList.size()];
            arrayList.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        int i12 = 0;
        while (true) {
            ArrayList<Fragment> arrayList2 = this.f3173d;
            if (i12 >= arrayList2.size()) {
                return bundle;
            }
            Fragment fragment = arrayList2.get(i12);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f3170a.T(bundle, androidx.appcompat.view.menu.c.a(i12, "f"), fragment);
            }
            i12++;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void setPrimaryItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f3174e;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.f3174e.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.f3174e = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void startUpdate(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
