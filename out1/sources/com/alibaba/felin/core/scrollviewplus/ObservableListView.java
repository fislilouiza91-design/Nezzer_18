package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseIntArray f10003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbsListView.OnScrollListener f10004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f10005h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10010e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseIntArray f10011f;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f10007b = -1;
                savedState.f10006a = parcel.readInt();
                savedState.f10007b = parcel.readInt();
                savedState.f10008c = parcel.readInt();
                savedState.f10009d = parcel.readInt();
                savedState.f10010e = parcel.readInt();
                savedState.f10011f = new SparseIntArray();
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        savedState.f10011f.put(parcel.readInt(), parcel.readInt());
                    }
                }
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10006a);
            parcel.writeInt(this.f10007b);
            parcel.writeInt(this.f10008c);
            parcel.writeInt(this.f10009d);
            parcel.writeInt(this.f10010e);
            SparseIntArray sparseIntArray = this.f10011f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    parcel.writeInt(this.f10011f.keyAt(i11));
                    parcel.writeInt(this.f10011f.valueAt(i11));
                }
            }
        }
    }

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            ObservableListView observableListView = ObservableListView.this;
            if (observableListView.f10004g != null) {
                observableListView.f10004g.onScroll(absListView, i10, i11, i12);
            }
            observableListView.getClass();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            ObservableListView observableListView = ObservableListView.this;
            if (observableListView.f10004g != null) {
                observableListView.f10004g.onScrollStateChanged(absListView, i10);
            }
        }
    }

    public ObservableListView(Context context) {
        super(context);
        this.f9999b = -1;
        this.f10005h = new a();
        this.f10003f = new SparseIntArray();
        super.setOnScrollListener(this.f10005h);
    }

    public void computeScrollHeightAgain(int i10, int i11) {
        if (this.f10000c == 0) {
            return;
        }
        if (i11 != 0) {
            int firstVisiblePosition = getFirstVisiblePosition() - 1;
            for (int i12 = firstVisiblePosition; i12 >= 0; i12--) {
                View childAt = getChildAt(i12);
                if (childAt == null) {
                    this.f10000c = (i11 * firstVisiblePosition) + this.f10000c;
                    return;
                }
                int headerViewsCount = getHeaderViewsCount() + i12;
                if (this.f10003f.get(headerViewsCount) != 0 && childAt.getHeight() != 0 && childAt.getHeight() != this.f10003f.get(headerViewsCount)) {
                    this.f10000c += childAt.getHeight() - this.f10003f.get(headerViewsCount);
                }
            }
        }
        this.f10000c += i10;
    }

    public int getCurrentScrollY() {
        return this.f10002e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f9998a = savedState.f10006a;
        this.f9999b = savedState.f10007b;
        this.f10000c = savedState.f10008c;
        this.f10001d = savedState.f10009d;
        this.f10002e = savedState.f10010e;
        this.f10003f = savedState.f10011f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10006a = this.f9998a;
        savedState.f10007b = this.f9999b;
        savedState.f10008c = this.f10000c;
        savedState.f10009d = this.f10001d;
        savedState.f10010e = this.f10002e;
        savedState.f10011f = this.f10003f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void resetScroll() {
        this.f10000c = 0;
        this.f10002e = 0;
        this.f10001d = 0;
        this.f9999b = -1;
        this.f9998a = 0;
        this.f10003f.clear();
        this.f10003f = new SparseIntArray();
    }

    public void scrollVerticallyTo(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            setSelection(i10 / childAt.getHeight());
        }
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f10004g = onScrollListener;
    }

    public void setScrollViewCallbacks(com.alibaba.felin.core.scrollviewplus.a aVar) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
    }

    public ObservableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9999b = -1;
        this.f10005h = new a();
        this.f10003f = new SparseIntArray();
        super.setOnScrollListener(this.f10005h);
    }

    public ObservableListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9999b = -1;
        this.f10005h = new a();
        this.f10003f = new SparseIntArray();
        super.setOnScrollListener(this.f10005h);
    }
}
