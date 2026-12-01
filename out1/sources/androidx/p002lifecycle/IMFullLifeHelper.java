package androidx.p002lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import uo1.b;
import uo1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class IMFullLifeHelper<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<f0<? super T>, IMFullLifeHelper<T>.AutoRemover> f2818b = new c<>();

    public class AutoRemover implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final x f2819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final f0<? super T> f2820b;

        public AutoRemover(@NonNull x xVar, f0<? super T> f0Var) {
            this.f2819a = xVar;
            this.f2820b = f0Var;
        }

        @Override // androidx.p002lifecycle.v
        public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            if (this.f2819a.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                IMFullLifeHelper.this.f2817a.k(this.f2820b);
            }
        }
    }

    public IMFullLifeHelper(b bVar) {
        this.f2817a = bVar;
    }
}
