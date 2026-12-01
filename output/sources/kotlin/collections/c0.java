package kotlin.collections;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0<T> implements Iterator<a0<? extends T>>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Iterator<T> f57919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57920b;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(@NotNull Iterator<? extends T> iterator) {
        kotlin.jvm.internal.i.f(iterator, "iterator");
        this.f57919a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57919a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i12 = this.f57920b;
        this.f57920b = i12 + 1;
        if (i12 >= 0) {
            return new a0(i12, this.f57919a.next());
        }
        r.l();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
