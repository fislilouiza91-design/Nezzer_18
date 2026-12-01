package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x<T, R> implements i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<T> f59756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.l<T, R> f59757b;

    public static final class a implements Iterator<R>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f59758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x<T, R> f59759b;

        public a(x<T, R> xVar) {
            this.f59759b = xVar;
            this.f59758a = xVar.f59756a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59758a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.f59759b.f59757b.invoke(this.f59758a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull i<? extends T> iVar, @NotNull kv1.l<? super T, ? extends R> transformer) {
        kotlin.jvm.internal.i.f(transformer, "transformer");
        this.f59756a = iVar;
        this.f59757b = transformer;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
