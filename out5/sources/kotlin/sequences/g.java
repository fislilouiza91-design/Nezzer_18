package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<T> implements i<T> {

    @NotNull
    public final kv1.a<T> a;

    @NotNull
    public final kv1.l<T, T> b;

    public static final class a implements Iterator<T>, lv1.a {
        public T a;
        public int b = -2;
        public final /* synthetic */ g<T> c;

        public a(g<T> gVar) {
            this.c = gVar;
        }

        public final void c() {
            T tInvoke;
            int i = this.b;
            g<T> gVar = this.c;
            if (i == -2) {
                tInvoke = gVar.a.invoke();
            } else {
                kv1.l<T, T> lVar = gVar.b;
                T t = this.a;
                kotlin.jvm.internal.i.c(t);
                tInvoke = lVar.invoke(t);
            }
            this.a = tInvoke;
            this.b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b < 0) {
                c();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b < 0) {
                c();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.a;
            kotlin.jvm.internal.i.d(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull kv1.a<? extends T> aVar, @NotNull kv1.l<? super T, ? extends T> getNextValue) {
        kotlin.jvm.internal.i.f(getNextValue, "getNextValue");
        this.a = aVar;
        this.b = getNextValue;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
