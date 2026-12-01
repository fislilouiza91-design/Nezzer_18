package uw1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.types.a1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f71080a = new l();

    public static final class a implements Iterator, lv1.a {
        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // uw1.c
    public final int a() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uw1.c
    public final void c(int i12, a1 a1Var) {
        throw new IllegalStateException();
    }

    @Override // uw1.c
    public final /* bridge */ /* synthetic */ Object get(int i12) {
        return null;
    }

    @Override // uw1.c, java.lang.Iterable
    @NotNull
    public final Iterator iterator() {
        return new a();
    }
}
