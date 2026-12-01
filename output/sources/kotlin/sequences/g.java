package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.a<T> f59734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.l<T, T> f59735b;

    public static final class a implements Iterator<T>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f59736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59737b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g<T> f59738c;

        public a(g<T> gVar) {
            this.f59738c = gVar;
        }

        public final void c() {
            T tInvoke;
            int i12 = this.f59737b;
            g<T> gVar = this.f59738c;
            if (i12 == -2) {
                tInvoke = gVar.f59734a.invoke();
            } else {
                kv1.l<T, T> lVar = gVar.f59735b;
                T t7 = this.f59736a;
                kotlin.jvm.internal.i.c(t7);
                tInvoke = lVar.invoke(t7);
            }
            this.f59736a = tInvoke;
            this.f59737b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f59737b < 0) {
                c();
            }
            return this.f59737b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f59737b < 0) {
                c();
            }
            if (this.f59737b == 0) {
                throw new NoSuchElementException();
            }
            T t7 = this.f59736a;
            kotlin.jvm.internal.i.d(t7, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f59737b = -1;
            return t7;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull kv1.a<? extends T> aVar, @NotNull kv1.l<? super T, ? extends T> getNextValue) {
        kotlin.jvm.internal.i.f(getNextValue, "getNextValue");
        this.f59734a = aVar;
        this.f59735b = getNextValue;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
