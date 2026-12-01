package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> implements Iterator<T>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final T[] f57996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57997b;

    public a(@NotNull T[] array) {
        i.f(array, "array");
        this.f57996a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57997b < this.f57996a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f57996a;
            int i12 = this.f57997b;
            this.f57997b = i12 + 1;
            return tArr[i12];
        } catch (ArrayIndexOutOfBoundsException e12) {
            this.f57997b--;
            throw new NoSuchElementException(e12.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
