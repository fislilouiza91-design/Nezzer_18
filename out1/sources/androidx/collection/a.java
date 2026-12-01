package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.g.b;
import androidx.collection.g.c;
import androidx.collection.g.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {

    @Nullable
    g<K, V> mCollections;

    /* JADX INFO: renamed from: androidx.collection.a$a, reason: collision with other inner class name */
    public class C0008a extends g<K, V> {
        public C0008a() {
        }

        @Override // androidx.collection.g
        public final void a() {
            a.this.clear();
        }

        @Override // androidx.collection.g
        public final Object b(int i10, int i11) {
            return a.this.mArray[(i10 << 1) + i11];
        }

        @Override // androidx.collection.g
        public final Map<K, V> c() {
            return a.this;
        }

        @Override // androidx.collection.g
        public final int d() {
            return a.this.mSize;
        }

        @Override // androidx.collection.g
        public final int e(Object obj) {
            return a.this.indexOfKey(obj);
        }

        @Override // androidx.collection.g
        public final int f(Object obj) {
            return a.this.indexOfValue(obj);
        }

        @Override // androidx.collection.g
        public final void g(K k10, V v10) {
            a.this.put(k10, v10);
        }

        @Override // androidx.collection.g
        public final void h(int i10) {
            a.this.removeAt(i10);
        }

        @Override // androidx.collection.g
        public final V i(int i10, V v10) {
            return a.this.setValueAt(i10, v10);
        }
    }

    public a() {
    }

    private g<K, V> getCollection() {
        if (this.mCollections == null) {
            this.mCollections = new C0008a();
        }
        return this.mCollections;
    }

    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> collection = getCollection();
        if (collection.f813a == null) {
            collection.f813a = collection.new b();
        }
        return collection.f813a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> collection = getCollection();
        if (collection.f814b == null) {
            collection.f814b = collection.new c();
        }
        return collection.f814b;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        ensureCapacity(map.size() + this.mSize);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean removeAll(@NonNull Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean retainAll(@NonNull Collection<?> collection) {
        return g.k(this, collection);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> collection = getCollection();
        if (collection.f815c == null) {
            collection.f815c = collection.new e();
        }
        return collection.f815c;
    }

    public a(int i10) {
        super(i10);
    }

    public a(h hVar) {
        super(hVar);
    }
}
