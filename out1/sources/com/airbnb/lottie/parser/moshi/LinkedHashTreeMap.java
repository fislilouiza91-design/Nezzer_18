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
        public f<K, V> f6535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6538d;

        public final void a(f<K, V> fVar) {
            fVar.f6547c = null;
            fVar.f6545a = null;
            fVar.f6546b = null;
            fVar.f6553i = 1;
            int i10 = this.f6536b;
            if (i10 > 0) {
                int i11 = this.f6538d;
                if ((i11 & 1) == 0) {
                    this.f6538d = i11 + 1;
                    this.f6536b = i10 - 1;
                    this.f6537c++;
                }
            }
            fVar.f6545a = this.f6535a;
            this.f6535a = fVar;
            int i12 = this.f6538d;
            int i13 = i12 + 1;
            this.f6538d = i13;
            int i14 = this.f6536b;
            if (i14 > 0 && (i13 & 1) == 0) {
                this.f6538d = i12 + 2;
                this.f6536b = i14 - 1;
                this.f6537c++;
            }
            int i15 = 4;
            while (true) {
                int i16 = i15 - 1;
                if ((this.f6538d & i16) != i16) {
                    return;
                }
                int i17 = this.f6537c;
                if (i17 == 0) {
                    f<K, V> fVar2 = this.f6535a;
                    f<K, V> fVar3 = fVar2.f6545a;
                    f<K, V> fVar4 = fVar3.f6545a;
                    fVar3.f6545a = fVar4.f6545a;
                    this.f6535a = fVar3;
                    fVar3.f6546b = fVar4;
                    fVar3.f6547c = fVar2;
                    fVar3.f6553i = fVar2.f6553i + 1;
                    fVar4.f6545a = fVar3;
                    fVar2.f6545a = fVar3;
                } else if (i17 == 1) {
                    f<K, V> fVar5 = this.f6535a;
                    f<K, V> fVar6 = fVar5.f6545a;
                    this.f6535a = fVar6;
                    fVar6.f6547c = fVar5;
                    fVar6.f6553i = fVar5.f6553i + 1;
                    fVar5.f6545a = fVar6;
                    this.f6537c = 0;
                } else if (i17 == 2) {
                    this.f6537c = 0;
                }
                i15 *= 2;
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
                return b().f6550f;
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
        public f<K, V> f6541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<K, V> f6542b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6543c;

        public e() {
            this.f6541a = LinkedHashTreeMap.this.header.f6548d;
            this.f6543c = LinkedHashTreeMap.this.modCount;
        }

        public final f<K, V> b() {
            f<K, V> fVar = this.f6541a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (fVar == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f6543c) {
                throw new ConcurrentModificationException();
            }
            this.f6541a = fVar.f6548d;
            this.f6542b = fVar;
            return fVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f6541a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public final void remove() {
            f<K, V> fVar = this.f6542b;
            if (fVar == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            linkedHashTreeMap.removeInternal(fVar, true);
            this.f6542b = null;
            this.f6543c = linkedHashTreeMap.modCount;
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

    private void rebalance(f<K, V> fVar, boolean z10) {
        while (fVar != null) {
            f<K, V> fVar2 = fVar.f6546b;
            f<K, V> fVar3 = fVar.f6547c;
            int i10 = fVar2 != null ? fVar2.f6553i : 0;
            int i11 = fVar3 != null ? fVar3.f6553i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                f<K, V> fVar4 = fVar3.f6546b;
                f<K, V> fVar5 = fVar3.f6547c;
                int i13 = (fVar4 != null ? fVar4.f6553i : 0) - (fVar5 != null ? fVar5.f6553i : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    rotateLeft(fVar);
                } else {
                    rotateRight(fVar3);
                    rotateLeft(fVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                f<K, V> fVar6 = fVar2.f6546b;
                f<K, V> fVar7 = fVar2.f6547c;
                int i14 = (fVar6 != null ? fVar6.f6553i : 0) - (fVar7 != null ? fVar7.f6553i : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    rotateRight(fVar);
                } else {
                    rotateLeft(fVar2);
                    rotateRight(fVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                fVar.f6553i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                fVar.f6553i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            fVar = fVar.f6545a;
        }
    }

    private void replaceInParent(f<K, V> fVar, f<K, V> fVar2) {
        f<K, V> fVar3 = fVar.f6545a;
        fVar.f6545a = null;
        if (fVar2 != null) {
            fVar2.f6545a = fVar3;
        }
        if (fVar3 == null) {
            f<K, V>[] fVarArr = this.table;
            fVarArr[fVar.f6551g & (fVarArr.length - 1)] = fVar2;
        } else if (fVar3.f6546b == fVar) {
            fVar3.f6546b = fVar2;
        } else {
            fVar3.f6547c = fVar2;
        }
    }

    private void rotateLeft(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.f6546b;
        f<K, V> fVar3 = fVar.f6547c;
        f<K, V> fVar4 = fVar3.f6546b;
        f<K, V> fVar5 = fVar3.f6547c;
        fVar.f6547c = fVar4;
        if (fVar4 != null) {
            fVar4.f6545a = fVar;
        }
        replaceInParent(fVar, fVar3);
        fVar3.f6546b = fVar;
        fVar.f6545a = fVar3;
        int iMax = Math.max(fVar2 != null ? fVar2.f6553i : 0, fVar4 != null ? fVar4.f6553i : 0) + 1;
        fVar.f6553i = iMax;
        fVar3.f6553i = Math.max(iMax, fVar5 != null ? fVar5.f6553i : 0) + 1;
    }

    private void rotateRight(f<K, V> fVar) {
        f<K, V> fVar2 = fVar.f6546b;
        f<K, V> fVar3 = fVar.f6547c;
        f<K, V> fVar4 = fVar2.f6546b;
        f<K, V> fVar5 = fVar2.f6547c;
        fVar.f6546b = fVar5;
        if (fVar5 != null) {
            fVar5.f6545a = fVar;
        }
        replaceInParent(fVar, fVar2);
        fVar2.f6547c = fVar;
        fVar.f6545a = fVar2;
        int iMax = Math.max(fVar3 != null ? fVar3.f6553i : 0, fVar5 != null ? fVar5.f6553i : 0) + 1;
        fVar.f6553i = iMax;
        fVar2.f6553i = Math.max(iMax, fVar4 != null ? fVar4.f6553i : 0) + 1;
    }

    private static int secondaryHash(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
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
        f<K, V> fVar2 = fVar.f6548d;
        while (fVar2 != fVar) {
            f<K, V> fVar3 = fVar2.f6548d;
            fVar2.f6549e = null;
            fVar2.f6548d = null;
            fVar2 = fVar3;
        }
        fVar.f6549e = fVar;
        fVar.f6548d = fVar;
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

    public f<K, V> find(K k10, boolean z10) {
        int i10;
        f<K, V> fVar;
        Comparator<? super K> comparator = this.comparator;
        f<K, V>[] fVarArr = this.table;
        int iSecondaryHash = secondaryHash(k10.hashCode());
        int length = (fVarArr.length - 1) & iSecondaryHash;
        f<K, V> fVar2 = fVarArr[length];
        if (fVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k10 : null;
            while (true) {
                K k11 = fVar2.f6550f;
                int iCompareTo = comparable != null ? comparable.compareTo(k11) : comparator.compare(k10, k11);
                if (iCompareTo == 0) {
                    return fVar2;
                }
                f<K, V> fVar3 = iCompareTo < 0 ? fVar2.f6546b : fVar2.f6547c;
                if (fVar3 == null) {
                    i10 = iCompareTo;
                    break;
                }
                fVar2 = fVar3;
            }
        } else {
            i10 = 0;
        }
        if (!z10) {
            return null;
        }
        f<K, V> fVar4 = this.header;
        if (fVar2 != null) {
            f<K, V> fVar5 = fVar2;
            fVar = new f<>(fVar5, k10, iSecondaryHash, fVar4, fVar4.f6549e);
            if (i10 < 0) {
                fVar5.f6546b = fVar;
            } else {
                fVar5.f6547c = fVar;
            }
            rebalance(fVar5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName().concat(" is not Comparable"));
            }
            fVar = new f<>(fVar2, k10, iSecondaryHash, fVar4, fVar4.f6549e);
            fVarArr[length] = fVar;
        }
        int i11 = this.size;
        this.size = i11 + 1;
        if (i11 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return fVar;
    }

    public f<K, V> findByEntry(Map.Entry<?, ?> entry) {
        f<K, V> fVarFindByObject = findByObject(entry.getKey());
        if (fVarFindByObject == null || !equal(fVarFindByObject.f6552h, entry.getValue())) {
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
            return fVarFindByObject.f6552h;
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
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        f<K, V> fVarFind = find(k10, true);
        V v11 = fVarFind.f6552h;
        fVarFind.f6552h = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        f<K, V> fVarRemoveInternalByKey = removeInternalByKey(obj);
        if (fVarRemoveInternalByKey != null) {
            return fVarRemoveInternalByKey.f6552h;
        }
        return null;
    }

    public void removeInternal(f<K, V> fVar, boolean z10) {
        f<K, V> fVar2;
        f<K, V> fVar3;
        int i10;
        if (z10) {
            f<K, V> fVar4 = fVar.f6549e;
            fVar4.f6548d = fVar.f6548d;
            fVar.f6548d.f6549e = fVar4;
            fVar.f6549e = null;
            fVar.f6548d = null;
        }
        f<K, V> fVar5 = fVar.f6546b;
        f<K, V> fVar6 = fVar.f6547c;
        f<K, V> fVar7 = fVar.f6545a;
        int i11 = 0;
        if (fVar5 == null || fVar6 == null) {
            if (fVar5 != null) {
                replaceInParent(fVar, fVar5);
                fVar.f6546b = null;
            } else if (fVar6 != null) {
                replaceInParent(fVar, fVar6);
                fVar.f6547c = null;
            } else {
                replaceInParent(fVar, null);
            }
            rebalance(fVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (fVar5.f6553i > fVar6.f6553i) {
            f<K, V> fVar8 = fVar5.f6547c;
            while (true) {
                f<K, V> fVar9 = fVar8;
                fVar3 = fVar5;
                fVar5 = fVar9;
                if (fVar5 == null) {
                    break;
                } else {
                    fVar8 = fVar5.f6547c;
                }
            }
        } else {
            f<K, V> fVar10 = fVar6.f6546b;
            while (true) {
                fVar2 = fVar6;
                fVar6 = fVar10;
                if (fVar6 == null) {
                    break;
                } else {
                    fVar10 = fVar6.f6546b;
                }
            }
            fVar3 = fVar2;
        }
        removeInternal(fVar3, false);
        f<K, V> fVar11 = fVar.f6546b;
        if (fVar11 != null) {
            i10 = fVar11.f6553i;
            fVar3.f6546b = fVar11;
            fVar11.f6545a = fVar3;
            fVar.f6546b = null;
        } else {
            i10 = 0;
        }
        f<K, V> fVar12 = fVar.f6547c;
        if (fVar12 != null) {
            i11 = fVar12.f6553i;
            fVar3.f6547c = fVar12;
            fVar12.f6545a = fVar3;
            fVar.f6547c = null;
        }
        fVar3.f6553i = Math.max(i10, i11) + 1;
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
        for (int i10 = 0; i10 < length; i10++) {
            f<K, V> fVar4 = fVarArr[i10];
            if (fVar4 != null) {
                f<K, V> fVar5 = null;
                f<K, V> fVar6 = null;
                for (f<K, V> fVar7 = fVar4; fVar7 != null; fVar7 = fVar7.f6546b) {
                    fVar7.f6545a = fVar6;
                    fVar6 = fVar7;
                }
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (fVar6 != null) {
                        f<K, V> fVar8 = fVar6.f6545a;
                        fVar6.f6545a = null;
                        f<K, V> fVar9 = fVar6.f6547c;
                        while (true) {
                            f<K, V> fVar10 = fVar9;
                            fVar = fVar8;
                            fVar8 = fVar10;
                            if (fVar8 == null) {
                                break;
                            }
                            fVar8.f6545a = fVar;
                            fVar9 = fVar8.f6546b;
                        }
                    } else {
                        fVar = fVar6;
                        fVar6 = null;
                    }
                    if (fVar6 == null) {
                        break;
                    }
                    if ((fVar6.f6551g & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                    fVar6 = fVar;
                }
                bVar.f6536b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
                bVar.f6538d = 0;
                bVar.f6537c = 0;
                bVar.f6535a = null;
                bVar2.f6536b = ((Integer.highestOneBit(i12) * 2) - 1) - i12;
                bVar2.f6538d = 0;
                bVar2.f6537c = 0;
                bVar2.f6535a = null;
                f<K, V> fVar11 = null;
                while (fVar4 != null) {
                    fVar4.f6545a = fVar11;
                    fVar11 = fVar4;
                    fVar4 = fVar4.f6546b;
                }
                while (true) {
                    if (fVar11 != null) {
                        f<K, V> fVar12 = fVar11.f6545a;
                        fVar11.f6545a = null;
                        f<K, V> fVar13 = fVar11.f6547c;
                        while (true) {
                            f<K, V> fVar14 = fVar13;
                            fVar2 = fVar12;
                            fVar12 = fVar14;
                            if (fVar12 == null) {
                                break;
                            }
                            fVar12.f6545a = fVar2;
                            fVar13 = fVar12.f6546b;
                        }
                    } else {
                        fVar2 = fVar11;
                        fVar11 = null;
                    }
                    if (fVar11 == null) {
                        break;
                    }
                    if ((fVar11.f6551g & length) == 0) {
                        bVar.a(fVar11);
                    } else {
                        bVar2.a(fVar11);
                    }
                    fVar11 = fVar2;
                }
                if (i11 > 0) {
                    fVar3 = bVar.f6535a;
                    if (fVar3.f6545a != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    fVar3 = null;
                }
                fVarArr2[i10] = fVar3;
                int i13 = i10 + length;
                if (i12 > 0) {
                    fVar5 = bVar2.f6535a;
                    if (fVar5.f6545a != null) {
                        throw new IllegalStateException();
                    }
                }
                fVarArr2[i13] = fVar5;
            }
        }
        return fVarArr2;
    }

    public static final class f<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f<K, V> f6545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<K, V> f6546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f<K, V> f6547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f<K, V> f6548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f<K, V> f6549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f6550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public V f6552h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6553i;

        public f() {
            this.f6550f = null;
            this.f6551g = -1;
            this.f6549e = this;
            this.f6548d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f6550f;
                if (k10 != null ? k10.equals(entry.getKey()) : entry.getKey() == null) {
                    V v10 = this.f6552h;
                    if (v10 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v10.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f6550f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f6552h;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f6550f;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f6552h;
            return (v10 != null ? v10.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = this.f6552h;
            this.f6552h = v10;
            return v11;
        }

        public final String toString() {
            return this.f6550f + "=" + this.f6552h;
        }

        public f(f<K, V> fVar, K k10, int i10, f<K, V> fVar2, f<K, V> fVar3) {
            this.f6545a = fVar;
            this.f6550f = k10;
            this.f6551g = i10;
            this.f6553i = 1;
            this.f6548d = fVar2;
            this.f6549e = fVar3;
            fVar3.f6548d = this;
            fVar2.f6549e = this;
        }
    }
}
