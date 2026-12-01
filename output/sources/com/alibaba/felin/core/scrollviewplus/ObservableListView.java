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
    public int f12107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseIntArray f12112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbsListView.OnScrollListener f12113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12114h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseIntArray f12120f;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f12116b = -1;
                savedState.f12115a = parcel.readInt();
                savedState.f12116b = parcel.readInt();
                savedState.f12117c = parcel.readInt();
                savedState.f12118d = parcel.readInt();
                savedState.f12119e = parcel.readInt();
                savedState.f12120f = new SparseIntArray();
                int i12 = parcel.readInt();
                if (i12 > 0) {
                    for (int i13 = 0; i13 < i12; i13++) {
                        savedState.f12120f.put(parcel.readInt(), parcel.readInt());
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
            parcel.writeInt(this.f12115a);
            parcel.writeInt(this.f12116b);
            parcel.writeInt(this.f12117c);
            parcel.writeInt(this.f12118d);
            parcel.writeInt(this.f12119e);
            SparseIntArray sparseIntArray = this.f12120f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i13 = 0; i13 < size; i13++) {
                    parcel.writeInt(this.f12120f.keyAt(i13));
                    parcel.writeInt(this.f12120f.valueAt(i13));
                }
            }
        }
    }

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
            ObservableListView observableListView = ObservableListView.this;
            if (observableListView.f12113g != null) {
                observableListView.f12113g.onScroll(absListView, i12, i13, i14);
            }
            observableListView.getClass();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
            ObservableListView observableListView = ObservableListView.this;
            if (observableListView.f12113g != null) {
                observableListView.f12113g.onScrollStateChanged(absListView, i12);
            }
        }
    }

    public ObservableListView(Context context) {
        super(context);
        this.f12108b = -1;
        this.f12114h = new a();
        this.f12112f = new SparseIntArray();
        super.setOnScrollListener(this.f12114h);
    }

    public void computeScrollHeightAgain(int i12, int i13) {
        if (this.f12109c == 0) {
            return;
        }
        if (i13 != 0) {
            int firstVisiblePosition = getFirstVisiblePosition() - 1;
            for (int i14 = firstVisiblePosition; i14 >= 0; i14--) {
                View childAt = getChildAt(i14);
                if (childAt == null) {
                    this.f12109c = (i13 * firstVisiblePosition) + this.f12109c;
                    return;
                }
                int headerViewsCount = getHeaderViewsCount() + i14;
                if (this.f12112f.get(headerViewsCount) != 0 && childAt.getHeight() != 0 && childAt.getHeight() != this.f12112f.get(headerViewsCount)) {
                    this.f12109c += childAt.getHeight() - this.f12112f.get(headerViewsCount);
                }
            }
        }
        this.f12109c += i12;
    }

    public int getCurrentScrollY() {
        return this.f12111e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f12107a = savedState.f12115a;
        this.f12108b = savedState.f12116b;
        this.f12109c = savedState.f12117c;
        this.f12110d = savedState.f12118d;
        this.f12111e = savedState.f12119e;
        this.f12112f = savedState.f12120f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12115a = this.f12107a;
        savedState.f12116b = this.f12108b;
        savedState.f12117c = this.f12109c;
        savedState.f12118d = this.f12110d;
        savedState.f12119e = this.f12111e;
        savedState.f12120f = this.f12112f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void resetScroll() {
        this.f12109c = 0;
        this.f12111e = 0;
        this.f12110d = 0;
        this.f12108b = -1;
        this.f12107a = 0;
        this.f12112f.clear();
        this.f12112f = new SparseIntArray();
    }

    public void scrollVerticallyTo(int i12) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            setSelection(i12 / childAt.getHeight());
        }
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f12113g = onScrollListener;
    }

    public void setScrollViewCallbacks(com.alibaba.felin.core.scrollviewplus.a aVar) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
    }

    public ObservableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12108b = -1;
        this.f12114h = new a();
        this.f12112f = new SparseIntArray();
        super.setOnScrollListener(this.f12114h);
    }

    public ObservableListView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12108b = -1;
        this.f12114h = new a();
        this.f12112f = new SparseIntArray();
        super.setOnScrollListener(this.f12114h);
    }
}
