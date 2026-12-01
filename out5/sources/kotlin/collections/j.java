package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.4")
@SourceDebugExtension({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:665\n476#1,53:718\n37#2:661\n36#2,3:662\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:665,53\n473#1:718,53\n46#1:661\n46#1:662,3\n*E\n"})
public final class j<E> extends f<E> {

    @NotNull
    public static final Object[] d = new Object[0];
    public int a;

    @NotNull
    public Object[] b = d;
    public int c;

    public final void a(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = collection.size() + size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        kotlin.jvm.internal.i.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        registerModification();
        c(elements.size() + size());
        a(j(size() + this.a), elements);
        return true;
    }

    public final void addFirst(E e) {
        registerModification();
        c(size() + 1);
        int length = this.a;
        if (length == 0) {
            Object[] objArr = this.b;
            kotlin.jvm.internal.i.f(objArr, "<this>");
            length = objArr.length;
        }
        int i = length - 1;
        this.a = i;
        this.b[i] = e;
        this.c = size() + 1;
    }

    public final void addLast(E e) {
        registerModification();
        c(size() + 1);
        this.b[j(size() + this.a)] = e;
        this.c = size() + 1;
    }

    public final void c(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i < 10) {
                i = 10;
            }
            this.b = new Object[i];
            return;
        }
        d.Companion companion = d.INSTANCE;
        int length = objArr.length;
        companion.getClass();
        Object[] objArr2 = new Object[d.Companion.d(length, i)];
        Object[] objArr3 = this.b;
        l.c(objArr3, 0, objArr2, this.a, objArr3.length);
        Object[] objArr4 = this.b;
        int length2 = objArr4.length;
        int i2 = this.a;
        l.c(objArr4, length2 - i2, objArr2, 0, i2);
        this.a = 0;
        this.b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            h(this.a, j(size() + this.a));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i) {
        Object[] objArr = this.b;
        kotlin.jvm.internal.i.f(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Nullable
    public final E e() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.b[j(r.f(this) + this.a)];
    }

    public final int g(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.a(i, size);
        return (E) this.b[j(this.a + i)];
    }

    @Override // kotlin.collections.f
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.c;
    }

    public final void h(int i, int i2) {
        if (i < i2) {
            l.g(this.b, null, i, i2);
            return;
        }
        Object[] objArr = this.b;
        Arrays.fill(objArr, i, objArr.length, (Object) null);
        l.g(this.b, null, 0, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iJ = j(size() + this.a);
        int length = this.a;
        if (length < iJ) {
            while (length < iJ) {
                if (kotlin.jvm.internal.i.a(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iJ) {
            return -1;
        }
        int length2 = this.b.length;
        while (length < length2) {
            if (kotlin.jvm.internal.i.a(obj, this.b[length])) {
                i = this.a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iJ; i2++) {
            if (kotlin.jvm.internal.i.a(obj, this.b[i2])) {
                length = i2 + this.b.length;
                i = this.a;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iJ = j(size() + this.a);
        int i2 = this.a;
        if (i2 < iJ) {
            length = iJ - 1;
            if (i2 <= length) {
                while (!kotlin.jvm.internal.i.a(obj, this.b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.a;
                return length - i;
            }
            return -1;
        }
        if (i2 > iJ) {
            for (int i3 = iJ - 1; -1 < i3; i3--) {
                if (kotlin.jvm.internal.i.a(obj, this.b[i3])) {
                    length = i3 + this.b.length;
                    i = this.a;
                    return length - i;
                }
            }
            Object[] objArr = this.b;
            kotlin.jvm.internal.i.f(objArr, "<this>");
            length = objArr.length - 1;
            int i4 = this.a;
            if (i4 <= length) {
                while (!kotlin.jvm.internal.i.a(obj, this.b[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i = this.a;
                return length - i;
            }
        }
        return -1;
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(@NotNull Collection<?> elements) {
        int iJ;
        kotlin.jvm.internal.i.f(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.a);
            int i = this.a;
            if (i < iJ2) {
                iJ = i;
                while (i < iJ2) {
                    Object obj = this.b[i];
                    if (elements.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iJ] = obj;
                        iJ++;
                    }
                    i++;
                }
                l.g(this.b, null, iJ, iJ2);
            } else {
                int length = this.b.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iJ = j(i2);
                for (int i3 = 0; i3 < iJ2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iJ] = obj3;
                        iJ = d(iJ);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = g(iJ - this.a);
            }
        }
        return z;
    }

    @Override // kotlin.collections.f
    public final E removeAt(int i) {
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.a(i, size);
        if (i == r.f(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int iJ = j(this.a + i);
        E e = (E) this.b[iJ];
        if (i < (size() >> 1)) {
            int i2 = this.a;
            if (iJ >= i2) {
                Object[] objArr = this.b;
                l.c(objArr, i2 + 1, objArr, i2, iJ);
            } else {
                Object[] objArr2 = this.b;
                l.c(objArr2, 1, objArr2, 0, iJ);
                Object[] objArr3 = this.b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.a;
                l.c(objArr3, i3 + 1, objArr3, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.b;
            int i4 = this.a;
            objArr4[i4] = null;
            this.a = d(i4);
        } else {
            int iJ2 = j(r.f(this) + this.a);
            if (iJ <= iJ2) {
                Object[] objArr5 = this.b;
                l.c(objArr5, iJ, objArr5, iJ + 1, iJ2 + 1);
            } else {
                Object[] objArr6 = this.b;
                l.c(objArr6, iJ, objArr6, iJ + 1, objArr6.length);
                Object[] objArr7 = this.b;
                objArr7[objArr7.length - 1] = objArr7[0];
                l.c(objArr7, 0, objArr7, 1, iJ2 + 1);
            }
            this.b[iJ2] = null;
        }
        this.c = size() - 1;
        return e;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.b;
        int i = this.a;
        E e = (E) objArr[i];
        objArr[i] = null;
        this.a = d(i);
        this.c = size() - 1;
        return e;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iJ = j(r.f(this) + this.a);
        Object[] objArr = this.b;
        E e = (E) objArr[iJ];
        objArr[iJ] = null;
        this.c = size() - 1;
        return e;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.c(i, i2, size);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(i);
            return;
        }
        registerModification();
        if (i < size() - i2) {
            int iJ = j((i - 1) + this.a);
            int iJ2 = j((i2 - 1) + this.a);
            while (i > 0) {
                int i4 = iJ + 1;
                int iMin = Math.min(i, Math.min(i4, iJ2 + 1));
                Object[] objArr = this.b;
                int i5 = iJ2 - iMin;
                int i6 = iJ - iMin;
                l.c(objArr, i5 + 1, objArr, i6 + 1, i4);
                iJ = g(i6);
                iJ2 = g(i5);
                i -= iMin;
            }
            int iJ3 = j(this.a + i3);
            h(this.a, iJ3);
            this.a = iJ3;
        } else {
            int iJ4 = j(this.a + i2);
            int iJ5 = j(this.a + i);
            int size2 = size();
            while (true) {
                size2 -= i2;
                if (size2 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i2 = Math.min(size2, Math.min(objArr2.length - iJ4, objArr2.length - iJ5));
                Object[] objArr3 = this.b;
                int i7 = iJ4 + i2;
                l.c(objArr3, iJ5, objArr3, iJ4, i7);
                iJ4 = j(i7);
                iJ5 = j(iJ5 + i2);
            }
            int iJ6 = j(size() + this.a);
            h(g(iJ6 - i3), iJ6);
        }
        this.c = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(@NotNull Collection<?> elements) {
        int iJ;
        kotlin.jvm.internal.i.f(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(size() + this.a);
            int i = this.a;
            if (i < iJ2) {
                iJ = i;
                while (i < iJ2) {
                    Object obj = this.b[i];
                    if (elements.contains(obj)) {
                        this.b[iJ] = obj;
                        iJ++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                l.g(this.b, null, iJ, iJ2);
            } else {
                int length = this.b.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iJ = j(i2);
                for (int i3 = 0; i3 < iJ2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        this.b[iJ] = obj3;
                        iJ = d(iJ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = g(iJ - this.a);
            }
        }
        return z;
    }

    @Override // kotlin.collections.f, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.a(i, size);
        int iJ = j(this.a + i);
        Object[] objArr = this.b;
        E e2 = (E) objArr[iJ];
        objArr[iJ] = e;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        kotlin.jvm.internal.i.f(array, "array");
        if (array.length < size()) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), size());
            kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (T[]) ((Object[]) objNewInstance);
        }
        int iJ = j(size() + this.a);
        int i = this.a;
        if (i < iJ) {
            l.c(this.b, 0, array, i, iJ);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            l.c(objArr, 0, array, this.a, objArr.length);
            Object[] objArr2 = this.b;
            l.c(objArr2, objArr2.length - this.a, array, 0, iJ);
        }
        int size = size();
        if (size < array.length) {
            array[size] = null;
        }
        return array;
    }

    @Override // kotlin.collections.f, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int length;
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.b(i, size);
        if (i == size()) {
            addLast(e);
            return;
        }
        if (i == 0) {
            addFirst(e);
            return;
        }
        registerModification();
        c(size() + 1);
        int iJ = j(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            if (iJ == 0) {
                Object[] objArr = this.b;
                kotlin.jvm.internal.i.f(objArr, "<this>");
                iJ = objArr.length;
            }
            int i2 = iJ - 1;
            int i3 = this.a;
            if (i3 == 0) {
                Object[] objArr2 = this.b;
                kotlin.jvm.internal.i.f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i3 - 1;
            }
            int i4 = this.a;
            if (i2 >= i4) {
                Object[] objArr3 = this.b;
                objArr3[length] = objArr3[i4];
                l.c(objArr3, i4, objArr3, i4 + 1, i2 + 1);
            } else {
                Object[] objArr4 = this.b;
                l.c(objArr4, i4 - 1, objArr4, i4, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                l.c(objArr5, 0, objArr5, 1, i2 + 1);
            }
            this.b[i2] = e;
            this.a = length;
        } else {
            int iJ2 = j(size() + this.a);
            if (iJ < iJ2) {
                Object[] objArr6 = this.b;
                l.c(objArr6, iJ + 1, objArr6, iJ, iJ2);
            } else {
                Object[] objArr7 = this.b;
                l.c(objArr7, 1, objArr7, 0, iJ2);
                Object[] objArr8 = this.b;
                objArr8[0] = objArr8[objArr8.length - 1];
                l.c(objArr8, iJ + 1, objArr8, iJ, objArr8.length - 1);
            }
            this.b[iJ] = e;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, @NotNull Collection<? extends E> elements) {
        kotlin.jvm.internal.i.f(elements, "elements");
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.b(i, size);
        if (elements.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(elements);
        }
        registerModification();
        c(elements.size() + size());
        int iJ = j(size() + this.a);
        int iJ2 = j(this.a + i);
        int size2 = elements.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size2;
            if (iJ2 < i2) {
                Object[] objArr = this.b;
                l.c(objArr, length, objArr, i2, objArr.length);
                if (size2 >= iJ2) {
                    Object[] objArr2 = this.b;
                    l.c(objArr2, objArr2.length - size2, objArr2, 0, iJ2);
                } else {
                    Object[] objArr3 = this.b;
                    l.c(objArr3, objArr3.length - size2, objArr3, 0, size2);
                    Object[] objArr4 = this.b;
                    l.c(objArr4, 0, objArr4, size2, iJ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                l.c(objArr5, length, objArr5, i2, iJ2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i3 = iJ2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    l.c(objArr6, length, objArr6, i2, iJ2);
                } else {
                    l.c(objArr6, length, objArr6, i2, i2 + length2);
                    Object[] objArr7 = this.b;
                    l.c(objArr7, 0, objArr7, this.a + length2, iJ2);
                }
            }
            this.a = length;
            a(g(iJ2 - size2), elements);
            return true;
        }
        int i4 = iJ2 + size2;
        if (iJ2 < iJ) {
            int i5 = size2 + iJ;
            Object[] objArr8 = this.b;
            if (i5 <= objArr8.length) {
                l.c(objArr8, i4, objArr8, iJ2, iJ);
            } else if (i4 >= objArr8.length) {
                l.c(objArr8, i4 - objArr8.length, objArr8, iJ2, iJ);
            } else {
                int length3 = iJ - (i5 - objArr8.length);
                l.c(objArr8, 0, objArr8, length3, iJ);
                Object[] objArr9 = this.b;
                l.c(objArr9, i4, objArr9, iJ2, length3);
            }
        } else {
            Object[] objArr10 = this.b;
            l.c(objArr10, size2, objArr10, 0, iJ);
            Object[] objArr11 = this.b;
            if (i4 >= objArr11.length) {
                l.c(objArr11, i4 - objArr11.length, objArr11, iJ2, objArr11.length);
            } else {
                l.c(objArr11, 0, objArr11, objArr11.length - size2, objArr11.length);
                Object[] objArr12 = this.b;
                l.c(objArr12, i4, objArr12, iJ2, objArr12.length - size2);
            }
        }
        a(iJ2, elements);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
