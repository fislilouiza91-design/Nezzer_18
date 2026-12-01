package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicReference<i<T>> f59714a;

    public a(@NotNull i<? extends T> iVar) {
        this.f59714a = new AtomicReference<>(iVar);
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        i<T> andSet = this.f59714a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
