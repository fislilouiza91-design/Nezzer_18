package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p002lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends p0 implements FragmentManager.l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final FragmentManager f2568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2570s;

    public b(@NonNull FragmentManager fragmentManager) {
        fragmentManager.G();
        y<?> yVar = fragmentManager.f2493v;
        if (yVar != null) {
            yVar.f2721b.getClassLoader();
        }
        this.f2654a = new ArrayList<>();
        this.f2661h = true;
        this.f2669p = false;
        this.f2570s = -1;
        this.f2568q = fragmentManager;
    }

    @Override // androidx.fragment.app.FragmentManager.l
    public final boolean a(@NonNull ArrayList<b> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.I(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f2660g) {
            return true;
        }
        FragmentManager fragmentManager = this.f2568q;
        if (fragmentManager.f2475d == null) {
            fragmentManager.f2475d = new ArrayList<>();
        }
        fragmentManager.f2475d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.p0
    public final int e() {
        return o(false);
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public final void f(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f2568q) {
            super.f(fragment);
            return;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.p0
    public final void g(int i10, Fragment fragment, @Nullable String str, int i11) {
        super.g(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f2568q;
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public final void h(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f2568q) {
            super.h(fragment);
            return;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public final void i(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f2568q) {
            super.i(fragment);
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public final void l(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        FragmentManager fragmentManager2 = this.f2568q;
        if (fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + fragmentManager2);
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        }
        if (state != Lifecycle.State.DESTROYED) {
            super.l(fragment, state);
            return;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public final p0 m(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f2568q) {
            super.m(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final void n(int i10) {
        if (this.f2660g) {
            if (FragmentManager.I(2)) {
                toString();
            }
            ArrayList<p0.a> arrayList = this.f2654a;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                p0.a aVar = arrayList.get(i11);
                Fragment fragment = aVar.f2671b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.I(2)) {
                        Objects.toString(aVar.f2671b);
                        int i12 = aVar.f2671b.mBackStackNesting;
                    }
                }
            }
        }
    }

    public final int o(boolean z10) {
        if (this.f2569r) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.I(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new x0());
            r("  ", printWriter, true);
            printWriter.close();
        }
        this.f2569r = true;
        boolean z11 = this.f2660g;
        FragmentManager fragmentManager = this.f2568q;
        if (z11) {
            this.f2570s = fragmentManager.f2480i.getAndIncrement();
        } else {
            this.f2570s = -1;
        }
        fragmentManager.v(this, z10);
        return this.f2570s;
    }

    public final void p() {
        if (this.f2660g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f2661h = false;
        this.f2568q.y(this, false);
    }

    public final void q() {
        if (this.f2660g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f2661h = false;
        this.f2568q.y(this, true);
    }

    public final void r(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f2662i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2570s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f2569r);
            if (this.f2659f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f2659f));
            }
            if (this.f2655b != 0 || this.f2656c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2655b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2656c));
            }
            if (this.f2657d != 0 || this.f2658e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2657d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2658e));
            }
            if (this.f2663j != 0 || this.f2664k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2663j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f2664k);
            }
            if (this.f2665l != 0 || this.f2666m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2665l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f2666m);
            }
        }
        ArrayList<p0.a> arrayList = this.f2654a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            p0.a aVar = arrayList.get(i10);
            switch (aVar.f2670a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f2670a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f2671b);
            if (z10) {
                if (aVar.f2673d != 0 || aVar.f2674e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2673d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2674e));
                }
                if (aVar.f2675f != 0 || aVar.f2676g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2675f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2676g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sbA = a.a(128, "BackStackEntry{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2570s >= 0) {
            sbA.append(" #");
            sbA.append(this.f2570s);
        }
        if (this.f2662i != null) {
            sbA.append(" ");
            sbA.append(this.f2662i);
        }
        sbA.append("}");
        return sbA.toString();
    }
}
