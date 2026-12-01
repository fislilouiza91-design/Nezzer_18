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
    public final FragmentManager f2642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f2643b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Fragment.SavedState> f2644c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<Fragment> f2645d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Fragment f2646e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2647f;

    @Deprecated
    public n0(@NonNull FragmentManager fragmentManager) {
        this.f2642a = fragmentManager;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ArrayList<Fragment.SavedState> arrayList;
        Fragment fragment = (Fragment) obj;
        b bVar = this.f2643b;
        FragmentManager fragmentManager = this.f2642a;
        if (bVar == null) {
            this.f2643b = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        while (true) {
            arrayList = this.f2644c;
            if (arrayList.size() > i10) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i10, fragment.isAdded() ? fragmentManager.Z(fragment) : null);
        this.f2645d.set(i10, null);
        this.f2643b.i(fragment);
        if (fragment.equals(this.f2646e)) {
            this.f2646e = null;
        }
    }

    @NonNull
    public abstract Fragment e(int i10);

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(@NonNull ViewGroup viewGroup) {
        b bVar = this.f2643b;
        if (bVar != null) {
            if (!this.f2647f) {
                try {
                    this.f2647f = true;
                    bVar.q();
                    this.f2647f = false;
                } catch (Throwable th2) {
                    this.f2647f = false;
                    throw th2;
                }
            }
            this.f2643b = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        Fragment.SavedState savedState;
        Fragment fragment;
        ArrayList<Fragment> arrayList = this.f2645d;
        if (arrayList.size() > i10 && (fragment = arrayList.get(i10)) != null) {
            return fragment;
        }
        if (this.f2643b == null) {
            FragmentManager fragmentManager = this.f2642a;
            this.f2643b = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
        }
        Fragment fragmentE = e(i10);
        ArrayList<Fragment.SavedState> arrayList2 = this.f2644c;
        if (arrayList2.size() > i10 && (savedState = arrayList2.get(i10)) != null) {
            fragmentE.setInitialSavedState(savedState);
        }
        while (arrayList.size() <= i10) {
            arrayList.add(null);
        }
        fragmentE.setMenuVisibility(false);
        fragmentE.setUserVisibleHint(false);
        arrayList.set(i10, fragmentE);
        this.f2643b.g(viewGroup.getId(), fragmentE, null, 1);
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
            ArrayList<Fragment.SavedState> arrayList = this.f2644c;
            arrayList.clear();
            ArrayList<Fragment> arrayList2 = this.f2645d;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i10 = Integer.parseInt(str.substring(1));
                    Fragment fragmentE = this.f2642a.E(bundle, str);
                    if (fragmentE != null) {
                        while (arrayList2.size() <= i10) {
                            arrayList2.add(null);
                        }
                        fragmentE.setMenuVisibility(false);
                        arrayList2.set(i10, fragmentE);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public Parcelable saveState() {
        Bundle bundle;
        ArrayList<Fragment.SavedState> arrayList = this.f2644c;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[arrayList.size()];
            arrayList.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList2 = this.f2645d;
            if (i10 >= arrayList2.size()) {
                return bundle;
            }
            Fragment fragment = arrayList2.get(i10);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f2642a.T(bundle, androidx.appcompat.view.menu.c.a(i10, "f"), fragment);
            }
            i10++;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void setPrimaryItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f2646e;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.f2646e.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.f2646e = fragment;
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
