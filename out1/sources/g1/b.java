package g1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f13420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f13421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f13422c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13423d = 0;

    public static class a<K, V> extends e<K, V> {
        @Override // g1.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f13427d;
        }

        @Override // g1.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f13426c;
        }
    }

    /* JADX INFO: renamed from: g1.b$b, reason: collision with other inner class name */
    public static class C0120b<K, V> extends e<K, V> {
        @Override // g1.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f13426c;
        }

        @Override // g1.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f13427d;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final K f13424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final V f13425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f13426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f13427d;

        public c(@NonNull K k10, @NonNull V v10) {
            this.f13424a = k10;
            this.f13425b = v10;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f13424a.equals(cVar.f13424a) && this.f13425b.equals(cVar.f13425b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final K getKey() {
            return this.f13424a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final V getValue() {
            return this.f13425b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f13424a.hashCode() ^ this.f13425b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f13424a + "=" + this.f13425b;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f13428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13429b = true;

        public d() {
        }

        @Override // g1.b.f
        public final void b(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f13428a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f13427d;
                this.f13428a = cVar3;
                this.f13429b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f13429b) {
                return b.this.f13420a != null;
            }
            c<K, V> cVar = this.f13428a;
            return (cVar == null || cVar.f13426c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f13429b) {
                this.f13429b = false;
                this.f13428a = b.this.f13420a;
            } else {
                c<K, V> cVar = this.f13428a;
                this.f13428a = cVar != null ? cVar.f13426c : null;
            }
            return this.f13428a;
        }
    }

    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f13431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f13432b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f13431a = cVar2;
            this.f13432b = cVar;
        }

        @Override // g1.b.f
        public final void b(@NonNull c<K, V> cVar) {
            c<K, V> cVarD = null;
            if (this.f13431a == cVar && cVar == this.f13432b) {
                this.f13432b = null;
                this.f13431a = null;
            }
            c<K, V> cVar2 = this.f13431a;
            if (cVar2 == cVar) {
                this.f13431a = c(cVar2);
            }
            c<K, V> cVar3 = this.f13432b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f13431a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarD = d(cVar3);
                }
                this.f13432b = cVarD;
            }
        }

        public abstract c<K, V> c(c<K, V> cVar);

        public abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f13432b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f13432b;
            c<K, V> cVar2 = this.f13431a;
            this.f13432b = (cVar == cVar2 || cVar2 == null) ? null : d(cVar);
            return cVar;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static abstract class f<K, V> {
        public abstract void b(@NonNull c<K, V> cVar);
    }

    @Nullable
    public c<K, V> a(K k10) {
        c<K, V> cVar = this.f13420a;
        while (cVar != null && !cVar.f13424a.equals(k10)) {
            cVar = cVar.f13426c;
        }
        return cVar;
    }

    @NonNull
    public final b<K, V>.d b() {
        b<K, V>.d dVar = new d();
        this.f13422c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public V c(@NonNull K k10, @NonNull V v10) {
        c<K, V> cVarA = a(k10);
        if (cVarA != null) {
            return cVarA.f13425b;
        }
        c<K, V> cVar = new c<>(k10, v10);
        this.f13423d++;
        c<K, V> cVar2 = this.f13421b;
        if (cVar2 == null) {
            this.f13420a = cVar;
            this.f13421b = cVar;
            return null;
        }
        cVar2.f13426c = cVar;
        cVar.f13427d = cVar2;
        this.f13421b = cVar;
        return null;
    }

    public V d(@NonNull K k10) {
        c<K, V> cVarA = a(k10);
        if (cVarA == null) {
            return null;
        }
        this.f13423d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f13422c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().b(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f13427d;
        if (cVar != null) {
            cVar.f13426c = cVarA.f13426c;
        } else {
            this.f13420a = cVarA.f13426c;
        }
        c<K, V> cVar2 = cVarA.f13426c;
        if (cVar2 != null) {
            cVar2.f13427d = cVar;
        } else {
            this.f13421b = cVar;
        }
        cVarA.f13426c = null;
        cVarA.f13427d = null;
        return cVarA.f13425b;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f13423d != bVar.f13423d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    @NonNull
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f13420a, this.f13421b);
        this.f13422c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
