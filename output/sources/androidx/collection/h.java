package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class h<K, V> {
    private static final int BASE_SIZE = 4;
    private static final int CACHE_SIZE = 10;
    private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
    private static final boolean DEBUG = false;
    private static final String TAG = "ArrayMap";

    @Nullable
    static Object[] mBaseCache;
    static int mBaseCacheSize;

    @Nullable
    static Object[] mTwiceBaseCache;
    static int mTwiceBaseCacheSize;
    Object[] mArray;
    int[] mHashes;
    int mSize;

    public h() {
        this.mHashes = d.f1338a;
        this.mArray = d.f1340c;
        this.mSize = 0;
    }

    private void allocArrays(int i12) {
        if (i12 == 8) {
            synchronized (h.class) {
                try {
                    Object[] objArr = mTwiceBaseCache;
                    if (objArr != null) {
                        this.mArray = objArr;
                        mTwiceBaseCache = (Object[]) objArr[0];
                        this.mHashes = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        mTwiceBaseCacheSize--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (i12 == 4) {
            synchronized (h.class) {
                try {
                    Object[] objArr2 = mBaseCache;
                    if (objArr2 != null) {
                        this.mArray = objArr2;
                        mBaseCache = (Object[]) objArr2[0];
                        this.mHashes = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        mBaseCacheSize--;
                        return;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.mHashes = new int[i12];
        this.mArray = new Object[i12 << 1];
    }

    private static int binarySearchHashes(int[] iArr, int i12, int i13) {
        try {
            return d.a(i12, i13, iArr);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void freeArrays(int[] iArr, Object[] objArr, int i12) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                try {
                    if (mTwiceBaseCacheSize < 10) {
                        objArr[0] = mTwiceBaseCache;
                        objArr[1] = iArr;
                        for (int i13 = (i12 << 1) - 1; i13 >= 2; i13--) {
                            objArr[i13] = null;
                        }
                        mTwiceBaseCache = objArr;
                        mTwiceBaseCacheSize++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                try {
                    if (mBaseCacheSize < 10) {
                        objArr[0] = mBaseCache;
                        objArr[1] = iArr;
                        for (int i14 = (i12 << 1) - 1; i14 >= 2; i14--) {
                            objArr[i14] = null;
                        }
                        mBaseCache = objArr;
                        mBaseCacheSize++;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public void clear() {
        int i12 = this.mSize;
        if (i12 > 0) {
            int[] iArr = this.mHashes;
            Object[] objArr = this.mArray;
            this.mHashes = d.f1338a;
            this.mArray = d.f1340c;
            this.mSize = 0;
            freeArrays(iArr, objArr, i12);
        }
        if (this.mSize > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(@Nullable Object obj) {
        return indexOfKey(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return indexOfValue(obj) >= 0;
    }

    public void ensureCapacity(int i12) {
        int i13 = this.mSize;
        int[] iArr = this.mHashes;
        if (iArr.length < i12) {
            Object[] objArr = this.mArray;
            allocArrays(i12);
            if (this.mSize > 0) {
                System.arraycopy(iArr, 0, this.mHashes, 0, i13);
                System.arraycopy(objArr, 0, this.mArray, 0, i13 << 1);
            }
            freeArrays(iArr, objArr, i13);
        }
        if (this.mSize != i13) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (size() != hVar.size()) {
                return false;
            }
            for (int i12 = 0; i12 < this.mSize; i12++) {
                try {
                    K kKeyAt = keyAt(i12);
                    V vValueAt = valueAt(i12);
                    Object obj2 = hVar.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 != null || !hVar.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!vValueAt.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i13 = 0; i13 < this.mSize; i13++) {
                try {
                    K kKeyAt2 = keyAt(i13);
                    V vValueAt2 = valueAt(i13);
                    Object obj3 = map.get(kKeyAt2);
                    if (vValueAt2 == null) {
                        if (obj3 != null || !map.containsKey(kKeyAt2)) {
                            return false;
                        }
                    } else if (!vValueAt2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    @Nullable
    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v12) {
        int iIndexOfKey = indexOfKey(obj);
        return iIndexOfKey >= 0 ? (V) this.mArray[(iIndexOfKey << 1) + 1] : v12;
    }

    public int hashCode() {
        int[] iArr = this.mHashes;
        Object[] objArr = this.mArray;
        int i12 = this.mSize;
        int i13 = 1;
        int i14 = 0;
        int iHashCode = 0;
        while (i14 < i12) {
            Object obj = objArr[i13];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i14];
            i14++;
            i13 += 2;
        }
        return iHashCode;
    }

    public int indexOf(Object obj, int i12) {
        int i13 = this.mSize;
        if (i13 == 0) {
            return -1;
        }
        int iBinarySearchHashes = binarySearchHashes(this.mHashes, i13, i12);
        if (iBinarySearchHashes < 0 || obj.equals(this.mArray[iBinarySearchHashes << 1])) {
            return iBinarySearchHashes;
        }
        int i14 = iBinarySearchHashes + 1;
        while (i14 < i13 && this.mHashes[i14] == i12) {
            if (obj.equals(this.mArray[i14 << 1])) {
                return i14;
            }
            i14++;
        }
        for (int i15 = iBinarySearchHashes - 1; i15 >= 0 && this.mHashes[i15] == i12; i15--) {
            if (obj.equals(this.mArray[i15 << 1])) {
                return i15;
            }
        }
        return ~i14;
    }

    public int indexOfKey(@Nullable Object obj) {
        return obj == null ? indexOfNull() : indexOf(obj, obj.hashCode());
    }

    public int indexOfNull() {
        int i12 = this.mSize;
        if (i12 == 0) {
            return -1;
        }
        int iBinarySearchHashes = binarySearchHashes(this.mHashes, i12, 0);
        if (iBinarySearchHashes < 0 || this.mArray[iBinarySearchHashes << 1] == null) {
            return iBinarySearchHashes;
        }
        int i13 = iBinarySearchHashes + 1;
        while (i13 < i12 && this.mHashes[i13] == 0) {
            if (this.mArray[i13 << 1] == null) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iBinarySearchHashes - 1; i14 >= 0 && this.mHashes[i14] == 0; i14--) {
            if (this.mArray[i14 << 1] == null) {
                return i14;
            }
        }
        return ~i13;
    }

    public int indexOfValue(Object obj) {
        int i12 = this.mSize * 2;
        Object[] objArr = this.mArray;
        if (obj == null) {
            for (int i13 = 1; i13 < i12; i13 += 2) {
                if (objArr[i13] == null) {
                    return i13 >> 1;
                }
            }
            return -1;
        }
        for (int i14 = 1; i14 < i12; i14 += 2) {
            if (obj.equals(objArr[i14])) {
                return i14 >> 1;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.mSize <= 0;
    }

    public K keyAt(int i12) {
        return (K) this.mArray[i12 << 1];
    }

    @Nullable
    public V put(K k12, V v12) {
        int i12;
        int iIndexOf;
        int i13 = this.mSize;
        if (k12 == null) {
            iIndexOf = indexOfNull();
            i12 = 0;
        } else {
            int iHashCode = k12.hashCode();
            i12 = iHashCode;
            iIndexOf = indexOf(k12, iHashCode);
        }
        if (iIndexOf >= 0) {
            int i14 = (iIndexOf << 1) + 1;
            Object[] objArr = this.mArray;
            V v13 = (V) objArr[i14];
            objArr[i14] = v12;
            return v13;
        }
        int i15 = ~iIndexOf;
        int[] iArr = this.mHashes;
        if (i13 >= iArr.length) {
            int i16 = 8;
            if (i13 >= 8) {
                i16 = (i13 >> 1) + i13;
            } else if (i13 < 4) {
                i16 = 4;
            }
            Object[] objArr2 = this.mArray;
            allocArrays(i16);
            if (i13 != this.mSize) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.mHashes;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.mArray, 0, objArr2.length);
            }
            freeArrays(iArr, objArr2, i13);
        }
        if (i15 < i13) {
            int[] iArr3 = this.mHashes;
            int i17 = i15 + 1;
            System.arraycopy(iArr3, i15, iArr3, i17, i13 - i15);
            Object[] objArr3 = this.mArray;
            System.arraycopy(objArr3, i15 << 1, objArr3, i17 << 1, (this.mSize - i15) << 1);
        }
        int i18 = this.mSize;
        if (i13 == i18) {
            int[] iArr4 = this.mHashes;
            if (i15 < iArr4.length) {
                iArr4[i15] = i12;
                Object[] objArr4 = this.mArray;
                int i19 = i15 << 1;
                objArr4[i19] = k12;
                objArr4[i19 + 1] = v12;
                this.mSize = i18 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(@NonNull h<? extends K, ? extends V> hVar) {
        int i12 = hVar.mSize;
        ensureCapacity(this.mSize + i12);
        if (this.mSize != 0) {
            for (int i13 = 0; i13 < i12; i13++) {
                put(hVar.keyAt(i13), hVar.valueAt(i13));
            }
        } else if (i12 > 0) {
            System.arraycopy(hVar.mHashes, 0, this.mHashes, 0, i12);
            System.arraycopy(hVar.mArray, 0, this.mArray, 0, i12 << 1);
            this.mSize = i12;
        }
    }

    @Nullable
    public V putIfAbsent(K k12, V v12) {
        V v13 = get(k12);
        return v13 == null ? put(k12, v12) : v13;
    }

    @Nullable
    public V remove(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public V removeAt(int i12) {
        Object[] objArr = this.mArray;
        int i13 = i12 << 1;
        V v12 = (V) objArr[i13 + 1];
        int i14 = this.mSize;
        int i15 = 0;
        if (i14 <= 1) {
            freeArrays(this.mHashes, objArr, i14);
            this.mHashes = d.f1338a;
            this.mArray = d.f1340c;
        } else {
            int i16 = i14 - 1;
            int[] iArr = this.mHashes;
            if (iArr.length <= 8 || i14 >= iArr.length / 3) {
                if (i12 < i16) {
                    int i17 = i12 + 1;
                    int i18 = i16 - i12;
                    System.arraycopy(iArr, i17, iArr, i12, i18);
                    Object[] objArr2 = this.mArray;
                    System.arraycopy(objArr2, i17 << 1, objArr2, i13, i18 << 1);
                }
                Object[] objArr3 = this.mArray;
                int i19 = i16 << 1;
                objArr3[i19] = null;
                objArr3[i19 + 1] = null;
            } else {
                allocArrays(i14 > 8 ? i14 + (i14 >> 1) : 8);
                if (i14 != this.mSize) {
                    throw new ConcurrentModificationException();
                }
                if (i12 > 0) {
                    System.arraycopy(iArr, 0, this.mHashes, 0, i12);
                    System.arraycopy(objArr, 0, this.mArray, 0, i13);
                }
                if (i12 < i16) {
                    int i22 = i12 + 1;
                    int i23 = i16 - i12;
                    System.arraycopy(iArr, i22, this.mHashes, i12, i23);
                    System.arraycopy(objArr, i22 << 1, this.mArray, i13, i23 << 1);
                }
            }
            i15 = i16;
        }
        if (i14 != this.mSize) {
            throw new ConcurrentModificationException();
        }
        this.mSize = i15;
        return v12;
    }

    @Nullable
    public V replace(K k12, V v12) {
        int iIndexOfKey = indexOfKey(k12);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, v12);
        }
        return null;
    }

    public V setValueAt(int i12, V v12) {
        int i13 = (i12 << 1) + 1;
        Object[] objArr = this.mArray;
        V v13 = (V) objArr[i13];
        objArr[i13] = v12;
        return v13;
    }

    public int size() {
        return this.mSize;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.mSize * 28);
        sb2.append('{');
        for (int i12 = 0; i12 < this.mSize; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            K kKeyAt = keyAt(i12);
            if (kKeyAt != this) {
                sb2.append(kKeyAt);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vValueAt = valueAt(i12);
            if (vValueAt != this) {
                sb2.append(vValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public V valueAt(int i12) {
        return (V) this.mArray[(i12 << 1) + 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey < 0) {
            return false;
        }
        V vValueAt = valueAt(iIndexOfKey);
        if (obj2 != vValueAt && (obj2 == null || !obj2.equals(vValueAt))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(K k12, V v12, V v13) {
        int iIndexOfKey = indexOfKey(k12);
        if (iIndexOfKey < 0) {
            return false;
        }
        V vValueAt = valueAt(iIndexOfKey);
        if (vValueAt != v12 && (v12 == null || !v12.equals(vValueAt))) {
            return false;
        }
        setValueAt(iIndexOfKey, v13);
        return true;
    }

    public h(int i12) {
        if (i12 == 0) {
            this.mHashes = d.f1338a;
            this.mArray = d.f1340c;
        } else {
            allocArrays(i12);
        }
        this.mSize = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(h<K, V> hVar) {
        this();
        if (hVar != 0) {
            putAll(hVar);
        }
    }
}
