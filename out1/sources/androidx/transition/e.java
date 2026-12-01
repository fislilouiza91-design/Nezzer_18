package androidx.transition;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import s2.h;
import s2.k;
import s2.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AutoTransition f3538a = new AutoTransition();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>>> f3539b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f3540c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Transition f3541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ViewGroup f3542b;

        /* JADX INFO: renamed from: androidx.transition.e$a$a, reason: collision with other inner class name */
        public class C0031a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.collection.a f3543a;

            public C0031a(androidx.collection.a aVar) {
                this.f3543a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.Transition.d
            public final void d(@NonNull Transition transition) {
                ((ArrayList) this.f3543a.get(a.this.f3542b)).remove(transition);
                transition.z(this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x020f  */
        /* JADX WARN: Code duplicated, block: B:102:0x021b  */
        /* JADX WARN: Code duplicated, block: B:106:0x0231  */
        /* JADX WARN: Code duplicated, block: B:133:0x01d5 A[EDGE_INSN: B:133:0x01d5->B:89:0x01d5 BREAK  A[LOOP:1: B:19:0x0083->B:88:0x01cd], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004e  */
        /* JADX WARN: Code duplicated, block: B:166:0x01f7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0058 A[LOOP:0: B:15:0x0052->B:17:0x0058, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x008f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0092  */
        /* JADX WARN: Code duplicated, block: B:30:0x0099  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:61:0x0142  */
        /* JADX WARN: Code duplicated, block: B:63:0x014f  */
        /* JADX WARN: Code duplicated, block: B:76:0x0192  */
        /* JADX WARN: Code duplicated, block: B:78:0x019c  */
        /* JADX WARN: Code duplicated, block: B:92:0x01de  */
        /* JADX WARN: Code duplicated, block: B:94:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:99:0x0201  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            Transition transition;
            h hVar;
            h hVar2;
            androidx.collection.a aVar;
            androidx.collection.a aVar2;
            int i10;
            int[] iArr;
            int i11;
            int i12;
            androidx.collection.a<Animator, Transition.b> aVarQ;
            int i13;
            Animator animatorKeyAt;
            Transition.b bVar;
            View view;
            s2.g gVar;
            s2.g gVar2;
            int i14;
            int size;
            View view2;
            s2.g gVar3;
            androidx.collection.a<String, View> aVar3;
            int size2;
            int i15;
            View viewValueAt;
            View view3;
            SparseArray<View> sparseArray;
            int size3;
            int i16;
            View viewValueAt2;
            View view4;
            androidx.collection.e<View> eVar;
            int size4;
            int i17;
            View viewValueAt3;
            Iterator it;
            int i18 = 1;
            ViewGroup viewGroup = this.f3542b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList2 = e.f3540c;
            ViewGroup viewGroup2 = this.f3542b;
            if (!arrayList2.remove(viewGroup2)) {
                return true;
            }
            androidx.collection.a<ViewGroup, ArrayList<Transition>> aVarC = e.c();
            ArrayList<Transition> arrayList3 = aVarC.get(viewGroup2);
            if (arrayList3 != null) {
                arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
                transition = this.f3541a;
                arrayList3.add(transition);
                transition.a(new C0031a(aVarC));
                transition.i(viewGroup2, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Transition) it.next()).B(viewGroup2);
                    }
                }
                transition.f3494k = new ArrayList<>();
                transition.f3495l = new ArrayList<>();
                hVar = transition.f3490g;
                hVar2 = transition.f3491h;
                aVar = new androidx.collection.a(hVar.f15725a);
                aVar2 = new androidx.collection.a(hVar2.f15725a);
                i10 = 0;
                while (true) {
                    iArr = transition.f3493j;
                    if (i10 < iArr.length) {
                        break;
                    }
                    i14 = iArr[i10];
                    if (i14 != i18) {
                        for (size = aVar.size() - 1; size >= 0; size--) {
                            view2 = (View) aVar.keyAt(size);
                            if (view2 == null && transition.w(view2) && (gVar3 = (s2.g) aVar2.remove(view2)) != null && transition.w(gVar3.f15723b)) {
                                transition.f3494k.add((s2.g) aVar.removeAt(size));
                                transition.f3495l.add(gVar3);
                            }
                        }
                    } else if (i14 != 2) {
                        aVar3 = hVar.f15728d;
                        androidx.collection.a<String, View> aVar4 = hVar2.f15728d;
                        size2 = aVar3.size();
                        for (i15 = 0; i15 < size2; i15++) {
                            viewValueAt = aVar3.valueAt(i15);
                            if (viewValueAt == null && transition.w(viewValueAt) && (view3 = aVar4.get(aVar3.keyAt(i15))) != null && transition.w(view3)) {
                                s2.g gVar4 = (s2.g) aVar.get(viewValueAt);
                                s2.g gVar5 = (s2.g) aVar2.get(view3);
                                if (gVar4 != null && gVar5 != null) {
                                    transition.f3494k.add(gVar4);
                                    transition.f3495l.add(gVar5);
                                    aVar.remove(viewValueAt);
                                    aVar2.remove(view3);
                                }
                            }
                        }
                    } else if (i14 != 3) {
                        sparseArray = hVar.f15726b;
                        SparseArray<View> sparseArray2 = hVar2.f15726b;
                        size3 = sparseArray.size();
                        for (i16 = 0; i16 < size3; i16++) {
                            viewValueAt2 = sparseArray.valueAt(i16);
                            if (viewValueAt2 == null && transition.w(viewValueAt2) && (view4 = sparseArray2.get(sparseArray.keyAt(i16))) != null && transition.w(view4)) {
                                s2.g gVar6 = (s2.g) aVar.get(viewValueAt2);
                                s2.g gVar7 = (s2.g) aVar2.get(view4);
                                if (gVar6 != null && gVar7 != null) {
                                    transition.f3494k.add(gVar6);
                                    transition.f3495l.add(gVar7);
                                    aVar.remove(viewValueAt2);
                                    aVar2.remove(view4);
                                }
                            }
                        }
                    } else if (i14 == 4) {
                        eVar = hVar.f15727c;
                        androidx.collection.e<View> eVar2 = hVar2.f15727c;
                        size4 = eVar.size();
                        for (i17 = 0; i17 < size4; i17++) {
                            viewValueAt3 = eVar.valueAt(i17);
                            if (viewValueAt3 == null && transition.w(viewValueAt3)) {
                                View view5 = eVar2.get(eVar.keyAt(i17));
                                if (view5 != null && transition.w(view5)) {
                                    s2.g gVar8 = (s2.g) aVar.get(viewValueAt3);
                                    s2.g gVar9 = (s2.g) aVar2.get(view5);
                                    if (gVar8 != null && gVar9 != null) {
                                        transition.f3494k.add(gVar8);
                                        transition.f3495l.add(gVar9);
                                        aVar.remove(viewValueAt3);
                                        aVar2.remove(view5);
                                    }
                                }
                            }
                        }
                    }
                    i10++;
                    i18 = 1;
                }
                for (i11 = 0; i11 < aVar.size(); i11++) {
                    gVar2 = (s2.g) aVar.valueAt(i11);
                    if (transition.w(gVar2.f15723b)) {
                        transition.f3494k.add(gVar2);
                        transition.f3495l.add(null);
                    }
                }
                for (i12 = 0; i12 < aVar2.size(); i12++) {
                    gVar = (s2.g) aVar2.valueAt(i12);
                    if (transition.w(gVar.f15723b)) {
                        transition.f3495l.add(gVar);
                        transition.f3494k.add(null);
                    }
                }
                aVarQ = Transition.q();
                int size5 = aVarQ.size();
                m mVar = k.f15730a;
                WindowId windowId = viewGroup2.getWindowId();
                for (i13 = size5 - 1; i13 >= 0; i13--) {
                    animatorKeyAt = aVarQ.keyAt(i13);
                    if (animatorKeyAt == null && (bVar = aVarQ.get(animatorKeyAt)) != null && (view = bVar.f3505a) != null && bVar.f3508d.f15741a.equals(windowId)) {
                        s2.g gVarU = transition.u(view, true);
                        s2.g gVarP = transition.p(view, true);
                        if (gVarU == null && gVarP == null) {
                            gVarP = transition.f3491h.f15725a.get(view);
                        }
                        if ((gVarU != null || gVarP != null) && bVar.f3509e.v(bVar.f3507c, gVarP)) {
                            if (animatorKeyAt.isRunning() || animatorKeyAt.isStarted()) {
                                animatorKeyAt.cancel();
                            } else {
                                aVarQ.remove(animatorKeyAt);
                            }
                        }
                    }
                }
                transition.m(viewGroup2, transition.f3490g, transition.f3491h, transition.f3494k, transition.f3495l);
                transition.D();
                return true;
            }
            arrayList3 = new ArrayList<>();
            aVarC.put(viewGroup2, arrayList3);
            transition = this.f3541a;
            arrayList3.add(transition);
            transition.a(new C0031a(aVarC));
            transition.i(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).B(viewGroup2);
                }
            }
            transition.f3494k = new ArrayList<>();
            transition.f3495l = new ArrayList<>();
            hVar = transition.f3490g;
            hVar2 = transition.f3491h;
            aVar = new androidx.collection.a(hVar.f15725a);
            aVar2 = new androidx.collection.a(hVar2.f15725a);
            i10 = 0;
            while (true) {
                iArr = transition.f3493j;
                if (i10 < iArr.length) {
                    break;
                    break;
                }
                i14 = iArr[i10];
                if (i14 != i18) {
                    while (size >= 0) {
                        view2 = (View) aVar.keyAt(size);
                        if (view2 == null) {
                        }
                    }
                } else if (i14 != 2) {
                    aVar3 = hVar.f15728d;
                    androidx.collection.a<String, View> aVar5 = hVar2.f15728d;
                    size2 = aVar3.size();
                    while (i15 < size2) {
                        viewValueAt = aVar3.valueAt(i15);
                        if (viewValueAt == null) {
                        }
                    }
                } else if (i14 != 3) {
                    sparseArray = hVar.f15726b;
                    SparseArray<View> sparseArray3 = hVar2.f15726b;
                    size3 = sparseArray.size();
                    while (i16 < size3) {
                        viewValueAt2 = sparseArray.valueAt(i16);
                        if (viewValueAt2 == null) {
                        }
                    }
                } else if (i14 == 4) {
                    eVar = hVar.f15727c;
                    androidx.collection.e<View> eVar3 = hVar2.f15727c;
                    size4 = eVar.size();
                    while (i17 < size4) {
                        viewValueAt3 = eVar.valueAt(i17);
                        if (viewValueAt3 == null) {
                        }
                    }
                }
                i10++;
                i18 = 1;
            }
            while (i11 < aVar.size()) {
                gVar2 = (s2.g) aVar.valueAt(i11);
                if (transition.w(gVar2.f15723b)) {
                    transition.f3494k.add(gVar2);
                    transition.f3495l.add(null);
                }
            }
            while (i12 < aVar2.size()) {
                gVar = (s2.g) aVar2.valueAt(i12);
                if (transition.w(gVar.f15723b)) {
                    transition.f3495l.add(gVar);
                    transition.f3494k.add(null);
                }
            }
            aVarQ = Transition.q();
            int size6 = aVarQ.size();
            m mVar2 = k.f15730a;
            WindowId windowId2 = viewGroup2.getWindowId();
            while (i13 >= 0) {
                animatorKeyAt = aVarQ.keyAt(i13);
                if (animatorKeyAt == null) {
                }
            }
            transition.m(viewGroup2, transition.f3490g, transition.f3491h, transition.f3494k, transition.f3495l);
            transition.D();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f3542b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList = e.f3540c;
            ViewGroup viewGroup2 = this.f3542b;
            arrayList.remove(viewGroup2);
            ArrayList<Transition> arrayList2 = e.c().get(viewGroup2);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<Transition> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().B(viewGroup2);
                }
            }
            this.f3541a.j(true);
        }
    }

    public static void a(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        ArrayList<ViewGroup> arrayList = f3540c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.g.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (transition == null) {
                transition = f3538a;
            }
            Transition transitionClone = transition.clone();
            ArrayList<Transition> arrayList2 = c().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<Transition> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().x(viewGroup);
                }
            }
            if (transitionClone != null) {
                transitionClone.i(viewGroup, true);
            }
            if (((s2.a) viewGroup.getTag(2131366937)) != null) {
                throw null;
            }
            viewGroup.setTag(2131366937, null);
            if (transitionClone != null) {
                a aVar = new a();
                aVar.f3541a = transitionClone;
                aVar.f3542b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    public static void b(ViewGroup viewGroup) {
        f3540c.remove(viewGroup);
        ArrayList<Transition> arrayList = c().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).o(viewGroup);
        }
    }

    public static androidx.collection.a<ViewGroup, ArrayList<Transition>> c() {
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar;
        ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>>> threadLocal = f3539b;
        WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>> weakReference = threadLocal.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar2 = new androidx.collection.a<>();
        threadLocal.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
