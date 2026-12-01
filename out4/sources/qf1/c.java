package qf1;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import uf1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public final AtomicReference<k> a = new AtomicReference<>();
    public final androidx.collection.a<k, List<Class<?>>> b = new androidx.collection.a<>();

    public final void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.b) {
            this.b.put(new k(cls, cls2, cls3), list);
        }
    }
}
