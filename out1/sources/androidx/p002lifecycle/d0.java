package androidx.p002lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import g1.b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d0<T> extends C0250e0<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b<LiveData<?>, a<?>> f2893l = new b<>();

    public static class a<V> implements f0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LiveData<V> f2894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f0<? super V> f2895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2896c = -1;

        public a(LiveData<V> liveData, f0<? super V> f0Var) {
            this.f2894a = liveData;
            this.f2895b = f0Var;
        }

        public final void a() {
            this.f2894a.g(this);
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable V v10) {
            int i10 = this.f2896c;
            int i11 = this.f2894a.f2836g;
            if (i10 != i11) {
                this.f2896c = i11;
                this.f2895b.onChanged(v10);
            }
        }
    }

    @Override // androidx.p002lifecycle.LiveData
    @CallSuper
    public void h() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f2893l.iterator();
        while (true) {
            b.e eVar = (b.e) it;
            if (!eVar.hasNext()) {
                return;
            } else {
                ((a) ((Map.Entry) eVar.next()).getValue()).a();
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.p002lifecycle.LiveData
    @CallSuper
    public void i() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f2893l.iterator();
        while (true) {
            b.e eVar = (b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            a aVar = (a) ((Map.Entry) eVar.next()).getValue();
            aVar.f2894a.k(aVar);
        }
    }

    @MainThread
    public final <S> void n(@NonNull LiveData<S> liveData, @NonNull f0<? super S> f0Var) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(liveData, f0Var);
        a<?> aVarC = this.f2893l.c(liveData, aVar);
        if (aVarC != null && aVarC.f2895b != f0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarC == null && e()) {
            aVar.a();
        }
    }

    @MainThread
    public final <S> void o(@NonNull LiveData<S> liveData) {
        a<?> aVarD = this.f2893l.d(liveData);
        if (aVarD != null) {
            aVarD.f2894a.k(aVarD);
        }
    }
}
