package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w<T> implements i<T> {

    @NotNull
    public final i<T> a;

    public static final class a implements Iterator<T>, lv1.a {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ w<T> d;

        public a(w<T> wVar) {
            this.d = wVar;
            this.a = wVar.a.iterator();
        }

        public final void c() {
            Iterator<T> it = this.a;
            if (it.hasNext()) {
                T next = it.next();
                this.d.getClass();
                kotlin.reflect.jvm.internal.impl.descriptors.i it2 = (kotlin.reflect.jvm.internal.impl.descriptors.i) next;
                kotlin.jvm.internal.i.f(it2, "it");
                if (it2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.a) {
                    this.b = 1;
                    this.c = next;
                    return;
                }
            }
            this.b = 0;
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

    public w(@NotNull i iVar) {
        this.a = iVar;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
