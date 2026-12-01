package com.alibaba.taffy.core.collection;

import androidx.appcompat.view.menu.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PriorityBlockingArrayList<E> implements List<E>, RandomAccess, Cloneable, Serializable {
    private volatile transient Object[] array;
    private Comparator<? super E> comparator;
    final transient ReentrantLock lock;

    public static final class a<E> implements ListIterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f14948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14949b;

        public a(Object[] objArr, int i12) {
            this.f14949b = i12;
            this.f14948a = objArr;
        }

        @Override // java.util.ListIterator
        public final void add(E e12) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f14949b < this.f14948a.length;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f14949b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i12 = this.f14949b;
            this.f14949b = i12 + 1;
            return (E) this.f14948a[i12];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f14949b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i12 = this.f14949b - 1;
            this.f14949b = i12;
            return (E) this.f14948a[i12];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f14949b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(E e12) {
            throw new UnsupportedOperationException();
        }
    }

    public PriorityBlockingArrayList() {
        this.lock = new ReentrantLock();
        setArray(new Object[0]);
    }

    private int compare(E e12, E e13, Comparator<? super E> comparator) {
        return comparator == null ? ((Comparable) e12).compareTo(e13) : comparator.compare(e12, e13);
    }

    private static boolean eq(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    private E get(Object[] objArr, int i12) {
        return (E) objArr[i12];
    }

    private static int indexOf(Object obj, Object[] objArr, int i12, int i13) {
        if (obj == null) {
            while (i12 < i13) {
                if (objArr[i12] == null) {
                    return i12;
                }
                i12++;
            }
            return -1;
        }
        while (i12 < i13) {
            if (obj.equals(objArr[i12])) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i12 = objectInputStream.readInt();
        Object[] objArr = new Object[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            objArr[i13] = objectInputStream.readObject();
        }
        setArray(objArr);
    }

    private void setArray(Object[] objArr) {
        this.array = objArr;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Object[] array = getArray();
        objectOutputStream.writeInt(array.length);
        for (Object obj : array) {
            objectOutputStream.writeObject(obj);
        }
    }

    @Override // java.util.List
    public void add(int i12, E e12) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Object[] array = collection.getClass() == PriorityBlockingArrayList.class ? ((PriorityBlockingArrayList) collection).getArray() : collection.toArray();
        if (array.length == 0) {
            return false;
        }
        return addAll(array);
    }

    public int addAllAbsent(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (addIfAbsent(it.next())) {
                i12++;
            }
        }
        return i12;
    }

    public boolean addIfAbsent(E e12) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            int iBinarySearch = Arrays.binarySearch(array, e12, this.comparator);
            if (iBinarySearch >= 0) {
                return false;
            }
            int i12 = ~iBinarySearch;
            Object[] objArr = (Object[]) Array.newInstance(array.getClass().getComponentType(), length + 1);
            if (length > 0) {
                if (i12 == 0) {
                    System.arraycopy(array, 0, objArr, 1, length);
                } else if (i12 > length) {
                    System.arraycopy(array, 0, objArr, 0, length);
                } else {
                    System.arraycopy(array, 0, objArr, 0, i12);
                    System.arraycopy(array, i12, objArr, i12 + 1, length - i12);
                }
            }
            objArr[i12] = e12;
            setArray(objArr);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public int binarySearch(Object obj) {
        Object[] array = getArray();
        return binarySearch(obj, array, 0, array.length, this.comparator);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            setArray(new Object[0]);
        } finally {
            reentrantLock.unlock();
        }
    }

    public Object clone() {
        try {
            PriorityBlockingArrayList priorityBlockingArrayList = (PriorityBlockingArrayList) super.clone();
            priorityBlockingArrayList.array = (Object[]) priorityBlockingArrayList.array.clone();
            return priorityBlockingArrayList;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        Object[] array = getArray();
        return indexOf(obj, array, 0, array.length) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Object[] array = getArray();
        int length = array.length;
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (indexOf(it.next(), array, 0, length) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Iterator<E> it = ((List) obj).iterator();
        for (Object obj2 : getArray()) {
            if (!it.hasNext() || !eq(obj2, it.next())) {
                return false;
            }
        }
        return !it.hasNext();
    }

    public final Object[] getArray() {
        return this.array;
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        Object[] array = getArray();
        int length = array.length;
        int iHashCode = 1;
        for (int i12 = 0; i12 < length; i12++) {
            Object obj = array[i12];
            iHashCode = (iHashCode * 31) + (obj == null ? 0 : obj.hashCode());
        }
        return iHashCode;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a(getArray(), 0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new a(getArray(), 0);
    }

    @Override // java.util.List
    public E remove(int i12) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            E e12 = get(array, i12);
            int i13 = (length - i12) - 1;
            if (i13 == 0) {
                setArray(Arrays.copyOf(array, length - 1));
            } else {
                Object[] objArr = new Object[length - 1];
                System.arraycopy(array, 0, objArr, 0, i12);
                System.arraycopy(array, i12 + 1, objArr, i12, i13);
                setArray(objArr);
            }
            return e12;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (length != 0) {
                Object[] objArr = new Object[length];
                int i12 = 0;
                for (Object obj : array) {
                    if (!collection.contains(obj)) {
                        objArr[i12] = obj;
                        i12++;
                    }
                }
                if (i12 != length) {
                    setArray(Arrays.copyOf(objArr, i12));
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeRange(int i12, int i13) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (i12 < 0 || i13 > length || i13 < i12) {
                throw new IndexOutOfBoundsException();
            }
            int i14 = length - (i13 - i12);
            int i15 = length - i13;
            if (i15 == 0) {
                setArray(Arrays.copyOf(array, i14));
            } else {
                Object[] objArr = new Object[i14];
                System.arraycopy(array, 0, objArr, 0, i12);
                System.arraycopy(array, i13, objArr, i12, i15);
                setArray(objArr);
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (length != 0) {
                Object[] objArr = new Object[length];
                int i12 = 0;
                for (Object obj : array) {
                    if (collection.contains(obj)) {
                        objArr[i12] = obj;
                        i12++;
                    }
                }
                if (i12 != length) {
                    setArray(Arrays.copyOf(objArr, i12));
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.List
    public E set(int i12, E e12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return getArray().length;
    }

    @Override // java.util.List
    public List<E> subList(int i12, int i13) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        Object[] array = getArray();
        return Arrays.copyOf(array, array.length);
    }

    public String toString() {
        return Arrays.toString(getArray());
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e12) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            Object[] objArr = (Object[]) Array.newInstance(array.getClass().getComponentType(), length + 1);
            int i12 = 0;
            if (length > 0) {
                int iBinarySearch = Arrays.binarySearch(array, e12, this.comparator);
                if (iBinarySearch < 0) {
                    iBinarySearch = ~iBinarySearch;
                }
                if (iBinarySearch == 0) {
                    System.arraycopy(array, 0, objArr, 1, length);
                } else if (iBinarySearch > length) {
                    System.arraycopy(array, 0, objArr, 0, length);
                } else {
                    System.arraycopy(array, 0, objArr, 0, iBinarySearch);
                    System.arraycopy(array, iBinarySearch, objArr, iBinarySearch + 1, length - iBinarySearch);
                }
                i12 = iBinarySearch;
            }
            objArr[i12] = e12;
            setArray(objArr);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.List
    public E get(int i12) {
        return get(getArray(), i12);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i12) {
        Object[] array = getArray();
        int length = array.length;
        if (i12 < 0 || i12 > length) {
            throw new IndexOutOfBoundsException(c.a(i12, "Index: "));
        }
        return new a(array, i12);
    }

    public int binarySearch(Object obj, int i12, int i13) {
        return binarySearch(obj, getArray(), i12, i13, this.comparator);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Object[] array = getArray();
        return indexOf(obj, array, 0, array.length);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        Object[] array = getArray();
        int length = array.length;
        if (tArr.length < length) {
            return (T[]) Arrays.copyOf(array, length, tArr.getClass());
        }
        System.arraycopy(array, 0, tArr, 0, length);
        if (tArr.length > length) {
            tArr[length] = null;
        }
        return tArr;
    }

    public PriorityBlockingArrayList(Comparator<? super E> comparator) {
        this.lock = new ReentrantLock();
        this.comparator = comparator;
        setArray(new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean addAll(E[] eArr) {
        Object[] objArrCopyOf = Arrays.copyOf(eArr, eArr.length);
        Arrays.sort(objArrCopyOf, this.comparator);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (length == 0 && objArrCopyOf.getClass() == Object[].class) {
                setArray(objArrCopyOf);
            } else {
                Object[] objArr = (Object[]) Array.newInstance(array.getClass().getComponentType(), objArrCopyOf.length + length);
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i12 < length && i13 < objArrCopyOf.length) {
                    if (compare(array[i12], objArrCopyOf[i13], this.comparator) > 0) {
                        objArr[i14] = objArrCopyOf[i13];
                        i13++;
                    } else {
                        objArr[i14] = array[i12];
                        i12++;
                    }
                    i14++;
                }
                while (i12 < length) {
                    objArr[i14] = array[i12];
                    i14++;
                    i12++;
                }
                while (i13 < objArrCopyOf.length) {
                    objArr[i14] = objArrCopyOf[i13];
                    i14++;
                    i13++;
                }
                setArray(objArr);
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    private static int binarySearch(Object obj, Object[] objArr, int i12, int i13, Comparator comparator) {
        int iBinarySearch = Arrays.binarySearch(objArr, i12, i13, obj, comparator);
        if (iBinarySearch < 0) {
            return -1;
        }
        return iBinarySearch;
    }

    public int indexOf(E e12, int i12) {
        Object[] array = getArray();
        return indexOf(e12, array, i12, array.length);
    }

    public PriorityBlockingArrayList(Collection<? extends E> collection) {
        this(collection, (Comparator) null);
    }

    public PriorityBlockingArrayList(Collection<? extends E> collection, Comparator<? super E> comparator) {
        this.lock = new ReentrantLock();
        this.comparator = comparator;
        if (collection.getClass() == PriorityBlockingArrayList.class) {
            setArray(((PriorityBlockingArrayList) collection).getArray());
        } else {
            addAll(collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        Object[] array = getArray();
        int iIndexOf = indexOf(obj, array, 0, array.length);
        if (iIndexOf < 0) {
            return false;
        }
        return remove(obj, array, iIndexOf);
    }

    private boolean remove(Object obj, Object[] objArr, int i12) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (objArr != array) {
                int iMin = Math.min(i12, length);
                int i13 = 0;
                while (true) {
                    if (i13 >= iMin) {
                        if (i12 < length) {
                            if (array[i12] == obj || (i12 = indexOf(obj, array, i12, length)) >= 0) {
                                break;
                                break;
                            }
                            return false;
                        }
                        return false;
                    }
                    Object obj2 = array[i13];
                    if (obj2 != objArr[i13] && eq(obj, obj2)) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                }
            }
            Object[] objArr2 = new Object[length - 1];
            System.arraycopy(array, 0, objArr2, 0, i12);
            System.arraycopy(array, i12 + 1, objArr2, i12, (length - i12) - 1);
            setArray(objArr2);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public PriorityBlockingArrayList(E[] eArr) {
        this(eArr, (Comparator) null);
    }

    public PriorityBlockingArrayList(E[] eArr, Comparator<? super E> comparator) {
        this.lock = new ReentrantLock();
        this.comparator = comparator;
        addAll(eArr);
    }

    @Override // java.util.List
    public boolean addAll(int i12, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }
}
