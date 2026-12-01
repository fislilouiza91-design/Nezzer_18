package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class s<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f59084f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<s<K, V>.b> f59086b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f59087c = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile s<K, V>.d f59089e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0708a f59090a = new C0708a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f59091b = new b();

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.s$a$a, reason: collision with other inner class name */
        public static class C0708a implements Iterator<Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return a.f59090a;
            }
        }
    }

    public class b implements Comparable<s<K, V>.b>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f59092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f59093b;

        public b() {
            throw null;
        }

        public b(K k12, V v12) {
            this.f59092a = k12;
            this.f59093b = v12;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f59092a.compareTo(((b) obj).f59092a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k12 = this.f59092a;
                    if (k12 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k12.equals(key);
                    }
                    if (zEquals) {
                        V v12 = this.f59093b;
                        Object value = entry.getValue();
                        if (v12 == null) {
                            zEquals2 = value == null;
                        } else {
                            zEquals2 = v12.equals(value);
                        }
                        if (zEquals2) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f59092a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f59093b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k12 = this.f59092a;
            int iHashCode = k12 == null ? 0 : k12.hashCode();
            V v12 = this.f59093b;
            return (v12 != null ? v12.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v12) {
            int i12 = s.f59084f;
            s.this.c();
            V v13 = this.f59093b;
            this.f59093b = v12;
            return v13;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f59092a);
            String strValueOf2 = String.valueOf(this.f59093b);
            return b.b.a(strValueOf, "=", strValueOf2, new StringBuilder(strValueOf2.length() + strValueOf.length() + 1));
        }
    }

    public class c implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f59095a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f59096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f59097c;

        public c() {
        }

        public final Iterator<Map.Entry<K, V>> b() {
            if (this.f59097c == null) {
                this.f59097c = s.this.f59087c.entrySet().iterator();
            }
            return this.f59097c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59095a + 1 < s.this.f59086b.size() || b().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f59096b = true;
            int i12 = this.f59095a + 1;
            this.f59095a = i12;
            s sVar = s.this;
            return i12 < sVar.f59086b.size() ? sVar.f59086b.get(this.f59095a) : b().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f59096b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f59096b = false;
            int i12 = s.f59084f;
            s sVar = s.this;
            sVar.c();
            if (this.f59095a >= sVar.f59086b.size()) {
                b().remove();
                return;
            }
            int i13 = this.f59095a;
            this.f59095a = i13 - 1;
            sVar.g(i13);
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            s.this.f((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = s.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            s.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return s.this.size();
        }
    }

    public s(int i12) {
        this.f59085a = i12;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(K k12) {
        int i12;
        int i13;
        int i14;
        int iCompareTo;
        int size = this.f59086b.size();
        int i15 = size - 1;
        if (i15 < 0) {
            i12 = 0;
            while (i12 <= i15) {
                i14 = (i12 + i15) / 2;
                iCompareTo = k12.compareTo(this.f59086b.get(i14).f59092a);
                if (iCompareTo < 0) {
                    i15 = i14 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i14;
                    }
                    i12 = i14 + 1;
                }
            }
            i13 = i12 + 1;
        } else {
            int iCompareTo2 = k12.compareTo(this.f59086b.get(i15).f59092a);
            if (iCompareTo2 > 0) {
                i13 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i15;
                }
                i12 = 0;
                while (i12 <= i15) {
                    i14 = (i12 + i15) / 2;
                    iCompareTo = k12.compareTo(this.f59086b.get(i14).f59092a);
                    if (iCompareTo < 0) {
                        i15 = i14 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i14;
                        }
                        i12 = i14 + 1;
                    }
                }
                i13 = i12 + 1;
            }
        }
        return -i13;
    }

    public final void c() {
        if (this.f59088d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (!this.f59086b.isEmpty()) {
            this.f59086b.clear();
        }
        if (this.f59087c.isEmpty()) {
            return;
        }
        this.f59087c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f59087c.containsKey(comparable);
    }

    public final Iterable<Map.Entry<K, V>> d() {
        return this.f59087c.isEmpty() ? a.f59091b : this.f59087c.entrySet();
    }

    public final SortedMap<K, V> e() {
        c();
        if (this.f59087c.isEmpty() && !(this.f59087c instanceof TreeMap)) {
            this.f59087c = new TreeMap();
        }
        return (SortedMap) this.f59087c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f59089e == null) {
            this.f59089e = new d();
        }
        return this.f59089e;
    }

    public final V f(K k12, V v12) {
        c();
        int iA = a(k12);
        if (iA >= 0) {
            return this.f59086b.get(iA).setValue(v12);
        }
        c();
        boolean zIsEmpty = this.f59086b.isEmpty();
        int i12 = this.f59085a;
        if (zIsEmpty && !(this.f59086b instanceof ArrayList)) {
            this.f59086b = new ArrayList(i12);
        }
        int i13 = -(iA + 1);
        if (i13 >= i12) {
            return e().put(k12, v12);
        }
        if (this.f59086b.size() == i12) {
            s<K, V>.b bVarRemove = this.f59086b.remove(i12 - 1);
            e().put(bVarRemove.f59092a, bVarRemove.f59093b);
        }
        this.f59086b.add(i13, new b(k12, v12));
        return null;
    }

    public final V g(int i12) {
        c();
        V v12 = this.f59086b.remove(i12).f59093b;
        if (!this.f59087c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = e().entrySet().iterator();
            List<s<K, V>.b> list = this.f59086b;
            Map.Entry<K, V> next = it.next();
            list.add(new b(next.getKey(), next.getValue()));
            it.remove();
        }
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f59086b.get(iA).f59093b : this.f59087c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        c();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
        }
        if (this.f59087c.isEmpty()) {
            return null;
        }
        return this.f59087c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f59087c.size() + this.f59086b.size();
    }
}
