package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<T> implements i<T> {

    @NotNull
    public final i<T> a;
    public final boolean b;

    @NotNull
    public final kv1.l<T, Boolean> c;

    public static final class a implements Iterator<T>, lv1.a {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ e<T> d;

        public a(e<T> eVar) {
            this.d = eVar;
            this.a = eVar.a.iterator();
        }

        public final void c() {
            T next;
            e<T> eVar;
            do {
                Iterator<T> it = this.a;
                if (!it.hasNext()) {
                    this.b = 0;
                    return;
                } else {
                    next = it.next();
                    eVar = this.d;
                }
            } while (eVar.c.invoke(next).booleanValue() != eVar.b);
            this.c = next;
            this.b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b == -1) {
                c();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b == -1) {
                c();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.c;
            this.c = null;
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull i<? extends T> iVar, boolean z, @NotNull kv1.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.i.f(predicate, "predicate");
        this.a = iVar;
        this.b = z;
        this.c = predicate;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
