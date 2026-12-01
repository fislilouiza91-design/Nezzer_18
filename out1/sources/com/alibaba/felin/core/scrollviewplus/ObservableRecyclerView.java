package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableRecyclerView extends ExtendedRecyclerView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseIntArray f10018n;

    public static class SavedState implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseIntArray f10025f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Parcelable f10026g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final AnonymousClass1 f10019h = new SavedState() { // from class: com.alibaba.felin.core.scrollviewplus.ObservableRecyclerView.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.f10021b = -1;
                Parcelable parcelable = parcel.readParcelable(RecyclerView.class.getClassLoader());
                if (parcelable == null) {
                    parcelable = SavedState.f10019h;
                }
                savedState.f10026g = parcelable;
                savedState.f10020a = parcel.readInt();
                savedState.f10021b = parcel.readInt();
                savedState.f10022c = parcel.readInt();
                savedState.f10023d = parcel.readInt();
                savedState.f10024e = parcel.readInt();
                savedState.f10025f = new SparseIntArray();
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        savedState.f10025f.put(parcel.readInt(), parcel.readInt());
                    }
                }
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public /* synthetic */ SavedState(int i10) {
            this();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f10026g, i10);
            parcel.writeInt(this.f10020a);
            parcel.writeInt(this.f10021b);
            parcel.writeInt(this.f10022c);
            parcel.writeInt(this.f10023d);
            parcel.writeInt(this.f10024e);
            SparseIntArray sparseIntArray = this.f10025f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    parcel.writeInt(this.f10025f.keyAt(i11));
                    parcel.writeInt(this.f10025f.valueAt(i11));
                }
            }
        }

        private SavedState() {
            this.f10021b = -1;
            this.f10026g = null;
        }
    }

    public ObservableRecyclerView(Context context) {
        super(context);
        this.f10014j = -1;
        this.f10018n = new SparseIntArray();
    }

    public int getCurrentScrollY() {
        return this.f10017m;
    }

    @Override // com.alibaba.felin.core.recycler.ExtendedRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f10013i = savedState.f10020a;
        this.f10014j = savedState.f10021b;
        this.f10015k = savedState.f10022c;
        this.f10016l = savedState.f10023d;
        this.f10017m = savedState.f10024e;
        this.f10018n = savedState.f10025f;
        super.onRestoreInstanceState(savedState.f10026g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        SavedState savedState = new SavedState();
        savedState.f10021b = -1;
        if (parcelableOnSaveInstanceState == SavedState.f10019h) {
            parcelableOnSaveInstanceState = null;
        }
        savedState.f10026g = parcelableOnSaveInstanceState;
        savedState.f10020a = this.f10013i;
        savedState.f10021b = this.f10014j;
        savedState.f10022c = this.f10015k;
        savedState.f10023d = this.f10016l;
        savedState.f10024e = this.f10017m;
        savedState.f10025f = this.f10018n;
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // com.alibaba.felin.core.recycler.ExtendedRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void scrollVerticallyTo(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            scrollVerticallyToPosition(i10 / childAt.getHeight());
        }
    }

    public void scrollVerticallyToPosition(int i10) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
            scrollToPosition(i10);
        } else {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i10, 0);
        }
    }

    public void setScrollViewCallbacks(a aVar) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
    }

    public ObservableRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10014j = -1;
        this.f10018n = new SparseIntArray();
    }

    public ObservableRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10014j = -1;
        this.f10018n = new SparseIntArray();
    }
}
