package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h<T> implements i<a0<? extends T>> {

    @NotNull
    public final kotlin.collections.x a;

    public static final class a implements Iterator<a0<? extends T>>, lv1.a {
        public final Iterator<T> a;
        public int b;

        public a(h<T> hVar) {
            this.a = hVar.a.a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.b;
            this.b = i + 1;
            if (i >= 0) {
                return new a0(i, this.a.next());
            }
            kotlin.collections.r.l();
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(@NotNull kotlin.collections.x xVar) {
        this.a = xVar;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<a0<T>> iterator() {
        return new a(this);
    }
}
