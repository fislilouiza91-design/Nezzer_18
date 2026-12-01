package z6;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<K> f75186c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public e7.c<A> f75188e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f75184a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f75185b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f75187d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public A f75189f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f75190g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f75191h = -1.0f;

    /* JADX INFO: renamed from: z6.a$a, reason: collision with other inner class name */
    public interface InterfaceC1118a {
        void onValueChanged();
    }

    public static final class b<T> implements c<T> {
        @Override // z6.a.c
        public final boolean a(float f12) {
            throw new IllegalStateException("not implemented");
        }

        @Override // z6.a.c
        public final e7.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // z6.a.c
        public final boolean c(float f12) {
            return false;
        }

        @Override // z6.a.c
        public final float d() {
            return 0.0f;
        }

        @Override // z6.a.c
        public final float e() {
            return 1.0f;
        }

        @Override // z6.a.c
        public final boolean isEmpty() {
            return true;
        }
    }

    public interface c<T> {
        boolean a(float f12);

        e7.a<T> b();

        boolean c(float f12);

        @FloatRange(from = 0.0d, to = 1.0d)
        float d();

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    public static final class d<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends e7.a<T>> f75192a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e7.a<T> f75194c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f75195d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public e7.a<T> f75193b = f(0.0f);

        public d(List<? extends e7.a<T>> list) {
            this.f75192a = list;
        }

        @Override // z6.a.c
        public final boolean a(float f12) {
            e7.a<T> aVar = this.f75194c;
            e7.a<T> aVar2 = this.f75193b;
            if (aVar == aVar2 && this.f75195d == f12) {
                return true;
            }
            this.f75194c = aVar2;
            this.f75195d = f12;
            return false;
        }

        @Override // z6.a.c
        @NonNull
        public final e7.a<T> b() {
            return this.f75193b;
        }

        @Override // z6.a.c
        public final boolean c(float f12) {
            e7.a<T> aVar = this.f75193b;
            if (f12 >= aVar.b() && f12 < aVar.a()) {
                return !this.f75193b.c();
            }
            this.f75193b = f(f12);
            return true;
        }

        @Override // z6.a.c
        public final float d() {
            return this.f75192a.get(0).b();
        }

        @Override // z6.a.c
        public final float e() {
            return ((e7.a) androidx.appcompat.view.menu.a.a(1, this.f75192a)).a();
        }

        public final e7.a<T> f(float f12) {
            List<? extends e7.a<T>> list = this.f75192a;
            e7.a<T> aVar = (e7.a) androidx.appcompat.view.menu.a.a(1, list);
            if (f12 >= aVar.b()) {
                return aVar;
            }
            for (int size = list.size() - 2; size >= 1; size--) {
                e7.a<T> aVar2 = list.get(size);
                if (this.f75193b != aVar2 && f12 >= aVar2.b() && f12 < aVar2.a()) {
                    return aVar2;
                }
            }
            return list.get(0);
        }

        @Override // z6.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public static final class e<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final e7.a<T> f75196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f75197b = -1.0f;

        public e(List<? extends e7.a<T>> list) {
            this.f75196a = list.get(0);
        }

        @Override // z6.a.c
        public final boolean a(float f12) {
            if (this.f75197b == f12) {
                return true;
            }
            this.f75197b = f12;
            return false;
        }

        @Override // z6.a.c
        public final e7.a<T> b() {
            return this.f75196a;
        }

        @Override // z6.a.c
        public final boolean c(float f12) {
            return !this.f75196a.c();
        }

        @Override // z6.a.c
        public final float d() {
            return this.f75196a.b();
        }

        @Override // z6.a.c
        public final float e() {
            return this.f75196a.a();
        }

        @Override // z6.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public a(List<? extends e7.a<K>> list) {
        c<K> eVar;
        if (list.isEmpty()) {
            eVar = new b<>();
        } else {
            eVar = list.size() == 1 ? new e<>(list) : new d<>(list);
        }
        this.f75186c = eVar;
    }

    public final void a(InterfaceC1118a interfaceC1118a) {
        this.f75184a.add(interfaceC1118a);
    }

    public final e7.a<K> b() {
        e7.a<K> aVarB = this.f75186c.b();
        com.airbnb.lottie.c.a();
        return aVarB;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        if (this.f75191h == -1.0f) {
            this.f75191h = this.f75186c.e();
        }
        return this.f75191h;
    }

    public final float d() {
        e7.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return aVarB.f51945d.getInterpolation(e());
    }

    public final float e() {
        if (this.f75185b) {
            return 0.0f;
        }
        e7.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.f75187d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public A f() {
        float fD = d();
        if (this.f75188e == null && this.f75186c.a(fD)) {
            return this.f75189f;
        }
        A aG = g(b(), fD);
        this.f75189f = aG;
        return aG;
    }

    public abstract A g(e7.a<K> aVar, float f12);

    public void h() {
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f75184a;
            if (i12 >= arrayList.size()) {
                return;
            }
            ((InterfaceC1118a) arrayList.get(i12)).onValueChanged();
            i12++;
        }
    }

    public void i(@FloatRange(from = 0.0d, to = 1.0d) float f12) {
        c<K> cVar = this.f75186c;
        if (cVar.isEmpty()) {
            return;
        }
        if (this.f75190g == -1.0f) {
            this.f75190g = cVar.d();
        }
        float f13 = this.f75190g;
        if (f12 < f13) {
            if (f13 == -1.0f) {
                this.f75190g = cVar.d();
            }
            f12 = this.f75190g;
        } else if (f12 > c()) {
            f12 = c();
        }
        if (f12 == this.f75187d) {
            return;
        }
        this.f75187d = f12;
        if (cVar.c(f12)) {
            h();
        }
    }

    public final void j(@Nullable e7.c<A> cVar) {
        e7.c<A> cVar2 = this.f75188e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.f75188e = cVar;
    }
}
