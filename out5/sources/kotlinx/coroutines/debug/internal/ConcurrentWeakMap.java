package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.g;
import kotlin.collections.h;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.internal.c0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
public final class ConcurrentWeakMap<K, V> extends g<K, V> {

    @NotNull
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");

    @NotNull
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core");

    @Volatile
    private volatile int _size;

    @Nullable
    public final ReferenceQueue<K> a;

    @Volatile
    @Nullable
    private volatile Object core;

    public final class a {

        @NotNull
        public static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load");
        public final int a;
        public final int b;
        public final int c;

        @NotNull
        public final AtomicReferenceArray d;

        @NotNull
        public final AtomicReferenceArray e;

        @Volatile
        private volatile int load;

        /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
        public final class C0111a<E> implements Iterator<E>, lv1.a {

            @NotNull
            public final Lambda a;
            public int b = -1;
            public K c;
            public V d;

            /* JADX WARN: Multi-variable type inference failed */
            public C0111a(p<? super K, ? super V, ? extends E> pVar) {
                this.a = (Lambda) pVar;
                c();
            }

            public final void c() {
                K k;
                while (true) {
                    int i = this.b + 1;
                    this.b = i;
                    ConcurrentWeakMap<K, V>.a aVar = a.this;
                    if (i >= aVar.a) {
                        return;
                    }
                    d dVar = (d) aVar.d.get(i);
                    if (dVar != null && (k = (K) dVar.get()) != null) {
                        this.c = k;
                        Object obj = (V) aVar.e.get(this.b);
                        if (obj instanceof e) {
                            obj = (V) ((e) obj).a;
                        }
                        if (obj != null) {
                            this.d = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.b < a.this.a;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.Lambda, kv1.p] */
            @Override // java.util.Iterator
            public final E next() {
                if (this.b >= a.this.a) {
                    throw new NoSuchElementException();
                }
                K k = this.c;
                if (k == null) {
                    i.o("key");
                    throw null;
                }
                V v = this.d;
                if (v == null) {
                    i.o("value");
                    throw null;
                }
                E e = (E) this.a.invoke(k, v);
                c();
                return e;
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("not implemented");
            }
        }

        public a(int i) {
            this.a = i;
            this.b = Integer.numberOfLeadingZeros(i) + 1;
            this.c = (i * 2) / 3;
            this.d = new AtomicReferenceArray(i);
            this.e = new AtomicReferenceArray(i);
        }

        @Nullable
        public final Object a(@NotNull K k, @Nullable V v, @Nullable d<K> dVar) {
            boolean z;
            int i;
            int iHashCode = (k.hashCode() * (-1640531527)) >>> this.b;
            boolean z2 = false;
            loop0: while (true) {
                AtomicReferenceArray atomicReferenceArray = this.d;
                d dVar2 = (d) atomicReferenceArray.get(iHashCode);
                c0 c0Var = kotlinx.coroutines.debug.internal.a.a;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
                if (dVar2 != null) {
                    Object obj = dVar2.get();
                    if (k.equals(obj)) {
                        if (!z2) {
                            break;
                        }
                        atomicIntegerFieldUpdater.decrementAndGet(this);
                        break;
                    }
                    if (obj == null) {
                        c(iHashCode);
                    }
                    if (iHashCode == 0) {
                        iHashCode = this.a;
                    }
                    iHashCode--;
                } else {
                    if (v == null) {
                        return null;
                    }
                    if (z2) {
                        z = z2;
                    } else {
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.c) {
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    if (dVar == null) {
                        dVar = new d<>(k, ConcurrentWeakMap.this.a);
                    }
                    d<K> dVar3 = dVar;
                    do {
                        if (atomicReferenceArray.compareAndSet(iHashCode, null, dVar3)) {
                            break loop0;
                        }
                    } while (atomicReferenceArray.get(iHashCode) == null);
                    z2 = z;
                    dVar = dVar3;
                }
                return c0Var;
            }
            while (true) {
                AtomicReferenceArray atomicReferenceArray2 = this.e;
                Object obj2 = atomicReferenceArray2.get(iHashCode);
                if (obj2 instanceof e) {
                    return c0Var;
                }
                while (!atomicReferenceArray2.compareAndSet(iHashCode, obj2, v)) {
                    if (atomicReferenceArray2.get(iHashCode) != obj2) {
                    }
                }
                return obj2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final ConcurrentWeakMap<K, V>.a b() {
            Object obj;
            while (true) {
                ConcurrentWeakMap<K, V> concurrentWeakMap = ConcurrentWeakMap.this;
                int size = concurrentWeakMap.size();
                if (size < 4) {
                    size = 4;
                }
                ConcurrentWeakMap<K, V>.a aVar = (ConcurrentWeakMap<K, V>.a) concurrentWeakMap.new a(Integer.highestOneBit(size) * 4);
                for (int i = 0; i < this.a; i++) {
                    d dVar = (d) this.d.get(i);
                    Object obj2 = dVar != null ? dVar.get() : null;
                    if (dVar != null && obj2 == null) {
                        c(i);
                    }
                    while (true) {
                        AtomicReferenceArray atomicReferenceArray = this.e;
                        obj = atomicReferenceArray.get(i);
                        if (obj instanceof e) {
                            obj = ((e) obj).a;
                            break;
                        }
                        e eVar = obj == null ? kotlinx.coroutines.debug.internal.a.b : obj.equals(Boolean.TRUE) ? kotlinx.coroutines.debug.internal.a.c : new e(obj);
                        do {
                            if (atomicReferenceArray.compareAndSet(i, obj, eVar)) {
                                break;
                            }
                        } while (atomicReferenceArray.get(i) == obj);
                    }
                    if (obj2 == null || obj == null || aVar.a(obj2, obj, dVar) != kotlinx.coroutines.debug.internal.a.a) {
                    }
                }
                return aVar;
            }
        }

        public final void c(int i) {
            while (true) {
                AtomicReferenceArray atomicReferenceArray = this.e;
                Object obj = atomicReferenceArray.get(i);
                if (obj == null || (obj instanceof e)) {
                    return;
                }
                do {
                    if (atomicReferenceArray.compareAndSet(i, obj, null)) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ConcurrentWeakMap.b;
                        ConcurrentWeakMap<K, V> concurrentWeakMap = ConcurrentWeakMap.this;
                        concurrentWeakMap.getClass();
                        ConcurrentWeakMap.b.decrementAndGet(concurrentWeakMap);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == obj);
            }
        }
    }

    public static final class b<K, V> implements Map.Entry<K, V>, lv1.a {
        public final K a;
        public final V b;

        public b(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            throw new UnsupportedOperationException("not implemented");
        }
    }

    public final class c<E> extends h<E> {

        @NotNull
        public final Lambda a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(p<? super K, ? super V, ? extends E> pVar) {
            this.a = (Lambda) pVar;
        }

        @Override // kotlin.collections.h, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(E e) {
            throw new UnsupportedOperationException("not implemented");
        }

        @Override // kotlin.collections.h
        public final int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.Lambda, kv1.p] */
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public final Iterator<E> iterator() {
            a aVar = (a) ConcurrentWeakMap.c.get(ConcurrentWeakMap.this);
            aVar.getClass();
            return aVar.new C0111a(this.a);
        }
    }

    public ConcurrentWeakMap() {
        this(false);
    }

    @Override // kotlin.collections.g
    @NotNull
    public final Set<Map.Entry<K, V>> a() {
        return new c(new p<K, V, Map.Entry<K, V>>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            @Override // kv1.p
            @NotNull
            public final Map.Entry<K, V> invoke(@NotNull K k, @NotNull V v) {
                return new ConcurrentWeakMap.b(k, v);
            }
        });
    }

    @Override // kotlin.collections.g
    @NotNull
    public final Set<K> c() {
        return new c(new p<K, V, K>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // kv1.p
            @NotNull
            public final K invoke(@NotNull K k, @NotNull V v) {
                return k;
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Iterator it = ((c) c()).iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final synchronized V d(K k, V v) {
        V v2;
        a aVarB = (a) c.get(this);
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a.g;
            v2 = (V) aVarB.a(k, v, null);
            if (v2 == kotlinx.coroutines.debug.internal.a.a) {
                aVarB = aVarB.b();
                c.set(this, aVarB);
            }
        }
        return v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public final V get(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        a aVar = (a) c.get(this);
        aVar.getClass();
        int iHashCode = (obj.hashCode() * (-1640531527)) >>> aVar.b;
        while (true) {
            d dVar = (d) aVar.d.get(iHashCode);
            if (dVar == null) {
                return null;
            }
            Object obj2 = dVar.get();
            if (obj.equals(obj2)) {
                V v = (V) aVar.e.get(iHashCode);
                return v instanceof e ? (V) ((e) v).a : v;
            }
            if (obj2 == null) {
                aVar.c(iHashCode);
            }
            if (iHashCode == 0) {
                iHashCode = aVar.a;
            }
            iHashCode--;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public final V put(@NotNull K k, @NotNull V v) {
        a aVar = (a) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a.g;
        V vD = (V) aVar.a(k, v, null);
        if (vD == kotlinx.coroutines.debug.internal.a.a) {
            vD = d(k, v);
        }
        if (vD == null) {
            b.incrementAndGet(this);
        }
        return vD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public final V remove(@Nullable Object obj) {
        if (obj == 0) {
            return null;
        }
        a aVar = (a) c.get(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a.g;
        V vD = (V) aVar.a(obj, null, null);
        if (vD == kotlinx.coroutines.debug.internal.a.a) {
            vD = d(obj, null);
        }
        if (vD != null) {
            b.decrementAndGet(this);
        }
        return vD;
    }

    public ConcurrentWeakMap(boolean z) {
        this.core = new a(16);
        this.a = z ? new ReferenceQueue<>() : null;
    }
}
