package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f800e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f801f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public static Object[] f802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public static Object[] f804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f805j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f809d;

    public c() {
        this(0);
    }

    public static void b(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f805j < 10) {
                        objArr[0] = f804i;
                        objArr[1] = iArr;
                        for (int i11 = i10 - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        f804i = objArr;
                        f805j++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (f803h < 10) {
                        objArr[0] = f802g;
                        objArr[1] = iArr;
                        for (int i12 = i10 - 1; i12 >= 2; i12--) {
                            objArr[i12] = null;
                        }
                        f802g = objArr;
                        f803h++;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void a(int i10) {
        if (i10 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f804i;
                    if (objArr != null) {
                        this.f807b = objArr;
                        f804i = (Object[]) objArr[0];
                        this.f806a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f805j--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (i10 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f802g;
                    if (objArr2 != null) {
                        this.f807b = objArr2;
                        f802g = (Object[]) objArr2[0];
                        this.f806a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f803h--;
                        return;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.f806a = new int[i10];
        this.f807b = new Object[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(@Nullable E e10) {
        int i10;
        int iC;
        if (e10 == null) {
            iC = d();
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iC = c(e10, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        int i12 = this.f808c;
        int[] iArr = this.f806a;
        if (i12 >= iArr.length) {
            int i13 = 8;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f807b;
            a(i13);
            int[] iArr2 = this.f806a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f807b, 0, objArr.length);
            }
            b(iArr, objArr, this.f808c);
        }
        int i14 = this.f808c;
        if (i11 < i14) {
            int[] iArr3 = this.f806a;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.f807b;
            System.arraycopy(objArr2, i11, objArr2, i15, this.f808c - i11);
        }
        this.f806a[i11] = i10;
        this.f807b[i11] = e10;
        this.f808c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(@NonNull Collection<? extends E> collection) {
        int size = collection.size() + this.f808c;
        int[] iArr = this.f806a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f807b;
            a(size);
            int i10 = this.f808c;
            if (i10 > 0) {
                System.arraycopy(iArr, 0, this.f806a, 0, i10);
                System.arraycopy(objArr, 0, this.f807b, 0, this.f808c);
            }
            b(iArr, objArr, this.f808c);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(Object obj, int i10) {
        int i11 = this.f808c;
        if (i11 == 0) {
            return -1;
        }
        int iA = d.a(i11, i10, this.f806a);
        if (iA < 0 || obj.equals(this.f807b[iA])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f806a[i12] == i10) {
            if (obj.equals(this.f807b[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f806a[i13] == i10; i13--) {
            if (obj.equals(this.f807b[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i10 = this.f808c;
        if (i10 != 0) {
            b(this.f806a, this.f807b, i10);
            this.f806a = f800e;
            this.f807b = f801f;
            this.f808c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(@Nullable Object obj) {
        return (obj == null ? d() : c(obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i10 = this.f808c;
        if (i10 == 0) {
            return -1;
        }
        int iA = d.a(i10, 0, this.f806a);
        if (iA < 0 || this.f807b[iA] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f806a[i11] == 0) {
            if (this.f807b[i11] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f806a[i12] == 0; i12--) {
            if (this.f807b[i12] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final void e(int i10) {
        Object[] objArr = this.f807b;
        Object obj = objArr[i10];
        int i11 = this.f808c;
        if (i11 <= 1) {
            b(this.f806a, objArr, i11);
            this.f806a = f800e;
            this.f807b = f801f;
            this.f808c = 0;
            return;
        }
        int[] iArr = this.f806a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            int i12 = i11 - 1;
            this.f808c = i12;
            if (i10 < i12) {
                int i13 = i10 + 1;
                System.arraycopy(iArr, i13, iArr, i10, i12 - i10);
                Object[] objArr2 = this.f807b;
                System.arraycopy(objArr2, i13, objArr2, i10, this.f808c - i10);
            }
            this.f807b[this.f808c] = null;
            return;
        }
        a(i11 > 8 ? i11 + (i11 >> 1) : 8);
        this.f808c--;
        if (i10 > 0) {
            System.arraycopy(iArr, 0, this.f806a, 0, i10);
            System.arraycopy(objArr, 0, this.f807b, 0, i10);
        }
        int i14 = this.f808c;
        if (i10 < i14) {
            int i15 = i10 + 1;
            System.arraycopy(iArr, i15, this.f806a, i10, i14 - i10);
            System.arraycopy(objArr, i15, this.f807b, i10, this.f808c - i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f808c != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f808c; i10++) {
                try {
                    if (!set.contains(this.f807b[i10])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f806a;
        int i10 = this.f808c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f808c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f809d == null) {
            this.f809d = new b(this);
        }
        b bVar = this.f809d;
        if (bVar.f814b == null) {
            bVar.f814b = new g.c();
        }
        return (Iterator<E>) bVar.f814b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(@Nullable Object obj) {
        int iD = obj == null ? d() : c(obj, obj.hashCode());
        if (iD < 0) {
            return false;
        }
        e(iD);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f808c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f807b[i10])) {
                e(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f808c;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final Object[] toArray() {
        int i10 = this.f808c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f807b, 0, objArr, 0, i10);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f808c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f808c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f807b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public c(int i10) {
        if (i10 == 0) {
            this.f806a = f800e;
            this.f807b = f801f;
        } else {
            a(i10);
        }
        this.f808c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f808c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f808c));
        }
        System.arraycopy(this.f807b, 0, tArr, 0, this.f808c);
        int length = tArr.length;
        int i10 = this.f808c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
