package com.alibaba.taffy.core.collection;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PriorityBlockingArraySet<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    private final PriorityBlockingArrayList<E> f14950al;

    public PriorityBlockingArraySet() {
        this.f14950al = new PriorityBlockingArrayList<>();
    }

    private static boolean eq(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e12) {
        return this.f14950al.addIfAbsent(e12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        return this.f14950al.addAllAbsent(collection) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f14950al.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f14950al.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return this.f14950al.containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Object[] array = this.f14950al.getArray();
        int length = array.length;
        boolean[] zArr = new boolean[length];
        int i12 = 0;
        for (E e12 : (Set) obj) {
            i12++;
            if (i12 > length) {
                return false;
            }
            for (int i13 = 0; i13 < length; i13++) {
                if (!zArr[i13] && eq(e12, array[i13])) {
                    zArr[i13] = true;
                }
            }
            return false;
        }
        return i12 == length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f14950al.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.f14950al.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f14950al.remove(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        return this.f14950al.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        return this.f14950al.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f14950al.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return this.f14950al.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f14950al.toArray(tArr);
    }

    public PriorityBlockingArraySet(Comparator<? super E> comparator) {
        this.f14950al = new PriorityBlockingArrayList<>(comparator);
    }

    public PriorityBlockingArraySet(Collection<? extends E> collection) {
        this(collection, null);
    }

    public PriorityBlockingArraySet(Collection<? extends E> collection, Comparator<? super E> comparator) {
        if (collection.getClass() == PriorityBlockingArraySet.class) {
            this.f14950al = new PriorityBlockingArrayList<>(((PriorityBlockingArraySet) collection).f14950al, comparator);
            return;
        }
        PriorityBlockingArrayList<E> priorityBlockingArrayList = new PriorityBlockingArrayList<>(comparator);
        this.f14950al = priorityBlockingArrayList;
        priorityBlockingArrayList.addAllAbsent(collection);
    }
}
