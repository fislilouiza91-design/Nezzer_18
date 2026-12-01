package com.alibaba.taffy.core.collection;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PriorityBlockingArraySet<E> extends AbstractSet<E> implements Serializable {
    private final PriorityBlockingArrayList<E> al;

    public PriorityBlockingArraySet() {
        this.al = new PriorityBlockingArrayList<>();
    }

    private static boolean eq(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        return this.al.addIfAbsent(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        return this.al.addAllAbsent(collection) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.al.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.al.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return this.al.containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Object[] array = this.al.getArray();
        int length = array.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (E e : (Set) obj) {
            i++;
            if (i > length) {
                return false;
            }
            for (int i2 = 0; i2 < length; i2++) {
                if (!zArr[i2] && eq(e, array[i2])) {
                    zArr[i2] = true;
                }
            }
            return false;
        }
        return i == length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.al.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.al.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.al.remove(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        return this.al.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        return this.al.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.al.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return this.al.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.al.toArray(tArr);
    }

    public PriorityBlockingArraySet(Comparator<? super E> comparator) {
        this.al = new PriorityBlockingArrayList<>(comparator);
    }

    public PriorityBlockingArraySet(Collection<? extends E> collection) {
        this(collection, null);
    }

    public PriorityBlockingArraySet(Collection<? extends E> collection, Comparator<? super E> comparator) {
        if (collection.getClass() == PriorityBlockingArraySet.class) {
            this.al = new PriorityBlockingArrayList<>(((PriorityBlockingArraySet) collection).al, comparator);
            return;
        }
        PriorityBlockingArrayList<E> priorityBlockingArrayList = new PriorityBlockingArrayList<>(comparator);
        this.al = priorityBlockingArrayList;
        priorityBlockingArrayList.addAllAbsent(collection);
    }
}
