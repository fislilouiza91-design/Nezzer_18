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
    public class C0019a extends g<K, V> {
        public C0019a() {
        }

        @Override // androidx.collection.g
        public final void a() {
            a.this.clear();
        }

        @Override // androidx.collection.g
        public final Object b(int i12, int i13) {
            return a.this.mArray[(i12 << 1) + i13];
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
        public final void g(K k12, V v12) {
            a.this.put(k12, v12);
        }

        @Override // androidx.collection.g
        public final void h(int i12) {
            a.this.removeAt(i12);
        }

        @Override // androidx.collection.g
        public final V i(int i12, V v12) {
            return a.this.setValueAt(i12, v12);
        }
    }

    public a() {
    }

    private g<K, V> getCollection() {
        if (this.mCollections == null) {
            this.mCollections = new C0019a();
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
        if (collection.f1341a == null) {
            collection.f1341a = collection.new b();
        }
        return collection.f1341a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> collection = getCollection();
        if (collection.f1342b == null) {
            collection.f1342b = collection.new c();
        }
        return collection.f1342b;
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
        if (collection.f1343c == null) {
            collection.f1343c = collection.new e();
        }
        return collection.f1343c;
    }

    public a(int i12) {
        super(i12);
    }

    public a(h hVar) {
        super(hVar);
    }
}
