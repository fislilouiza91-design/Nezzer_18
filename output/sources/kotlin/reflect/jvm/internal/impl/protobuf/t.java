package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends AbstractList<String> implements RandomAccess, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f59100a;

    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListIterator<String> f59101a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f59101a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f59101a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f59101a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f59101a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f59101a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f59101a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<String> f59102a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59102a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f59102a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public t(j jVar) {
        this.f59100a = jVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final void F(l lVar) {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final List<?> f() {
        return Collections.unmodifiableList(this.f59100a.f59065a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i12) {
        return (String) this.f59100a.get(i12);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f59102a = this.f59100a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i12) {
        a aVar = new a();
        aVar.f59101a = this.f59100a.listIterator(i12);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f59100a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final c z(int i12) {
        return this.f59100a.z(i12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final t k() {
        return this;
    }
}
