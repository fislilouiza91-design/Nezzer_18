package e7;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<T> f13062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final r f13063b;

    public c() {
        this.f13062a = new b<>();
        this.f13063b = null;
    }

    @Nullable
    public Object a() {
        return this.f13063b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Object b(Object obj, Object obj2) {
        b<T> bVar = this.f13062a;
        bVar.f13060a = obj;
        bVar.f13061b = obj2;
        return a();
    }

    public c(@Nullable r rVar) {
        this.f13062a = new b<>();
        this.f13063b = rVar;
    }
}
