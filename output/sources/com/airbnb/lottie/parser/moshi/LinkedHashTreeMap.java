package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.c entrySet;
    final f<K, V> header;
    private LinkedHashTreeMap<K, V>.d keySet;
    int modCount;
    int size;
    f<K, V>[] table;
    int threshold;

    public static class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f8639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8642d;

        public final void a(f<K, V> fVar) {
            fVar.f8651c = null;
            fVar.f8649a = null;
            fVar.f8650b = null;
            fVar.f8657i = 1;
            int i12 = this.f8640b;
            if (i12 > 0) {
                int i13 = this.f8642d;
                if ((i13 & 1) == 0) {
                    this.f8642d = i13 + 1;
                    this.f8640b = i12 - 1;
                    this.f8641c++;
                }
            }
            fVar.f8649a = this.f8639a;
            this.f8639a = fVar;
            int i14 = this.f8642d;
            int i15 = i14 + 1;
            this.f8642d = i15;
            int i16 = this.f8640b;
            if (i16 > 0 && (i15 & 1) == 0) {
                this.f8642d = i14 + 2;
                this.f8640b = i16 - 1;
                this.f8641c++;
            }
            int i17 = 4;
            while (true) {
                int i18 = i17 - 1;
                if ((this.f8642d & i18) != i18) {
                    return;
                }
                int i19 = this.f8641c;
                if (i19 == 0) {
                    f<K, V> fVar2 = this.f8639a;
                    f<K, V> fVar3 = fVar2.f8649a;
                    f<K, V> fVar4 = fVar3.f8649a;
                    fVar3.f8649a = fVar4.f8649a;
                    this.f8639a = fVar3;
                    fVar3.f8650b = fVar4;
                    fVar3.f8651c = fVar2;
                    fVar3.f8657i = fVar2.f8657i + 1;
                    fVar4.f8649a = fVar3;
                    fVar2.f8649a = fVar3;
                } else if (i19 == 1) {
                    f<K, V> fVar5 = this.f8639a;
                    f<K, V> fVar6 = fVar5.f8649a;
                    this.f8639a = fVar6;
                    fVar6.f8651c = fVar5;
                    fVar6.f8657i = fVar5.f8657i + 1;
                    fVar5.f8649a = fVar6;
                    this.f8641c = 0;
                } else if (i19 == 2) {
                    this.f8641c = 0;
                }
                i17 *= 2;
            }
        }
    }

    public final class c extends AbstractSet<Map.Entry<K, V>> {

        public class a extends LinkedHashTreeMap<K, V>.e<Map.Entry<K, V>> {
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            LinkedHashTreeMap linkedHashTreeMap;
            f<K, V> fVarFindByEntry;
            if (!(obj instanceof Map.Entry) || (fVarFindByEntry = (linkedHashTreeMap = LinkedHashTreeMap.this).findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            linkedHashTreeMap.removeInternal(fVarFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public final class d extends AbstractSet<K> {

        public class a extends LinkedHashTreeMap<K, V>.e<K> {
            @Override // com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.e, java.util.Iterator
            public final K next() {
                return b().f8654f;
            }
        }

        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f8645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<K, V> f8646b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8647c;

        public e() {
            this.f8645a = LinkedHashTreeMap.this.header.f8652d;
            this.f8647c = LinkedHashTreeMap.this.modCount;
        }

        public final f<K, V> b() {
            f<K, V> fVar = this.f8645a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (fVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f8647c) {
                throw new ConcurrentModificationException();
            }
            this.f8645a = fVar.f8652d;
            this.f8646b = fVar;
            return fVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8645a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public final void remove() {
            f<K, V> fVar = this.f8646b;
            if (fVar == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            linkedHashTreeMap.removeInternal(fVar, true);
            this.f8646b = null;
            this.f8647c = linkedHashTreeMap.modCount;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        f<K, V>[] fVarArrDoubleCapacity = doubleCapacity(this.table);
        this.table = fVarArrDoubleCapacity;
        this.threshold = (fVarArrDoubleCapacity.length / 4) + (fVarArrDoubleCapacity.length / 2);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(f<K, V> fVar, boolean z12) {
        while (fVar != null) {
            f<K, V> fVar2 = fVar.f8650b;
            f<K, V> fVar3 = fVar.f8651c;
            int i12 = fVar2 != null ? fVar2.f8657i : 0;
            int i13 = fVar3 != null ? fVar3.f8657i : 0;
            int i14 = i12 - i13;
            if (i14 == -2) {
                f<K, V> fVar4 = fVar3.f8650b;
                f<K, V> fVar5 = fVar3.f8651c;
                int i15 = (fVar4 != null ? fVar4.f8657i : 0) - (fVar5 != null ? fVar5.f8657i : 0);
                if (i15 == -1 || (i15 == 0 && !z12)) {
                    rotateLeft(fVar);
                } else {
                    rotateRight(fVar3);
                    rotateLeft(fVar);
                }
                if (z12) {
                    return;
                }
            } else if (i14 == 2) {
                f<K, V> fVar6 = fVar2.f8650b;
                f<K, V> fVar7 = fVar2.f8651c;
                int i16 = (fVar6 != null ? fVar6.f8657i : 0) - (fVar7 != null ? fVar7.f8657i : 0);
                if (i16 == 1 || (i16 == 0 && !z12)) {
                    rotateRight(fVar);
                } else {
                    rotateLeft(fVar2);
                    rotateRight(fVar);
                }
                if (z12) {
                    return;
                }
            } else if (i14 == 0) {
                fVar.f8657i = i12 + 1;
                if (z12) {
                    return;
                }
            } else {
                fVar.f8657i = Math.max(i12, i13) + 1;
                if (!z12) {
                    return;
                }
            }
            fVar = fVar.f8649a;
        }
    }

    private void replaceInParent(f<K, V> fVar, f<K, V> fVar2) {
        f<K, V> fVar3 = fVar.f8649a;
        fVar.f8649a = null;
        if (fVar2 != null) {
            fVar2.f8649a = fVar3;
        }
        if (fVar3 == null) {
            f<K, V>[] fVarArr = this.table;
            fVarArr[fVar.f8655g & (fVarArr.length - 1)] = fVar2;
        } else if (fVar3.f8650b == fVar) {
            fVar3.f8650b = fVar2;
        } else {
            fVar3.f8651c = fVar2;
        }
    }

    private void rotateLeft(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.f8650b;
        f<K, V> fVar3 = fVar.f8651c;
        f<K, V> fVar4 = fVar3.f8650b;
        f<K, V> fVar5 = fVar3.f8651c;
        fVar.f8651c = fVar4;
        if (fVar4 != null) {
            fVar4.f8649a = fVar;
        }
        replaceInParent(fVar, fVar3);
        fVar3.f8650b = fVar;
        fVar.f8649a = fVar3;
        int iMax = Math.max(fVar2 != null ? fVar2.f8657i : 0, fVar4 != null ? fVar4.f8657i : 0) + 1;
        fVar.f8657i = iMax;
        fVar3.f8657i = Math.max(iMax, fVar5 != null ? fVar5.f8657i : 0) + 1;
    }

    private void rotateRight(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.f8650b;
        f<K, V> fVar3 = fVar.f8651c;
        f<K, V> fVar4 = fVar2.f8650b;
        f<K, V> fVar5 = fVar2.f8651c;
        fVar.f8650b = fVar5;
        if (fVar5 != null) {
            fVar5.f8649a = fVar;
        }
        replaceInParent(fVar, fVar2);
        fVar2.f8651c = fVar;
        fVar.f8649a = fVar2;
        int iMax = Math.max(fVar3 != null ? fVar3.f8657i : 0, fVar5 != null ? fVar5.f8657i : 0) + 1;
        fVar.f8657i = iMax;
        fVar2.f8657i = Math.max(iMax, fVar4 != null ? fVar4.f8657i : 0) + 1;
    }

    private static int secondaryHash(int i12) {
        int i13 = i12 ^ ((i12 >>> 20) ^ (i12 >>> 12));
        return (i13 >>> 4) ^ ((i13 >>> 7) ^ i13);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        f<K, V> fVar = this.header;
        f<K, V> fVar2 = fVar.f8652d;
        while (fVar2 != fVar) {
            f<K, V> fVar3 = fVar2.f8652d;
            fVar2.f8653e = null;
            fVar2.f8652d = null;
            fVar2 = fVar3;
        }
        fVar.f8653e = fVar;
        fVar.f8652d = fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.c cVar = this.entrySet;
        if (cVar != null) {
            return cVar;
        }
        LinkedHashTreeMap<K, V>.c cVar2 = new c();
        this.entrySet = cVar2;
        return cVar2;
    }

    public f<K, V> find(K k12, boolean z12) {
        int i12;
        f<K, V> fVar;
        Comparator<? super K> comparator = this.comparator;
        f<K, V>[] fVarArr = this.table;
        int iSecondaryHash = secondaryHash(k12.hashCode());
        int length = (fVarArr.length - 1) & iSecondaryHash;
        f<K, V> fVar2 = fVarArr[length];
        if (fVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k12 : null;
            while (true) {
                K k13 = fVar2.f8654f;
                int iCompareTo = comparable != null ? comparable.compareTo(k13) : comparator.compare(k12, k13);
                if (iCompareTo == 0) {
                    return fVar2;
                }
                f<K, V> fVar3 = iCompareTo < 0 ? fVar2.f8650b : fVar2.f8651c;
                if (fVar3 == null) {
                    i12 = iCompareTo;
                    break;
                }
                fVar2 = fVar3;
            }
        } else {
            i12 = 0;
        }
        if (!z12) {
            return null;
        }
        f<K, V> fVar4 = this.header;
        if (fVar2 != null) {
            f<K, V> fVar5 = fVar2;
            fVar = new f<>(fVar5, k12, iSecondaryHash, fVar4, fVar4.f8653e);
            if (i12 < 0) {
                fVar5.f8650b = fVar;
            } else {
                fVar5.f8651c = fVar;
            }
            rebalance(fVar5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k12 instanceof Comparable)) {
                throw new ClassCastException(k12.getClass().getName().concat(" is not Comparable"));
            }
            fVar = new f<>(fVar2, k12, iSecondaryHash, fVar4, fVar4.f8653e);
            fVarArr[length] = fVar;
        }
        int i13 = this.size;
        this.size = i13 + 1;
        if (i13 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return fVar;
    }

    public f<K, V> findByEntry(Map.Entry<?, ?> entry) {
        f<K, V> fVarFindByObject = findByObject(entry.getKey());
        if (fVarFindByObject == null || !equal(fVarFindByObject.f8656h, entry.getValue())) {
            return null;
        }
        return fVarFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f<K, V> findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        f<K, V> fVarFindByObject = findByObject(obj);
        if (fVarFindByObject != null) {
            return fVarFindByObject.f8656h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.d dVar = this.keySet;
        if (dVar != null) {
            return dVar;
        }
        LinkedHashTreeMap<K, V>.d dVar2 = new d();
        this.keySet = dVar2;
        return dVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k12, V v12) {
        if (k12 == null) {
            throw new NullPointerException("key == null");
        }
        f<K, V> fVarFind = find(k12, true);
        V v13 = fVarFind.f8656h;
        fVarFind.f8656h = v12;
        return v13;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        f<K, V> fVarRemoveInternalByKey = removeInternalByKey(obj);
        if (fVarRemoveInternalByKey != null) {
            return fVarRemoveInternalByKey.f8656h;
        }
        return null;
    }

    public void removeInternal(f<K, V> fVar, boolean z12) {
        f<K, V> fVar2;
        f<K, V> fVar3;
        int i12;
        if (z12) {
            f<K, V> fVar4 = fVar.f8653e;
            fVar4.f8652d = fVar.f8652d;
            fVar.f8652d.f8653e = fVar4;
            fVar.f8653e = null;
            fVar.f8652d = null;
        }
        f<K, V> fVar5 = fVar.f8650b;
        f<K, V> fVar6 = fVar.f8651c;
        f<K, V> fVar7 = fVar.f8649a;
        int i13 = 0;
        if (fVar5 == null || fVar6 == null) {
            if (fVar5 != null) {
                replaceInParent(fVar, fVar5);
                fVar.f8650b = null;
            } else if (fVar6 != null) {
                replaceInParent(fVar, fVar6);
                fVar.f8651c = null;
            } else {
                replaceInParent(fVar, null);
            }
            rebalance(fVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (fVar5.f8657i > fVar6.f8657i) {
            f<K, V> fVar8 = fVar5.f8651c;
            while (true) {
                f<K, V> fVar9 = fVar8;
                fVar3 = fVar5;
                fVar5 = fVar9;
                if (fVar5 == null) {
                    break;
                } else {
                    fVar8 = fVar5.f8651c;
                }
            }
        } else {
            f<K, V> fVar10 = fVar6.f8650b;
            while (true) {
                fVar2 = fVar6;
                fVar6 = fVar10;
                if (fVar6 == null) {
                    break;
                } else {
                    fVar10 = fVar6.f8650b;
                }
            }
            fVar3 = fVar2;
        }
        removeInternal(fVar3, false);
        f<K, V> fVar11 = fVar.f8650b;
        if (fVar11 != null) {
            i12 = fVar11.f8657i;
            fVar3.f8650b = fVar11;
            fVar11.f8649a = fVar3;
            fVar.f8650b = null;
        } else {
            i12 = 0;
        }
        f<K, V> fVar12 = fVar.f8651c;
        if (fVar12 != null) {
            i13 = fVar12.f8657i;
            fVar3.f8651c = fVar12;
            fVar12.f8649a = fVar3;
            fVar.f8651c = null;
        }
        fVar3.f8657i = Math.max(i12, i13) + 1;
        replaceInParent(fVar, fVar3);
    }

    public f<K, V> removeInternalByKey(Object obj) {
        f<K, V> fVarFindByObject = findByObject(obj);
        if (fVarFindByObject != null) {
            removeInternal(fVarFindByObject, true);
        }
        return fVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new f<>();
        this.table = new f[16];
        this.threshold = 12;
    }

    public static <K, V> f<K, V>[] doubleCapacity(f<K, V>[] fVarArr) {
        f<K, V> fVar;
        f<K, V> fVar2;
        f<K, V> fVar3;
        int length = fVarArr.length;
        f<K, V>[] fVarArr2 = new f[length * 2];
        b bVar = new b();
        b bVar2 = new b();
        for (int i12 = 0; i12 < length; i12++) {
            f<K, V> fVar4 = fVarArr[i12];
            if (fVar4 != null) {
                f<K, V> fVar5 = null;
                f<K, V> fVar6 = null;
                for (f<K, V> fVar7 = fVar4; fVar7 != null; fVar7 = fVar7.f8650b) {
                    fVar7.f8649a = fVar6;
                    fVar6 = fVar7;
                }
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (fVar6 != null) {
                        f<K, V> fVar8 = fVar6.f8649a;
                        fVar6.f8649a = null;
                        f<K, V> fVar9 = fVar6.f8651c;
                        while (true) {
                            f<K, V> fVar10 = fVar9;
                            fVar = fVar8;
                            fVar8 = fVar10;
                            if (fVar8 == null) {
                                break;
                            }
                            fVar8.f8649a = fVar;
                            fVar9 = fVar8.f8650b;
                        }
                    } else {
                        fVar = fVar6;
                        fVar6 = null;
                    }
                    if (fVar6 == null) {
                        break;
                    }
                    if ((fVar6.f8655g & length) == 0) {
                        i13++;
                    } else {
                        i14++;
                    }
                    fVar6 = fVar;
                }
                bVar.f8640b = ((Integer.highestOneBit(i13) * 2) - 1) - i13;
                bVar.f8642d = 0;
                bVar.f8641c = 0;
                bVar.f8639a = null;
                bVar2.f8640b = ((Integer.highestOneBit(i14) * 2) - 1) - i14;
                bVar2.f8642d = 0;
                bVar2.f8641c = 0;
                bVar2.f8639a = null;
                f<K, V> fVar11 = null;
                while (fVar4 != null) {
                    fVar4.f8649a = fVar11;
                    fVar11 = fVar4;
                    fVar4 = fVar4.f8650b;
                }
                while (true) {
                    if (fVar11 != null) {
                        f<K, V> fVar12 = fVar11.f8649a;
                        fVar11.f8649a = null;
                        f<K, V> fVar13 = fVar11.f8651c;
                        while (true) {
                            f<K, V> fVar14 = fVar13;
                            fVar2 = fVar12;
                            fVar12 = fVar14;
                            if (fVar12 == null) {
                                break;
                            }
                            fVar12.f8649a = fVar2;
                            fVar13 = fVar12.f8650b;
                        }
                    } else {
                        fVar2 = fVar11;
                        fVar11 = null;
                    }
                    if (fVar11 == null) {
                        break;
                    }
                    if ((fVar11.f8655g & length) == 0) {
                        bVar.a(fVar11);
                    } else {
                        bVar2.a(fVar11);
                    }
                    fVar11 = fVar2;
                }
                if (i13 > 0) {
                    fVar3 = bVar.f8639a;
                    if (fVar3.f8649a != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    fVar3 = null;
                }
                fVarArr2[i12] = fVar3;
                int i15 = i12 + length;
                if (i14 > 0) {
                    fVar5 = bVar2.f8639a;
                    if (fVar5.f8649a != null) {
                        throw new IllegalStateException();
                    }
                }
                fVarArr2[i15] = fVar5;
            }
        }
        return fVarArr2;
    }

    public static final class f<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f8649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<K, V> f8650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f<K, V> f8651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f<K, V> f8652d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f<K, V> f8653e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f8654f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f8655g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public V f8656h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f8657i;

        public f() {
            this.f8654f = null;
            this.f8655g = -1;
            this.f8653e = this;
            this.f8652d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k12 = this.f8654f;
                if (k12 != null ? k12.equals(entry.getKey()) : entry.getKey() == null) {
                    V v12 = this.f8656h;
                    if (v12 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v12.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f8654f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f8656h;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k12 = this.f8654f;
            int iHashCode = k12 == null ? 0 : k12.hashCode();
            V v12 = this.f8656h;
            return (v12 != null ? v12.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v12) {
            V v13 = this.f8656h;
            this.f8656h = v12;
            return v13;
        }

        public final String toString() {
            return this.f8654f + "=" + this.f8656h;
        }

        public f(f<K, V> fVar, K k12, int i12, f<K, V> fVar2, f<K, V> fVar3) {
            this.f8649a = fVar;
            this.f8654f = k12;
            this.f8655g = i12;
            this.f8657i = 1;
            this.f8652d = fVar2;
            this.f8653e = fVar3;
            fVar3.f8652d = this;
            fVar2.f8653e = this;
        }
    }
}
