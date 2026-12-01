package z6;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<K> f17385c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public e7.c<A> f17387e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17383a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17384b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17386d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public A f17388f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17389g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f17390h = -1.0f;

    /* JADX INFO: renamed from: z6.a$a, reason: collision with other inner class name */
    public interface InterfaceC0239a {
        void onValueChanged();
    }

    public static final class b<T> implements c<T> {
        @Override // z6.a.c
        public final boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // z6.a.c
        public final e7.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // z6.a.c
        public final boolean c(float f10) {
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
        boolean a(float f10);

        e7.a<T> b();

        boolean c(float f10);

        @FloatRange(from = 0.0d, to = 1.0d)
        float d();

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    public static final class d<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends e7.a<T>> f17391a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e7.a<T> f17393c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f17394d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public e7.a<T> f17392b = f(0.0f);

        public d(List<? extends e7.a<T>> list) {
            this.f17391a = list;
        }

        @Override // z6.a.c
        public final boolean a(float f10) {
            e7.a<T> aVar = this.f17393c;
            e7.a<T> aVar2 = this.f17392b;
            if (aVar == aVar2 && this.f17394d == f10) {
                return true;
            }
            this.f17393c = aVar2;
            this.f17394d = f10;
            return false;
        }

        @Override // z6.a.c
        @NonNull
        public final e7.a<T> b() {
            return this.f17392b;
        }

        @Override // z6.a.c
        public final boolean c(float f10) {
            e7.a<T> aVar = this.f17392b;
            if (f10 >= aVar.b() && f10 < aVar.a()) {
                return !this.f17392b.c();
            }
            this.f17392b = f(f10);
            return true;
        }

        @Override // z6.a.c
        public final float d() {
            return this.f17391a.get(0).b();
        }

        @Override // z6.a.c
        public final float e() {
            return ((e7.a) androidx.appcompat.view.menu.a.a(1, this.f17391a)).a();
        }

        public final e7.a<T> f(float f10) {
            List<? extends e7.a<T>> list = this.f17391a;
            e7.a<T> aVar = (e7.a) androidx.appcompat.view.menu.a.a(1, list);
            if (f10 >= aVar.b()) {
                return aVar;
            }
            for (int size = list.size() - 2; size >= 1; size--) {
                e7.a<T> aVar2 = list.get(size);
                if (this.f17392b != aVar2 && f10 >= aVar2.b() && f10 < aVar2.a()) {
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
        public final e7.a<T> f17395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f17396b = -1.0f;

        public e(List<? extends e7.a<T>> list) {
            this.f17395a = list.get(0);
        }

        @Override // z6.a.c
        public final boolean a(float f10) {
            if (this.f17396b == f10) {
                return true;
            }
            this.f17396b = f10;
            return false;
        }

        @Override // z6.a.c
        public final e7.a<T> b() {
            return this.f17395a;
        }

        @Override // z6.a.c
        public final boolean c(float f10) {
            return !this.f17395a.c();
        }

        @Override // z6.a.c
        public final float d() {
            return this.f17395a.b();
        }

        @Override // z6.a.c
        public final float e() {
            return this.f17395a.a();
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
        this.f17385c = eVar;
    }

    public final void a(InterfaceC0239a interfaceC0239a) {
        this.f17383a.add(interfaceC0239a);
    }

    public final e7.a<K> b() {
        e7.a<K> aVarB = this.f17385c.b();
        com.airbnb.lottie.c.a();
        return aVarB;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float c() {
        if (this.f17390h == -1.0f) {
            this.f17390h = this.f17385c.e();
        }
        return this.f17390h;
    }

    public final float d() {
        e7.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return aVarB.f13049d.getInterpolation(e());
    }

    public final float e() {
        if (this.f17384b) {
            return 0.0f;
        }
        e7.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.f17386d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public A f() {
        float fD = d();
        if (this.f17387e == null && this.f17385c.a(fD)) {
            return this.f17388f;
        }
        A aG = g(b(), fD);
        this.f17388f = aG;
        return aG;
    }

    public abstract A g(e7.a<K> aVar, float f10);

    public void h() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17383a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((InterfaceC0239a) arrayList.get(i10)).onValueChanged();
            i10++;
        }
    }

    public void i(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        c<K> cVar = this.f17385c;
        if (cVar.isEmpty()) {
            return;
        }
        if (this.f17389g == -1.0f) {
            this.f17389g = cVar.d();
        }
        float f11 = this.f17389g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f17389g = cVar.d();
            }
            f10 = this.f17389g;
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f17386d) {
            return;
        }
        this.f17386d = f10;
        if (cVar.c(f10)) {
            h();
        }
    }

    public final void j(@Nullable e7.c<A> cVar) {
        e7.c<A> cVar2 = this.f17387e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.f17387e = cVar;
    }
}
