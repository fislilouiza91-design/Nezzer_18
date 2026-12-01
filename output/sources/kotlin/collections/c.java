package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c<T> implements Iterator<T>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public T f57918b;

    public abstract void c();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i12 = this.f57917a;
        if (i12 == 0) {
            this.f57917a = 3;
            c();
            return this.f57917a == 1;
        }
        if (i12 == 1) {
            return true;
        }
        if (i12 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final T next() {
        int i12 = this.f57917a;
        if (i12 == 1) {
            this.f57917a = 0;
            return this.f57918b;
        }
        if (i12 != 2) {
            this.f57917a = 3;
            c();
            if (this.f57917a == 1) {
                this.f57917a = 0;
                return this.f57918b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
