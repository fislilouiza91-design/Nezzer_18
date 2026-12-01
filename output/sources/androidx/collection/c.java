package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f1328e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f1329f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public static Object[] f1330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public static Object[] f1332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f1333j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f1335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f1337d;

    public c() {
        this(0);
    }

    public static void b(int[] iArr, Object[] objArr, int i12) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f1333j < 10) {
                        objArr[0] = f1332i;
                        objArr[1] = iArr;
                        for (int i13 = i12 - 1; i13 >= 2; i13--) {
                            objArr[i13] = null;
                        }
                        f1332i = objArr;
                        f1333j++;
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
                    if (f1331h < 10) {
                        objArr[0] = f1330g;
                        objArr[1] = iArr;
                        for (int i14 = i12 - 1; i14 >= 2; i14--) {
                            objArr[i14] = null;
                        }
                        f1330g = objArr;
                        f1331h++;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void a(int i12) {
        if (i12 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f1332i;
                    if (objArr != null) {
                        this.f1335b = objArr;
                        f1332i = (Object[]) objArr[0];
                        this.f1334a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f1333j--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (i12 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f1330g;
                    if (objArr2 != null) {
                        this.f1335b = objArr2;
                        f1330g = (Object[]) objArr2[0];
                        this.f1334a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f1331h--;
                        return;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.f1334a = new int[i12];
        this.f1335b = new Object[i12];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(@Nullable E e12) {
        int i12;
        int iC;
        if (e12 == null) {
            iC = d();
            i12 = 0;
        } else {
            int iHashCode = e12.hashCode();
            i12 = iHashCode;
            iC = c(e12, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i13 = ~iC;
        int i14 = this.f1336c;
        int[] iArr = this.f1334a;
        if (i14 >= iArr.length) {
            int i15 = 8;
            if (i14 >= 8) {
                i15 = (i14 >> 1) + i14;
            } else if (i14 < 4) {
                i15 = 4;
            }
            Object[] objArr = this.f1335b;
            a(i15);
            int[] iArr2 = this.f1334a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f1335b, 0, objArr.length);
            }
            b(iArr, objArr, this.f1336c);
        }
        int i16 = this.f1336c;
        if (i13 < i16) {
            int[] iArr3 = this.f1334a;
            int i17 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i17, i16 - i13);
            Object[] objArr2 = this.f1335b;
            System.arraycopy(objArr2, i13, objArr2, i17, this.f1336c - i13);
        }
        this.f1334a[i13] = i12;
        this.f1335b[i13] = e12;
        this.f1336c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(@NonNull Collection<? extends E> collection) {
        int size = collection.size() + this.f1336c;
        int[] iArr = this.f1334a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f1335b;
            a(size);
            int i12 = this.f1336c;
            if (i12 > 0) {
                System.arraycopy(iArr, 0, this.f1334a, 0, i12);
                System.arraycopy(objArr, 0, this.f1335b, 0, this.f1336c);
            }
            b(iArr, objArr, this.f1336c);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(Object obj, int i12) {
        int i13 = this.f1336c;
        if (i13 == 0) {
            return -1;
        }
        int iA = d.a(i13, i12, this.f1334a);
        if (iA < 0 || obj.equals(this.f1335b[iA])) {
            return iA;
        }
        int i14 = iA + 1;
        while (i14 < i13 && this.f1334a[i14] == i12) {
            if (obj.equals(this.f1335b[i14])) {
                return i14;
            }
            i14++;
        }
        for (int i15 = iA - 1; i15 >= 0 && this.f1334a[i15] == i12; i15--) {
            if (obj.equals(this.f1335b[i15])) {
                return i15;
            }
        }
        return ~i14;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i12 = this.f1336c;
        if (i12 != 0) {
            b(this.f1334a, this.f1335b, i12);
            this.f1334a = f1328e;
            this.f1335b = f1329f;
            this.f1336c = 0;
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
        int i12 = this.f1336c;
        if (i12 == 0) {
            return -1;
        }
        int iA = d.a(i12, 0, this.f1334a);
        if (iA < 0 || this.f1335b[iA] == null) {
            return iA;
        }
        int i13 = iA + 1;
        while (i13 < i12 && this.f1334a[i13] == 0) {
            if (this.f1335b[i13] == null) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iA - 1; i14 >= 0 && this.f1334a[i14] == 0; i14--) {
            if (this.f1335b[i14] == null) {
                return i14;
            }
        }
        return ~i13;
    }

    public final void e(int i12) {
        Object[] objArr = this.f1335b;
        Object obj = objArr[i12];
        int i13 = this.f1336c;
        if (i13 <= 1) {
            b(this.f1334a, objArr, i13);
            this.f1334a = f1328e;
            this.f1335b = f1329f;
            this.f1336c = 0;
            return;
        }
        int[] iArr = this.f1334a;
        if (iArr.length <= 8 || i13 >= iArr.length / 3) {
            int i14 = i13 - 1;
            this.f1336c = i14;
            if (i12 < i14) {
                int i15 = i12 + 1;
                System.arraycopy(iArr, i15, iArr, i12, i14 - i12);
                Object[] objArr2 = this.f1335b;
                System.arraycopy(objArr2, i15, objArr2, i12, this.f1336c - i12);
            }
            this.f1335b[this.f1336c] = null;
            return;
        }
        a(i13 > 8 ? i13 + (i13 >> 1) : 8);
        this.f1336c--;
        if (i12 > 0) {
            System.arraycopy(iArr, 0, this.f1334a, 0, i12);
            System.arraycopy(objArr, 0, this.f1335b, 0, i12);
        }
        int i16 = this.f1336c;
        if (i12 < i16) {
            int i17 = i12 + 1;
            System.arraycopy(iArr, i17, this.f1334a, i12, i16 - i12);
            System.arraycopy(objArr, i17, this.f1335b, i12, this.f1336c - i12);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f1336c != set.size()) {
                return false;
            }
            for (int i12 = 0; i12 < this.f1336c; i12++) {
                try {
                    if (!set.contains(this.f1335b[i12])) {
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
        int[] iArr = this.f1334a;
        int i12 = this.f1336c;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            i13 += iArr[i14];
        }
        return i13;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f1336c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f1337d == null) {
            this.f1337d = new b(this);
        }
        b bVar = this.f1337d;
        if (bVar.f1342b == null) {
            bVar.f1342b = new g.c();
        }
        return (Iterator<E>) bVar.f1342b.iterator();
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
        boolean z12 = false;
        for (int i12 = this.f1336c - 1; i12 >= 0; i12--) {
            if (!collection.contains(this.f1335b[i12])) {
                e(i12);
                z12 = true;
            }
        }
        return z12;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f1336c;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final Object[] toArray() {
        int i12 = this.f1336c;
        Object[] objArr = new Object[i12];
        System.arraycopy(this.f1335b, 0, objArr, 0, i12);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f1336c * 14);
        sb2.append('{');
        for (int i12 = 0; i12 < this.f1336c; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            Object obj = this.f1335b[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public c(int i12) {
        if (i12 == 0) {
            this.f1334a = f1328e;
            this.f1335b = f1329f;
        } else {
            a(i12);
        }
        this.f1336c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f1336c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f1336c));
        }
        System.arraycopy(this.f1335b, 0, tArr, 0, this.f1336c);
        int length = tArr.length;
        int i12 = this.f1336c;
        if (length > i12) {
            tArr[i12] = null;
        }
        return tArr;
    }
}
