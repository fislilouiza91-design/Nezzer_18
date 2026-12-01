package qf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ef1.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66453a = new ArrayList();

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f66454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h<T> f66455b;

        public a(@NonNull Class<T> cls, @NonNull h<T> hVar) {
            this.f66454a = cls;
            this.f66455b = hVar;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Nullable
    public final synchronized <Z> h<Z> a(@NonNull Class<Z> cls) {
        int size = this.f66453a.size();
        for (int i12 = 0; i12 < size; i12++) {
            a aVar = (a) this.f66453a.get(i12);
            if (aVar.f66454a.isAssignableFrom((Class<?>) cls)) {
                return aVar.f66455b;
            }
        }
        return null;
    }
}
