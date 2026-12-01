package g1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f53303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f53304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f53305c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53306d = 0;

    public static class a<K, V> extends e<K, V> {
        @Override // g1.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f53310d;
        }

        @Override // g1.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f53309c;
        }
    }

    /* JADX INFO: renamed from: g1.b$b, reason: collision with other inner class name */
    public static class C0550b<K, V> extends e<K, V> {
        @Override // g1.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f53309c;
        }

        @Override // g1.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f53310d;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final K f53307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final V f53308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f53309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f53310d;

        public c(@NonNull K k12, @NonNull V v12) {
            this.f53307a = k12;
            this.f53308b = v12;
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
            return this.f53307a.equals(cVar.f53307a) && this.f53308b.equals(cVar.f53308b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final K getKey() {
            return this.f53307a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final V getValue() {
            return this.f53308b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f53307a.hashCode() ^ this.f53308b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v12) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f53307a + "=" + this.f53308b;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f53311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f53312b = true;

        public d() {
        }

        @Override // g1.b.f
        public final void b(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f53311a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f53310d;
                this.f53311a = cVar3;
                this.f53312b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f53312b) {
                return b.this.f53303a != null;
            }
            c<K, V> cVar = this.f53311a;
            return (cVar == null || cVar.f53309c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f53312b) {
                this.f53312b = false;
                this.f53311a = b.this.f53303a;
            } else {
                c<K, V> cVar = this.f53311a;
                this.f53311a = cVar != null ? cVar.f53309c : null;
            }
            return this.f53311a;
        }
    }

    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f53314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f53315b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f53314a = cVar2;
            this.f53315b = cVar;
        }

        @Override // g1.b.f
        public final void b(@NonNull c<K, V> cVar) {
            c<K, V> cVarD = null;
            if (this.f53314a == cVar && cVar == this.f53315b) {
                this.f53315b = null;
                this.f53314a = null;
            }
            c<K, V> cVar2 = this.f53314a;
            if (cVar2 == cVar) {
                this.f53314a = c(cVar2);
            }
            c<K, V> cVar3 = this.f53315b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f53314a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarD = d(cVar3);
                }
                this.f53315b = cVarD;
            }
        }

        public abstract c<K, V> c(c<K, V> cVar);

        public abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f53315b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f53315b;
            c<K, V> cVar2 = this.f53314a;
            this.f53315b = (cVar == cVar2 || cVar2 == null) ? null : d(cVar);
            return cVar;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static abstract class f<K, V> {
        public abstract void b(@NonNull c<K, V> cVar);
    }

    @Nullable
    public c<K, V> a(K k12) {
        c<K, V> cVar = this.f53303a;
        while (cVar != null && !cVar.f53307a.equals(k12)) {
            cVar = cVar.f53309c;
        }
        return cVar;
    }

    @NonNull
    public final b<K, V>.d b() {
        b<K, V>.d dVar = new d();
        this.f53305c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public V c(@NonNull K k12, @NonNull V v12) {
        c<K, V> cVarA = a(k12);
        if (cVarA != null) {
            return cVarA.f53308b;
        }
        c<K, V> cVar = new c<>(k12, v12);
        this.f53306d++;
        c<K, V> cVar2 = this.f53304b;
        if (cVar2 == null) {
            this.f53303a = cVar;
            this.f53304b = cVar;
            return null;
        }
        cVar2.f53309c = cVar;
        cVar.f53310d = cVar2;
        this.f53304b = cVar;
        return null;
    }

    public V d(@NonNull K k12) {
        c<K, V> cVarA = a(k12);
        if (cVarA == null) {
            return null;
        }
        this.f53306d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f53305c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().b(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f53310d;
        if (cVar != null) {
            cVar.f53309c = cVarA.f53309c;
        } else {
            this.f53303a = cVarA.f53309c;
        }
        c<K, V> cVar2 = cVarA.f53309c;
        if (cVar2 != null) {
            cVar2.f53310d = cVar;
        } else {
            this.f53304b = cVar;
        }
        cVarA.f53309c = null;
        cVarA.f53310d = null;
        return cVarA.f53308b;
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
        if (this.f53306d != bVar.f53306d) {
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
        a aVar = new a(this.f53303a, this.f53304b);
        this.f53305c.put(aVar, Boolean.FALSE);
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
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
    }
}
