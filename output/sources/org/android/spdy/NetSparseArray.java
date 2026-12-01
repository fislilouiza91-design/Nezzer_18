package org.android.spdy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetSparseArray<E> implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private int[] mKeys;
    private int mSize;
    private Object[] mValues;

    public NetSparseArray() {
        this(10);
    }

    private static int binarySearch(int[] iArr, int i12, int i13, int i14) {
        int i15 = i13 + i12;
        int i16 = i12 - 1;
        int i17 = i15;
        while (i17 - i16 > 1) {
            int i18 = (i17 + i16) / 2;
            if (iArr[i18] < i14) {
                i16 = i18;
            } else {
                i17 = i18;
            }
        }
        if (i17 == i15) {
            return ~i15;
        }
        return iArr[i17] == i14 ? i17 : ~i17;
    }

    private void gc() {
        int i12 = this.mSize;
        int[] iArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            Object obj = objArr[i14];
            if (obj != DELETED) {
                if (i14 != i13) {
                    iArr[i13] = iArr[i14];
                    objArr[i13] = obj;
                    objArr[i14] = null;
                }
                i13++;
            }
        }
        this.mGarbage = false;
        this.mSize = i13;
    }

    public void append(int i12, E e12) {
        int i13 = this.mSize;
        if (i13 != 0 && i12 <= this.mKeys[i13 - 1]) {
            put(i12, e12);
            return;
        }
        if (this.mGarbage && i13 >= this.mKeys.length) {
            gc();
        }
        int i14 = this.mSize;
        int[] iArr = this.mKeys;
        if (i14 >= iArr.length) {
            int i15 = i14 + 1;
            int[] iArr2 = new int[i15];
            Object[] objArr = new Object[i15];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            Object[] objArr2 = this.mValues;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.mKeys = iArr2;
            this.mValues = objArr;
        }
        this.mKeys[i14] = i12;
        this.mValues[i14] = e12;
        this.mSize = i14 + 1;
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

    public void delete(int i12) {
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i12);
        if (iBinarySearch >= 0) {
            Object[] objArr = this.mValues;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                this.mGarbage = true;
            }
        }
    }

    public E get(int i12) {
        return get(i12, null);
    }

    public int indexOfKey(int i12) {
        if (this.mGarbage) {
            gc();
        }
        return binarySearch(this.mKeys, 0, this.mSize, i12);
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

    public int keyAt(int i12) {
        if (this.mGarbage) {
            gc();
        }
        return this.mKeys[i12];
    }

    public void put(int i12, E e12) {
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i12);
        if (iBinarySearch >= 0) {
            this.mValues[iBinarySearch] = e12;
            return;
        }
        int i13 = ~iBinarySearch;
        int i14 = this.mSize;
        if (i13 < i14) {
            Object[] objArr = this.mValues;
            if (objArr[i13] == DELETED) {
                this.mKeys[i13] = i12;
                objArr[i13] = e12;
                return;
            }
        }
        if (this.mGarbage && i14 >= this.mKeys.length) {
            gc();
            i13 = ~binarySearch(this.mKeys, 0, this.mSize, i12);
        }
        int i15 = this.mSize;
        int[] iArr = this.mKeys;
        if (i15 >= iArr.length) {
            int i16 = i15 + 20;
            int[] iArr2 = new int[i16];
            Object[] objArr2 = new Object[i16];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = iArr2;
            this.mValues = objArr2;
        }
        int i17 = this.mSize;
        if (i17 - i13 != 0) {
            int[] iArr3 = this.mKeys;
            int i18 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i18, i17 - i13);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, i13, objArr4, i18, this.mSize - i13);
        }
        this.mKeys[i13] = i12;
        this.mValues[i13] = e12;
        this.mSize++;
    }

    public void remove(int i12) {
        delete(i12);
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

    public void toArray(E[] eArr) {
        for (int i12 = 0; i12 < eArr.length; i12++) {
            eArr[i12] = this.mValues[i12];
        }
    }

    public E valueAt(int i12) {
        if (this.mGarbage) {
            gc();
        }
        return (E) this.mValues[i12];
    }

    public NetSparseArray(int i12) {
        this.mGarbage = false;
        this.mKeys = new int[i12];
        this.mValues = new Object[i12];
        this.mSize = 0;
    }

    public E get(int i12, E e12) {
        E e13;
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i12);
        return (iBinarySearch < 0 || (e13 = (E) this.mValues[iBinarySearch]) == DELETED) ? e12 : e13;
    }
}
