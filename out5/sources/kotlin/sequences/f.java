package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T, R, E> implements i<E> {

    @NotNull
    public final i<T> a;

    @NotNull
    public final kv1.l<T, R> b;

    @NotNull
    public final kv1.l<R, Iterator<E>> c;

    public static final class a implements Iterator<E>, lv1.a {
        public final Iterator<T> a;
        public Iterator<? extends E> b;
        public int c;
        public final /* synthetic */ f<T, R, E> d;

        public a(f<T, R, E> fVar) {
            this.d = fVar;
            this.a = fVar.a.iterator();
        }

        public final boolean c() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.b;
            if (it2 != null && it2.hasNext()) {
                this.c = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.a;
                if (!it3.hasNext()) {
                    this.c = 2;
                    this.b = null;
                    return false;
                }
                T next = it3.next();
                f<T, R, E> fVar = this.d;
                it = (Iterator) fVar.c.invoke(fVar.b.invoke(next));
            } while (!it.hasNext());
            this.b = it;
            this.c = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = this.c;
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            return c();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i = this.c;
            if (i == 2) {
                throw new NoSuchElementException();
            }
            if (i == 0 && !c()) {
                throw new NoSuchElementException();
            }
            this.c = 0;
            Iterator<? extends E> it = this.b;
            kotlin.jvm.internal.i.c(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull i<? extends T> iVar, @NotNull kv1.l<? super T, ? extends R> transformer, @NotNull kv1.l<? super R, ? extends Iterator<? extends E>> iterator) {
        kotlin.jvm.internal.i.f(transformer, "transformer");
        kotlin.jvm.internal.i.f(iterator, "iterator");
        this.a = iVar;
        this.b = transformer;
        this.c = iterator;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<E> iterator() {
        return new a(this);
    }
}
