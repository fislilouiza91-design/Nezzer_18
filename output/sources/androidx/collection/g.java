package androidx.collection;

import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class g<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public g<K, V>.b f1341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public g<K, V>.c f1342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public g<K, V>.e f1343c;

    public final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1347d = false;

        public a(int i12) {
            this.f1344a = i12;
            this.f1345b = g.this.d();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f1346c < this.f1345b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t7 = (T) g.this.b(this.f1346c, this.f1344a);
            this.f1346c++;
            this.f1347d = true;
            return t7;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f1347d) {
                throw new IllegalStateException();
            }
            int i12 = this.f1346c - 1;
            this.f1346c = i12;
            this.f1345b--;
            this.f1347d = false;
            g.this.h(i12);
        }
    }

    public final class b implements Set<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            for (Map.Entry<K, V> entry : collection) {
                gVar.g(entry.getKey(), entry.getValue());
            }
            return iD != gVar.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                g gVar = g.this;
                int iE = gVar.e(key);
                if (iE >= 0) {
                    Object objB = gVar.b(iE, 1);
                    Object value = entry.getValue();
                    return objB == value || (objB != null && objB.equals(value));
                }
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int iHashCode = 0;
            for (int iD = gVar.d() - 1; iD >= 0; iD--) {
                Object objB = gVar.b(iD, 0);
                Object objB2 = gVar.b(iD, 1);
                iHashCode += (objB == null ? 0 : objB.hashCode()) ^ (objB2 == null ? 0 : objB2.hashCode());
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k12) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Map<K, V> mapC = g.this.c();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!mapC.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int iHashCode = 0;
            for (int iD = gVar.d() - 1; iD >= 0; iD--) {
                Object objB = gVar.b(iD, 0);
                iHashCode += objB == null ? 0 : objB.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int iE = gVar.e(obj);
            if (iE < 0) {
                return false;
            }
            gVar.h(iE);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            Map<K, V> mapC = g.this.c();
            int size = mapC.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                mapC.remove(it.next());
            }
            return size != mapC.size();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return g.k(g.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(0, tArr);
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int iD = gVar.d();
            Object[] objArr = new Object[iD];
            for (int i12 = 0; i12 < iD; i12++) {
                objArr[i12] = gVar.b(i12, 0);
            }
            return objArr;
        }
    }

    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1351a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1353c = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1352b = -1;

        public d() {
            this.f1351a = g.this.d() - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f1353c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i12 = this.f1352b;
            g gVar = g.this;
            Object objB = gVar.b(i12, 0);
            if (key != objB && (key == null || !key.equals(objB))) {
                return false;
            }
            Object value = entry.getValue();
            Object objB2 = gVar.b(this.f1352b, 1);
            return value == objB2 || (value != null && value.equals(objB2));
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (!this.f1353c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (K) g.this.b(this.f1352b, 0);
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (!this.f1353c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) g.this.b(this.f1352b, 1);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f1352b < this.f1351a;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f1353c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i12 = this.f1352b;
            g gVar = g.this;
            Object objB = gVar.b(i12, 0);
            Object objB2 = gVar.b(this.f1352b, 1);
            return (objB == null ? 0 : objB.hashCode()) ^ (objB2 != null ? objB2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f1352b++;
            this.f1353c = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f1353c) {
                throw new IllegalStateException();
            }
            g.this.h(this.f1352b);
            this.f1352b--;
            this.f1351a--;
            this.f1353c = false;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v12) {
            if (this.f1353c) {
                return (V) g.this.i(this.f1352b, v12);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public static <T> boolean j(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static <K, V> boolean k(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void a();

    public abstract Object b(int i12, int i13);

    public abstract Map<K, V> c();

    public abstract int d();

    public abstract int e(Object obj);

    public abstract int f(Object obj);

    public abstract void g(K k12, V v12);

    public abstract void h(int i12);

    public abstract V i(int i12, V v12);

    public final Object[] l(int i12, Object[] objArr) {
        int iD = d();
        if (objArr.length < iD) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iD);
        }
        for (int i13 = 0; i13 < iD; i13++) {
            objArr[i13] = b(i13, i12);
        }
        if (objArr.length > iD) {
            objArr[iD] = null;
        }
        return objArr;
    }

    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v12) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.f(obj) >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int iF = gVar.f(obj);
            if (iF < 0) {
                return false;
            }
            gVar.h(iF);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            int i12 = 0;
            boolean z12 = false;
            while (i12 < iD) {
                if (collection.contains(gVar.b(i12, 1))) {
                    gVar.h(i12);
                    i12--;
                    iD--;
                    z12 = true;
                }
                i12++;
            }
            return z12;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            int i12 = 0;
            boolean z12 = false;
            while (i12 < iD) {
                if (!collection.contains(gVar.b(i12, 1))) {
                    gVar.h(i12);
                    i12--;
                    iD--;
                    z12 = true;
                }
                i12++;
            }
            return z12;
        }

        @Override // java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int iD = gVar.d();
            Object[] objArr = new Object[iD];
            for (int i12 = 0; i12 < iD; i12++) {
                objArr[i12] = gVar.b(i12, 1);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(1, tArr);
        }
    }
}
