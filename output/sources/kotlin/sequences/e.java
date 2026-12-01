package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<T> f59720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f59721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kv1.l<T, Boolean> f59722c;

    public static final class a implements Iterator<T>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f59723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59724b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f59725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e<T> f59726d;

        public a(e<T> eVar) {
            this.f59726d = eVar;
            this.f59723a = eVar.f59720a.iterator();
        }

        public final void c() {
            T next;
            e<T> eVar;
            do {
                Iterator<T> it = this.f59723a;
                if (!it.hasNext()) {
                    this.f59724b = 0;
                    return;
                } else {
                    next = it.next();
                    eVar = this.f59726d;
                }
            } while (eVar.f59722c.invoke(next).booleanValue() != eVar.f59721b);
            this.f59725c = next;
            this.f59724b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f59724b == -1) {
                c();
            }
            return this.f59724b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f59724b == -1) {
                c();
            }
            if (this.f59724b == 0) {
                throw new NoSuchElementException();
            }
            T t7 = this.f59725c;
            this.f59725c = null;
            this.f59724b = -1;
            return t7;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull i<? extends T> iVar, boolean z12, @NotNull kv1.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.i.f(predicate, "predicate");
        this.f59720a = iVar;
        this.f59721b = z12;
        this.f59722c = predicate;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
