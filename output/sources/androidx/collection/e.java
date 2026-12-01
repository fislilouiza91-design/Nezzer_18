package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e<E> implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private long[] mKeys;
    private int mSize;
    private Object[] mValues;

    public e() {
        this(10);
    }

    private void gc() {
        int i12 = this.mSize;
        long[] jArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            Object obj = objArr[i14];
            if (obj != DELETED) {
                if (i14 != i13) {
                    jArr[i13] = jArr[i14];
                    objArr[i13] = obj;
                    objArr[i14] = null;
                }
                i13++;
            }
        }
        this.mGarbage = false;
        this.mSize = i13;
    }

    public void append(long j12, E e12) {
        int i12 = this.mSize;
        if (i12 != 0 && j12 <= this.mKeys[i12 - 1]) {
            put(j12, e12);
            return;
        }
        if (this.mGarbage && i12 >= this.mKeys.length) {
            gc();
        }
        int i13 = this.mSize;
        if (i13 >= this.mKeys.length) {
            int i14 = (i13 + 1) * 8;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 8;
            long[] jArr = new long[i17];
            Object[] objArr = new Object[i17];
            long[] jArr2 = this.mKeys;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.mValues;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.mKeys = jArr;
            this.mValues = objArr;
        }
        this.mKeys[i13] = j12;
        this.mValues[i13] = e12;
        this.mSize = i13 + 1;
    }

    public void clear() {
        int i12 = this.mSize;
        Object[] objArr = this.mValues;
        for (int i13 = 0; i13 < i12; i13++) {
            objArr[i13] = null;
        }
        this.mSize = 0;
        this.mGarbage = false;
    }

    public boolean containsKey(long j12) {
        return indexOfKey(j12) >= 0;
    }

    public boolean containsValue(E e12) {
        return indexOfValue(e12) >= 0;
    }

    @Deprecated
    public void delete(long j12) {
        remove(j12);
    }

    @Nullable
    public E get(long j12) {
        return get(j12, null);
    }

    public int indexOfKey(long j12) {
        if (this.mGarbage) {
            gc();
        }
        return d.b(this.mSize, j12, this.mKeys);
    }

    public int indexOfValue(E e12) {
        if (this.mGarbage) {
            gc();
        }
        for (int i12 = 0; i12 < this.mSize; i12++) {
            if (this.mValues[i12] == e12) {
                return i12;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public long keyAt(int i12) {
        if (this.mGarbage) {
            gc();
        }
        return this.mKeys[i12];
    }

    public void put(long j12, E e12) {
        int iB = d.b(this.mSize, j12, this.mKeys);
        if (iB >= 0) {
            this.mValues[iB] = e12;
            return;
        }
        int i12 = ~iB;
        int i13 = this.mSize;
        if (i12 < i13) {
            Object[] objArr = this.mValues;
            if (objArr[i12] == DELETED) {
                this.mKeys[i12] = j12;
                objArr[i12] = e12;
                return;
            }
        }
        if (this.mGarbage && i13 >= this.mKeys.length) {
            gc();
            i12 = ~d.b(this.mSize, j12, this.mKeys);
        }
        int i14 = this.mSize;
        if (i14 >= this.mKeys.length) {
            int i15 = (i14 + 1) * 8;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 8;
            long[] jArr = new long[i18];
            Object[] objArr2 = new Object[i18];
            long[] jArr2 = this.mKeys;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = jArr;
            this.mValues = objArr2;
        }
        int i19 = this.mSize - i12;
        if (i19 != 0) {
            long[] jArr3 = this.mKeys;
            int i22 = i12 + 1;
            System.arraycopy(jArr3, i12, jArr3, i22, i19);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, i12, objArr4, i22, this.mSize - i12);
        }
        this.mKeys[i12] = j12;
        this.mValues[i12] = e12;
        this.mSize++;
    }

    public void putAll(@NonNull e<? extends E> eVar) {
        int size = eVar.size();
        for (int i12 = 0; i12 < size; i12++) {
            put(eVar.keyAt(i12), eVar.valueAt(i12));
        }
    }

    @Nullable
    public E putIfAbsent(long j12, E e12) {
        E e13 = get(j12);
        if (e13 == null) {
            put(j12, e12);
        }
        return e13;
    }

    public void remove(long j12) {
        int iB = d.b(this.mSize, j12, this.mKeys);
        if (iB >= 0) {
            Object[] objArr = this.mValues;
            Object obj = objArr[iB];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.mGarbage = true;
            }
        }
    }

    public void removeAt(int i12) {
        Object[] objArr = this.mValues;
        Object obj = objArr[i12];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i12] = obj2;
            this.mGarbage = true;
        }
    }

    @Nullable
    public E replace(long j12, E e12) {
        int iIndexOfKey = indexOfKey(j12);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.mValues;
        E e13 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e12;
        return e13;
    }

    public void setValueAt(int i12, E e12) {
        if (this.mGarbage) {
            gc();
        }
        this.mValues[i12] = e12;
    }

    public int size() {
        if (this.mGarbage) {
            gc();
        }
        return this.mSize;
    }

    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.mSize * 28);
        sb2.append('{');
        for (int i12 = 0; i12 < this.mSize; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(keyAt(i12));
            sb2.append('=');
            E eValueAt = valueAt(i12);
            if (eValueAt != this) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public E valueAt(int i12) {
        if (this.mGarbage) {
            gc();
        }
        return (E) this.mValues[i12];
    }

    public e(int i12) {
        this.mGarbage = false;
        if (i12 == 0) {
            this.mKeys = d.f1339b;
            this.mValues = d.f1340c;
            return;
        }
        int i13 = i12 * 8;
        for (int i14 = 4; i14 < 32; i14++) {
            int i15 = (1 << i14) - 12;
            if (i13 <= i15) {
                i13 = i15;
                break;
            }
        }
        int i16 = i13 / 8;
        this.mKeys = new long[i16];
        this.mValues = new Object[i16];
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public e<E> m1clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.mKeys = (long[]) this.mKeys.clone();
            eVar.mValues = (Object[]) this.mValues.clone();
            return eVar;
        } catch (CloneNotSupportedException e12) {
            throw new AssertionError(e12);
        }
    }

    public E get(long j12, E e12) {
        E e13;
        int iB = d.b(this.mSize, j12, this.mKeys);
        return (iB < 0 || (e13 = (E) this.mValues[iB]) == DELETED) ? e12 : e13;
    }

    public boolean replace(long j12, E e12, E e13) {
        int iIndexOfKey = indexOfKey(j12);
        if (iIndexOfKey < 0) {
            return false;
        }
        Object obj = this.mValues[iIndexOfKey];
        if (obj != e12 && (e12 == null || !e12.equals(obj))) {
            return false;
        }
        this.mValues[iIndexOfKey] = e13;
        return true;
    }

    public boolean remove(long j12, Object obj) {
        int iIndexOfKey = indexOfKey(j12);
        if (iIndexOfKey < 0) {
            return false;
        }
        E eValueAt = valueAt(iIndexOfKey);
        if (obj != eValueAt && (obj == null || !obj.equals(eValueAt))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }
}
