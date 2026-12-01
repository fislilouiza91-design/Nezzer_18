package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T, R, E> implements i<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<T> f59727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.l<T, R> f59728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kv1.l<R, Iterator<E>> f59729c;

    public static final class a implements Iterator<E>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f59730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<? extends E> f59731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f<T, R, E> f59733d;

        public a(f<T, R, E> fVar) {
            this.f59733d = fVar;
            this.f59730a = fVar.f59727a.iterator();
        }

        public final boolean c() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.f59731b;
            if (it2 != null && it2.hasNext()) {
                this.f59732c = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.f59730a;
                if (!it3.hasNext()) {
                    this.f59732c = 2;
                    this.f59731b = null;
                    return false;
                }
                T next = it3.next();
                f<T, R, E> fVar = this.f59733d;
                it = (Iterator) fVar.f59729c.invoke(fVar.f59728b.invoke(next));
            } while (!it.hasNext());
            this.f59731b = it;
            this.f59732c = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i12 = this.f59732c;
            if (i12 == 1) {
                return true;
            }
            if (i12 == 2) {
                return false;
            }
            return c();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i12 = this.f59732c;
            if (i12 == 2) {
                throw new NoSuchElementException();
            }
            if (i12 == 0 && !c()) {
                throw new NoSuchElementException();
            }
            this.f59732c = 0;
            Iterator<? extends E> it = this.f59731b;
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
        this.f59727a = iVar;
        this.f59728b = transformer;
        this.f59729c = iterator;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<E> iterator() {
        return new a(this);
    }
}
