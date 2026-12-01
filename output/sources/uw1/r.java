package uw1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.types.a1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a1 f71087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71088b;

    public static final class a implements Iterator<T>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f71089a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r<T> f71090b;

        public a(r<T> rVar) {
            this.f71090b = rVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f71089a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f71089a) {
                throw new NoSuchElementException();
            }
            this.f71089a = false;
            return (T) this.f71090b.f71087a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(int i12, @NotNull a1 a1Var) {
        this.f71087a = a1Var;
        this.f71088b = i12;
    }

    @Override // uw1.c
    public final int a() {
        return 1;
    }

    @Override // uw1.c
    public final void c(int i12, @NotNull a1 a1Var) {
        throw new IllegalStateException();
    }

    @Override // uw1.c
    @Nullable
    public final T get(int i12) {
        if (i12 == this.f71088b) {
            return (T) this.f71087a;
        }
        return null;
    }

    @Override // uw1.c, java.lang.Iterable
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
