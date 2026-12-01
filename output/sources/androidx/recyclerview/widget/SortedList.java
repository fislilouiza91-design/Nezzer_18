package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.q;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SortedList<T> {
    private static final int CAPACITY_GROWTH = 10;
    private static final int DELETION = 2;
    private static final int INSERTION = 1;
    public static final int INVALID_POSITION = -1;
    private static final int LOOKUP = 4;
    private static final int MIN_CAPACITY = 10;
    private BatchedCallback mBatchedCallback;
    private Callback mCallback;
    T[] mData;
    private int mNewDataStart;
    private T[] mOldData;
    private int mOldDataSize;
    private int mOldDataStart;
    private int mSize;
    private final Class<T> mTClass;

    public static class BatchedCallback<T2> extends Callback<T2> {
        private final BatchingListUpdateCallback mBatchingListUpdateCallback;
        final Callback<T2> mWrappedCallback;

        @SuppressLint({"UnknownNullness"})
        public BatchedCallback(Callback<T2> callback) {
            this.mWrappedCallback = callback;
            this.mBatchingListUpdateCallback = new BatchingListUpdateCallback(callback);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areContentsTheSame(T2 t7, T2 t12) {
            return this.mWrappedCallback.areContentsTheSame(t7, t12);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areItemsTheSame(T2 t7, T2 t12) {
            return this.mWrappedCallback.areItemsTheSame(t7, t12);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(T2 t7, T2 t12) {
            return this.mWrappedCallback.compare(t7, t12);
        }

        public void dispatchLastEvent() {
            this.mBatchingListUpdateCallback.dispatchLastEvent();
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        @Nullable
        public Object getChangePayload(T2 t7, T2 t12) {
            return this.mWrappedCallback.getChangePayload(t7, t12);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public void onChanged(int i12, int i13) {
            this.mBatchingListUpdateCallback.onChanged(i12, i13, null);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onInserted(int i12, int i13) {
            this.mBatchingListUpdateCallback.onInserted(i12, i13);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onMoved(int i12, int i13) {
            this.mBatchingListUpdateCallback.onMoved(i12, i13);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onRemoved(int i12, int i13) {
            this.mBatchingListUpdateCallback.onRemoved(i12, i13);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        @SuppressLint({"UnknownNullness"})
        public void onChanged(int i12, int i13, Object obj) {
            this.mBatchingListUpdateCallback.onChanged(i12, i13, obj);
        }
    }

    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        public abstract boolean areContentsTheSame(T2 t7, T2 t12);

        public abstract boolean areItemsTheSame(T2 t7, T2 t12);

        @Override // java.util.Comparator
        public abstract int compare(T2 t7, T2 t12);

        @Nullable
        public Object getChangePayload(T2 t7, T2 t12) {
            return null;
        }

        public abstract void onChanged(int i12, int i13);

        @SuppressLint({"UnknownNullness"})
        public void onChanged(int i12, int i13, Object obj) {
            onChanged(i12, i13);
        }
    }

    public SortedList(@NonNull Class<T> cls, @NonNull Callback<T> callback) {
        this(cls, callback, 10);
    }

    private void addAllInternal(T[] tArr) {
        if (tArr.length < 1) {
            return;
        }
        int iSortAndDedup = sortAndDedup(tArr);
        if (this.mSize != 0) {
            merge(tArr, iSortAndDedup);
            return;
        }
        this.mData = tArr;
        this.mSize = iSortAndDedup;
        this.mCallback.onInserted(0, iSortAndDedup);
    }

    private void addToData(int i12, T t7) {
        int i13 = this.mSize;
        if (i12 > i13) {
            StringBuilder sbA = q.a(i12, "cannot add item to ", " because size is ");
            sbA.append(this.mSize);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        T[] tArr = this.mData;
        if (i13 == tArr.length) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mTClass, tArr.length + 10));
            System.arraycopy(this.mData, 0, tArr2, 0, i12);
            tArr2[i12] = t7;
            System.arraycopy(this.mData, i12, tArr2, i12 + 1, this.mSize - i12);
            this.mData = tArr2;
        } else {
            System.arraycopy(tArr, i12, tArr, i12 + 1, i13 - i12);
            this.mData[i12] = t7;
        }
        this.mSize++;
    }

    private T[] copyArray(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mTClass, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private int findIndexOf(T t7, T[] tArr, int i12, int i13, int i14) {
        while (i12 < i13) {
            int i15 = (i12 + i13) / 2;
            T t12 = tArr[i15];
            int iCompare = this.mCallback.compare(t12, t7);
            if (iCompare < 0) {
                i12 = i15 + 1;
            } else {
                if (iCompare == 0) {
                    if (!this.mCallback.areItemsTheSame(t12, t7)) {
                        int iLinearEqualitySearch = linearEqualitySearch(t7, i15, i12, i13);
                        if (i14 != 1 || iLinearEqualitySearch != -1) {
                            return iLinearEqualitySearch;
                        }
                    }
                    return i15;
                }
                i13 = i15;
            }
        }
        if (i14 == 1) {
            return i12;
        }
        return -1;
    }

    private int findSameItem(T t7, T[] tArr, int i12, int i13) {
        while (i12 < i13) {
            if (this.mCallback.areItemsTheSame(tArr[i12], t7)) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    private int linearEqualitySearch(T t7, int i12, int i13, int i14) {
        T t12;
        for (int i15 = i12 - 1; i15 >= i13; i15--) {
            T t13 = this.mData[i15];
            if (this.mCallback.compare(t13, t7) != 0) {
                break;
            }
            if (this.mCallback.areItemsTheSame(t13, t7)) {
                return i15;
            }
        }
        do {
            i12++;
            if (i12 >= i14) {
                return -1;
            }
            t12 = this.mData[i12];
            if (this.mCallback.compare(t12, t7) != 0) {
                return -1;
            }
        } while (!this.mCallback.areItemsTheSame(t12, t7));
        return i12;
    }

    private void merge(T[] tArr, int i12) {
        boolean z12 = this.mCallback instanceof BatchedCallback;
        if (!z12) {
            beginBatchedUpdates();
        }
        this.mOldData = this.mData;
        int i13 = 0;
        this.mOldDataStart = 0;
        int i14 = this.mSize;
        this.mOldDataSize = i14;
        this.mData = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mTClass, i14 + i12 + 10));
        this.mNewDataStart = 0;
        while (true) {
            int i15 = this.mOldDataStart;
            int i16 = this.mOldDataSize;
            if (i15 >= i16 && i13 >= i12) {
                break;
            }
            if (i15 == i16) {
                int i17 = i12 - i13;
                System.arraycopy(tArr, i13, this.mData, this.mNewDataStart, i17);
                int i18 = this.mNewDataStart + i17;
                this.mNewDataStart = i18;
                this.mSize += i17;
                this.mCallback.onInserted(i18 - i17, i17);
                break;
            }
            if (i13 == i12) {
                int i19 = i16 - i15;
                System.arraycopy(this.mOldData, i15, this.mData, this.mNewDataStart, i19);
                this.mNewDataStart += i19;
                break;
            }
            T t7 = this.mOldData[i15];
            T t12 = tArr[i13];
            int iCompare = this.mCallback.compare(t7, t12);
            if (iCompare > 0) {
                T[] tArr2 = this.mData;
                int i22 = this.mNewDataStart;
                this.mNewDataStart = i22 + 1;
                tArr2[i22] = t12;
                this.mSize++;
                i13++;
                this.mCallback.onInserted(i22, 1);
            } else if (iCompare == 0 && this.mCallback.areItemsTheSame(t7, t12)) {
                T[] tArr3 = this.mData;
                int i23 = this.mNewDataStart;
                this.mNewDataStart = i23 + 1;
                tArr3[i23] = t12;
                i13++;
                this.mOldDataStart++;
                if (!this.mCallback.areContentsTheSame(t7, t12)) {
                    Callback callback = this.mCallback;
                    callback.onChanged(this.mNewDataStart - 1, 1, callback.getChangePayload(t7, t12));
                }
            } else {
                T[] tArr4 = this.mData;
                int i24 = this.mNewDataStart;
                this.mNewDataStart = i24 + 1;
                tArr4[i24] = t7;
                this.mOldDataStart++;
            }
        }
        this.mOldData = null;
        if (z12) {
            return;
        }
        endBatchedUpdates();
    }

    private void removeItemAtIndex(int i12, boolean z12) {
        T[] tArr = this.mData;
        System.arraycopy(tArr, i12 + 1, tArr, i12, (this.mSize - i12) - 1);
        int i13 = this.mSize - 1;
        this.mSize = i13;
        this.mData[i13] = null;
        if (z12) {
            this.mCallback.onRemoved(i12, 1);
        }
    }

    private void replaceAllInsert(T t7) {
        T[] tArr = this.mData;
        int i12 = this.mNewDataStart;
        tArr[i12] = t7;
        this.mNewDataStart = i12 + 1;
        this.mSize++;
        this.mCallback.onInserted(i12, 1);
    }

    private void replaceAllInternal(@NonNull T[] tArr) {
        boolean z12 = this.mCallback instanceof BatchedCallback;
        if (!z12) {
            beginBatchedUpdates();
        }
        this.mOldDataStart = 0;
        this.mOldDataSize = this.mSize;
        this.mOldData = this.mData;
        this.mNewDataStart = 0;
        int iSortAndDedup = sortAndDedup(tArr);
        this.mData = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mTClass, iSortAndDedup));
        while (true) {
            int i12 = this.mNewDataStart;
            if (i12 >= iSortAndDedup && this.mOldDataStart >= this.mOldDataSize) {
                break;
            }
            int i13 = this.mOldDataStart;
            int i14 = this.mOldDataSize;
            if (i13 >= i14) {
                int i15 = iSortAndDedup - i12;
                System.arraycopy(tArr, i12, this.mData, i12, i15);
                this.mNewDataStart += i15;
                this.mSize += i15;
                this.mCallback.onInserted(i12, i15);
                break;
            }
            if (i12 >= iSortAndDedup) {
                int i16 = i14 - i13;
                this.mSize -= i16;
                this.mCallback.onRemoved(i12, i16);
                break;
            }
            T t7 = this.mOldData[i13];
            T t12 = tArr[i12];
            int iCompare = this.mCallback.compare(t7, t12);
            if (iCompare < 0) {
                replaceAllRemove();
            } else if (iCompare > 0) {
                replaceAllInsert(t12);
            } else if (this.mCallback.areItemsTheSame(t7, t12)) {
                T[] tArr2 = this.mData;
                int i17 = this.mNewDataStart;
                tArr2[i17] = t12;
                this.mOldDataStart++;
                this.mNewDataStart = i17 + 1;
                if (!this.mCallback.areContentsTheSame(t7, t12)) {
                    Callback callback = this.mCallback;
                    callback.onChanged(this.mNewDataStart - 1, 1, callback.getChangePayload(t7, t12));
                }
            } else {
                replaceAllRemove();
                replaceAllInsert(t12);
            }
        }
        this.mOldData = null;
        if (z12) {
            return;
        }
        endBatchedUpdates();
    }

    private void replaceAllRemove() {
        this.mSize--;
        this.mOldDataStart++;
        this.mCallback.onRemoved(this.mNewDataStart, 1);
    }

    private int sortAndDedup(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.mCallback);
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 1; i14 < tArr.length; i14++) {
            T t7 = tArr[i14];
            if (this.mCallback.compare(tArr[i13], t7) == 0) {
                int iFindSameItem = findSameItem(t7, tArr, i13, i12);
                if (iFindSameItem != -1) {
                    tArr[iFindSameItem] = t7;
                } else {
                    if (i12 != i14) {
                        tArr[i12] = t7;
                    }
                    i12++;
                }
            } else {
                if (i12 != i14) {
                    tArr[i12] = t7;
                }
                i13 = i12;
                i12++;
            }
        }
        return i12;
    }

    private void throwIfInMutationOperation() {
        if (this.mOldData != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    public int add(T t7) {
        throwIfInMutationOperation();
        return add(t7, true);
    }

    public void addAll(@NonNull T[] tArr, boolean z12) {
        throwIfInMutationOperation();
        if (tArr.length == 0) {
            return;
        }
        if (z12) {
            addAllInternal(tArr);
        } else {
            addAllInternal(copyArray(tArr));
        }
    }

    public void beginBatchedUpdates() {
        throwIfInMutationOperation();
        Callback callback = this.mCallback;
        if (callback instanceof BatchedCallback) {
            return;
        }
        if (this.mBatchedCallback == null) {
            this.mBatchedCallback = new BatchedCallback(callback);
        }
        this.mCallback = this.mBatchedCallback;
    }

    public void clear() {
        throwIfInMutationOperation();
        int i12 = this.mSize;
        if (i12 == 0) {
            return;
        }
        Arrays.fill(this.mData, 0, i12, (Object) null);
        this.mSize = 0;
        this.mCallback.onRemoved(0, i12);
    }

    public void endBatchedUpdates() {
        throwIfInMutationOperation();
        Callback callback = this.mCallback;
        if (callback instanceof BatchedCallback) {
            ((BatchedCallback) callback).dispatchLastEvent();
        }
        Callback callback2 = this.mCallback;
        BatchedCallback batchedCallback = this.mBatchedCallback;
        if (callback2 == batchedCallback) {
            this.mCallback = batchedCallback.mWrappedCallback;
        }
    }

    public T get(int i12) throws IndexOutOfBoundsException {
        int i13;
        if (i12 < this.mSize && i12 >= 0) {
            T[] tArr = this.mOldData;
            return (tArr == null || i12 < (i13 = this.mNewDataStart)) ? this.mData[i12] : tArr[(i12 - i13) + this.mOldDataStart];
        }
        StringBuilder sbA = q.a(i12, "Asked to get item at ", " but size is ");
        sbA.append(this.mSize);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public int indexOf(T t7) {
        if (this.mOldData == null) {
            return findIndexOf(t7, this.mData, 0, this.mSize, 4);
        }
        int iFindIndexOf = findIndexOf(t7, this.mData, 0, this.mNewDataStart, 4);
        if (iFindIndexOf != -1) {
            return iFindIndexOf;
        }
        int iFindIndexOf2 = findIndexOf(t7, this.mOldData, this.mOldDataStart, this.mOldDataSize, 4);
        if (iFindIndexOf2 != -1) {
            return (iFindIndexOf2 - this.mOldDataStart) + this.mNewDataStart;
        }
        return -1;
    }

    public void recalculatePositionOfItemAt(int i12) {
        throwIfInMutationOperation();
        T t7 = get(i12);
        removeItemAtIndex(i12, false);
        int iAdd = add(t7, false);
        if (i12 != iAdd) {
            this.mCallback.onMoved(i12, iAdd);
        }
    }

    public boolean remove(T t7) {
        throwIfInMutationOperation();
        return remove(t7, true);
    }

    public T removeItemAt(int i12) {
        throwIfInMutationOperation();
        T t7 = get(i12);
        removeItemAtIndex(i12, true);
        return t7;
    }

    public void replaceAll(@NonNull T[] tArr, boolean z12) {
        throwIfInMutationOperation();
        if (z12) {
            replaceAllInternal(tArr);
        } else {
            replaceAllInternal(copyArray(tArr));
        }
    }

    public int size() {
        return this.mSize;
    }

    public void updateItemAt(int i12, T t7) {
        throwIfInMutationOperation();
        T t12 = get(i12);
        boolean z12 = t12 == t7 || !this.mCallback.areContentsTheSame(t12, t7);
        if (t12 != t7 && this.mCallback.compare(t12, t7) == 0) {
            this.mData[i12] = t7;
            if (z12) {
                Callback callback = this.mCallback;
                callback.onChanged(i12, 1, callback.getChangePayload(t12, t7));
                return;
            }
            return;
        }
        if (z12) {
            Callback callback2 = this.mCallback;
            callback2.onChanged(i12, 1, callback2.getChangePayload(t12, t7));
        }
        removeItemAtIndex(i12, false);
        int iAdd = add(t7, false);
        if (i12 != iAdd) {
            this.mCallback.onMoved(i12, iAdd);
        }
    }

    public SortedList(@NonNull Class<T> cls, @NonNull Callback<T> callback, int i12) {
        this.mTClass = cls;
        this.mData = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i12));
        this.mCallback = callback;
        this.mSize = 0;
    }

    private int add(T t7, boolean z12) {
        int iFindIndexOf = findIndexOf(t7, this.mData, 0, this.mSize, 1);
        if (iFindIndexOf == -1) {
            iFindIndexOf = 0;
        } else if (iFindIndexOf < this.mSize) {
            T t12 = this.mData[iFindIndexOf];
            if (this.mCallback.areItemsTheSame(t12, t7)) {
                if (this.mCallback.areContentsTheSame(t12, t7)) {
                    this.mData[iFindIndexOf] = t7;
                    return iFindIndexOf;
                }
                this.mData[iFindIndexOf] = t7;
                Callback callback = this.mCallback;
                callback.onChanged(iFindIndexOf, 1, callback.getChangePayload(t12, t7));
                return iFindIndexOf;
            }
        }
        addToData(iFindIndexOf, t7);
        if (z12) {
            this.mCallback.onInserted(iFindIndexOf, 1);
        }
        return iFindIndexOf;
    }

    private boolean remove(T t7, boolean z12) {
        int iFindIndexOf = findIndexOf(t7, this.mData, 0, this.mSize, 2);
        if (iFindIndexOf == -1) {
            return false;
        }
        removeItemAtIndex(iFindIndexOf, z12);
        return true;
    }

    public void replaceAll(@NonNull T... tArr) {
        replaceAll(tArr, false);
    }

    public void addAll(@NonNull T... tArr) {
        addAll(tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void replaceAll(@NonNull Collection<T> collection) {
        replaceAll(collection.toArray((Object[]) Array.newInstance((Class<?>) this.mTClass, collection.size())), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addAll(@NonNull Collection<T> collection) {
        addAll(collection.toArray((Object[]) Array.newInstance((Class<?>) this.mTClass, collection.size())), true);
    }
}
