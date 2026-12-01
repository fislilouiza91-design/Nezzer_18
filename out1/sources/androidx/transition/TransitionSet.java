package androidx.transition;

import android.animation.TimeInterpolator;
import android.taobao.windvane.extra.uc.v;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import s2.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TransitionSet extends Transition {
    public int A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<Transition> f3510y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3511z = true;
    public boolean B = false;
    public int C = 0;

    public class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Transition f3512a;

        public a(Transition transition) {
            this.f3512a = transition;
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            this.f3512a.D();
            transition.z(this);
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TransitionSet f3513a;

        @Override // androidx.transition.d, androidx.transition.Transition.d
        public final void b(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f3513a;
            if (transitionSet.B) {
                return;
            }
            transitionSet.L();
            transitionSet.B = true;
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            TransitionSet transitionSet = this.f3513a;
            int i10 = transitionSet.A - 1;
            transitionSet.A = i10;
            if (i10 == 0) {
                transitionSet.B = false;
                transitionSet.n();
            }
            transition.z(this);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public final void A(@NonNull View view) {
        for (int i10 = 0; i10 < this.f3510y.size(); i10++) {
            this.f3510y.get(i10).A(view);
        }
        this.f3489f.remove(view);
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void B(View view) {
        super.B(view);
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).B(view);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void D() {
        if (this.f3510y.isEmpty()) {
            L();
            n();
            return;
        }
        b bVar = new b();
        bVar.f3513a = this;
        Iterator<Transition> it = this.f3510y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.A = this.f3510y.size();
        if (this.f3511z) {
            Iterator<Transition> it2 = this.f3510y.iterator();
            while (it2.hasNext()) {
                it2.next().D();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f3510y.size(); i10++) {
            this.f3510y.get(i10 - 1).a(new a(this.f3510y.get(i10)));
        }
        Transition transition = this.f3510y.get(0);
        if (transition != null) {
            transition.D();
        }
    }

    @Override // androidx.transition.Transition
    public final void G(Transition.c cVar) {
        this.f3503t = cVar;
        this.C |= 8;
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).G(cVar);
        }
    }

    @Override // androidx.transition.Transition
    public final void I(Transition.a aVar) {
        super.I(aVar);
        this.C |= 4;
        if (this.f3510y != null) {
            for (int i10 = 0; i10 < this.f3510y.size(); i10++) {
                this.f3510y.get(i10).I(aVar);
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void J(s2.b bVar) {
        this.f3502s = bVar;
        this.C |= 2;
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).J(bVar);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public final void K(long j10) {
        this.f3485b = j10;
    }

    @Override // androidx.transition.Transition
    public final String M(String str) {
        String strM = super.M(str);
        for (int i10 = 0; i10 < this.f3510y.size(); i10++) {
            StringBuilder sbB = v.b(strM, "\n");
            sbB.append(this.f3510y.get(i10).M(str + "  "));
            strM = sbB.toString();
        }
        return strM;
    }

    @NonNull
    public final void N(@NonNull vd0.a aVar) {
        super.a(aVar);
    }

    @NonNull
    public final void O(@NonNull Transition transition) {
        this.f3510y.add(transition);
        transition.f3492i = this;
        long j10 = this.f3486c;
        if (j10 >= 0) {
            transition.F(j10);
        }
        if ((this.C & 1) != 0) {
            transition.H(this.f3487d);
        }
        if ((this.C & 2) != 0) {
            transition.J(this.f3502s);
        }
        if ((this.C & 4) != 0) {
            transition.I(this.f3504u);
        }
        if ((this.C & 8) != 0) {
            transition.G(this.f3503t);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void F(long j10) {
        ArrayList<Transition> arrayList;
        this.f3486c = j10;
        if (j10 < 0 || (arrayList = this.f3510y) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).F(j10);
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void H(@Nullable TimeInterpolator timeInterpolator) {
        this.C |= 1;
        ArrayList<Transition> arrayList = this.f3510y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3510y.get(i10).H(timeInterpolator);
            }
        }
        this.f3487d = timeInterpolator;
    }

    @NonNull
    public final void R(int i10) {
        if (i10 == 0) {
            this.f3511z = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException(androidx.appcompat.view.menu.c.a(i10, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f3511z = false;
        }
    }

    @Override // androidx.transition.Transition
    @NonNull
    public final void b(@NonNull View view) {
        for (int i10 = 0; i10 < this.f3510y.size(); i10++) {
            this.f3510y.get(i10).b(view);
        }
        this.f3489f.add(view);
    }

    @Override // androidx.transition.Transition
    public final void d(@NonNull s2.g gVar) {
        if (w(gVar.f15723b)) {
            for (Transition transition : this.f3510y) {
                if (transition.w(gVar.f15723b)) {
                    transition.d(gVar);
                    gVar.f15724c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void f(s2.g gVar) {
        super.f(gVar);
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).f(gVar);
        }
    }

    @Override // androidx.transition.Transition
    public final void g(@NonNull s2.g gVar) {
        if (w(gVar.f15723b)) {
            for (Transition transition : this.f3510y) {
                if (transition.w(gVar.f15723b)) {
                    transition.g(gVar);
                    gVar.f15724c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: k */
    public final Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f3510y = new ArrayList<>();
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transitionClone = this.f3510y.get(i10).clone();
            transitionSet.f3510y.add(transitionClone);
            transitionClone.f3492i = transitionSet;
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void m(ViewGroup viewGroup, h hVar, h hVar2, ArrayList<s2.g> arrayList, ArrayList<s2.g> arrayList2) {
        long j10 = this.f3485b;
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transition = this.f3510y.get(i10);
            if (j10 > 0 && (this.f3511z || i10 == 0)) {
                long j11 = transition.f3485b;
                if (j11 > 0) {
                    transition.K(j11 + j10);
                } else {
                    transition.K(j10);
                }
            }
            transition.m(viewGroup, hVar, hVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void o(ViewGroup viewGroup) {
        super.o(viewGroup);
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).o(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.f3510y.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3510y.get(i10).x(viewGroup);
        }
    }
}
