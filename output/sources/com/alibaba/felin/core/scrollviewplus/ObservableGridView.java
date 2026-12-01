package com.alibaba.felin.core.scrollviewplus;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.GridView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseIntArray f12097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbsListView.OnScrollListener f12098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12099h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12103d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12104e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseIntArray f12105f;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f12101b = -1;
                savedState.f12100a = parcel.readInt();
                savedState.f12101b = parcel.readInt();
                savedState.f12102c = parcel.readInt();
                savedState.f12103d = parcel.readInt();
                savedState.f12104e = parcel.readInt();
                savedState.f12105f = new SparseIntArray();
                int i12 = parcel.readInt();
                if (i12 > 0) {
                    for (int i13 = 0; i13 < i12; i13++) {
                        savedState.f12105f.put(parcel.readInt(), parcel.readInt());
                    }
                }
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f12100a);
            parcel.writeInt(this.f12101b);
            parcel.writeInt(this.f12102c);
            parcel.writeInt(this.f12103d);
            parcel.writeInt(this.f12104e);
            SparseIntArray sparseIntArray = this.f12105f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i13 = 0; i13 < size; i13++) {
                    parcel.writeInt(this.f12105f.keyAt(i13));
                    parcel.writeInt(this.f12105f.valueAt(i13));
                }
            }
        }
    }

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
            ObservableGridView observableGridView = ObservableGridView.this;
            if (observableGridView.f12098g != null) {
                observableGridView.f12098g.onScroll(absListView, i12, i13, i14);
            }
            observableGridView.getClass();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
            ObservableGridView observableGridView = ObservableGridView.this;
            if (observableGridView.f12098g != null) {
                observableGridView.f12098g.onScrollStateChanged(absListView, i12);
            }
        }
    }

    public ObservableGridView(Context context) {
        super(context);
        this.f12093b = -1;
        this.f12099h = new a();
        this.f12097f = new SparseIntArray();
        super.setOnScrollListener(this.f12099h);
    }

    @SuppressLint({"NewApi"})
    private int getNumColumnsCompat() {
        return getNumColumns();
    }

    public int getCurrentScrollY() {
        return this.f12096e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f12092a = savedState.f12100a;
        this.f12093b = savedState.f12101b;
        this.f12094c = savedState.f12102c;
        this.f12095d = savedState.f12103d;
        this.f12096e = savedState.f12104e;
        this.f12097f = savedState.f12105f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12100a = this.f12092a;
        savedState.f12101b = this.f12093b;
        savedState.f12102c = this.f12094c;
        savedState.f12103d = this.f12095d;
        savedState.f12104e = this.f12096e;
        savedState.f12105f = this.f12097f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void scrollVerticallyTo(int i12) {
        scrollTo(0, i12);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f12098g = onScrollListener;
    }

    public void setScrollViewCallbacks(com.alibaba.felin.core.scrollviewplus.a aVar) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
    }

    public ObservableGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12093b = -1;
        this.f12099h = new a();
        this.f12097f = new SparseIntArray();
        super.setOnScrollListener(this.f12099h);
    }

    public ObservableGridView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12093b = -1;
        this.f12099h = new a();
        this.f12097f = new SparseIntArray();
        super.setOnScrollListener(this.f12099h);
    }
}
