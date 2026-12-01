package androidx.fragment.app;

import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.RemoteAddCartOverlayDataSource;
import com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase;
import com.aliexpress.module.launcher.biz.task.InitDaiTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,710:1\n288#2,2:711\n288#2,2:713\n533#2,6:715\n*S KotlinDebug\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController\n*L\n69#1:711,2\n75#1:713,2\n166#1:715,6\n*E\n"})
public abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ViewGroup f2547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f2548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f2549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2551e;

    @SourceDebugExtension({"SMAP\nSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController$Operation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,710:1\n1855#2,2:711\n*S KotlinDebug\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController$Operation\n*L\n607#1:711,2\n*E\n"})
    public static class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public State f2552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public LifecycleImpact f2553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Fragment f2554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f2555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f2556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2558g;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "NONE", "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", CodeInputView.EMPTY_TEXT, "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Lkotlin/l;", "applyState", "(Landroid/view/View;)V", "Companion", "a", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion();

            /* JADX INFO: renamed from: androidx.fragment.app.SpecialEffectsController$Operation$State$a, reason: from kotlin metadata */
            public static final class Companion {
                @NotNull
                public static State a(@NotNull View view) {
                    kotlin.jvm.internal.i.f(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : b(view.getVisibility());
                }

                @JvmStatic
                @NotNull
                public static State b(int i10) {
                    if (i10 == 0) {
                        return State.VISIBLE;
                    }
                    if (i10 == 4) {
                        return State.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return State.GONE;
                    }
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Unknown visibility "));
                }
            }

            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f2559a;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f2559a = iArr;
                }
            }

            @JvmStatic
            @NotNull
            public static final State from(int i10) {
                INSTANCE.getClass();
                return Companion.b(i10);
            }

            public final void applyState(@NotNull View view) {
                kotlin.jvm.internal.i.f(view, "view");
                int i10 = b.f2559a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.I(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.I(2)) {
                        view.toString();
                    }
                    view.setVisibility(0);
                } else if (i10 == 3) {
                    if (FragmentManager.I(2)) {
                        view.toString();
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (FragmentManager.I(2)) {
                        view.toString();
                    }
                    view.setVisibility(4);
                }
            }
        }

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2560a;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2560a = iArr;
            }
        }

        public Operation(@NotNull State state, @NotNull LifecycleImpact lifecycleImpact, @NotNull Fragment fragment, @NotNull androidx.core.os.h hVar) {
            kotlin.jvm.internal.i.f(state, "finalState");
            kotlin.jvm.internal.i.f(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.i.f(fragment, "fragment");
            this.f2552a = state;
            this.f2553b = lifecycleImpact;
            this.f2554c = fragment;
            this.f2555d = new ArrayList();
            this.f2556e = new LinkedHashSet();
            hVar.b(new androidx.core.os.h.b() { // from class: androidx.fragment.app.a1
                public void a(com.braintreepayments.api.o0 o0Var, Exception exc) {
                    com.braintreepayments.api.q0 q0Var = (com.braintreepayments.api.q0) this;
                    kotlin.jvm.internal.i.f(q0Var, "$callback");
                    if (o0Var != null) {
                        q0Var.a(o0Var, (Exception) null);
                    } else {
                        q0Var.a((com.braintreepayments.api.o0) null, exc);
                    }
                }

                @Override // androidx.core.os.h.b
                public void onCancel() {
                    SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) this;
                    kotlin.jvm.internal.i.f(operation, "this$0");
                    operation.a();
                }
            });
        }

        public final void a() {
            if (this.f2557f) {
                return;
            }
            this.f2557f = true;
            LinkedHashSet linkedHashSet = this.f2556e;
            if (linkedHashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = kotlin.collections.y.l0(linkedHashSet).iterator();
            while (it.hasNext()) {
                ((androidx.core.os.h) it.next()).a();
            }
        }

        @CallSuper
        public void b() {
            if (this.f2558g) {
                return;
            }
            if (FragmentManager.I(2)) {
                toString();
            }
            this.f2558g = true;
            Iterator it = this.f2555d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(@NotNull State state, @NotNull LifecycleImpact lifecycleImpact) {
            kotlin.jvm.internal.i.f(state, "finalState");
            kotlin.jvm.internal.i.f(lifecycleImpact, "lifecycleImpact");
            int i10 = a.f2560a[lifecycleImpact.ordinal()];
            Fragment fragment = this.f2554c;
            if (i10 == 1) {
                if (this.f2552a == State.REMOVED) {
                    if (FragmentManager.I(2)) {
                        Objects.toString(fragment);
                        Objects.toString(this.f2553b);
                    }
                    this.f2552a = State.VISIBLE;
                    this.f2553b = LifecycleImpact.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.I(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.f2552a);
                    Objects.toString(this.f2553b);
                }
                this.f2552a = State.REMOVED;
                this.f2553b = LifecycleImpact.REMOVING;
                return;
            }
            if (i10 == 3 && this.f2552a != State.REMOVED) {
                if (FragmentManager.I(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.f2552a);
                    state.toString();
                }
                this.f2552a = state;
            }
        }

        public void d() {
        }

        @NotNull
        public final String toString() {
            StringBuilder sbA = androidx.appcompat.view.a.a("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbA.append(this.f2552a);
            sbA.append(" lifecycleImpact = ");
            sbA.append(this.f2553b);
            sbA.append(" fragment = ");
            sbA.append(this.f2554c);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public static final class a extends Operation {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final m0 f2561h;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Operation.State state, @NotNull Operation.LifecycleImpact lifecycleImpact, @NotNull m0 m0Var, @NotNull androidx.core.os.h hVar) {
            kotlin.jvm.internal.i.f(state, "finalState");
            kotlin.jvm.internal.i.f(lifecycleImpact, "lifecycleImpact");
            Fragment fragment = m0Var.f2631c;
            kotlin.jvm.internal.i.e(fragment, "fragmentStateManager.fragment");
            super(state, lifecycleImpact, fragment, hVar);
            this.f2561h = m0Var;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void b() {
            super.b();
            this.f2561h.i();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void d() {
            Operation.LifecycleImpact lifecycleImpact = this.f2553b;
            Operation.LifecycleImpact lifecycleImpact2 = Operation.LifecycleImpact.ADDING;
            m0 m0Var = this.f2561h;
            if (lifecycleImpact != lifecycleImpact2) {
                if (lifecycleImpact == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragment = m0Var.f2631c;
                    kotlin.jvm.internal.i.e(fragment, "fragmentStateManager.fragment");
                    View viewRequireView = fragment.requireView();
                    kotlin.jvm.internal.i.e(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.I(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragment.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragment2 = m0Var.f2631c;
            kotlin.jvm.internal.i.e(fragment2, "fragmentStateManager.fragment");
            View viewFindFocus = fragment2.mView.findFocus();
            if (viewFindFocus != null) {
                fragment2.setFocusedView(viewFindFocus);
                if (FragmentManager.I(2)) {
                    viewFindFocus.toString();
                    fragment2.toString();
                }
            }
            View viewRequireView2 = this.f2554c.requireView();
            kotlin.jvm.internal.i.e(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                m0Var.a();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2562a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f2562a = iArr;
        }
    }

    public SpecialEffectsController(@NotNull ViewGroup viewGroup) {
        kotlin.jvm.internal.i.f(viewGroup, "container");
        this.f2547a = viewGroup;
        this.f2548b = new ArrayList();
        this.f2549c = new ArrayList();
    }

    @JvmStatic
    @NotNull
    public static final SpecialEffectsController f(@NotNull ViewGroup viewGroup, @NotNull FragmentManager fragmentManager) {
        kotlin.jvm.internal.i.f(viewGroup, "container");
        kotlin.jvm.internal.i.f(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.i.e(fragmentManager.H(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = viewGroup.getTag(2131366478);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        j jVar = new j(viewGroup);
        viewGroup.setTag(2131366478, jVar);
        return jVar;
    }

    public final void a(Operation.State state, Operation.LifecycleImpact lifecycleImpact, m0 m0Var) {
        synchronized (this.f2548b) {
            androidx.core.os.h hVar = new androidx.core.os.h();
            Fragment fragment = m0Var.f2631c;
            kotlin.jvm.internal.i.e(fragment, "fragmentStateManager.fragment");
            Operation operationD = d(fragment);
            if (operationD != null) {
                operationD.c(state, lifecycleImpact);
                return;
            }
            final a aVar = new a(state, lifecycleImpact, m0Var, hVar);
            this.f2548b.add(aVar);
            aVar.f2555d.add(new Runnable() { // from class: androidx.fragment.app.y0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController specialEffectsController = this.f2724a;
                    kotlin.jvm.internal.i.f(specialEffectsController, "this$0");
                    SpecialEffectsController.a aVar2 = aVar;
                    if (specialEffectsController.f2548b.contains(aVar2)) {
                        SpecialEffectsController.Operation.State state2 = aVar2.f2552a;
                        View view = aVar2.f2554c.mView;
                        kotlin.jvm.internal.i.e(view, "operation.fragment.mView");
                        state2.applyState(view);
                    }
                }
            });
            final int i10 = 0;
            aVar.f2555d.add(new Runnable() { // from class: androidx.fragment.app.z0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            SpecialEffectsController specialEffectsController = (SpecialEffectsController) this;
                            kotlin.jvm.internal.i.f(specialEffectsController, "this$0");
                            SpecialEffectsController.a aVar2 = (SpecialEffectsController.a) aVar;
                            specialEffectsController.f2548b.remove(aVar2);
                            specialEffectsController.f2549c.remove(aVar2);
                            break;
                        case 1:
                            InitDaiTask.b.a((InitDaiTask) this, (Application) aVar);
                            break;
                        case 2:
                            RemoteAddCartOverlayDataSource.d((AddCartOverlayRequestUseCase.trigger.1) this, (GdmServerStatusException) aVar);
                            break;
                        default:
                            rq.e.b.c((rq.e.b) this, (dr.g) aVar);
                            break;
                    }
                }
            });
            kotlin.l lVar = kotlin.l.a;
        }
    }

    public abstract void b(@NotNull ArrayList arrayList, boolean z10);

    public final void c() {
        if (this.f2551e) {
            return;
        }
        ViewGroup viewGroup = this.f2547a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (!ViewCompat.g.b(viewGroup)) {
            e();
            this.f2550d = false;
            return;
        }
        synchronized (this.f2548b) {
            try {
                if (!this.f2548b.isEmpty()) {
                    ArrayList<Operation> arrayListJ0 = kotlin.collections.y.j0(this.f2549c);
                    this.f2549c.clear();
                    for (Operation operation : arrayListJ0) {
                        if (FragmentManager.I(2)) {
                            Objects.toString(operation);
                        }
                        operation.a();
                        if (!operation.f2558g) {
                            this.f2549c.add(operation);
                        }
                    }
                    h();
                    ArrayList arrayListJ1 = kotlin.collections.y.j0(this.f2548b);
                    this.f2548b.clear();
                    this.f2549c.addAll(arrayListJ1);
                    Iterator it = arrayListJ1.iterator();
                    while (it.hasNext()) {
                        ((Operation) it.next()).d();
                    }
                    b(arrayListJ1, this.f2550d);
                    this.f2550d = false;
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Operation d(Fragment fragment) {
        Object next;
        Iterator it = this.f2548b.iterator();
        while (it.hasNext()) {
            next = it.next();
            Operation operation = (Operation) next;
            if (kotlin.jvm.internal.i.a(operation.f2554c, fragment) && !operation.f2557f) {
                return (Operation) next;
            }
        }
        next = null;
        return (Operation) next;
    }

    public final void e() {
        ViewGroup viewGroup = this.f2547a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        boolean zB = ViewCompat.g.b(viewGroup);
        synchronized (this.f2548b) {
            try {
                h();
                Iterator it = this.f2548b.iterator();
                while (it.hasNext()) {
                    ((Operation) it.next()).d();
                }
                for (Operation operation : kotlin.collections.y.j0(this.f2549c)) {
                    if (FragmentManager.I(2)) {
                        if (!zB) {
                            Objects.toString(this.f2547a);
                        }
                        Objects.toString(operation);
                    }
                    operation.a();
                }
                for (Operation operation2 : kotlin.collections.y.j0(this.f2548b)) {
                    if (FragmentManager.I(2)) {
                        if (!zB) {
                            Objects.toString(this.f2547a);
                        }
                        Objects.toString(operation2);
                    }
                    operation2.a();
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        Object objPrevious;
        synchronized (this.f2548b) {
            try {
                h();
                ArrayList arrayList = this.f2548b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.Companion companion = Operation.State.INSTANCE;
                    View view = operation.f2554c.mView;
                    kotlin.jvm.internal.i.e(view, "operation.fragment.mView");
                    companion.getClass();
                    Operation.State stateA = Operation.State.Companion.a(view);
                    Operation.State state = operation.f2552a;
                    Operation.State state2 = Operation.State.VISIBLE;
                    if (state == state2 && stateA != state2) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragment = operation2 != null ? operation2.f2554c : null;
                this.f2551e = fragment != null ? fragment.isPostponed() : false;
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h() {
        for (Operation operation : this.f2548b) {
            if (operation.f2553b == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.f2554c.requireView();
                kotlin.jvm.internal.i.e(viewRequireView, "fragment.requireView()");
                Operation.State.Companion companion = Operation.State.INSTANCE;
                int visibility = viewRequireView.getVisibility();
                companion.getClass();
                operation.c(Operation.State.Companion.b(visibility), Operation.LifecycleImpact.NONE);
            }
        }
    }
}
