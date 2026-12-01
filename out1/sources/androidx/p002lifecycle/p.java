package androidx.p002lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import g1.b;
import uo1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<f0<? super T>, a<? super T>> f2938a = new b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2939b;

    public static class a<T> implements f0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final f f2940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final x f2941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final f0<T> f2942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2943d;

        public a() {
            throw null;
        }

        public a(@NonNull f fVar, @Nullable x xVar, @NonNull f0 f0Var, int i10) {
            this.f2940a = fVar;
            this.f2941b = xVar;
            this.f2942c = f0Var;
            this.f2943d = i10;
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(T t7) {
            int i10 = this.f2943d;
            int i11 = this.f2940a.f2836g;
            if (i10 < i11) {
                this.f2943d = i11;
                this.f2942c.onChanged(t7);
            }
        }
    }

    public p(f fVar) {
        this.f2939b = fVar;
    }
}
