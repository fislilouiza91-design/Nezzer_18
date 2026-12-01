package uw1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.types.a1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r<T> extends c<T> {

    @NotNull
    public final a1 a;
    public final int b;

    public static final class a implements Iterator<T>, lv1.a {
        public boolean a = true;
        public final /* synthetic */ r<T> b;

        public a(r<T> rVar) {
            this.b = rVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.a) {
                throw new NoSuchElementException();
            }
            this.a = false;
            return (T) this.b.a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(int i, @NotNull a1 a1Var) {
        this.a = a1Var;
        this.b = i;
    }

    @Override // uw1.c
    public final int a() {
        return 1;
    }

    @Override // uw1.c
    public final void c(int i, @NotNull a1 a1Var) {
        throw new IllegalStateException();
    }

    @Override // uw1.c
    @Nullable
    public final T get(int i) {
        if (i == this.b) {
            return (T) this.a;
        }
        return null;
    }

    @Override // uw1.c, java.lang.Iterable
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
