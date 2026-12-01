package e7;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<T> f51958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final r f51959b;

    public c() {
        this.f51958a = new b<>();
        this.f51959b = null;
    }

    @Nullable
    public Object a() {
        return this.f51959b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Object b(Object obj, Object obj2) {
        b<T> bVar = this.f51958a;
        bVar.f51956a = obj;
        bVar.f51957b = obj2;
        return a();
    }

    public c(@Nullable r rVar) {
        this.f51958a = new b<>();
        this.f51959b = rVar;
    }
}
