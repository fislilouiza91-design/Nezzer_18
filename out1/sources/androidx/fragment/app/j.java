package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,877:1\n288#2,2:878\n533#2,6:880\n819#2:886\n847#2,2:887\n766#2:889\n857#2,2:890\n1789#2,3:892\n819#2:895\n847#2,2:896\n1855#2,2:898\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n*L\n47#1:878,2\n53#1:880,6\n312#1:886\n312#1:887,2\n315#1:889\n315#1:890,2\n317#1:892,3\n629#1:895\n629#1:896,2\n632#1:898,2\n*E\n"})
public final class j extends SpecialEffectsController {

    public static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public u.a f2599e;

        public a(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.h hVar, boolean z10) {
            super(operation, hVar);
            this.f2597c = z10;
        }

        /* JADX WARN: Code duplicated, block: B:74:0x0107 A[Catch: RuntimeException -> 0x010d, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x010d, blocks: (B:72:0x0101, B:74:0x0107), top: B:85:0x0101 }] */
        @Nullable
        public final u.a c(@NotNull Context context) {
            int enterAnim;
            u.a aVar;
            Animator animatorLoadAnimator;
            int iA;
            if (this.f2598d) {
                return this.f2599e;
            }
            SpecialEffectsController.Operation operation = this.f2600a;
            boolean z10 = operation.f2552a == SpecialEffectsController.Operation.State.VISIBLE;
            Fragment fragment = operation.f2554c;
            int nextTransition = fragment.getNextTransition();
            if (this.f2597c) {
                enterAnim = z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
            } else {
                enterAnim = z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
            }
            fragment.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = fragment.mContainer;
            u.a aVar2 = null;
            if (viewGroup != null && viewGroup.getTag(2131368515) != null) {
                fragment.mContainer.setTag(2131368515, null);
            }
            ViewGroup viewGroup2 = fragment.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, enterAnim);
                if (animationOnCreateAnimation != null) {
                    aVar2 = new u.a(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, enterAnim);
                    if (animatorOnCreateAnimator != null) {
                        aVar2 = new u.a(animatorOnCreateAnimator);
                    } else {
                        if (enterAnim == 0 && nextTransition != 0) {
                            if (nextTransition == 4097) {
                                enterAnim = z10 ? 2130837515 : 2130837516;
                            } else if (nextTransition != 8194) {
                                if (nextTransition == 8197) {
                                    iA = z10 ? u.a(R.attr.activityCloseEnterAnimation, context) : u.a(R.attr.activityCloseExitAnimation, context);
                                } else if (nextTransition == 4099) {
                                    enterAnim = z10 ? 2130837513 : 2130837514;
                                } else if (nextTransition != 4100) {
                                    enterAnim = -1;
                                } else {
                                    iA = z10 ? u.a(R.attr.activityOpenEnterAnimation, context) : u.a(R.attr.activityOpenExitAnimation, context);
                                }
                                enterAnim = iA;
                            } else {
                                enterAnim = z10 ? 2130837511 : 2130837512;
                            }
                        }
                        if (enterAnim != 0) {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                            if (zEquals) {
                                try {
                                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation != null) {
                                        aVar = new u.a(animationLoadAnimation);
                                        aVar2 = aVar;
                                    }
                                } catch (Resources.NotFoundException e10) {
                                    throw e10;
                                } catch (RuntimeException unused) {
                                    try {
                                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                        if (animatorLoadAnimator != null) {
                                            aVar = new u.a(animatorLoadAnimator);
                                            aVar2 = aVar;
                                        }
                                    } catch (RuntimeException e11) {
                                        if (zEquals) {
                                            throw e11;
                                        }
                                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                        if (animationLoadAnimation2 != null) {
                                            aVar2 = new u.a(animationLoadAnimation2);
                                        }
                                    }
                                }
                            } else {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                if (animatorLoadAnimator != null) {
                                    aVar = new u.a(animatorLoadAnimator);
                                    aVar2 = aVar;
                                }
                            }
                        }
                    }
                }
            }
            this.f2599e = aVar2;
            this.f2598d = true;
            return aVar2;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final SpecialEffectsController.Operation f2600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final androidx.core.os.h f2601b;

        public b(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.h hVar) {
            this.f2600a = operation;
            this.f2601b = hVar;
        }

        public final void a() {
            SpecialEffectsController.Operation operation = this.f2600a;
            androidx.core.os.h hVar = this.f2601b;
            LinkedHashSet linkedHashSet = operation.f2556e;
            if (linkedHashSet.remove(hVar) && linkedHashSet.isEmpty()) {
                operation.b();
            }
        }

        public final boolean b() {
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
            SpecialEffectsController.Operation operation = this.f2600a;
            View view = operation.f2554c.mView;
            kotlin.jvm.internal.i.e(view, "operation.fragment.mView");
            companion.getClass();
            SpecialEffectsController.Operation.State stateA = SpecialEffectsController.Operation.State.Companion.a(view);
            SpecialEffectsController.Operation.State state = operation.f2552a;
            if (stateA == state) {
                return true;
            }
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateA == state2 || state == state2) ? false : true;
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f2602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Object f2604e;

        public c(@NotNull SpecialEffectsController.Operation operation, @NotNull androidx.core.os.h hVar, boolean z10, boolean z11) {
            super(operation, hVar);
            SpecialEffectsController.Operation.State state = operation.f2552a;
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            Fragment fragment = operation.f2554c;
            this.f2602c = state == state2 ? z10 ? fragment.getReenterTransition() : fragment.getEnterTransition() : z10 ? fragment.getReturnTransition() : fragment.getExitTransition();
            this.f2603d = operation.f2552a == state2 ? z10 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
            this.f2604e = z11 ? z10 ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
        }

        @Nullable
        public final v0 c() {
            Object obj = this.f2602c;
            v0 v0VarD = d(obj);
            Object obj2 = this.f2604e;
            v0 v0VarD2 = d(obj2);
            if (v0VarD == null || v0VarD2 == null || v0VarD == v0VarD2) {
                return v0VarD == null ? v0VarD2 : v0VarD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f2600a.f2554c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
        }

        public final v0 d(Object obj) {
            if (obj == null) {
                return null;
            }
            r0 r0Var = q0.f2680a;
            if (r0Var != null && (obj instanceof Transition)) {
                return r0Var;
            }
            v0 v0Var = q0.f2681b;
            if (v0Var != null && v0Var.e(obj)) {
                return v0Var;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f2600a.f2554c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public static void i(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (androidx.core.view.v0.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                i(childAt, arrayList);
            }
        }
    }

    public static void j(androidx.collection.a aVar, View view) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        String strK = ViewCompat.i.k(view);
        if (strK != null) {
            aVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    j(aVar, childAt);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:192:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:194:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:197:0x05be  */
    /* JADX WARN: Code duplicated, block: B:199:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:261:0x076c  */
    /* JADX WARN: Code duplicated, block: B:265:0x077e  */
    /* JADX WARN: Code duplicated, block: B:268:0x078b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0793  */
    /* JADX WARN: Code duplicated, block: B:275:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:280:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:281:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:283:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:286:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:291:0x0801  */
    /* JADX WARN: Code duplicated, block: B:295:0x0813  */
    /* JADX WARN: Code duplicated, block: B:300:0x0822  */
    /* JADX WARN: Code duplicated, block: B:304:0x0836  */
    /* JADX WARN: Code duplicated, block: B:306:0x083a  */
    /* JADX WARN: Code duplicated, block: B:308:0x0840  */
    /* JADX WARN: Code duplicated, block: B:309:0x0847  */
    /* JADX WARN: Code duplicated, block: B:311:0x0860  */
    /* JADX WARN: Code duplicated, block: B:320:0x0884 A[LOOP:10: B:318:0x087e->B:320:0x0884, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:323:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:357:0x07b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0779 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0787 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x078f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x07a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x081a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x080d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0829 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x081c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0874 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x086e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.SpecialEffectsController
    public final void b(@NotNull ArrayList arrayList, final boolean z10) {
        String str;
        Object next;
        Object objPrevious;
        ArrayList<a> arrayList2;
        LinkedHashMap linkedHashMap;
        ArrayList<SpecialEffectsController.Operation> arrayList3;
        ArrayList arrayList4;
        Map map;
        int i10;
        int i11;
        Object obj;
        ArrayList<View> arrayList5;
        View view;
        ArrayList arrayList6;
        View view2;
        androidx.collection.a aVar;
        View view3;
        ArrayList<View> arrayList7;
        LinkedHashMap linkedHashMap2;
        String str2;
        ArrayList arrayList8;
        Rect rect;
        ArrayList<String> arrayList9;
        View view4;
        int i12;
        boolean zContainsValue;
        Context context;
        ArrayList<a> arrayList10;
        boolean z11;
        boolean z12;
        final SpecialEffectsController.Operation operation;
        Fragment fragment;
        final View view5;
        u.a aVarC;
        Animation animation;
        u.a aVarC2;
        final Animator animator;
        final SpecialEffectsController.Operation operation2;
        boolean zA;
        Fragment fragment2;
        boolean z13;
        Iterator it = arrayList.iterator();
        while (true) {
            str = "operation.fragment.mView";
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) next;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
            View view6 = operation3.f2554c.mView;
            kotlin.jvm.internal.i.e(view6, "operation.fragment.mView");
            companion.getClass();
            SpecialEffectsController.Operation.State stateA = SpecialEffectsController.Operation.State.Companion.a(view6);
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA == state && operation3.f2552a != state) {
                break;
            }
        }
        final SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) objPrevious;
            SpecialEffectsController.Operation.State.Companion companion2 = SpecialEffectsController.Operation.State.INSTANCE;
            View view7 = operation5.f2554c.mView;
            kotlin.jvm.internal.i.e(view7, "operation.fragment.mView");
            companion2.getClass();
            SpecialEffectsController.Operation.State stateA2 = SpecialEffectsController.Operation.State.Companion.a(view7);
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateA2 != state2 && operation5.f2552a == state2) {
                break;
            }
        }
        final SpecialEffectsController.Operation operation6 = (SpecialEffectsController.Operation) objPrevious;
        if (FragmentManager.I(2)) {
            Objects.toString(operation4);
            Objects.toString(operation6);
        }
        ArrayList arrayList11 = new ArrayList();
        ArrayList<c> arrayList12 = new ArrayList();
        final ArrayList arrayListJ0 = kotlin.collections.y.j0(arrayList);
        Fragment fragment3 = ((SpecialEffectsController.Operation) kotlin.collections.y.P(arrayList)).f2554c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Fragment.j jVar = ((SpecialEffectsController.Operation) it2.next()).f2554c.mAnimationInfo;
            Fragment.j jVar2 = fragment3.mAnimationInfo;
            jVar.f2447b = jVar2.f2447b;
            jVar.f2448c = jVar2.f2448c;
            jVar.f2449d = jVar2.f2449d;
            jVar.f2450e = jVar2.f2450e;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            final SpecialEffectsController.Operation operation7 = (SpecialEffectsController.Operation) it3.next();
            androidx.core.os.h hVar = new androidx.core.os.h();
            operation7.d();
            LinkedHashSet linkedHashSet = operation7.f2556e;
            linkedHashSet.add(hVar);
            arrayList11.add(new a(operation7, hVar, z10));
            androidx.core.os.h hVar2 = new androidx.core.os.h();
            operation7.d();
            linkedHashSet.add(hVar2);
            arrayList12.add(new c(operation7, hVar2, z10, !z10 ? operation7 != operation6 : operation7 != operation4));
            operation7.f2555d.add(new Runnable() { // from class: androidx.fragment.app.c
                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList13 = arrayListJ0;
                    SpecialEffectsController.Operation operation8 = operation7;
                    kotlin.jvm.internal.i.f(this, "this$0");
                    if (arrayList13.contains(operation8)) {
                        arrayList13.remove(operation8);
                        View view8 = operation8.f2554c.mView;
                        SpecialEffectsController.Operation.State state3 = operation8.f2552a;
                        kotlin.jvm.internal.i.e(view8, "view");
                        state3.applyState(view8);
                    }
                }
            });
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList13 = new ArrayList();
        for (Object obj2 : arrayList12) {
            if (!((c) obj2).b()) {
                arrayList13.add(obj2);
            }
        }
        ArrayList<c> arrayList14 = new ArrayList();
        for (Object obj3 : arrayList13) {
            if (((c) obj3).c() != null) {
                arrayList14.add(obj3);
            }
        }
        v0 v0Var = null;
        for (c cVar : arrayList14) {
            v0 v0VarC = cVar.c();
            if (v0Var != null && v0VarC != v0Var) {
                StringBuilder sb2 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb2.append(cVar.f2600a.f2554c);
                sb2.append(" returned Transition ");
                throw new IllegalArgumentException(androidx.core.util.c.a(sb2, " which uses a different Transition type than other Fragments.", cVar.f2602c).toString());
            }
            v0Var = v0VarC;
        }
        ViewGroup viewGroup = this.f2547a;
        if (v0Var == null) {
            for (c cVar2 : arrayList12) {
                linkedHashMap3.put(cVar2.f2600a, Boolean.FALSE);
                cVar2.a();
            }
            arrayList2 = arrayList11;
            linkedHashMap = linkedHashMap3;
            arrayList3 = arrayListJ0;
        } else {
            View view8 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList15 = new ArrayList<>();
            ArrayList<View> arrayList16 = new ArrayList<>();
            androidx.collection.a aVar2 = new androidx.collection.a();
            Iterator it4 = arrayList12.iterator();
            arrayList2 = arrayList11;
            View view9 = null;
            Object obj4 = null;
            boolean z14 = false;
            while (it4.hasNext()) {
                arrayList12 = arrayList12;
                Object obj5 = ((c) it4.next()).f2604e;
                if (obj5 == null || operation4 == null || operation6 == null) {
                    aVar = aVar2;
                    view3 = view8;
                    arrayList7 = arrayList16;
                    linkedHashMap2 = linkedHashMap3;
                    str2 = str;
                    arrayList8 = arrayListJ0;
                    rect = rect2;
                    view9 = view9;
                    v0Var = v0Var;
                    arrayListJ0 = arrayList8;
                    str = str2;
                    rect2 = rect;
                    linkedHashMap3 = linkedHashMap2;
                    arrayList16 = arrayList7;
                    view8 = view3;
                    aVar2 = aVar;
                } else {
                    Object objR = v0Var.r(v0Var.f(obj5));
                    Fragment fragment4 = operation6.f2554c;
                    View view10 = view9;
                    ArrayList<String> sharedElementSourceNames = fragment4.getSharedElementSourceNames();
                    arrayList8 = arrayListJ0;
                    kotlin.jvm.internal.i.e(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    Fragment fragment5 = operation4.f2554c;
                    str2 = str;
                    ArrayList<String> sharedElementSourceNames2 = fragment5.getSharedElementSourceNames();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    kotlin.jvm.internal.i.e(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = fragment5.getSharedElementTargetNames();
                    View view11 = view8;
                    kotlin.jvm.internal.i.e(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames.size();
                    Rect rect3 = rect2;
                    int i13 = 0;
                    while (i13 < size) {
                        int i14 = size;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i13));
                        ArrayList<String> arrayList17 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i13));
                        }
                        i13++;
                        size = i14;
                        sharedElementTargetNames = arrayList17;
                    }
                    ArrayList<String> sharedElementTargetNames2 = fragment4.getSharedElementTargetNames();
                    kotlin.jvm.internal.i.e(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? new Pair(fragment5.getExitTransitionCallback(), fragment4.getEnterTransitionCallback()) : new Pair(fragment5.getEnterTransitionCallback(), fragment4.getExitTransitionCallback());
                    androidx.core.app.f0 f0Var = (androidx.core.app.f0) pair.component1();
                    androidx.core.app.f0 f0Var2 = (androidx.core.app.f0) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        aVar2.put(sharedElementSourceNames.get(i15), sharedElementTargetNames2.get(i15));
                        i15++;
                        f0Var2 = f0Var2;
                    }
                    androidx.core.app.f0 f0Var3 = f0Var2;
                    if (FragmentManager.I(2)) {
                        for (String str3 : sharedElementTargetNames2) {
                        }
                        for (String str4 : sharedElementSourceNames) {
                        }
                    }
                    androidx.collection.a aVar3 = new androidx.collection.a();
                    View view12 = fragment5.mView;
                    kotlin.jvm.internal.i.e(view12, "firstOut.fragment.mView");
                    j(aVar3, view12);
                    aVar3.retainAll(sharedElementSourceNames);
                    if (f0Var != null) {
                        if (FragmentManager.I(2)) {
                            operation4.toString();
                        }
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i16 = size3 - 1;
                                String str5 = sharedElementSourceNames.get(size3);
                                View view13 = (View) aVar3.get(str5);
                                if (view13 == null) {
                                    aVar2.remove(str5);
                                    i12 = i16;
                                } else {
                                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                                    i12 = i16;
                                    if (!kotlin.jvm.internal.i.a(str5, ViewCompat.i.k(view13))) {
                                        aVar2.put(ViewCompat.i.k(view13), (String) aVar2.remove(str5));
                                    }
                                }
                                if (i12 < 0) {
                                    break;
                                } else {
                                    size3 = i12;
                                }
                            }
                        }
                    } else {
                        aVar2.retainAll(aVar3.keySet());
                    }
                    final androidx.collection.a aVar4 = new androidx.collection.a();
                    View view14 = fragment4.mView;
                    ArrayList<View> arrayList18 = arrayList16;
                    kotlin.jvm.internal.i.e(view14, "lastIn.fragment.mView");
                    j(aVar4, view14);
                    aVar4.retainAll(sharedElementTargetNames2);
                    aVar4.retainAll(aVar2.values());
                    if (f0Var3 != null) {
                        if (FragmentManager.I(2)) {
                            operation6.toString();
                        }
                        int size4 = sharedElementTargetNames2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i17 = size4 - 1;
                                String str6 = sharedElementTargetNames2.get(size4);
                                View view15 = (View) aVar4.get(str6);
                                if (view15 == null) {
                                    kotlin.jvm.internal.i.e(str6, WVPluginManager.KEY_NAME);
                                    String strB = q0.b(aVar2, str6);
                                    if (strB != null) {
                                        aVar2.remove(strB);
                                    }
                                    arrayList9 = sharedElementTargetNames2;
                                } else {
                                    WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                                    arrayList9 = sharedElementTargetNames2;
                                    if (!kotlin.jvm.internal.i.a(str6, ViewCompat.i.k(view15))) {
                                        kotlin.jvm.internal.i.e(str6, WVPluginManager.KEY_NAME);
                                        String strB2 = q0.b(aVar2, str6);
                                        if (strB2 != null) {
                                            aVar2.put(strB2, ViewCompat.i.k(view15));
                                        }
                                    }
                                }
                                if (i17 < 0) {
                                    break;
                                }
                                size4 = i17;
                                sharedElementTargetNames2 = arrayList9;
                            }
                        } else {
                            arrayList9 = sharedElementTargetNames2;
                        }
                    } else {
                        arrayList9 = sharedElementTargetNames2;
                        r0 r0Var = q0.f2680a;
                        for (int size5 = aVar2.size() - 1; -1 < size5; size5--) {
                            if (!aVar4.containsKey((String) aVar2.valueAt(size5))) {
                                aVar2.removeAt(size5);
                            }
                        }
                    }
                    final Set setKeySet = aVar2.keySet();
                    kotlin.jvm.internal.i.e(setKeySet, "sharedElementNameMapping.keys");
                    Set setEntrySet = aVar3.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet, "entries");
                    aVar = aVar2;
                    kotlin.collections.v.s(setEntrySet, new kv1.l<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @NotNull
                        public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
                            kotlin.jvm.internal.i.f(entry, "entry");
                            Collection<String> collection = setKeySet;
                            View value = entry.getValue();
                            WeakHashMap<View, d1> weakHashMap3 = ViewCompat.f1889a;
                            return Boolean.valueOf(kotlin.collections.y.A(collection, ViewCompat.i.k(value)));
                        }
                    }, false);
                    final Collection collectionValues = aVar.values();
                    kotlin.jvm.internal.i.e(collectionValues, "sharedElementNameMapping.values");
                    Set setEntrySet2 = aVar4.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet2, "entries");
                    kotlin.collections.v.s(setEntrySet2, new kv1.l<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @NotNull
                        public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
                            kotlin.jvm.internal.i.f(entry, "entry");
                            Collection<String> collection = collectionValues;
                            View value = entry.getValue();
                            WeakHashMap<View, d1> weakHashMap3 = ViewCompat.f1889a;
                            return Boolean.valueOf(kotlin.collections.y.A(collection, ViewCompat.i.k(value)));
                        }
                    }, false);
                    if (aVar.isEmpty()) {
                        arrayList15.clear();
                        arrayList18.clear();
                        view9 = view10;
                        arrayList16 = arrayList18;
                        arrayListJ0 = arrayList8;
                        str = str2;
                        linkedHashMap3 = linkedHashMap4;
                        view8 = view11;
                        rect2 = rect3;
                        aVar2 = aVar;
                        obj4 = null;
                    } else {
                        q0.a(fragment4, fragment5, z10, aVar3);
                        androidx.core.view.j0.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                androidx.collection.a aVar5 = aVar4;
                                SpecialEffectsController.Operation operation8 = operation6;
                                SpecialEffectsController.Operation operation9 = operation4;
                                q0.a(operation8.f2554c, operation9.f2554c, z10, aVar5);
                            }
                        });
                        arrayList15.addAll(aVar3.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            view9 = view10;
                        } else {
                            view9 = (View) aVar3.get(sharedElementSourceNames.get(0));
                            v0Var.m(view9, objR);
                        }
                        arrayList7 = arrayList18;
                        arrayList7.addAll(aVar4.values());
                        if (arrayList9.isEmpty() || (view4 = (View) aVar4.get(arrayList9.get(0))) == null) {
                            rect = rect3;
                        } else {
                            rect = rect3;
                            androidx.core.view.j0.a(viewGroup, new g(v0Var, view4, rect));
                            z14 = true;
                        }
                        view3 = view11;
                        v0Var.p(objR, view3, arrayList15);
                        v0 v0Var2 = v0Var;
                        v0Var2.l(objR, null, null, objR, arrayList7);
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap2.put(operation4, bool);
                        linkedHashMap2.put(operation6, bool);
                        v0Var = v0Var2;
                        obj4 = objR;
                        arrayListJ0 = arrayList8;
                        str = str2;
                        rect2 = rect;
                        linkedHashMap3 = linkedHashMap2;
                        arrayList16 = arrayList7;
                        view8 = view3;
                        aVar2 = aVar;
                    }
                }
            }
            View view16 = view9;
            Map map2 = aVar2;
            View view17 = view8;
            ArrayList<View> arrayList19 = arrayList16;
            linkedHashMap = linkedHashMap3;
            String str7 = str;
            ArrayList arrayList20 = arrayList12;
            ArrayList arrayList21 = arrayListJ0;
            Rect rect4 = rect2;
            v0 v0Var3 = v0Var;
            ArrayList arrayList22 = new ArrayList();
            Iterator it5 = arrayList20.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (it5.hasNext()) {
                c cVar3 = (c) it5.next();
                boolean zB = cVar3.b();
                it5 = it5;
                SpecialEffectsController.Operation operation8 = cVar3.f2600a;
                if (zB) {
                    linkedHashMap.put(operation8, Boolean.FALSE);
                    cVar3.a();
                } else {
                    Object objF = v0Var3.f(cVar3.f2602c);
                    boolean z15 = obj4 != null && (operation8 == operation4 || operation8 == operation6);
                    if (objF != null) {
                        ArrayList<View> arrayList23 = arrayList15;
                        ArrayList<View> arrayList24 = new ArrayList<>();
                        ArrayList<View> arrayList25 = arrayList19;
                        Fragment fragment6 = operation8.f2554c;
                        SpecialEffectsController.Operation operation9 = operation6;
                        View view18 = fragment6.mView;
                        Object obj6 = obj4;
                        str7 = str7;
                        kotlin.jvm.internal.i.e(view18, str7);
                        i(view18, arrayList24);
                        if (z15) {
                            if (operation8 == operation4) {
                                arrayList24.removeAll(kotlin.collections.y.m0(arrayList23));
                            } else {
                                arrayList24.removeAll(kotlin.collections.y.m0(arrayList25));
                            }
                        }
                        if (arrayList24.isEmpty()) {
                            v0Var3.a(view17, objF);
                            view = view17;
                            obj = objF;
                            arrayList5 = arrayList24;
                        } else {
                            v0Var3.b(objF, arrayList24);
                            v0Var3.l(objF, objF, arrayList24, null, null);
                            obj = objF;
                            arrayList5 = arrayList24;
                            view = view17;
                            if (operation8.f2552a == SpecialEffectsController.Operation.State.GONE) {
                                arrayList6 = arrayList21;
                                arrayList6.remove(operation8);
                                ArrayList<View> arrayList26 = new ArrayList<>(arrayList5);
                                str7 = str7;
                                arrayList26.remove(fragment6.mView);
                                v0Var3.k(obj, fragment6.mView, arrayList26);
                                androidx.core.view.j0.a(viewGroup, new h(arrayList5, 0));
                            }
                            if (operation8.f2552a == SpecialEffectsController.Operation.State.VISIBLE) {
                                arrayList22.addAll(arrayList5);
                                if (z14) {
                                    v0Var3.n(obj, rect4);
                                }
                                view2 = view16;
                            } else {
                                view2 = view16;
                                v0Var3.m(view2, obj);
                            }
                            linkedHashMap.put(operation8, Boolean.TRUE);
                            if (cVar3.f2603d) {
                                objJ = v0Var3.j(objJ, obj);
                            } else {
                                objJ2 = v0Var3.j(objJ2, obj);
                            }
                            view16 = view2;
                            arrayList21 = arrayList6;
                            view17 = view;
                            arrayList15 = arrayList23;
                            arrayList19 = arrayList25;
                            operation6 = operation9;
                            obj4 = obj6;
                        }
                        arrayList6 = arrayList21;
                        if (operation8.f2552a == SpecialEffectsController.Operation.State.VISIBLE) {
                            arrayList22.addAll(arrayList5);
                            if (z14) {
                                v0Var3.n(obj, rect4);
                            }
                            view2 = view16;
                        } else {
                            view2 = view16;
                            v0Var3.m(view2, obj);
                        }
                        linkedHashMap.put(operation8, Boolean.TRUE);
                        if (cVar3.f2603d) {
                            objJ = v0Var3.j(objJ, obj);
                        } else {
                            objJ2 = v0Var3.j(objJ2, obj);
                        }
                        view16 = view2;
                        arrayList21 = arrayList6;
                        view17 = view;
                        arrayList15 = arrayList23;
                        arrayList19 = arrayList25;
                        operation6 = operation9;
                        obj4 = obj6;
                    } else if (!z15) {
                        linkedHashMap.put(operation8, Boolean.FALSE);
                        cVar3.a();
                    }
                }
            }
            ArrayList<View> arrayList27 = arrayList19;
            SpecialEffectsController.Operation operation10 = operation6;
            ArrayList<View> arrayList28 = arrayList15;
            arrayList3 = arrayList21;
            Object objI = v0Var3.i(objJ, objJ2, obj4);
            if (objI != null) {
                ArrayList<c> arrayList29 = new ArrayList();
                for (Object obj7 : arrayList20) {
                    if (!((c) obj7).b()) {
                        arrayList29.add(obj7);
                    }
                }
                for (c cVar4 : arrayList29) {
                    Object obj8 = cVar4.f2602c;
                    SpecialEffectsController.Operation operation11 = cVar4.f2600a;
                    SpecialEffectsController.Operation operation12 = operation10;
                    boolean z16 = obj4 != null && (operation11 == operation4 || operation11 == operation12);
                    if (obj8 != null || z16) {
                        WeakHashMap<View, d1> weakHashMap3 = ViewCompat.f1889a;
                        if (ViewCompat.g.c(viewGroup)) {
                            v0Var3.o(objI, new i(cVar4, operation11, 0));
                        } else {
                            if (FragmentManager.I(2)) {
                                Objects.toString(viewGroup);
                                Objects.toString(operation11);
                            }
                            cVar4.a();
                        }
                    }
                    operation10 = operation12;
                }
                operation6 = operation10;
                WeakHashMap<View, d1> weakHashMap4 = ViewCompat.f1889a;
                if (ViewCompat.g.c(viewGroup)) {
                    q0.c(4, arrayList22);
                    ArrayList arrayList30 = new ArrayList();
                    int size6 = arrayList27.size();
                    int i18 = 0;
                    while (i18 < size6) {
                        ArrayList<View> arrayList31 = arrayList27;
                        View view19 = arrayList31.get(i18);
                        WeakHashMap<View, d1> weakHashMap5 = ViewCompat.f1889a;
                        arrayList30.add(ViewCompat.i.k(view19));
                        ViewCompat.i.v(view19, null);
                        i18++;
                        arrayList27 = arrayList31;
                    }
                    ArrayList<View> arrayList32 = arrayList27;
                    if (FragmentManager.I(2)) {
                        for (View view20 : arrayList28) {
                            kotlin.jvm.internal.i.e(view20, "sharedElementFirstOutViews");
                            View view21 = view20;
                            view21.toString();
                            ViewCompat.i.k(view21);
                        }
                        for (View view22 : arrayList32) {
                            kotlin.jvm.internal.i.e(view22, "sharedElementLastInViews");
                            View view23 = view22;
                            view23.toString();
                            ViewCompat.i.k(view23);
                        }
                    }
                    v0Var3.c(viewGroup, objI);
                    int size7 = arrayList32.size();
                    ArrayList arrayList33 = new ArrayList();
                    int i19 = 0;
                    while (i19 < size7) {
                        ArrayList<View> arrayList34 = arrayList28;
                        View view24 = arrayList34.get(i19);
                        WeakHashMap<View, d1> weakHashMap6 = ViewCompat.f1889a;
                        String strK = ViewCompat.i.k(view24);
                        arrayList33.add(strK);
                        if (strK == null) {
                            i11 = size7;
                            arrayList4 = arrayList33;
                            i10 = i19;
                            map = map2;
                        } else {
                            arrayList4 = arrayList33;
                            ViewCompat.i.v(view24, null);
                            map = map2;
                            String str8 = (String) map.get(strK);
                            i10 = i19;
                            int i20 = 0;
                            while (true) {
                                i11 = size7;
                                if (i20 >= size7) {
                                    break;
                                }
                                if (str8.equals(arrayList30.get(i20))) {
                                    ViewCompat.i.v(arrayList32.get(i20), strK);
                                    break;
                                } else {
                                    i20++;
                                    size7 = i11;
                                }
                            }
                        }
                        i19 = i10 + 1;
                        arrayList28 = arrayList34;
                        map2 = map;
                        size7 = i11;
                        arrayList33 = arrayList4;
                    }
                    ArrayList<View> arrayList35 = arrayList28;
                    androidx.core.view.j0.a(viewGroup, new u0(size7, arrayList32, arrayList30, arrayList35, arrayList33));
                    q0.c(0, arrayList22);
                    v0Var3.q(obj4, arrayList35, arrayList32);
                }
                zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList10 = new ArrayList();
                z11 = false;
                for (a aVar5 : arrayList2) {
                    if (aVar5.b()) {
                        aVar5.a();
                    } else {
                        kotlin.jvm.internal.i.e(context, "context");
                        aVarC2 = aVar5.c(context);
                        if (aVarC2 == null) {
                            aVar5.a();
                        } else {
                            animator = aVarC2.f2700b;
                            if (animator == null) {
                                arrayList10.add(aVar5);
                            } else {
                                operation2 = aVar5.f2600a;
                                zA = kotlin.jvm.internal.i.a(linkedHashMap.get(operation2), Boolean.TRUE);
                                fragment2 = operation2.f2554c;
                                if (zA) {
                                    if (FragmentManager.I(2)) {
                                        Objects.toString(fragment2);
                                    }
                                    aVar5.a();
                                    z11 = z11;
                                } else {
                                    if (operation2.f2552a == SpecialEffectsController.Operation.State.GONE) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        arrayList3.remove(operation2);
                                    }
                                    View view25 = fragment2.mView;
                                    viewGroup.startViewTransition(view25);
                                    animator.addListener(new k(this, view25, z13, operation2, aVar5));
                                    animator.setTarget(view25);
                                    animator.start();
                                    if (FragmentManager.I(2)) {
                                        operation2.toString();
                                    }
                                    aVar5.f2601b.b(new androidx.core.os.h.b() { // from class: androidx.fragment.app.d
                                        @Override // androidx.core.os.h.b
                                        public final void onCancel() {
                                            SpecialEffectsController.Operation operation13 = operation2;
                                            kotlin.jvm.internal.i.f(operation13, "$operation");
                                            animator.end();
                                            if (FragmentManager.I(2)) {
                                                operation13.toString();
                                            }
                                        }
                                    });
                                    z11 = true;
                                }
                            }
                        }
                    }
                    z11 = z11;
                }
                z12 = z11;
                for (final a aVar6 : arrayList10) {
                    operation = aVar6.f2600a;
                    fragment = operation.f2554c;
                    if (zContainsValue) {
                        if (FragmentManager.I(2)) {
                            Objects.toString(fragment);
                        }
                        aVar6.a();
                    } else if (z12) {
                        if (FragmentManager.I(2)) {
                            Objects.toString(fragment);
                        }
                        aVar6.a();
                    } else {
                        view5 = fragment.mView;
                        kotlin.jvm.internal.i.e(context, "context");
                        aVarC = aVar6.c(context);
                        if (aVarC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animation = aVarC.f2699a;
                        if (animation != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (operation.f2552a != SpecialEffectsController.Operation.State.REMOVED) {
                            view5.startAnimation(animation);
                            aVar6.a();
                        } else {
                            viewGroup.startViewTransition(view5);
                            u.b bVar = new u.b(animation, viewGroup, view5);
                            bVar.setAnimationListener(new m(view5, aVar6, this, operation));
                            view5.startAnimation(bVar);
                            if (FragmentManager.I(2)) {
                                operation.toString();
                            }
                        }
                        aVar6.f2601b.b(new androidx.core.os.h.b() { // from class: androidx.fragment.app.e
                            @Override // androidx.core.os.h.b
                            public final void onCancel() {
                                j jVar3 = this;
                                kotlin.jvm.internal.i.f(jVar3, "this$0");
                                j.a aVar7 = aVar6;
                                kotlin.jvm.internal.i.f(aVar7, "$animationInfo");
                                SpecialEffectsController.Operation operation13 = operation;
                                kotlin.jvm.internal.i.f(operation13, "$operation");
                                View view26 = view5;
                                view26.clearAnimation();
                                jVar3.f2547a.endViewTransition(view26);
                                aVar7.a();
                                if (FragmentManager.I(2)) {
                                    operation13.toString();
                                }
                            }
                        });
                    }
                }
                for (SpecialEffectsController.Operation operation13 : arrayList3) {
                    View view26 = operation13.f2554c.mView;
                    SpecialEffectsController.Operation.State state3 = operation13.f2552a;
                    kotlin.jvm.internal.i.e(view26, "view");
                    state3.applyState(view26);
                }
                arrayList3.clear();
                if (FragmentManager.I(2)) {
                    Objects.toString(operation4);
                    Objects.toString(operation6);
                }
            }
            operation6 = operation10;
        }
        zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList10 = new ArrayList();
        z11 = false;
        while (r14.hasNext()) {
            if (aVar5.b()) {
                aVar5.a();
            } else {
                kotlin.jvm.internal.i.e(context, "context");
                aVarC2 = aVar5.c(context);
                if (aVarC2 == null) {
                    aVar5.a();
                } else {
                    animator = aVarC2.f2700b;
                    if (animator == null) {
                        arrayList10.add(aVar5);
                    } else {
                        operation2 = aVar5.f2600a;
                        zA = kotlin.jvm.internal.i.a(linkedHashMap.get(operation2), Boolean.TRUE);
                        fragment2 = operation2.f2554c;
                        if (zA) {
                            if (FragmentManager.I(2)) {
                                Objects.toString(fragment2);
                            }
                            aVar5.a();
                            z11 = z11;
                        } else {
                            if (operation2.f2552a == SpecialEffectsController.Operation.State.GONE) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                arrayList3.remove(operation2);
                            }
                            View view27 = fragment2.mView;
                            viewGroup.startViewTransition(view27);
                            animator.addListener(new k(this, view27, z13, operation2, aVar5));
                            animator.setTarget(view27);
                            animator.start();
                            if (FragmentManager.I(2)) {
                                operation2.toString();
                            }
                            aVar5.f2601b.b(new androidx.core.os.h.b() { // from class: androidx.fragment.app.d
                                @Override // androidx.core.os.h.b
                                public final void onCancel() {
                                    SpecialEffectsController.Operation operation14 = operation2;
                                    kotlin.jvm.internal.i.f(operation14, "$operation");
                                    animator.end();
                                    if (FragmentManager.I(2)) {
                                        operation14.toString();
                                    }
                                }
                            });
                            z11 = true;
                        }
                    }
                }
            }
            z11 = z11;
        }
        z12 = z11;
        while (r3.hasNext()) {
            operation = aVar6.f2600a;
            fragment = operation.f2554c;
            if (zContainsValue) {
                if (FragmentManager.I(2)) {
                    Objects.toString(fragment);
                }
                aVar6.a();
            } else if (z12) {
                if (FragmentManager.I(2)) {
                    Objects.toString(fragment);
                }
                aVar6.a();
            } else {
                view5 = fragment.mView;
                kotlin.jvm.internal.i.e(context, "context");
                aVarC = aVar6.c(context);
                if (aVarC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                animation = aVarC.f2699a;
                if (animation != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (operation.f2552a != SpecialEffectsController.Operation.State.REMOVED) {
                    view5.startAnimation(animation);
                    aVar6.a();
                } else {
                    viewGroup.startViewTransition(view5);
                    u.b bVar2 = new u.b(animation, viewGroup, view5);
                    bVar2.setAnimationListener(new m(view5, aVar6, this, operation));
                    view5.startAnimation(bVar2);
                    if (FragmentManager.I(2)) {
                        operation.toString();
                    }
                }
                aVar6.f2601b.b(new androidx.core.os.h.b() { // from class: androidx.fragment.app.e
                    @Override // androidx.core.os.h.b
                    public final void onCancel() {
                        j jVar3 = this;
                        kotlin.jvm.internal.i.f(jVar3, "this$0");
                        j.a aVar7 = aVar6;
                        kotlin.jvm.internal.i.f(aVar7, "$animationInfo");
                        SpecialEffectsController.Operation operation14 = operation;
                        kotlin.jvm.internal.i.f(operation14, "$operation");
                        View view28 = view5;
                        view28.clearAnimation();
                        jVar3.f2547a.endViewTransition(view28);
                        aVar7.a();
                        if (FragmentManager.I(2)) {
                            operation14.toString();
                        }
                    }
                });
            }
        }
        while (r1.hasNext()) {
            View view28 = operation13.f2554c.mView;
            SpecialEffectsController.Operation.State state4 = operation13.f2552a;
            kotlin.jvm.internal.i.e(view28, "view");
            state4.applyState(view28);
        }
        arrayList3.clear();
        if (FragmentManager.I(2)) {
            Objects.toString(operation4);
            Objects.toString(operation6);
        }
    }
}
