package of1;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f64205a = new ArrayList();

    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Z> f64206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f64207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e<Z, R> f64208c;

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull e<Z, R> eVar) {
            this.f64206a = cls;
            this.f64207b = cls2;
            this.f64208c = eVar;
        }
    }

    @NonNull
    public final synchronized <Z, R> e<Z, R> a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.f64209a;
        }
        for (a aVar : this.f64205a) {
            if (aVar.f64206a.isAssignableFrom(cls) && cls2.isAssignableFrom(aVar.f64207b)) {
                return aVar.f64208c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final synchronized ArrayList b(@NonNull Class cls, @NonNull Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f64205a) {
            if ((aVar.f64206a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f64207b)) && !arrayList.contains(aVar.f64207b)) {
                arrayList.add(aVar.f64207b);
            }
        }
        return arrayList;
    }
}
