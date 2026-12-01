package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n<T> extends h<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3193l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f3194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e<?, T> f3195n;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(@NonNull h<T> hVar) {
        j<T> jVar = hVar.f3165d;
        jVar.getClass();
        super(new j(jVar), hVar.f3162a, hVar.f3163b, hVar.f3164c);
        this.f3195n = hVar.e();
        this.f3193l = hVar.h();
        this.f3166e = hVar.f3166e;
        this.f3194m = hVar.g();
    }

    @Override // androidx.paging.h
    @NonNull
    public final e<?, T> e() {
        return this.f3195n;
    }

    @Override // androidx.paging.h
    @Nullable
    public final Object g() {
        return this.f3194m;
    }

    @Override // androidx.paging.h
    public final boolean h() {
        return this.f3193l;
    }

    @Override // androidx.paging.h
    public final boolean j() {
        return true;
    }

    @Override // androidx.paging.h
    public final boolean l() {
        return true;
    }

    @Override // androidx.paging.h
    public final void m(int i10) {
    }

    @Override // androidx.paging.h
    public final void d(@NonNull h hVar, @NonNull a.C0025a c0025a) {
    }
}
