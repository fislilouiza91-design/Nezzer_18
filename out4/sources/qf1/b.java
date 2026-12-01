package qf1;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import of1.g;
import uf1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final q<?, ?, ?> c = new q<>(Object.class, Object.class, Object.class, Collections.singletonList(new h(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);
    public final androidx.collection.a<k, q<?, ?, ?>> a = new androidx.collection.a<>();
    public final AtomicReference<k> b = new AtomicReference<>();

    public final void a(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable q<?, ?, ?> qVar) {
        synchronized (this.a) {
            androidx.collection.a<k, q<?, ?, ?>> aVar = this.a;
            k kVar = new k(cls, cls2, cls3);
            if (qVar == null) {
                qVar = c;
            }
            aVar.put(kVar, qVar);
        }
    }
}
