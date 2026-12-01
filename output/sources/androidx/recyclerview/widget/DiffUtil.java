package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DiffUtil {
    private static final Comparator<Diagonal> DIAGONAL_COMPARATOR = new Comparator<Diagonal>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        public int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.f3793x - diagonal2.f3793x;
        }
    };

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i12, int i13);

        public abstract boolean areItemsTheSame(int i12, int i13);

        @Nullable
        public Object getChangePayload(int i12, int i13) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    public static class CenteredArray {
        private final int[] mData;
        private final int mMid;

        public CenteredArray(int i12) {
            int[] iArr = new int[i12];
            this.mData = iArr;
            this.mMid = iArr.length / 2;
        }

        public int[] backingData() {
            return this.mData;
        }

        public void fill(int i12) {
            Arrays.fill(this.mData, i12);
        }

        public int get(int i12) {
            return this.mData[i12 + this.mMid];
        }

        public void set(int i12, int i13) {
            this.mData[i12 + this.mMid] = i13;
        }
    }

    public static class Diagonal {
        public final int size;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f3793x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f3794y;

        public Diagonal(int i12, int i13, int i14) {
            this.f3793x = i12;
            this.f3794y = i13;
            this.size = i14;
        }

        public int endX() {
            return this.f3793x + this.size;
        }

        public int endY() {
            return this.f3794y + this.size;
        }
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_MASK = 15;
        private static final int FLAG_MOVED = 12;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 4;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final List<Diagonal> mDiagonals;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;

        public DiffResult(Callback callback, List<Diagonal> list, int[] iArr, int[] iArr2, boolean z12) {
            this.mDiagonals = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z12;
            addEdgeDiagonals();
            findMatchingItems();
        }

        private void addEdgeDiagonals() {
            Diagonal diagonal = this.mDiagonals.isEmpty() ? null : this.mDiagonals.get(0);
            if (diagonal == null || diagonal.f3793x != 0 || diagonal.f3794y != 0) {
                this.mDiagonals.add(0, new Diagonal(0, 0, 0));
            }
            this.mDiagonals.add(new Diagonal(this.mOldListSize, this.mNewListSize, 0));
        }

        private void findMatchingAddition(int i12) {
            int size = this.mDiagonals.size();
            int iEndY = 0;
            for (int i13 = 0; i13 < size; i13++) {
                Diagonal diagonal = this.mDiagonals.get(i13);
                while (iEndY < diagonal.f3794y) {
                    if (this.mNewItemStatuses[iEndY] == 0 && this.mCallback.areItemsTheSame(i12, iEndY)) {
                        int i14 = this.mCallback.areContentsTheSame(i12, iEndY) ? 8 : 4;
                        this.mOldItemStatuses[i12] = (iEndY << 4) | i14;
                        this.mNewItemStatuses[iEndY] = (i12 << 4) | i14;
                        return;
                    }
                    iEndY++;
                }
                iEndY = diagonal.endY();
            }
        }

        private void findMatchingItems() {
            for (Diagonal diagonal : this.mDiagonals) {
                for (int i12 = 0; i12 < diagonal.size; i12++) {
                    int i13 = diagonal.f3793x + i12;
                    int i14 = diagonal.f3794y + i12;
                    int i15 = this.mCallback.areContentsTheSame(i13, i14) ? 1 : 2;
                    this.mOldItemStatuses[i13] = (i14 << 4) | i15;
                    this.mNewItemStatuses[i14] = (i13 << 4) | i15;
                }
            }
            if (this.mDetectMoves) {
                findMoveMatches();
            }
        }

        private void findMoveMatches() {
            int iEndX = 0;
            for (Diagonal diagonal : this.mDiagonals) {
                while (iEndX < diagonal.f3793x) {
                    if (this.mOldItemStatuses[iEndX] == 0) {
                        findMatchingAddition(iEndX);
                    }
                    iEndX++;
                }
                iEndX = diagonal.endX();
            }
        }

        @Nullable
        private static PostponedUpdate getPostponedUpdate(Collection<PostponedUpdate> collection, int i12, boolean z12) {
            PostponedUpdate next;
            Iterator<PostponedUpdate> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.posInOwnerList == i12 && next.removal == z12) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate next2 = it.next();
                if (z12) {
                    next2.currentPos--;
                } else {
                    next2.currentPos++;
                }
            }
            return next;
        }

        public int convertNewPositionToOld(@IntRange(from = 0) int i12) {
            if (i12 < 0 || i12 >= this.mNewListSize) {
                StringBuilder sbA = q.a(i12, "Index out of bounds - passed position = ", ", new list size = ");
                sbA.append(this.mNewListSize);
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            int i13 = this.mNewItemStatuses[i12];
            if ((i13 & 15) == 0) {
                return -1;
            }
            return i13 >> 4;
        }

        public int convertOldPositionToNew(@IntRange(from = 0) int i12) {
            if (i12 < 0 || i12 >= this.mOldListSize) {
                StringBuilder sbA = q.a(i12, "Index out of bounds - passed position = ", ", old list size = ");
                sbA.append(this.mOldListSize);
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            int i13 = this.mOldItemStatuses[i12];
            if ((i13 & 15) == 0) {
                return -1;
            }
            return i13 >> 4;
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }

        public void dispatchUpdatesTo(@NonNull ListUpdateCallback listUpdateCallback) {
            int i12;
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            int i13 = this.mOldListSize;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i14 = this.mOldListSize;
            int i15 = this.mNewListSize;
            for (int size = this.mDiagonals.size() - 1; size >= 0; size--) {
                Diagonal diagonal = this.mDiagonals.get(size);
                int iEndX = diagonal.endX();
                int iEndY = diagonal.endY();
                while (true) {
                    if (i14 <= iEndX) {
                        break;
                    }
                    i14--;
                    int i16 = this.mOldItemStatuses[i14];
                    if ((i16 & 12) != 0) {
                        int i17 = i16 >> 4;
                        PostponedUpdate postponedUpdate = getPostponedUpdate(arrayDeque, i17, false);
                        if (postponedUpdate != null) {
                            int i18 = (i13 - postponedUpdate.currentPos) - 1;
                            batchingListUpdateCallback.onMoved(i14, i18);
                            if ((i16 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i18, 1, this.mCallback.getChangePayload(i14, i17));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i14, (i13 - i14) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.onRemoved(i14, 1);
                        i13--;
                    }
                }
                while (i15 > iEndY) {
                    i15--;
                    int i19 = this.mNewItemStatuses[i15];
                    if ((i19 & 12) != 0) {
                        int i22 = i19 >> 4;
                        PostponedUpdate postponedUpdate2 = getPostponedUpdate(arrayDeque, i22, true);
                        if (postponedUpdate2 == null) {
                            arrayDeque.add(new PostponedUpdate(i15, i13 - i14, false));
                        } else {
                            batchingListUpdateCallback.onMoved((i13 - postponedUpdate2.currentPos) - 1, i14);
                            if ((i19 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i14, 1, this.mCallback.getChangePayload(i22, i15));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.onInserted(i14, 1);
                        i13++;
                    }
                }
                int i23 = diagonal.f3793x;
                int i24 = diagonal.f3794y;
                for (i12 = 0; i12 < diagonal.size; i12++) {
                    if ((this.mOldItemStatuses[i23] & 15) == 2) {
                        batchingListUpdateCallback.onChanged(i23, 1, this.mCallback.getChangePayload(i23, i24));
                    }
                    i23++;
                    i24++;
                }
                i14 = diagonal.f3793x;
                i15 = diagonal.f3794y;
            }
            batchingListUpdateCallback.dispatchLastEvent();
        }
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(@NonNull T t7, @NonNull T t12);

        public abstract boolean areItemsTheSame(@NonNull T t7, @NonNull T t12);

        @Nullable
        public Object getChangePayload(@NonNull T t7, @NonNull T t12) {
            return null;
        }
    }

    public static class PostponedUpdate {
        int currentPos;
        int posInOwnerList;
        boolean removal;

        public PostponedUpdate(int i12, int i13, boolean z12) {
            this.posInOwnerList = i12;
            this.currentPos = i13;
            this.removal = z12;
        }
    }

    public static class Range {
        int newListEnd;
        int newListStart;
        int oldListEnd;
        int oldListStart;

        public Range() {
        }

        public int newSize() {
            return this.newListEnd - this.newListStart;
        }

        public int oldSize() {
            return this.oldListEnd - this.oldListStart;
        }

        public Range(int i12, int i13, int i14, int i15) {
            this.oldListStart = i12;
            this.oldListEnd = i13;
            this.newListStart = i14;
            this.newListEnd = i15;
        }
    }

    public static class Snake {
        public int endX;
        public int endY;
        public boolean reverse;
        public int startX;
        public int startY;

        public int diagonalSize() {
            return Math.min(this.endX - this.startX, this.endY - this.startY);
        }

        public boolean hasAdditionOrRemoval() {
            return this.endY - this.startY != this.endX - this.startX;
        }

        public boolean isAddition() {
            return this.endY - this.startY > this.endX - this.startX;
        }

        @NonNull
        public Diagonal toDiagonal() {
            if (!hasAdditionOrRemoval()) {
                int i12 = this.startX;
                return new Diagonal(i12, this.startY, this.endX - i12);
            }
            if (this.reverse) {
                return new Diagonal(this.startX, this.startY, diagonalSize());
            }
            return isAddition() ? new Diagonal(this.startX, this.startY + 1, diagonalSize()) : new Diagonal(this.startX + 1, this.startY, diagonalSize());
        }
    }

    private DiffUtil() {
    }

    @Nullable
    private static Snake backward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i12) {
        int i13;
        int i14;
        int i15;
        boolean z12 = (range.oldSize() - range.newSize()) % 2 == 0;
        int iOldSize = range.oldSize() - range.newSize();
        int i16 = -i12;
        for (int i17 = i16; i17 <= i12; i17 += 2) {
            if (i17 == i16 || (i17 != i12 && centeredArray2.get(i17 + 1) < centeredArray2.get(i17 - 1))) {
                i13 = centeredArray2.get(i17 + 1);
                i14 = i13;
            } else {
                i13 = centeredArray2.get(i17 - 1);
                i14 = i13 - 1;
            }
            int i18 = range.newListEnd - ((range.oldListEnd - i14) - i17);
            int i19 = (i12 == 0 || i14 != i13) ? i18 : i18 + 1;
            while (i14 > range.oldListStart && i18 > range.newListStart && callback.areItemsTheSame(i14 - 1, i18 - 1)) {
                i14--;
                i18--;
            }
            centeredArray2.set(i17, i14);
            if (z12 && (i15 = iOldSize - i17) >= i16 && i15 <= i12 && centeredArray.get(i15) >= i14) {
                Snake snake = new Snake();
                snake.startX = i14;
                snake.startY = i18;
                snake.endX = i13;
                snake.endY = i19;
                snake.reverse = true;
                return snake;
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback) {
        return calculateDiff(callback, true);
    }

    @Nullable
    private static Snake forward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i12) {
        int i13;
        int i14;
        int i15;
        boolean z12 = Math.abs(range.oldSize() - range.newSize()) % 2 == 1;
        int iOldSize = range.oldSize() - range.newSize();
        int i16 = -i12;
        for (int i17 = i16; i17 <= i12; i17 += 2) {
            if (i17 == i16 || (i17 != i12 && centeredArray.get(i17 + 1) > centeredArray.get(i17 - 1))) {
                i13 = centeredArray.get(i17 + 1);
                i14 = i13;
            } else {
                i13 = centeredArray.get(i17 - 1);
                i14 = i13 + 1;
            }
            int i18 = ((i14 - range.oldListStart) + range.newListStart) - i17;
            int i19 = (i12 == 0 || i14 != i13) ? i18 : i18 - 1;
            while (i14 < range.oldListEnd && i18 < range.newListEnd && callback.areItemsTheSame(i14, i18)) {
                i14++;
                i18++;
            }
            centeredArray.set(i17, i14);
            if (z12 && (i15 = iOldSize - i17) >= i16 + 1 && i15 <= i12 - 1 && centeredArray2.get(i15) <= i14) {
                Snake snake = new Snake();
                snake.startX = i13;
                snake.startY = i19;
                snake.endX = i14;
                snake.endY = i18;
                snake.reverse = false;
                return snake;
            }
        }
        return null;
    }

    @Nullable
    private static Snake midPoint(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
        if (range.oldSize() >= 1 && range.newSize() >= 1) {
            int iOldSize = ((range.oldSize() + range.newSize()) + 1) / 2;
            centeredArray.set(1, range.oldListStart);
            centeredArray2.set(1, range.oldListEnd);
            for (int i12 = 0; i12 < iOldSize; i12++) {
                Snake snakeForward = forward(range, callback, centeredArray, centeredArray2, i12);
                if (snakeForward != null) {
                    return snakeForward;
                }
                Snake snakeBackward = backward(range, callback, centeredArray, centeredArray2, i12);
                if (snakeBackward != null) {
                    return snakeBackward;
                }
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback, boolean z12) {
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, oldListSize, 0, newListSize));
        int i12 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        CenteredArray centeredArray = new CenteredArray(i12);
        CenteredArray centeredArray2 = new CenteredArray(i12);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeMidPoint = midPoint(range, callback, centeredArray, centeredArray2);
            if (snakeMidPoint != null) {
                if (snakeMidPoint.diagonalSize() > 0) {
                    arrayList.add(snakeMidPoint.toDiagonal());
                }
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.oldListStart = range.oldListStart;
                range2.newListStart = range.newListStart;
                range2.oldListEnd = snakeMidPoint.startX;
                range2.newListEnd = snakeMidPoint.startY;
                arrayList2.add(range2);
                range.oldListEnd = range.oldListEnd;
                range.newListEnd = range.newListEnd;
                range.oldListStart = snakeMidPoint.endX;
                range.newListStart = snakeMidPoint.endY;
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, DIAGONAL_COMPARATOR);
        return new DiffResult(callback, arrayList, centeredArray.backingData(), centeredArray2.backingData(), z12);
    }
}
