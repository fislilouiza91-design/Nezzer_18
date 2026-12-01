package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.f1;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f2629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f2630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Fragment f2631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2632d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2633e = -1;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2634a;

        public a(View view) {
            this.f2634a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f2634a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.h.c(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2635a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f2635a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2635a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2635a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2635a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public m0(@NonNull a0 a0Var, @NonNull o0 o0Var, @NonNull Fragment fragment) {
        this.f2629a = a0Var;
        this.f2630b = o0Var;
        this.f2631c = fragment;
    }

    public final void a() {
        Fragment fragment;
        View view;
        View view2;
        int iIndexOfChild = -1;
        Fragment fragment2 = this.f2631c;
        View view3 = fragment2.mContainer;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(2131363642);
            Fragment fragment3 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment3 != null) {
                fragment = fragment3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment parentFragment = fragment2.getParentFragment();
        if (fragment != null && !fragment.equals(parentFragment)) {
            int i10 = fragment2.mContainerId;
            FragmentStrictMode.a aVar = FragmentStrictMode.f2693a;
            WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment2, fragment, i10);
            FragmentStrictMode.c(wrongNestedHierarchyViolation);
            FragmentStrictMode.a aVarA = FragmentStrictMode.a(fragment2);
            if (aVarA.f2695a.contains(FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY) && FragmentStrictMode.e(aVarA, fragment2.getClass(), WrongNestedHierarchyViolation.class)) {
                FragmentStrictMode.b(aVarA, wrongNestedHierarchyViolation);
            }
        }
        o0 o0Var = this.f2630b;
        o0Var.getClass();
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup != null) {
            ArrayList<Fragment> arrayList = o0Var.f2650a;
            int iIndexOf = arrayList.indexOf(fragment2);
            for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
                Fragment fragment4 = arrayList.get(i11);
                if (fragment4.mContainer == viewGroup && (view2 = fragment4.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment5 = arrayList.get(iIndexOf);
                if (fragment5.mContainer == viewGroup && (view = fragment5.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment2.mContainer.addView(fragment2.mView, iIndexOfChild);
    }

    public final void b() {
        boolean zI = FragmentManager.I(3);
        Fragment fragment = this.f2631c;
        if (zI) {
            Objects.toString(fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        m0 m0Var = null;
        o0 o0Var = this.f2630b;
        if (fragment2 != null) {
            m0 m0Var2 = o0Var.f2651b.get(fragment2.mWho);
            if (m0Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            m0Var = m0Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (m0Var = o0Var.f2651b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(aq0.a0.b(sb2, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (m0Var != null) {
            m0Var.i();
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        fragment.mHost = fragmentManager.f2493v;
        fragment.mParentFragment = fragmentManager.f2495x;
        a0 a0Var = this.f2629a;
        a0Var.g(fragment, false);
        fragment.performAttach();
        a0Var.b(fragment, false);
    }

    public final int c() {
        Object next;
        Fragment fragment = this.f2631c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f2633e;
        int i10 = b.f2635a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f2633e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f2633e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact = null;
        if (viewGroup != null) {
            SpecialEffectsController specialEffectsControllerF = SpecialEffectsController.f(viewGroup, fragment.getParentFragmentManager());
            specialEffectsControllerF.getClass();
            SpecialEffectsController.Operation operationD = specialEffectsControllerF.d(fragment);
            SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact2 = operationD != null ? operationD.f2553b : null;
            Iterator it = specialEffectsControllerF.f2549c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) next;
                if (kotlin.jvm.internal.i.a(operation.f2554c, fragment) && !operation.f2557f) {
                    break;
                }
            }
            SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) next;
            lifecycleImpact = operation2 != null ? operation2.f2553b : null;
            int i11 = lifecycleImpact2 == null ? -1 : SpecialEffectsController.b.f2562a[lifecycleImpact2.ordinal()];
            if (i11 != -1 && i11 != 1) {
                lifecycleImpact = lifecycleImpact2;
            }
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.I(2)) {
            Objects.toString(fragment);
        }
        return iMin;
    }

    public final void d() {
        String resourceName;
        Fragment fragment = this.f2631c;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManager.I(3)) {
            Objects.toString(fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException(p.b(fragment, "Cannot create fragment ", " for a container view with no id"));
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.f2494w.b(i10);
                if (viewGroup == null) {
                    if (!fragment.mRestored) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.a aVar = FragmentStrictMode.f2693a;
                    WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, viewGroup);
                    FragmentStrictMode.c(wrongFragmentContainerViolation);
                    FragmentStrictMode.a aVarA = FragmentStrictMode.a(fragment);
                    if (aVarA.f2695a.contains(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && FragmentStrictMode.e(aVarA, fragment.getClass(), WrongFragmentContainerViolation.class)) {
                        FragmentStrictMode.b(aVarA, wrongFragmentContainerViolation);
                    }
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (fragment.mView != null) {
            if (FragmentManager.I(3)) {
                Objects.toString(fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(2131363642, fragment);
            if (viewGroup != null) {
                a();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view = fragment.mView;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (ViewCompat.g.b(view)) {
                ViewCompat.h.c(fragment.mView);
            } else {
                View view2 = fragment.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            fragment.performViewCreated();
            this.f2629a.m(fragment, fragment.mView, bundle2, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (FragmentManager.I(2)) {
                        viewFindFocus.toString();
                        Objects.toString(fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void e() {
        Fragment fragmentB;
        boolean zI = FragmentManager.I(3);
        Fragment fragment = this.f2631c;
        if (zI) {
            Objects.toString(fragment);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        o0 o0Var = this.f2630b;
        if (z10 && !fragment.mBeingSaved) {
            o0Var.i(null, fragment.mWho);
        }
        if (!z10) {
            j0 j0Var = o0Var.f2653d;
            if (!((j0Var.f2606a.containsKey(fragment.mWho) && j0Var.f2609d) ? j0Var.f2610e : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentB = o0Var.b(str)) != null && fragmentB.mRetainInstance) {
                    fragment.mTarget = fragmentB;
                }
                fragment.mState = 0;
                return;
            }
        }
        y<?> yVar = fragment.mHost;
        if (yVar instanceof f1) {
            zIsChangingConfigurations = o0Var.f2653d.f2610e;
        } else {
            FragmentActivity fragmentActivity = yVar.f2721b;
            if (g0.b(fragmentActivity)) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if ((z10 && !fragment.mBeingSaved) || zIsChangingConfigurations) {
            j0 j0Var2 = o0Var.f2653d;
            j0Var2.getClass();
            if (FragmentManager.I(3)) {
                Objects.toString(fragment);
            }
            j0Var2.O0(fragment.mWho);
        }
        fragment.performDestroy();
        this.f2629a.d(fragment, false);
        for (m0 m0Var : o0Var.d()) {
            if (m0Var != null) {
                String str2 = fragment.mWho;
                Fragment fragment2 = m0Var.f2631c;
                if (str2.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str3 = fragment.mTargetWho;
        if (str3 != null) {
            fragment.mTarget = o0Var.b(str3);
        }
        o0Var.h(this);
    }

    public final void f() {
        View view;
        boolean zI = FragmentManager.I(3);
        Fragment fragment = this.f2631c;
        if (zI) {
            Objects.toString(fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f2629a.n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.m(null);
        fragment.mInLayout = false;
    }

    public final void g() {
        boolean zI = FragmentManager.I(3);
        Fragment fragment = this.f2631c;
        if (zI) {
            Objects.toString(fragment);
        }
        fragment.performDetach();
        this.f2629a.e(fragment, false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            j0 j0Var = this.f2630b.f2653d;
            if (!((j0Var.f2606a.containsKey(fragment.mWho) && j0Var.f2609d) ? j0Var.f2610e : true)) {
                return;
            }
        }
        if (FragmentManager.I(3)) {
            Objects.toString(fragment);
        }
        fragment.initState();
    }

    public final void h() {
        Fragment fragment = this.f2631c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.I(3)) {
                Objects.toString(fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(2131363642, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f2629a.m(fragment, fragment.mView, bundle2, false);
                fragment.mState = 2;
            }
        }
    }

    public final void i() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Bundle bundle;
        ViewGroup viewGroup3;
        boolean z10 = this.f2632d;
        Fragment fragment = this.f2631c;
        if (z10) {
            if (FragmentManager.I(2)) {
                Objects.toString(fragment);
                return;
            }
            return;
        }
        try {
            this.f2632d = true;
            boolean z11 = false;
            while (true) {
                int iC = c();
                int i10 = fragment.mState;
                o0 o0Var = this.f2630b;
                if (iC == i10) {
                    if (!z11 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                        if (FragmentManager.I(3)) {
                            Objects.toString(fragment);
                        }
                        j0 j0Var = o0Var.f2653d;
                        j0Var.getClass();
                        if (FragmentManager.I(3)) {
                            Objects.toString(fragment);
                        }
                        j0Var.O0(fragment.mWho);
                        o0Var.h(this);
                        if (FragmentManager.I(3)) {
                            Objects.toString(fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            SpecialEffectsController specialEffectsControllerF = SpecialEffectsController.f(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                specialEffectsControllerF.getClass();
                                if (FragmentManager.I(2)) {
                                    Objects.toString(fragment);
                                }
                                specialEffectsControllerF.a(SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            } else {
                                specialEffectsControllerF.getClass();
                                if (FragmentManager.I(2)) {
                                    Objects.toString(fragment);
                                }
                                specialEffectsControllerF.a(SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.LifecycleImpact.NONE, this);
                            }
                        }
                        FragmentManager fragmentManager = fragment.mFragmentManager;
                        if (fragmentManager != null && fragment.mAdded && FragmentManager.J(fragment)) {
                            fragmentManager.F = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                        fragment.mChildFragmentManager.n();
                    }
                    return;
                }
                a0 a0Var = this.f2629a;
                if (iC > i10) {
                    switch (i10 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle2 = fragment.mSavedFragmentState;
                            bundle = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
                            if (!fragment.mIsCreated) {
                                a0Var.h(fragment, bundle, false);
                                fragment.performCreate(bundle);
                                a0Var.c(fragment, bundle, false);
                            } else {
                                fragment.mState = 1;
                                fragment.restoreChildFragmentState();
                            }
                            break;
                        case 2:
                            h();
                            d();
                            break;
                        case 3:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle3 = fragment.mSavedFragmentState;
                            bundle = bundle3 != null ? bundle3.getBundle("savedInstanceState") : null;
                            fragment.performActivityCreated(bundle);
                            a0Var.a(fragment, bundle, false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                SpecialEffectsController specialEffectsControllerF2 = SpecialEffectsController.f(viewGroup3, fragment.getParentFragmentManager());
                                SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(fragment.mView.getVisibility());
                                specialEffectsControllerF2.getClass();
                                kotlin.jvm.internal.i.f(stateFrom, "finalState");
                                if (FragmentManager.I(2)) {
                                    Objects.toString(fragment);
                                }
                                specialEffectsControllerF2.a(stateFrom, SpecialEffectsController.Operation.LifecycleImpact.ADDING, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStart();
                            a0Var.k(fragment, false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            k();
                            break;
                    }
                } else {
                    switch (i10 - 1) {
                        case -1:
                            g();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (o0Var.f2652c.get(fragment.mWho) == null) {
                                    o0Var.i(l(), fragment.mWho);
                                }
                            }
                            e();
                            break;
                        case 1:
                            f();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            if (fragment.mBeingSaved) {
                                o0Var.i(l(), fragment.mWho);
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                m();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                SpecialEffectsController specialEffectsControllerF3 = SpecialEffectsController.f(viewGroup2, fragment.getParentFragmentManager());
                                specialEffectsControllerF3.getClass();
                                if (FragmentManager.I(2)) {
                                    Objects.toString(fragment);
                                }
                                specialEffectsControllerF3.a(SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.LifecycleImpact.REMOVING, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStop();
                            a0Var.l(fragment, false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (FragmentManager.I(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performPause();
                            a0Var.f(fragment, false);
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f2632d = false;
        }
    }

    public final void j(@NonNull ClassLoader classLoader) {
        Fragment fragment = this.f2631c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
        FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable("state");
        if (fragmentState != null) {
            fragment.mTargetWho = fragmentState.f2530l;
            fragment.mTargetRequestCode = fragmentState.f2531m;
            Boolean bool = fragment.mSavedUserVisibleHint;
            if (bool != null) {
                fragment.mUserVisibleHint = bool.booleanValue();
                fragment.mSavedUserVisibleHint = null;
            } else {
                fragment.mUserVisibleHint = fragmentState.f2532n;
            }
        }
        if (fragment.mUserVisibleHint) {
            return;
        }
        fragment.mDeferStart = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public final void k() {
        boolean zI = FragmentManager.I(3);
        Fragment fragment = this.f2631c;
        if (zI) {
            Objects.toString(fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                focusedView.requestFocus();
                if (FragmentManager.I(2)) {
                    focusedView.toString();
                    Objects.toString(fragment);
                    Objects.toString(fragment.mView.findFocus());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                focusedView.requestFocus();
                if (FragmentManager.I(2)) {
                    focusedView.toString();
                    Objects.toString(fragment);
                    Objects.toString(fragment.mView.findFocus());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f2629a.i(fragment, false);
        this.f2630b.i(null, fragment.mWho);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    @NonNull
    public final Bundle l() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f2631c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(fragment));
        if (fragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f2629a.j(fragment, bundle3, false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleY = fragment.mChildFragmentManager.Y();
            if (!bundleY.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleY);
            }
            if (fragment.mView != null) {
                m();
            }
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void m() {
        Fragment fragment = this.f2631c;
        if (fragment.mView == null) {
            return;
        }
        if (FragmentManager.I(2)) {
            Objects.toString(fragment);
            Objects.toString(fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f2717f.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public m0(@NonNull a0 a0Var, @NonNull o0 o0Var, @NonNull ClassLoader classLoader, @NonNull x xVar, @NonNull Bundle bundle) {
        this.f2629a = a0Var;
        this.f2630b = o0Var;
        FragmentState fragmentState = (FragmentState) bundle.getParcelable("state");
        Fragment fragmentA = xVar.a(fragmentState.f2519a);
        fragmentA.mWho = fragmentState.f2520b;
        fragmentA.mFromLayout = fragmentState.f2521c;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = fragmentState.f2522d;
        fragmentA.mContainerId = fragmentState.f2523e;
        fragmentA.mTag = fragmentState.f2524f;
        fragmentA.mRetainInstance = fragmentState.f2525g;
        fragmentA.mRemoving = fragmentState.f2526h;
        fragmentA.mDetached = fragmentState.f2527i;
        fragmentA.mHidden = fragmentState.f2528j;
        fragmentA.mMaxState = Lifecycle.State.values()[fragmentState.f2529k];
        fragmentA.mTargetWho = fragmentState.f2530l;
        fragmentA.mTargetRequestCode = fragmentState.f2531m;
        fragmentA.mUserVisibleHint = fragmentState.f2532n;
        this.f2631c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.I(2)) {
            Objects.toString(fragmentA);
        }
    }

    public m0(@NonNull a0 a0Var, @NonNull o0 o0Var, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        this.f2629a = a0Var;
        this.f2630b = o0Var;
        this.f2631c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
