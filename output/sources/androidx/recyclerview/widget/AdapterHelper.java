package androidx.recyclerview.widget;

import androidx.core.util.e;
import com.ahe.jscore.sdk.render.common.Constants;
import com.taobao.downloader.adpater.Monitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
final class AdapterHelper implements OpReorderer.Callback {
    private static final boolean DEBUG = false;
    static final int POSITION_TYPE_INVISIBLE = 0;
    static final int POSITION_TYPE_NEW_OR_LAID_OUT = 1;
    private static final String TAG = "AHT";
    final Callback mCallback;
    final boolean mDisableRecycler;
    private int mExistingUpdateTypes;
    Runnable mOnItemProcessedCallback;
    final OpReorderer mOpReorderer;
    final ArrayList<UpdateOp> mPendingUpdates;
    final ArrayList<UpdateOp> mPostponedList;
    private androidx.core.util.d<UpdateOp> mUpdateOpPool;

    public interface Callback {
        RecyclerView.ViewHolder findViewHolder(int i12);

        void markViewHoldersUpdated(int i12, int i13, Object obj);

        void offsetPositionsForAdd(int i12, int i13);

        void offsetPositionsForMove(int i12, int i13);

        void offsetPositionsForRemovingInvisible(int i12, int i13);

        void offsetPositionsForRemovingLaidOutOrNewView(int i12, int i13);

        void onDispatchFirstPass(UpdateOp updateOp);

        void onDispatchSecondPass(UpdateOp updateOp);
    }

    public static final class UpdateOp {
        static final int ADD = 1;
        static final int MOVE = 8;
        static final int POOL_SIZE = 30;
        static final int REMOVE = 2;
        static final int UPDATE = 4;
        int cmd;
        int itemCount;
        Object payload;
        int positionStart;

        public UpdateOp(int i12, int i13, int i14, Object obj) {
            this.cmd = i12;
            this.positionStart = i13;
            this.itemCount = i14;
            this.payload = obj;
        }

