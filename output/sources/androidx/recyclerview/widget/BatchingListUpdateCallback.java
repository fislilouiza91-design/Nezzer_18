package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {
    private static final int TYPE_ADD = 1;
    private static final int TYPE_CHANGE = 3;
    private static final int TYPE_NONE = 0;
    private static final int TYPE_REMOVE = 2;
    final ListUpdateCallback mWrapped;
    int mLastEventType = 0;
    int mLastEventPosition = -1;
    int mLastEventCount = -1;
    Object mLastEventPayload = null;

    public BatchingListUpdateCallback(@NonNull ListUpdateCallback listUpdateCallback) {
        this.mWrapped = listUpdateCallback;
    }

    public void dispatchLastEvent() {
        int i12 = this.mLastEventType;
        if (i12 == 0) {
            return;
        }
        if (i12 == 1) {
            this.mWrapped.onInserted(this.mLastEventPosition, this.mLastEventCount);
        } else if (i12 == 2) {
            this.mWrapped.onRemoved(this.mLastEventPosition, this.mLastEventCount);
        } else if (i12 == 3) {
            this.mWrapped.onChanged(this.mLastEventPosition, this.mLastEventCount, this.mLastEventPayload);
        }
        this.mLastEventPayload = null;
        this.mLastEventType = 0;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    @SuppressLint({"UnknownNullness"})
    public void onChanged(int i12, int i13, Object obj) {
        int i14;
        if (this.mLastEventType == 3) {
            int i15 = this.mLastEventPosition;
            int i16 = this.mLastEventCount;
            if (i12 <= i15 + i16 && (i14 = i12 + i13) >= i15 && this.mLastEventPayload == obj) {
                this.mLastEventPosition = Math.min(i12, i15);
                this.mLastEventCount = Math.max(i16 + i15, i14) - this.mLastEventPosition;
                return;
            }
        }
        dispatchLastEvent();
        this.mLastEventPosition = i12;
        this.mLastEventCount = i13;
        this.mLastEventPayload = obj;
        this.mLastEventType = 3;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int i12, int i13) {
        int i14;
        if (this.mLastEventType == 1 && i12 >= (i14 = this.mLastEventPosition)) {
            int i15 = this.mLastEventCount;
            if (i12 <= i14 + i15) {
                this.mLastEventCount = i15 + i13;
                this.mLastEventPosition = Math.min(i12, i14);
                return;
            }
        }
        dispatchLastEvent();
        this.mLastEventPosition = i12;
        this.mLastEventCount = i13;
        this.mLastEventType = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int i12, int i13) {
        dispatchLastEvent();
        this.mWrapped.onMoved(i12, i13);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int i12, int i13) {
        int i14;
        if (this.mLastEventType == 2 && (i14 = this.mLastEventPosition) >= i12 && i14 <= i12 + i13) {
            this.mLastEventCount += i13;
            this.mLastEventPosition = i12;
        } else {
            dispatchLastEvent();
            this.mLastEventPosition = i12;
            this.mLastEventCount = i13;
            this.mLastEventType = 2;
        }
    }
}
