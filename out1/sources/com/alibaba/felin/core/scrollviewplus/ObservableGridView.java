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
    public int f9983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseIntArray f9988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbsListView.OnScrollListener f9989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f9990h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f9995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseIntArray f9996f;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f9992b = -1;
                savedState.f9991a = parcel.readInt();
                savedState.f9992b = parcel.readInt();
                savedState.f9993c = parcel.readInt();
                savedState.f9994d = parcel.readInt();
                savedState.f9995e = parcel.readInt();
                savedState.f9996f = new SparseIntArray();
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        savedState.f9996f.put(parcel.readInt(), parcel.readInt());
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
            parcel.writeInt(this.f9991a);
            parcel.writeInt(this.f9992b);
            parcel.writeInt(this.f9993c);
            parcel.writeInt(this.f9994d);
            parcel.writeInt(this.f9995e);
            SparseIntArray sparseIntArray = this.f9996f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    parcel.writeInt(this.f9996f.keyAt(i11));
                    parcel.writeInt(this.f9996f.valueAt(i11));
                }
            }
        }
    }

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            ObservableGridView observableGridView = ObservableGridView.this;
            if (observableGridView.f9989g != null) {
                observableGridView.f9989g.onScroll(absListView, i10, i11, i12);
            }
            observableGridView.getClass();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            ObservableGridView observableGridView = ObservableGridView.this;
            if (observableGridView.f9989g != null) {
                observableGridView.f9989g.onScrollStateChanged(absListView, i10);
            }
        }
    }

    public ObservableGridView(Context context) {
        super(context);
        this.f9984b = -1;
        this.f9990h = new a();
        this.f9988f = new SparseIntArray();
        super.setOnScrollListener(this.f9990h);
    }

    @SuppressLint({"NewApi"})
    private int getNumColumnsCompat() {
        return getNumColumns();
    }

    public int getCurrentScrollY() {
        return this.f9987e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f9983a = savedState.f9991a;
        this.f9984b = savedState.f9992b;
        this.f9985c = savedState.f9993c;
        this.f9986d = savedState.f9994d;
        this.f9987e = savedState.f9995e;
        this.f9988f = savedState.f9996f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9991a = this.f9983a;
        savedState.f9992b = this.f9984b;
        savedState.f9993c = this.f9985c;
        savedState.f9994d = this.f9986d;
        savedState.f9995e = this.f9987e;
        savedState.f9996f = this.f9988f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void scrollVerticallyTo(int i10) {
        scrollTo(0, i10);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f9989g = onScrollListener;
    }

    public void setScrollViewCallbacks(com.alibaba.felin.core.scrollviewplus.a aVar) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
    }

    public ObservableGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9984b = -1;
        this.f9990h = new a();
        this.f9988f = new SparseIntArray();
        super.setOnScrollListener(this.f9990h);
    }

    public ObservableGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9984b = -1;
        this.f9990h = new a();
        this.f9988f = new SparseIntArray();
        super.setOnScrollListener(this.f9990h);
    }
}
