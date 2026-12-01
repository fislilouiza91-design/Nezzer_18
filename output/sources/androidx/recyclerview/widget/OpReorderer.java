package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class OpReorderer {
    final Callback mCallback;

    public interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int i12, int i13, int i14, Object obj);

        void recycleUpdateOp(AdapterHelper.UpdateOp updateOp);
    }

    public OpReorderer(Callback callback) {
        this.mCallback = callback;
    }

    private int getLastMoveOutOfOrder(List<AdapterHelper.UpdateOp> list) {
        boolean z12 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).cmd != 8) {
                z12 = true;
            } else if (z12) {
                return size;
            }
        }
        return -1;
    }

    private void swapMoveAdd(List<AdapterHelper.UpdateOp> list, int i12, AdapterHelper.UpdateOp updateOp, int i13, AdapterHelper.UpdateOp updateOp2) {
        int i14 = updateOp.itemCount;
        int i15 = updateOp2.positionStart;
        int i16 = i14 < i15 ? -1 : 0;
        int i17 = updateOp.positionStart;
        if (i17 < i15) {
            i16++;
        }
        if (i15 <= i17) {
            updateOp.positionStart = i17 + updateOp2.itemCount;
        }
        int i18 = updateOp2.positionStart;
        if (i18 <= i14) {
            updateOp.itemCount = i14 + updateOp2.itemCount;
        }
        updateOp2.positionStart = i18 + i16;
        list.set(i12, updateOp2);
        list.set(i13, updateOp);
    }

    private void swapMoveOp(List<AdapterHelper.UpdateOp> list, int i12, int i13) {
        AdapterHelper.UpdateOp updateOp = list.get(i12);
        AdapterHelper.UpdateOp updateOp2 = list.get(i13);
        int i14 = updateOp2.cmd;
        if (i14 == 1) {
            swapMoveAdd(list, i12, updateOp, i13, updateOp2);
        } else if (i14 == 2) {
            swapMoveRemove(list, i12, updateOp, i13, updateOp2);
        } else {
            if (i14 != 4) {
                return;
            }
            swapMoveUpdate(list, i12, updateOp, i13, updateOp2);
        }
    }

    public void reorderOps(List<AdapterHelper.UpdateOp> list) {
        while (true) {
            int lastMoveOutOfOrder = getLastMoveOutOfOrder(list);
            if (lastMoveOutOfOrder == -1) {
                return;
            } else {
                swapMoveOp(list, lastMoveOutOfOrder, lastMoveOutOfOrder + 1);
            }
        }
    }

    public void swapMoveRemove(List<AdapterHelper.UpdateOp> list, int i12, AdapterHelper.UpdateOp updateOp, int i13, AdapterHelper.UpdateOp updateOp2) {
        boolean z12;
        int i14 = updateOp.positionStart;
        int i15 = updateOp.itemCount;
        boolean z13 = false;
        if (i14 < i15) {
            if (updateOp2.positionStart == i14 && updateOp2.itemCount == i15 - i14) {
                z12 = false;
                z13 = true;
            } else {
                z12 = false;
            }
        } else if (updateOp2.positionStart == i15 + 1 && updateOp2.itemCount == i14 - i15) {
            z12 = true;
            z13 = true;
        } else {
            z12 = true;
        }
        int i16 = updateOp2.positionStart;
        if (i15 < i16) {
            updateOp2.positionStart = i16 - 1;
        } else {
            int i17 = updateOp2.itemCount;
            if (i15 < i16 + i17) {
                updateOp2.itemCount = i17 - 1;
                updateOp.cmd = 2;
                updateOp.itemCount = 1;
                if (updateOp2.itemCount == 0) {
                    list.remove(i13);
                    this.mCallback.recycleUpdateOp(updateOp2);
                    return;
                }
                return;
            }
        }
        int i18 = updateOp.positionStart;
        int i19 = updateOp2.positionStart;
        AdapterHelper.UpdateOp updateOpObtainUpdateOp = null;
        if (i18 <= i19) {
            updateOp2.positionStart = i19 + 1;
        } else {
            int i22 = updateOp2.itemCount;
            if (i18 < i19 + i22) {
                updateOpObtainUpdateOp = this.mCallback.obtainUpdateOp(2, i18 + 1, (i19 + i22) - i18, null);
                updateOp2.itemCount = updateOp.positionStart - updateOp2.positionStart;
            }
        }
        if (z13) {
            list.set(i12, updateOp2);
            list.remove(i13);
            this.mCallback.recycleUpdateOp(updateOp);
            return;
        }
        if (z12) {
            if (updateOpObtainUpdateOp != null) {
                int i23 = updateOp.positionStart;
                if (i23 > updateOpObtainUpdateOp.positionStart) {
                    updateOp.positionStart = i23 - updateOpObtainUpdateOp.itemCount;
                }
                int i24 = updateOp.itemCount;
                if (i24 > updateOpObtainUpdateOp.positionStart) {
                    updateOp.itemCount = i24 - updateOpObtainUpdateOp.itemCount;
                }
            }
            int i25 = updateOp.positionStart;
            if (i25 > updateOp2.positionStart) {
                updateOp.positionStart = i25 - updateOp2.itemCount;
            }
            int i26 = updateOp.itemCount;
            if (i26 > updateOp2.positionStart) {
                updateOp.itemCount = i26 - updateOp2.itemCount;
            }
        } else {
            if (updateOpObtainUpdateOp != null) {
                int i27 = updateOp.positionStart;
                if (i27 >= updateOpObtainUpdateOp.positionStart) {
                    updateOp.positionStart = i27 - updateOpObtainUpdateOp.itemCount;
                }
                int i28 = updateOp.itemCount;
                if (i28 >= updateOpObtainUpdateOp.positionStart) {
                    updateOp.itemCount = i28 - updateOpObtainUpdateOp.itemCount;
                }
            }
            int i29 = updateOp.positionStart;
            if (i29 >= updateOp2.positionStart) {
                updateOp.positionStart = i29 - updateOp2.itemCount;
            }
            int i32 = updateOp.itemCount;
            if (i32 >= updateOp2.positionStart) {
                updateOp.itemCount = i32 - updateOp2.itemCount;
            }
        }
        list.set(i12, updateOp2);
        if (updateOp.positionStart != updateOp.itemCount) {
            list.set(i13, updateOp);
        } else {
            list.remove(i13);
        }
        if (updateOpObtainUpdateOp != null) {
            list.add(i12, updateOpObtainUpdateOp);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void swapMoveUpdate(List<AdapterHelper.UpdateOp> list, int i12, AdapterHelper.UpdateOp updateOp, int i13, AdapterHelper.UpdateOp updateOp2) {
        AdapterHelper.UpdateOp updateOpObtainUpdateOp;
        int i14;
        int i15;
        int i16;
        int i17 = updateOp.itemCount;
        int i18 = updateOp2.positionStart;
        AdapterHelper.UpdateOp updateOpObtainUpdateOp2 = null;
        if (i17 >= i18) {
            int i19 = updateOp2.itemCount;
            if (i17 < i18 + i19) {
                updateOp2.itemCount = i19 - 1;
                updateOpObtainUpdateOp = this.mCallback.obtainUpdateOp(4, updateOp.positionStart, 1, updateOp2.payload);
            }
            i14 = updateOp.positionStart;
            i15 = updateOp2.positionStart;
            if (i14 <= i15) {
                updateOp2.positionStart = i15 + 1;
            } else {
                i16 = updateOp2.itemCount;
                if (i14 < i15 + i16) {
                    int i22 = (i15 + i16) - i14;
                    updateOpObtainUpdateOp2 = this.mCallback.obtainUpdateOp(4, i14 + 1, i22, updateOp2.payload);
                    updateOp2.itemCount -= i22;
                }
            }
            list.set(i13, updateOp);
            if (updateOp2.itemCount > 0) {
                list.set(i12, updateOp2);
            } else {
                list.remove(i12);
                this.mCallback.recycleUpdateOp(updateOp2);
            }
            if (updateOpObtainUpdateOp != null) {
                list.add(i12, updateOpObtainUpdateOp);
            }
            if (updateOpObtainUpdateOp2 != null) {
                list.add(i12, updateOpObtainUpdateOp2);
            }
        }
        updateOp2.positionStart = i18 - 1;
        updateOpObtainUpdateOp = null;
        i14 = updateOp.positionStart;
        i15 = updateOp2.positionStart;
        if (i14 <= i15) {
            updateOp2.positionStart = i15 + 1;
        } else {
            i16 = updateOp2.itemCount;
            if (i14 < i15 + i16) {
                int i23 = (i15 + i16) - i14;
                updateOpObtainUpdateOp2 = this.mCallback.obtainUpdateOp(4, i14 + 1, i23, updateOp2.payload);
                updateOp2.itemCount -= i23;
            }
        }
        list.set(i13, updateOp);
        if (updateOp2.itemCount > 0) {
            list.set(i12, updateOp2);
        } else {
            list.remove(i12);
            this.mCallback.recycleUpdateOp(updateOp2);
        }
        if (updateOpObtainUpdateOp != null) {
            list.add(i12, updateOpObtainUpdateOp);
        }
        if (updateOpObtainUpdateOp2 != null) {
            list.add(i12, updateOpObtainUpdateOp2);
        }
    }
}
