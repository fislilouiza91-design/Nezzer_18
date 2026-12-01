package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x<T, R> implements i<R> {

    @NotNull
    public final i<T> a;

    @NotNull
    public final kv1.l<T, R> b;

    public static final class a implements Iterator<R>, lv1.a {
        public final Iterator<T> a;
        public final /* synthetic */ x<T, R> b;

        public a(x<T, R> xVar) {
            this.b = xVar;
            this.a = xVar.a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.b.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull i<? extends T> iVar, @NotNull kv1.l<? super T, ? extends R> transformer) {
        kotlin.jvm.internal.i.f(transformer, "transformer");
        this.a = iVar;
        this.b = transformer;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
