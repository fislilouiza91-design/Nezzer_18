package xw1;

import androidx.core.app.q;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f73457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f73458b;

    public static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f73459a = new a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new IllegalStateException();
        }
    }

    public class b extends c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73460b;

        public b() {
            this.f73460b = ((AbstractList) f.this).modCount;
        }

        @Override // xw1.f.c
        public final void b() {
            f fVar = f.this;
            int i12 = ((AbstractList) fVar).modCount;
            int i13 = this.f73460b;
            if (i12 == i13) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) fVar).modCount + "; expected: " + i13);
        }

        @Override // java.util.Iterator
        public final void remove() {
            b();
            f.this.clear();
        }
    }

    public static abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f73462a;

        public abstract void b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f73462a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f73462a) {
                throw new NoSuchElementException();
            }
            this.f73462a = true;
            b();
            return (T) f.this.f73458b;
        }
    }

    public static /* synthetic */ void a(int i12) {
        String str = (i12 == 2 || i12 == 3 || i12 == 5 || i12 == 6 || i12 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i12 == 2 || i12 == 3 || i12 == 5 || i12 == 6 || i12 == 7) ? 2 : 3];
        switch (i12) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i12 == 2 || i12 == 3) {
            objArr[1] = "iterator";
        } else if (i12 == 5 || i12 == 6 || i12 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i12) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i12 != 2 && i12 != 3 && i12 != 5 && i12 != 6 && i12 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e12) {
        int i12 = this.f73457a;
        if (i12 == 0) {
            this.f73458b = e12;
        } else if (i12 == 1) {
            this.f73458b = new Object[]{this.f73458b, e12};
        } else {
            Object[] objArr = (Object[]) this.f73458b;
            int length = objArr.length;
            if (i12 >= length) {
                int iA = com.alibaba.fastjson.serializer.b.a(length, 3, 2, 1);
                int i13 = i12 + 1;
                if (iA < i13) {
                    iA = i13;
                }
                Object[] objArr2 = new Object[iA];
                this.f73458b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f73457a] = e12;
        }
        this.f73457a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f73458b = null;
        this.f73457a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i12) {
        int i13;
        if (i12 >= 0 && i12 < (i13 = this.f73457a)) {
            return i13 == 1 ? (E) this.f73458b : (E) ((Object[]) this.f73458b)[i12];
        }
        StringBuilder sbA = q.a(i12, "Index: ", ", Size: ");
        sbA.append(this.f73457a);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<E> iterator() {
        int i12 = this.f73457a;
        if (i12 == 0) {
            return a.f73459a;
        }
        if (i12 == 1) {
            return new b();
        }
        Iterator<E> it = super.iterator();
        if (it != null) {
            return it;
        }
        a(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i12) {
        int i13;
        E e12;
        if (i12 < 0 || i12 >= (i13 = this.f73457a)) {
            StringBuilder sbA = q.a(i12, "Index: ", ", Size: ");
            sbA.append(this.f73457a);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i13 == 1) {
            e12 = (E) this.f73458b;
            this.f73458b = null;
        } else {
            Object[] objArr = (Object[]) this.f73458b;
            Object obj = objArr[i12];
            if (i13 == 2) {
                this.f73458b = objArr[1 - i12];
            } else {
                int i14 = (i13 - i12) - 1;
                if (i14 > 0) {
                    System.arraycopy(objArr, i12 + 1, objArr, i12, i14);
                }
                objArr[this.f73457a - 1] = null;
            }
            e12 = (E) obj;
        }
        this.f73457a--;
        ((AbstractList) this).modCount++;
        return e12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i12, E e12) {
        int i13;
        if (i12 < 0 || i12 >= (i13 = this.f73457a)) {
            StringBuilder sbA = q.a(i12, "Index: ", ", Size: ");
            sbA.append(this.f73457a);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i13 == 1) {
            E e13 = (E) this.f73458b;
            this.f73458b = e12;
            return e13;
        }
        Object[] objArr = (Object[]) this.f73458b;
        E e14 = (E) objArr[i12];
        objArr[i12] = e12;
        return e14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f73457a;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super E> comparator) {
        int i12 = this.f73457a;
        if (i12 >= 2) {
            Arrays.sort((Object[]) this.f73458b, 0, i12, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            a(4);
            throw null;
        }
        int length = tArr.length;
        int i12 = this.f73457a;
        if (i12 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f73458b;
                return tArr2;
            }
            tArr[0] = this.f73458b;
        } else {
            if (length < i12) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f73458b, i12, tArr.getClass());
                if (tArr3 != null) {
                    return tArr3;
                }
                a(6);
                throw null;
            }
            if (i12 != 0) {
                System.arraycopy(this.f73458b, 0, tArr, 0, i12);
            }
        }
        int i13 = this.f73457a;
        if (length > i13) {
            tArr[i13] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, E e12) {
        int i13;
        if (i12 >= 0 && i12 <= (i13 = this.f73457a)) {
            if (i13 == 0) {
                this.f73458b = e12;
            } else if (i13 == 1 && i12 == 0) {
                this.f73458b = new Object[]{e12, this.f73458b};
            } else {
                Object[] objArr = new Object[i13 + 1];
                if (i13 == 1) {
                    objArr[0] = this.f73458b;
                } else {
                    Object[] objArr2 = (Object[]) this.f73458b;
                    System.arraycopy(objArr2, 0, objArr, 0, i12);
                    System.arraycopy(objArr2, i12, objArr, i12 + 1, this.f73457a - i12);
                }
                objArr[i12] = e12;
                this.f73458b = objArr;
            }
            this.f73457a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbA = q.a(i12, "Index: ", ", Size: ");
        sbA.append(this.f73457a);
        throw new IndexOutOfBoundsException(sbA.toString());
    }
}