        public String cmdToString() {
            int i12 = this.cmd;
            if (i12 == 1) {
                return Monitor.POINT_ADD;
            }
            if (i12 == 2) {
                return "rm";
            }
            if (i12 != 4) {
                return i12 != 8 ? "??" : "mv";
            }
            return Constants.Event.PARAM_DIRECTION_UP;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i12 = this.cmd;
            if (i12 != updateOp.cmd) {
                return false;
            }
            if (i12 == 8 && Math.abs(this.itemCount - this.positionStart) == 1 && this.itemCount == updateOp.positionStart && this.positionStart == updateOp.itemCount) {
                return true;
            }
            if (this.itemCount != updateOp.itemCount || this.positionStart != updateOp.positionStart) {
                return false;
            }
            Object obj2 = this.payload;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.payload)) {
                    return false;
                }
            } else if (updateOp.payload != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            sb2.append(cmdToString());
            sb2.append(",s:");
            sb2.append(this.positionStart);
            sb2.append("c:");
            sb2.append(this.itemCount);
            sb2.append(",p:");
            return androidx.core.util.c.a(sb2, "]", this.payload);
        }
    }

    public AdapterHelper(Callback callback) {
        this(callback, false);
    }

    private void applyAdd(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyMove(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyRemove(UpdateOp updateOp) {
        boolean z12;
        byte b12;
        int i12 = updateOp.positionStart;
        int i13 = updateOp.itemCount + i12;
        byte b13 = -1;
        int i14 = i12;
        int i15 = 0;
        while (i14 < i13) {
            if (this.mCallback.findViewHolder(i14) != null || canFindInPreLayout(i14)) {
                if (b13 == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(2, i12, i15, null));
                    z12 = true;
                } else {
                    z12 = false;
                }
                b12 = 1;
            } else {
                if (b13 == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(2, i12, i15, null));
                    z12 = true;
                } else {
                    z12 = false;
                }
                b12 = 0;
            }
            if (z12) {
                i14 -= i15;
                i13 -= i15;
                i15 = 1;
            } else {
                i15++;
            }
            i14++;
            b13 = b12;
        }
        if (i15 != updateOp.itemCount) {
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(2, i12, i15, null);
        }
        if (b13 == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private void applyUpdate(UpdateOp updateOp) {
        int i12 = updateOp.positionStart;
        int i13 = updateOp.itemCount + i12;
        int i14 = i12;
        byte b12 = -1;
        int i15 = 0;
        while (i12 < i13) {
            if (this.mCallback.findViewHolder(i12) != null || canFindInPreLayout(i12)) {
                if (b12 == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(4, i14, i15, updateOp.payload));
                    i14 = i12;
                    i15 = 0;
                }
                b12 = 1;
            } else {
                if (b12 == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(4, i14, i15, updateOp.payload));
                    i14 = i12;
                    i15 = 0;
                }
                b12 = 0;
            }
            i15++;
            i12++;
        }
        if (i15 != updateOp.itemCount) {
            Object obj = updateOp.payload;
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(4, i14, i15, obj);
        }
        if (b12 == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private boolean canFindInPreLayout(int i12) {
        int size = this.mPostponedList.size();
        for (int i13 = 0; i13 < size; i13++) {
            UpdateOp updateOp = this.mPostponedList.get(i13);
            int i14 = updateOp.cmd;
            if (i14 == 8) {
                if (findPositionOffset(updateOp.itemCount, i13 + 1) == i12) {
                    return true;
                }
            } else if (i14 == 1) {
                int i15 = updateOp.positionStart;
                int i16 = updateOp.itemCount + i15;
                while (i15 < i16) {
                    if (findPositionOffset(i15, i13 + 1) == i12) {
                        return true;
                    }
                    i15++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void dispatchAndUpdateViewHolders(UpdateOp updateOp) {
        int i12;
        int i13 = updateOp.cmd;
        if (i13 == 1 || i13 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iUpdatePositionWithPostponed = updatePositionWithPostponed(updateOp.positionStart, i13);
        int i14 = updateOp.positionStart;
        int i15 = updateOp.cmd;
        if (i15 == 2) {
            i12 = 0;
        } else {
            if (i15 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + updateOp);
            }
            i12 = 1;
        }
        int i16 = 1;
        for (int i17 = 1; i17 < updateOp.itemCount; i17++) {
            int iUpdatePositionWithPostponed2 = updatePositionWithPostponed((i12 * i17) + updateOp.positionStart, updateOp.cmd);
            int i18 = updateOp.cmd;
            if (i18 == 2 ? iUpdatePositionWithPostponed2 != iUpdatePositionWithPostponed : !(i18 == 4 && iUpdatePositionWithPostponed2 == iUpdatePositionWithPostponed + 1)) {
                UpdateOp updateOpObtainUpdateOp = obtainUpdateOp(i18, iUpdatePositionWithPostponed, i16, updateOp.payload);
                dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp, i14);
                recycleUpdateOp(updateOpObtainUpdateOp);
                if (updateOp.cmd == 4) {
                    i14 += i16;
                }
                iUpdatePositionWithPostponed = iUpdatePositionWithPostponed2;
                i16 = 1;
            } else {
                i16++;
            }
        }
        Object obj = updateOp.payload;
        recycleUpdateOp(updateOp);
        if (i16 > 0) {
            UpdateOp updateOpObtainUpdateOp2 = obtainUpdateOp(updateOp.cmd, iUpdatePositionWithPostponed, i16, obj);
            dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp2, i14);
            recycleUpdateOp(updateOpObtainUpdateOp2);
        }
    }

    private void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        this.mPostponedList.add(updateOp);
        int i12 = updateOp.cmd;
        if (i12 == 1) {
            this.mCallback.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
            return;
        }
        if (i12 == 2) {
            this.mCallback.offsetPositionsForRemovingLaidOutOrNewView(updateOp.positionStart, updateOp.itemCount);
            return;
        }
        if (i12 == 4) {
            this.mCallback.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount, updateOp.payload);
        } else if (i12 == 8) {
            this.mCallback.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    private int updatePositionWithPostponed(int i12, int i13) {
        int i14;
        int i15;
        for (int size = this.mPostponedList.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = this.mPostponedList.get(size);
            int i16 = updateOp.cmd;
            if (i16 == 8) {
                int i17 = updateOp.positionStart;
                int i18 = updateOp.itemCount;
                if (i17 < i18) {
                    i15 = i17;
                    i14 = i18;
                } else {
                    i14 = i17;
                    i15 = i18;
                }
                if (i12 < i15 || i12 > i14) {
                    if (i12 < i17) {
                        if (i13 == 1) {
                            updateOp.positionStart = i17 + 1;
                            updateOp.itemCount = i18 + 1;
                        } else if (i13 == 2) {
                            updateOp.positionStart = i17 - 1;
                            updateOp.itemCount = i18 - 1;
                        }
                    }
                } else if (i15 == i17) {
                    if (i13 == 1) {
                        updateOp.itemCount = i18 + 1;
                    } else if (i13 == 2) {
                        updateOp.itemCount = i18 - 1;
                    }
                    i12++;
                } else {
                    if (i13 == 1) {
                        updateOp.positionStart = i17 + 1;
                    } else if (i13 == 2) {
                        updateOp.positionStart = i17 - 1;
                    }
                    i12--;
                }
            } else {
                int i19 = updateOp.positionStart;
                if (i19 <= i12) {
                    if (i16 == 1) {
                        i12 -= updateOp.itemCount;
                    } else if (i16 == 2) {
                        i12 += updateOp.itemCount;
                    }
                } else if (i13 == 1) {
                    updateOp.positionStart = i19 + 1;
                } else if (i13 == 2) {
                    updateOp.positionStart = i19 - 1;
                }
            }
        }
        for (int size2 = this.mPostponedList.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = this.mPostponedList.get(size2);
            if (updateOp2.cmd == 8) {
                int i22 = updateOp2.itemCount;
                if (i22 == updateOp2.positionStart || i22 < 0) {
                    this.mPostponedList.remove(size2);
                    recycleUpdateOp(updateOp2);
                }
            } else if (updateOp2.itemCount <= 0) {
                this.mPostponedList.remove(size2);
                recycleUpdateOp(updateOp2);
            }
        }
        return i12;
    }

    public AdapterHelper addUpdateOp(UpdateOp... updateOpArr) {
        Collections.addAll(this.mPendingUpdates, updateOpArr);
        return this;
    }

    public int applyPendingUpdatesToPosition(int i12) {
        int size = this.mPendingUpdates.size();
        for (int i13 = 0; i13 < size; i13++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i13);
            int i14 = updateOp.cmd;
            if (i14 != 1) {
                if (i14 == 2) {
                    int i15 = updateOp.positionStart;
                    if (i15 <= i12) {
                        int i16 = updateOp.itemCount;
                        if (i15 + i16 > i12) {
                            return -1;
                        }
                        i12 -= i16;
                    } else {
                        continue;
                    }
                } else if (i14 == 8) {
                    int i17 = updateOp.positionStart;
                    if (i17 == i12) {
                        i12 = updateOp.itemCount;
                    } else {
                        if (i17 < i12) {
                            i12--;
                        }
                        if (updateOp.itemCount <= i12) {
                            i12++;
                        }
                    }
                }
            } else if (updateOp.positionStart <= i12) {
                i12 += updateOp.itemCount;
            }
        }
        return i12;
    }

    public void consumePostponedUpdates() {
        int size = this.mPostponedList.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.mCallback.onDispatchSecondPass(this.mPostponedList.get(i12));
        }
        recycleUpdateOpsAndClearList(this.mPostponedList);
        this.mExistingUpdateTypes = 0;
    }

    public void consumeUpdatesInOnePass() {
        consumePostponedUpdates();
        int size = this.mPendingUpdates.size();
        for (int i12 = 0; i12 < size; i12++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i12);
            int i13 = updateOp.cmd;
            if (i13 == 1) {
                this.mCallback.onDispatchSecondPass(updateOp);
                this.mCallback.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
            } else if (i13 == 2) {
                this.mCallback.onDispatchSecondPass(updateOp);
                this.mCallback.offsetPositionsForRemovingInvisible(updateOp.positionStart, updateOp.itemCount);
            } else if (i13 == 4) {
                this.mCallback.onDispatchSecondPass(updateOp);
                this.mCallback.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount, updateOp.payload);
            } else if (i13 == 8) {
                this.mCallback.onDispatchSecondPass(updateOp);
                this.mCallback.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
            }
            Runnable runnable = this.mOnItemProcessedCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
        this.mExistingUpdateTypes = 0;
    }

    public void dispatchFirstPassAndUpdateViewHolders(UpdateOp updateOp, int i12) {
        this.mCallback.onDispatchFirstPass(updateOp);
        int i13 = updateOp.cmd;
        if (i13 == 2) {
            this.mCallback.offsetPositionsForRemovingInvisible(i12, updateOp.itemCount);
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.mCallback.markViewHoldersUpdated(i12, updateOp.itemCount, updateOp.payload);
        }
    }

    public int findPositionOffset(int i12) {
        return findPositionOffset(i12, 0);
    }

    public boolean hasAnyUpdateTypes(int i12) {
        return (i12 & this.mExistingUpdateTypes) != 0;
    }

    public boolean hasPendingUpdates() {
        return this.mPendingUpdates.size() > 0;
    }

    public boolean hasUpdates() {
        return (this.mPostponedList.isEmpty() || this.mPendingUpdates.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public UpdateOp obtainUpdateOp(int i12, int i13, int i14, Object obj) {
        UpdateOp updateOpAcquire = this.mUpdateOpPool.acquire();
        if (updateOpAcquire == null) {
            return new UpdateOp(i12, i13, i14, obj);
        }
        updateOpAcquire.cmd = i12;
        updateOpAcquire.positionStart = i13;
        updateOpAcquire.itemCount = i14;
        updateOpAcquire.payload = obj;
        return updateOpAcquire;
    }

    public boolean onItemRangeChanged(int i12, int i13, Object obj) {
        if (i13 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(4, i12, i13, obj));
        this.mExistingUpdateTypes |= 4;
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeInserted(int i12, int i13) {
        if (i13 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(1, i12, i13, null));
        this.mExistingUpdateTypes |= 1;
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeMoved(int i12, int i13, int i14) {
        if (i12 == i13) {
            return false;
        }
        if (i14 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.mPendingUpdates.add(obtainUpdateOp(8, i12, i13, null));
        this.mExistingUpdateTypes |= 8;
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeRemoved(int i12, int i13) {
        if (i13 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(2, i12, i13, null));
        this.mExistingUpdateTypes |= 2;
        return this.mPendingUpdates.size() == 1;
    }

    public void preProcess() {
        this.mOpReorderer.reorderOps(this.mPendingUpdates);
        int size = this.mPendingUpdates.size();
        for (int i12 = 0; i12 < size; i12++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i12);
            int i13 = updateOp.cmd;
            if (i13 == 1) {
                applyAdd(updateOp);
            } else if (i13 == 2) {
                applyRemove(updateOp);
            } else if (i13 == 4) {
                applyUpdate(updateOp);
            } else if (i13 == 8) {
                applyMove(updateOp);
            }
            Runnable runnable = this.mOnItemProcessedCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.mPendingUpdates.clear();
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public void recycleUpdateOp(UpdateOp updateOp) {
        if (this.mDisableRecycler) {
            return;
        }
        updateOp.payload = null;
        this.mUpdateOpPool.a(updateOp);
    }

    public void recycleUpdateOpsAndClearList(List<UpdateOp> list) {
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            recycleUpdateOp(list.get(i12));
        }
        list.clear();
    }

    public void reset() {
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
        recycleUpdateOpsAndClearList(this.mPostponedList);
        this.mExistingUpdateTypes = 0;
    }

    public AdapterHelper(Callback callback, boolean z12) {
        this.mUpdateOpPool = new e(30);
        this.mPendingUpdates = new ArrayList<>();
        this.mPostponedList = new ArrayList<>();
        this.mExistingUpdateTypes = 0;
        this.mCallback = callback;
        this.mDisableRecycler = z12;
        this.mOpReorderer = new OpReorderer(this);
    }

    public int findPositionOffset(int i12, int i13) {
        int size = this.mPostponedList.size();
        while (i13 < size) {
            UpdateOp updateOp = this.mPostponedList.get(i13);
            int i14 = updateOp.cmd;
            if (i14 == 8) {
                int i15 = updateOp.positionStart;
                if (i15 == i12) {
                    i12 = updateOp.itemCount;
                } else {
                    if (i15 < i12) {
                        i12--;
                    }
                    if (updateOp.itemCount <= i12) {
                        i12++;
                    }
                }
            } else {
                int i16 = updateOp.positionStart;
                if (i16 > i12) {
                    continue;
                } else if (i14 == 2) {
                    int i17 = updateOp.itemCount;
                    if (i12 < i16 + i17) {
                        return -1;
                    }
                    i12 -= i17;
                } else if (i14 == 1) {
                    i12 += updateOp.itemCount;
                }
            }
            i13++;
        }
        return i12;
    }
}
