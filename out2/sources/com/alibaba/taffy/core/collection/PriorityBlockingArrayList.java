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
        public final Object[] a;
        public int b;

        public a(Object[] objArr, int i) {
            this.b = i;
            this.a = objArr;
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.b = i + 1;
            return (E) this.a[i];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i = this.b - 1;
            this.b = i;
            return (E) this.a[i];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            throw new UnsupportedOperationException();
        }
    }

    public PriorityBlockingArrayList() {
        this.lock = new ReentrantLock();
        setArray(new Object[0]);
    }

    private int compare(E e, E e2, Comparator<? super E> comparator) {
        return comparator == null ? ((Comparable) e).compareTo(e2) : comparator.compare(e, e2);
    }

    private static boolean eq(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    private E get(Object[] objArr, int i) {
        return (E) objArr[i];
    }

    private static int indexOf(Object obj, Object[] objArr, int i, int i2) {
        if (obj == null) {
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < i2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = objectInputStream.readObject();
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
    public void add(int i, E e) {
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
        int i = 0;
        while (it.hasNext()) {
            if (addIfAbsent(it.next())) {
                i++;
            }
        }
        return i;
    }

    public boolean addIfAbsent(E e) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            int iBinarySearch = Arrays.binarySearch(array, e, this.comparator);
            if (iBinarySearch >= 0) {
                return false;
            }
            int i = ~iBinarySearch;
            Object[] objArr = (Object[]) Array.newInstance(array.getClass().getComponentType(), length + 1);
            if (length > 0) {
                if (i == 0) {
                    System.arraycopy(array, 0, objArr, 1, length);
                } else if (i > length) {
                    System.arraycopy(array, 0, objArr, 0, length);
                } else {
                    System.arraycopy(array, 0, objArr, 0, i);
                    System.arraycopy(array, i, objArr, i + 1, length - i);
                }
            }
            objArr[i] = e;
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
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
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
    public E remove(int i) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            E e = get(array, i);
            int i2 = (length - i) - 1;
            if (i2 == 0) {
                setArray(Arrays.copyOf(array, length - 1));
            } else {
                Object[] objArr = new Object[length - 1];
                System.arraycopy(array, 0, objArr, 0, i);
                System.arraycopy(array, i + 1, objArr, i, i2);
                setArray(objArr);
            }
            return e;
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
                int i = 0;
                for (Object obj : array) {
                    if (!collection.contains(obj)) {
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (i != length) {
                    setArray(Arrays.copyOf(objArr, i));
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeRange(int i, int i2) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (i < 0 || i2 > length || i2 < i) {
                throw new IndexOutOfBoundsException();
            }
            int i3 = length - (i2 - i);
            int i4 = length - i2;
            if (i4 == 0) {
                setArray(Arrays.copyOf(array, i3));
            } else {
                Object[] objArr = new Object[i3];
                System.arraycopy(array, 0, objArr, 0, i);
                System.arraycopy(array, i2, objArr, i, i4);
                setArray(objArr);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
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
                int i = 0;
                for (Object obj : array) {
                    if (collection.contains(obj)) {
                        objArr[i] = obj;
                        i++;
                    }
                }
                if (i != length) {
                    setArray(Arrays.copyOf(objArr, i));
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.List
    public E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return getArray().length;
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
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
    public boolean add(E e) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            Object[] objArr = (Object[]) Array.newInstance(array.getClass().getComponentType(), length + 1);
            int i = 0;
            if (length > 0) {
                int iBinarySearch = Arrays.binarySearch(array, e, this.comparator);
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
                i = iBinarySearch;
            }
            objArr[i] = e;
            setArray(objArr);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.List
    public E get(int i) {
        return get(getArray(), i);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        Object[] array = getArray();
        int length = array.length;
        if (i < 0 || i > length) {
            throw new IndexOutOfBoundsException(c.a(i, "Index: "));
        }
        return new a(array, i);
    }

    public int binarySearch(Object obj, int i, int i2) {
        return binarySearch(obj, getArray(), i, i2, this.comparator);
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
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (i < length && i2 < objArrCopyOf.length) {
                    if (compare(array[i], objArrCopyOf[i2], this.comparator) > 0) {
                        objArr[i3] = objArrCopyOf[i2];
                        i2++;
                    } else {
                        objArr[i3] = array[i];
                        i++;
                    }
                    i3++;
                }
                while (i < length) {
                    objArr[i3] = array[i];
                    i3++;
                    i++;
                }
                while (i2 < objArrCopyOf.length) {
                    objArr[i3] = objArrCopyOf[i2];
                    i3++;
                    i2++;
                }
                setArray(objArr);
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    private static int binarySearch(Object obj, Object[] objArr, int i, int i2, Comparator comparator) {
        int iBinarySearch = Arrays.binarySearch(objArr, i, i2, obj, comparator);
        if (iBinarySearch < 0) {
            return -1;
        }
        return iBinarySearch;
    }

    public int indexOf(E e, int i) {
        Object[] array = getArray();
        return indexOf(e, array, i, array.length);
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

    private boolean remove(Object obj, Object[] objArr, int i) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] array = getArray();
            int length = array.length;
            if (objArr != array) {
                int iMin = Math.min(i, length);
                int i2 = 0;
                while (true) {
                    if (i2 >= iMin) {
                        if (i < length) {
                            if (array[i] == obj || (i = indexOf(obj, array, i, length)) >= 0) {
                                break;
                                break;
                            }
                            return false;
                        }
                        return false;
                    }
                    Object obj2 = array[i2];
                    if (obj2 != objArr[i2] && eq(obj, obj2)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            Object[] objArr2 = new Object[length - 1];
            System.arraycopy(array, 0, objArr2, 0, i);
            System.arraycopy(array, i + 1, objArr2, i, (length - i) - 1);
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
    public boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }
}
