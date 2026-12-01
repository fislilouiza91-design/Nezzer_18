package qf1;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import uf1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<k> f66446a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.collection.a<k, List<Class<?>>> f66447b = new androidx.collection.a<>();

    public final void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f66447b) {
            this.f66447b.put(new k(cls, cls2, cls3), list);
        }
    }
}
