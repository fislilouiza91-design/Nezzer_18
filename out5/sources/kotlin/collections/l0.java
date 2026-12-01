package kotlin.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0<T> extends f<T> {

    @NotNull
    public final ArrayList a;

    public static final class a implements ListIterator<T>, lv1.a {
        public final ListIterator<T> a;
        public final /* synthetic */ l0<T> b;

        public a(l0<T> l0Var, int i) {
            this.b = l0Var;
            this.a = l0Var.a.listIterator(v.p(i, l0Var));
        }

        @Override // java.util.ListIterator
        public final void add(T t) {
            ListIterator<T> listIterator = this.a;
            listIterator.add(t);
            listIterator.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return r.f(this.b) - this.a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return r.f(this.b) - this.a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.a.remove();
        }

        @Override // java.util.ListIterator
        public final void set(T t) {
            this.a.set(t);
        }
    }

    public l0(@NotNull ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // kotlin.collections.f, java.util.AbstractList, java.util.List
    public final void add(int i, T t) {
        this.a.add(v.p(i, this), t);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i) {
        return (T) this.a.get(v.o(i, this));
    }

    @Override // kotlin.collections.f
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // kotlin.collections.f
    public final T removeAt(int i) {
        return (T) this.a.remove(v.o(i, this));
    }

    @Override // kotlin.collections.f, java.util.AbstractList, java.util.List
    public final T set(int i, T t) {
        return (T) this.a.set(v.o(i, this), t);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<T> listIterator(int i) {
        return new a(this, i);
    }
}
