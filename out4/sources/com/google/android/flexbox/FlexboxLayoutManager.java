package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements com.google.android.flexbox.a, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect x = new Rect();
    public int a;
    public final int b;
    public final int c;
    public boolean d;
    public boolean e;
    public RecyclerView.Recycler h;
    public RecyclerView.State i;
    public b j;
    public OrientationHelper l;
    public OrientationHelper m;
    public SavedState n;
    public final Context t;
    public View u;
    public List<com.google.android.flexbox.b> f = new ArrayList();
    public final c g = new c(this);
    public final a k = new a();
    public int o = -1;
    public int p = Integer.MIN_VALUE;
    public int q = Integer.MIN_VALUE;
    public int r = Integer.MIN_VALUE;
    public final SparseArray<View> s = new SparseArray<>();
    public int v = -1;
    public final c.a w = new c.a();

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                savedState.b = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.a);
            sb.append(", mAnchorOffset=");
            return android.taobao.windvane.webview.c.a(sb, this.b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }
    }

    public class a {
        public int a;
        public int b;
        public int c;
        public int d = 0;
        public boolean e;
        public boolean f;
        public boolean g;

        public a() {
        }

        public static void a(a aVar) {
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal() || !flexboxLayoutManager.d) {
                aVar.c = aVar.e ? flexboxLayoutManager.l.getEndAfterPadding() : flexboxLayoutManager.l.getStartAfterPadding();
            } else {
                aVar.c = aVar.e ? flexboxLayoutManager.l.getEndAfterPadding() : flexboxLayoutManager.getWidth() - flexboxLayoutManager.l.getStartAfterPadding();
            }
        }

        public static void b(a aVar) {
            aVar.a = -1;
            aVar.b = -1;
            aVar.c = Integer.MIN_VALUE;
            aVar.f = false;
            aVar.g = false;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                int i = flexboxLayoutManager.b;
                if (i == 0) {
                    aVar.e = flexboxLayoutManager.a == 1;
                    return;
                } else {
                    aVar.e = i == 2;
                    return;
                }
            }
            int i2 = flexboxLayoutManager.b;
            if (i2 == 0) {
                aVar.e = flexboxLayoutManager.a == 3;
            } else {
                aVar.e = i2 == 2;
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
            sb.append(this.a);
            sb.append(", mFlexLinePosition=");
            sb.append(this.b);
            sb.append(", mCoordinate=");
            sb.append(this.c);
            sb.append(", mPerpendicularCoordinate=");
            sb.append(this.d);
            sb.append(", mLayoutFromEnd=");
            sb.append(this.e);
            sb.append(", mValid=");
            sb.append(this.f);
            sb.append(", mAssignedFromSavedState=");
            return androidx.recyclerview.widget.c.c(sb, this.g, '}');
        }
    }

    public static class b {
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public boolean i;

        public final String toString() {
            StringBuilder sb = new StringBuilder("LayoutState{mAvailable=");
            sb.append(this.a);
            sb.append(", mFlexLinePosition=");
            sb.append(this.c);
            sb.append(", mPosition=");
            sb.append(this.d);
            sb.append(", mOffset=");
            sb.append(this.e);
            sb.append(", mScrollingOffset=");
            sb.append(this.f);
            sb.append(", mLastScrollDelta=");
            sb.append(this.g);
            sb.append(", mItemDirection=1, mLayoutDirection=");
            return android.taobao.windvane.webview.c.a(sb, this.h, '}');
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    w(3);
                } else {
                    w(2);
                }
            }
        } else if (properties.reverseLayout) {
            w(1);
        } else {
            w(0);
        }
        int i4 = this.b;
        if (i4 != 1) {
            if (i4 == 0) {
                removeAllViews();
                this.f.clear();
                a aVar = this.k;
                a.b(aVar);
                aVar.d = 0;
            }
            this.b = 1;
            this.l = null;
            this.m = null;
            requestLayout();
        }
        if (this.c != 4) {
            removeAllViews();
            this.f.clear();
            a aVar2 = this.k;
            a.b(aVar2);
            aVar2.d = 0;
            this.c = 4;
            requestLayout();
        }
        setAutoMeasureEnabled(true);
        this.t = context;
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public final void A(a aVar, boolean z, boolean z2) {
        if (z2) {
            v();
        } else {
            this.j.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.d) {
            this.j.a = aVar.c - this.l.getStartAfterPadding();
        } else {
            this.j.a = (this.u.getWidth() - aVar.c) - this.l.getStartAfterPadding();
        }
        b bVar = this.j;
        bVar.d = aVar.a;
        bVar.h = -1;
        bVar.e = aVar.c;
        bVar.f = Integer.MIN_VALUE;
        int i = aVar.b;
        bVar.c = i;
        if (!z || i <= 0) {
            return;
        }
        int size = this.f.size();
        int i2 = aVar.b;
        if (size > i2) {
            com.google.android.flexbox.b bVar2 = this.f.get(i2);
            b bVar3 = this.j;
            bVar3.c--;
            bVar3.d -= bVar2.h;
        }
    }

    public final boolean canScrollHorizontally() {
        return !isMainAxisDirectionHorizontal() || getWidth() > this.u.getWidth();
    }

    public final boolean canScrollVertically() {
        return isMainAxisDirectionHorizontal() || getHeight() > this.u.getHeight();
    }

    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        k();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        return Math.min(this.l.getTotalSpace(), this.l.getDecoratedEnd(viewO) - this.l.getDecoratedStart(viewM));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() != 0 && viewM != null && viewO != null) {
            int position = getPosition(viewM);
            int position2 = getPosition(viewO);
            int iAbs = Math.abs(this.l.getDecoratedEnd(viewO) - this.l.getDecoratedStart(viewM));
            int[] iArr = this.g.c;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (this.l.getStartAfterPadding() - this.l.getDecoratedStart(viewM)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() != 0) {
            int itemCount = state.getItemCount();
            View viewM = m(itemCount);
            View viewO = o(itemCount);
            if (state.getItemCount() != 0 && viewM != null && viewO != null) {
                View viewQ = q(0, getChildCount());
                int position = viewQ == null ? -1 : getPosition(viewQ);
                View viewQ2 = q(getChildCount() - 1, -1);
                return (int) ((Math.abs(this.l.getDecoratedEnd(viewO) - this.l.getDecoratedStart(viewM)) / (((viewQ2 != null ? getPosition(viewQ2) : -1) - position) + 1)) * state.getItemCount());
            }
        }
        return 0;
    }

    public final PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        int i2 = i < getPosition(getChildAt(0)) ? -1 : 1;
        return isMainAxisDirectionHorizontal() ? new PointF(BitmapDescriptorFactory.HUE_RED, i2) : new PointF(i2, BitmapDescriptorFactory.HUE_RED);
    }

    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    public final int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iS;
        int endAfterPadding;
        if (isMainAxisDirectionHorizontal() || !this.d) {
            int endAfterPadding2 = this.l.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iS = -s(-endAfterPadding2, recycler, state);
        } else {
            int startAfterPadding = i - this.l.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iS = s(startAfterPadding, recycler, state);
        }
        int i2 = i + iS;
        if (!z || (endAfterPadding = this.l.getEndAfterPadding() - i2) <= 0) {
            return iS;
        }
        this.l.offsetChildren(endAfterPadding);
        return endAfterPadding + iS;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iS;
        int startAfterPadding;
        if (isMainAxisDirectionHorizontal() || !this.d) {
            int startAfterPadding2 = i - this.l.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iS = -s(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.l.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iS = s(-endAfterPadding, recycler, state);
        }
        int i2 = i + iS;
        if (!z || (startAfterPadding = i2 - this.l.getStartAfterPadding()) <= 0) {
            return iS;
        }
        this.l.offsetChildren(-startAfterPadding);
        return iS - startAfterPadding;
    }

    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignItems() {
        return this.c;
    }

    @Override // com.google.android.flexbox.a
    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.a
    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.a
    public final int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return rightDecorationWidth + leftDecorationWidth;
    }

    @Override // com.google.android.flexbox.a
    public final int getDecorationLengthMainAxis(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return bottomDecorationHeight + topDecorationHeight;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.a
    public final View getFlexItemAt(int i) {
        View view = this.s.get(i);
        return view != null ? view : this.h.getViewForPosition(i);
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexItemCount() {
        return this.i.getItemCount();
    }

    @Override // com.google.android.flexbox.a
    public final List<com.google.android.flexbox.b> getFlexLinesInternal() {
        return this.f;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexWrap() {
        return this.b;
    }

    @Override // com.google.android.flexbox.a
    public final int getLargestMainSize() {
        if (this.f.size() == 0) {
            return 0;
        }
        int size = this.f.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.f.get(i).e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public final View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    @Override // com.google.android.flexbox.a
    public final int getSumOfCrossSize() {
        int size = this.f.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f.get(i2).g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.a
    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    public final void k() {
        if (this.l != null) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            if (this.b == 0) {
                this.l = OrientationHelper.createHorizontalHelper(this);
                this.m = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.l = OrientationHelper.createVerticalHelper(this);
                this.m = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.b == 0) {
            this.l = OrientationHelper.createVerticalHelper(this);
            this.m = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.l = OrientationHelper.createHorizontalHelper(this);
            this.m = OrientationHelper.createVerticalHelper(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.view.ViewGroup$MarginLayoutParams, com.google.android.flexbox.FlexboxLayoutManager$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v21, types: [android.view.ViewGroup$MarginLayoutParams, com.google.android.flexbox.FlexboxLayoutManager$LayoutParams] */
    public final int l(RecyclerView.Recycler recycler, RecyclerView.State state, b bVar) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        Rect rect;
        int i5;
        int i6;
        int i7;
        float bottomDecorationHeight;
        int i8;
        int i9;
        int i10 = bVar.f;
        if (i10 != Integer.MIN_VALUE) {
            int i11 = bVar.a;
            if (i11 < 0) {
                bVar.f = i10 + i11;
            }
            u(recycler, bVar);
        }
        int i12 = bVar.a;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i13 = i12;
        int i14 = 0;
        while (true) {
            if (i13 <= 0 && !this.j.b) {
                break;
            }
            List<com.google.android.flexbox.b> list = this.f;
            int i15 = bVar.d;
            if (i15 < 0 || i15 >= state.getItemCount() || (i = bVar.c) < 0 || i >= list.size()) {
                break;
            }
            com.google.android.flexbox.b bVar2 = this.f.get(bVar.c);
            bVar.d = bVar2.o;
            boolean zIsMainAxisDirectionHorizontal2 = isMainAxisDirectionHorizontal();
            a aVar = this.k;
            c cVar = this.g;
            Rect rect2 = x;
            if (zIsMainAxisDirectionHorizontal2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int width = getWidth();
                int i16 = bVar.e;
                if (bVar.h == -1) {
                    i16 -= bVar2.g;
                }
                int i17 = bVar.d;
                float f = aVar.d;
                float f2 = paddingLeft - f;
                float f3 = (width - paddingRight) - f;
                float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                int i18 = bVar2.h;
                int i19 = i16;
                int i20 = i17;
                int i21 = 0;
                while (i20 < i17 + i18) {
                    float leftDecorationWidth = f3;
                    View flexItemAt = getFlexItemAt(i20);
                    if (flexItemAt == null) {
                        i8 = i21;
                        i18 = i18;
                        cVar = cVar;
                        rect2 = rect2;
                        i9 = i20;
                    } else {
                        if (bVar.h == 1) {
                            calculateItemDecorationsForChild(flexItemAt, rect2);
                            addView(flexItemAt);
                        } else {
                            calculateItemDecorationsForChild(flexItemAt, rect2);
                            addView(flexItemAt, i21);
                            i21++;
                        }
                        long j = cVar.d[i20];
                        int i22 = (int) j;
                        int i23 = (int) (j >> 32);
                        ?? r5 = (LayoutParams) flexItemAt.getLayoutParams();
                        if (x(flexItemAt, i22, i23, r5)) {
                            flexItemAt.measure(i22, i23);
                        }
                        float leftDecorationWidth2 = f2 + getLeftDecorationWidth(flexItemAt) + ((ViewGroup.MarginLayoutParams) r5).leftMargin;
                        float rightDecorationWidth = leftDecorationWidth - (getRightDecorationWidth(flexItemAt) + ((ViewGroup.MarginLayoutParams) r5).rightMargin);
                        int topDecorationHeight = getTopDecorationHeight(flexItemAt) + i19;
                        i8 = i21;
                        if (this.d) {
                            i9 = i20;
                            this.g.o(flexItemAt, bVar2, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), flexItemAt.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            i9 = i20;
                            this.g.o(flexItemAt, bVar2, Math.round(leftDecorationWidth2), topDecorationHeight, flexItemAt.getMeasuredWidth() + Math.round(leftDecorationWidth2), flexItemAt.getMeasuredHeight() + topDecorationHeight);
                        }
                        float rightDecorationWidth2 = getRightDecorationWidth(flexItemAt) + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r5).rightMargin + fMax + leftDecorationWidth2;
                        leftDecorationWidth = rightDecorationWidth - ((getLeftDecorationWidth(flexItemAt) + (flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r5).leftMargin)) + fMax);
                        f2 = rightDecorationWidth2;
                    }
                    f3 = leftDecorationWidth;
                    i20 = i9 + 1;
                    cVar = cVar;
                    i17 = i17;
                    zIsMainAxisDirectionHorizontal = zIsMainAxisDirectionHorizontal;
                    i21 = i8;
                    i18 = i18;
                    rect2 = rect2;
                }
                z = zIsMainAxisDirectionHorizontal;
                bVar.c += this.j.h;
                i4 = bVar2.g;
            } else {
                z = zIsMainAxisDirectionHorizontal;
                c cVar2 = cVar;
                Rect rect3 = rect2;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i24 = bVar.e;
                if (bVar.h == -1) {
                    int i25 = bVar2.g;
                    i3 = i24 + i25;
                    i2 = i24 - i25;
                } else {
                    i2 = i24;
                    i3 = i2;
                }
                int i26 = bVar.d;
                float f4 = aVar.d;
                float f5 = paddingTop - f4;
                float topDecorationHeight2 = (height - paddingBottom) - f4;
                float fMax2 = Math.max(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                int i27 = bVar2.h;
                int i28 = i26;
                int i29 = 0;
                while (i28 < i26 + i27) {
                    int i30 = i28;
                    View flexItemAt2 = getFlexItemAt(i30);
                    if (flexItemAt2 == null) {
                        i5 = i27;
                        i6 = i30;
                        rect = rect3;
                        bottomDecorationHeight = f5;
                        i7 = i26;
                    } else {
                        float f6 = f5;
                        long j2 = cVar2.d[i30];
                        int i31 = (int) j2;
                        int i32 = (int) (j2 >> 32);
                        ?? r4 = (LayoutParams) flexItemAt2.getLayoutParams();
                        if (x(flexItemAt2, i31, i32, r4)) {
                            flexItemAt2.measure(i31, i32);
                        }
                        float topDecorationHeight3 = f6 + getTopDecorationHeight(flexItemAt2) + ((ViewGroup.MarginLayoutParams) r4).topMargin;
                        float bottomDecorationHeight2 = topDecorationHeight2 - (getBottomDecorationHeight(flexItemAt2) + ((ViewGroup.MarginLayoutParams) r4).rightMargin);
                        if (bVar.h == 1) {
                            rect = rect3;
                            calculateItemDecorationsForChild(flexItemAt2, rect);
                            addView(flexItemAt2);
                        } else {
                            rect = rect3;
                            calculateItemDecorationsForChild(flexItemAt2, rect);
                            addView(flexItemAt2, i29);
                            i29++;
                        }
                        int i33 = i29;
                        int leftDecorationWidth3 = getLeftDecorationWidth(flexItemAt2) + i2;
                        int rightDecorationWidth3 = i3 - getRightDecorationWidth(flexItemAt2);
                        int i34 = i26;
                        boolean z2 = this.d;
                        if (!z2) {
                            i5 = i27;
                            i6 = i30;
                            i7 = i34;
                            if (this.e) {
                                this.g.p(flexItemAt2, bVar2, z2, leftDecorationWidth3, Math.round(bottomDecorationHeight2) - flexItemAt2.getMeasuredHeight(), flexItemAt2.getMeasuredWidth() + leftDecorationWidth3, Math.round(bottomDecorationHeight2));
                            } else {
                                this.g.p(flexItemAt2, bVar2, z2, leftDecorationWidth3, Math.round(topDecorationHeight3), flexItemAt2.getMeasuredWidth() + leftDecorationWidth3, flexItemAt2.getMeasuredHeight() + Math.round(topDecorationHeight3));
                            }
                        } else if (this.e) {
                            i7 = i34;
                            i5 = i27;
                            i6 = i30;
                            this.g.p(flexItemAt2, bVar2, z2, rightDecorationWidth3 - flexItemAt2.getMeasuredWidth(), Math.round(bottomDecorationHeight2) - flexItemAt2.getMeasuredHeight(), rightDecorationWidth3, Math.round(bottomDecorationHeight2));
                        } else {
                            i5 = i27;
                            i6 = i30;
                            i7 = i34;
                            this.g.p(flexItemAt2, bVar2, z2, rightDecorationWidth3 - flexItemAt2.getMeasuredWidth(), Math.round(topDecorationHeight3), rightDecorationWidth3, flexItemAt2.getMeasuredHeight() + Math.round(topDecorationHeight3));
                        }
                        bottomDecorationHeight = getBottomDecorationHeight(flexItemAt2) + flexItemAt2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r4).topMargin + fMax2 + topDecorationHeight3;
                        topDecorationHeight2 = bottomDecorationHeight2 - ((getTopDecorationHeight(flexItemAt2) + (flexItemAt2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r4).bottomMargin)) + fMax2);
                        i29 = i33;
                    }
                    i28 = i6 + 1;
                    f5 = bottomDecorationHeight;
                    cVar2 = cVar2;
                    i26 = i7;
                    i27 = i5;
                    rect3 = rect;
                }
                bVar.c += this.j.h;
                i4 = bVar2.g;
            }
            i14 += i4;
            if (z || !this.d) {
                bVar.e = (bVar2.g * bVar.h) + bVar.e;
            } else {
                bVar.e -= bVar2.g * bVar.h;
            }
            i13 -= bVar2.g;
            i12 = i12;
            zIsMainAxisDirectionHorizontal = z;
        }
        int i35 = i12;
        int i36 = bVar.a - i14;
        bVar.a = i36;
        int i37 = bVar.f;
        if (i37 != Integer.MIN_VALUE) {
            int i38 = i37 + i14;
            bVar.f = i38;
            if (i36 < 0) {
                bVar.f = i38 + i36;
            }
            u(recycler, bVar);
        }
        return i35 - bVar.a;
    }

    public final View m(int i) {
        View viewR = r(0, getChildCount(), i);
        if (viewR == null) {
            return null;
        }
        int i2 = this.g.c[getPosition(viewR)];
        if (i2 == -1) {
            return null;
        }
        return n(viewR, this.f.get(i2));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View n(View view, com.google.android.flexbox.b bVar) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i = bVar.h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.d || zIsMainAxisDirectionHorizontal) {
                    if (this.l.getDecoratedStart(view) > this.l.getDecoratedStart(childAt)) {
                        view = childAt;
                    }
                } else if (this.l.getDecoratedEnd(view) < this.l.getDecoratedEnd(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View o(int i) {
        View viewR = r(getChildCount() - 1, -1, i);
        if (viewR == null) {
            return null;
        }
        return p(viewR, this.f.get(this.g.c[getPosition(viewR)]));
    }

    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.u = (View) recyclerView.getParent();
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        y(i);
    }

    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        y(Math.min(i, i2));
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        y(i);
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        y(i);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x0201  */
    /* JADX WARN: Code duplicated, block: B:129:0x021a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0227  */
    /* JADX WARN: Code duplicated, block: B:143:0x025f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0266  */
    /* JADX WARN: Code duplicated, block: B:146:0x026f  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code duplicated, block: B:82:0x011e  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145  */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x0161  */
    /* JADX WARN: Code duplicated, block: B:93:0x0167  */
    /* JADX WARN: Code duplicated, block: B:95:0x0173  */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:99:0x017d  */
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        View viewM;
        FlexboxLayoutManager flexboxLayoutManager;
        int i;
        int size;
        int i2;
        int startAfterPadding;
        int i3;
        View viewFindViewByPosition;
        boolean z;
        int decoratedStart;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        this.h = recycler;
        this.i = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        int layoutDirection = getLayoutDirection();
        int i8 = this.a;
        if (i8 == 0) {
            this.d = layoutDirection == 1;
            this.e = this.b == 2;
        } else if (i8 == 1) {
            this.d = layoutDirection != 1;
            this.e = this.b == 2;
        } else if (i8 == 2) {
            boolean z3 = layoutDirection == 1;
            this.d = z3;
            if (this.b == 2) {
                this.d = !z3;
            }
            this.e = false;
        } else if (i8 != 3) {
            this.d = false;
            this.e = false;
        } else {
            boolean z4 = layoutDirection == 1;
            this.d = z4;
            if (this.b == 2) {
                this.d = !z4;
            }
            this.e = true;
        }
        k();
        if (this.j == null) {
            b bVar = new b();
            bVar.h = 1;
            this.j = bVar;
        }
        c cVar = this.g;
        cVar.j(itemCount);
        cVar.k(itemCount);
        cVar.i(itemCount);
        this.j.i = false;
        SavedState savedState = this.n;
        if (savedState != null && (i7 = savedState.a) >= 0 && i7 < itemCount) {
            this.o = i7;
        }
        a aVar = this.k;
        if (!aVar.f || this.o != -1 || savedState != null) {
            a.b(aVar);
            SavedState savedState2 = this.n;
            if (state.isPreLayout() || (i3 = this.o) == -1) {
                if (getChildCount() != 0) {
                    if (aVar.e) {
                        viewM = o(state.getItemCount());
                    } else {
                        viewM = m(state.getItemCount());
                    }
                    if (viewM != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.isMainAxisDirectionHorizontal() && flexboxLayoutManager.d) {
                            if (aVar.e) {
                                aVar.c = flexboxLayoutManager.l.getTotalSpaceChange() + flexboxLayoutManager.l.getDecoratedStart(viewM);
                            } else {
                                aVar.c = flexboxLayoutManager.l.getDecoratedEnd(viewM);
                            }
                        } else if (aVar.e) {
                            aVar.c = flexboxLayoutManager.l.getTotalSpaceChange() + flexboxLayoutManager.l.getDecoratedEnd(viewM);
                        } else {
                            aVar.c = flexboxLayoutManager.l.getDecoratedStart(viewM);
                        }
                        int position = flexboxLayoutManager.getPosition(viewM);
                        aVar.a = position;
                        aVar.g = false;
                        i = flexboxLayoutManager.g.c[position];
                        if (i == -1) {
                            i = 0;
                        }
                        aVar.b = i;
                        size = flexboxLayoutManager.f.size();
                        i2 = aVar.b;
                        if (size > i2) {
                            aVar.a = flexboxLayoutManager.f.get(i2).o;
                        }
                        if (!state.isPreLayout() && supportsPredictiveItemAnimations() && (this.l.getDecoratedStart(viewM) >= this.l.getEndAfterPadding() || this.l.getDecoratedEnd(viewM) < this.l.getStartAfterPadding())) {
                            if (aVar.e) {
                                startAfterPadding = this.l.getEndAfterPadding();
                            } else {
                                startAfterPadding = this.l.getStartAfterPadding();
                            }
                            aVar.c = startAfterPadding;
                        }
                    } else {
                        a.a(aVar);
                        aVar.a = 0;
                        aVar.b = 0;
                    }
                } else {
                    a.a(aVar);
                    aVar.a = 0;
                    aVar.b = 0;
                }
            } else if (i3 < 0 || i3 >= state.getItemCount()) {
                this.o = -1;
                this.p = Integer.MIN_VALUE;
                if (getChildCount() != 0) {
                    if (aVar.e) {
                        viewM = o(state.getItemCount());
                    } else {
                        viewM = m(state.getItemCount());
                    }
                    if (viewM != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                            if (aVar.e) {
                                aVar.c = flexboxLayoutManager.l.getTotalSpaceChange() + flexboxLayoutManager.l.getDecoratedEnd(viewM);
                            } else {
                                aVar.c = flexboxLayoutManager.l.getDecoratedStart(viewM);
                            }
                        } else if (aVar.e) {
                            aVar.c = flexboxLayoutManager.l.getTotalSpaceChange() + flexboxLayoutManager.l.getDecoratedEnd(viewM);
                        } else {
                            aVar.c = flexboxLayoutManager.l.getDecoratedStart(viewM);
                        }
                        int position2 = flexboxLayoutManager.getPosition(viewM);
                        aVar.a = position2;
                        aVar.g = false;
                        i = flexboxLayoutManager.g.c[position2];
                        if (i == -1) {
                            i = 0;
                        }
                        aVar.b = i;
                        size = flexboxLayoutManager.f.size();
                        i2 = aVar.b;
                        if (size > i2) {
                            aVar.a = flexboxLayoutManager.f.get(i2).o;
                        }
                        if (!state.isPreLayout()) {
                            if (aVar.e) {
                                startAfterPadding = this.l.getEndAfterPadding();
                            } else {
                                startAfterPadding = this.l.getStartAfterPadding();
                            }
                            aVar.c = startAfterPadding;
                        }
                    } else {
                        a.a(aVar);
                        aVar.a = 0;
                        aVar.b = 0;
                    }
                } else {
                    a.a(aVar);
                    aVar.a = 0;
                    aVar.b = 0;
                }
            } else {
                int i9 = this.o;
                aVar.a = i9;
                aVar.b = cVar.c[i9];
                SavedState savedState3 = this.n;
                if (savedState3 != null) {
                    int itemCount2 = state.getItemCount();
                    int i10 = savedState3.a;
                    if (i10 >= 0 && i10 < itemCount2) {
                        aVar.c = this.l.getStartAfterPadding() + savedState2.b;
                        aVar.g = true;
                        aVar.b = -1;
                    } else if (this.p == Integer.MIN_VALUE) {
                        viewFindViewByPosition = findViewByPosition(this.o);
                        if (viewFindViewByPosition != null) {
                            if (getChildCount() > 0) {
                                if (this.o < getPosition(getChildAt(0))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                aVar.e = z;
                            }
                            a.a(aVar);
                        } else if (this.l.getDecoratedMeasurement(viewFindViewByPosition) > this.l.getTotalSpace()) {
                            a.a(aVar);
                        } else if (this.l.getDecoratedStart(viewFindViewByPosition) - this.l.getStartAfterPadding() < 0) {
                            aVar.c = this.l.getStartAfterPadding();
                            aVar.e = false;
                        } else if (this.l.getEndAfterPadding() - this.l.getDecoratedEnd(viewFindViewByPosition) < 0) {
                            aVar.c = this.l.getEndAfterPadding();
                            aVar.e = true;
                        } else {
                            if (aVar.e) {
                                decoratedStart = this.l.getTotalSpaceChange() + this.l.getDecoratedEnd(viewFindViewByPosition);
                            } else {
                                decoratedStart = this.l.getDecoratedStart(viewFindViewByPosition);
                            }
                            aVar.c = decoratedStart;
                        }
                    } else if (isMainAxisDirectionHorizontal() && this.d) {
                        aVar.c = this.p - this.l.getEndPadding();
                    } else {
                        aVar.c = this.l.getStartAfterPadding() + this.p;
                    }
                } else if (this.p == Integer.MIN_VALUE) {
                    viewFindViewByPosition = findViewByPosition(this.o);
                    if (viewFindViewByPosition != null) {
                        if (getChildCount() > 0) {
                            if (this.o < getPosition(getChildAt(0))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            aVar.e = z;
                        }
                        a.a(aVar);
                    } else if (this.l.getDecoratedMeasurement(viewFindViewByPosition) > this.l.getTotalSpace()) {
                        a.a(aVar);
                    } else if (this.l.getDecoratedStart(viewFindViewByPosition) - this.l.getStartAfterPadding() < 0) {
                        aVar.c = this.l.getStartAfterPadding();
                        aVar.e = false;
                    } else if (this.l.getEndAfterPadding() - this.l.getDecoratedEnd(viewFindViewByPosition) < 0) {
                        aVar.c = this.l.getEndAfterPadding();
                        aVar.e = true;
                    } else {
                        if (aVar.e) {
                            decoratedStart = this.l.getTotalSpaceChange() + this.l.getDecoratedEnd(viewFindViewByPosition);
                        } else {
                            decoratedStart = this.l.getDecoratedStart(viewFindViewByPosition);
                        }
                        aVar.c = decoratedStart;
                    }
                } else if (isMainAxisDirectionHorizontal()) {
                    aVar.c = this.l.getStartAfterPadding() + this.p;
                } else {
                    aVar.c = this.l.getStartAfterPadding() + this.p;
                }
            }
            aVar.f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (aVar.e) {
            A(aVar, false, true);
        } else {
            z(aVar, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        Context context = this.t;
        if (zIsMainAxisDirectionHorizontal) {
            int i11 = this.q;
            z2 = (i11 == Integer.MIN_VALUE || i11 == width) ? false : true;
            b bVar2 = this.j;
            i4 = bVar2.b ? context.getResources().getDisplayMetrics().heightPixels : bVar2.a;
        } else {
            int i12 = this.r;
            z2 = (i12 == Integer.MIN_VALUE || i12 == height) ? false : true;
            b bVar3 = this.j;
            i4 = bVar3.b ? context.getResources().getDisplayMetrics().widthPixels : bVar3.a;
        }
        int i13 = i4;
        this.q = width;
        this.r = height;
        int i14 = this.v;
        c.a aVar2 = this.w;
        if (i14 != -1 || (this.o == -1 && !z2)) {
            int iMin = i14 != -1 ? Math.min(i14, aVar.a) : aVar.a;
            aVar2.a = null;
            aVar2.b = 0;
            if (isMainAxisDirectionHorizontal()) {
                if (this.f.size() > 0) {
                    cVar.d(iMin, this.f);
                    this.g.b(this.w, iMakeMeasureSpec, iMakeMeasureSpec2, i13, iMin, aVar.a, this.f);
                } else {
                    cVar.i(itemCount);
                    this.g.b(this.w, iMakeMeasureSpec, iMakeMeasureSpec2, i13, 0, -1, this.f);
                }
            } else if (this.f.size() > 0) {
                cVar.d(iMin, this.f);
                int i15 = iMin;
                this.g.b(this.w, iMakeMeasureSpec2, iMakeMeasureSpec, i13, i15, aVar.a, this.f);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i15;
            } else {
                cVar.i(itemCount);
                this.g.b(this.w, iMakeMeasureSpec2, iMakeMeasureSpec, i13, 0, -1, this.f);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f = aVar2.a;
            cVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            cVar.u(iMin);
        } else if (!aVar.e) {
            this.f.clear();
            aVar2.a = null;
            aVar2.b = 0;
            if (isMainAxisDirectionHorizontal()) {
                this.g.b(this.w, iMakeMeasureSpec, iMakeMeasureSpec2, i13, 0, aVar.a, this.f);
            } else {
                this.g.b(this.w, iMakeMeasureSpec2, iMakeMeasureSpec, i13, 0, aVar.a, this.f);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f = aVar2.a;
            cVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            cVar.u(0);
            int i16 = cVar.c[aVar.a];
            aVar.b = i16;
            this.j.c = i16;
        }
        if (aVar.e) {
            l(recycler, state, this.j);
            i6 = this.j.e;
            z(aVar, true, false);
            l(recycler, state, this.j);
            i5 = this.j.e;
        } else {
            l(recycler, state, this.j);
            i5 = this.j.e;
            A(aVar, true, false);
            l(recycler, state, this.j);
            i6 = this.j.e;
        }
        if (getChildCount() > 0) {
            if (aVar.e) {
                fixLayoutStartGap(fixLayoutEndGap(i5, recycler, state, true) + i6, recycler, state, false);
            } else {
                fixLayoutEndGap(fixLayoutStartGap(i6, recycler, state, true) + i5, recycler, state, false);
            }
        }
    }

    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.n = null;
        this.o = -1;
        this.p = Integer.MIN_VALUE;
        this.v = -1;
        a.b(this.k);
        this.s.clear();
    }

    @Override // com.google.android.flexbox.a
    public final void onNewFlexItemAdded(View view, int i, int i2, com.google.android.flexbox.b bVar) {
        calculateItemDecorationsForChild(view, x);
        if (isMainAxisDirectionHorizontal()) {
            int rightDecorationWidth = getRightDecorationWidth(view) + getLeftDecorationWidth(view);
            bVar.e += rightDecorationWidth;
            bVar.f += rightDecorationWidth;
            return;
        }
        int bottomDecorationHeight = getBottomDecorationHeight(view) + getTopDecorationHeight(view);
        bVar.e += bottomDecorationHeight;
        bVar.f += bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.a
    public final void onNewFlexLineAdded(com.google.android.flexbox.b bVar) {
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.n = (SavedState) parcelable;
            requestLayout();
        }
    }

    public final Parcelable onSaveInstanceState() {
        SavedState savedState = this.n;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (getChildCount() <= 0) {
            savedState3.a = -1;
            return savedState3;
        }
        View childAt = getChildAt(0);
        savedState3.a = getPosition(childAt);
        savedState3.b = this.l.getDecoratedStart(childAt) - this.l.getStartAfterPadding();
        return savedState3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View p(View view, com.google.android.flexbox.b bVar) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - bVar.h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.d || zIsMainAxisDirectionHorizontal) {
                    if (this.l.getDecoratedEnd(view) < this.l.getDecoratedEnd(childAt)) {
                        view = childAt;
                    }
                } else if (this.l.getDecoratedStart(view) > this.l.getDecoratedStart(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View q(int i, int i2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
            boolean z = decoratedLeft >= width || decoratedRight >= paddingLeft;
            boolean z2 = decoratedTop >= height || decoratedBottom >= paddingTop;
            if (z && z2) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    public final View r(int i, int i2, int i3) {
        k();
        if (this.j == null) {
            b bVar = new b();
            bVar.h = 1;
            this.j = bVar;
        }
        int startAfterPadding = this.l.getStartAfterPadding();
        int endAfterPadding = this.l.getEndAfterPadding();
        int i4 = i2 <= i ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (childAt.getLayoutParams().isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.l.getDecoratedStart(childAt) >= startAfterPadding && this.l.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01ea  */
    public final int s(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        if (getChildCount() != 0 && i != 0) {
            k();
            this.j.i = true;
            boolean z = !isMainAxisDirectionHorizontal() && this.d;
            int i3 = (!z ? i > 0 : i < 0) ? -1 : 1;
            int iAbs = Math.abs(i);
            this.j.h = i3;
            boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
            boolean z2 = !zIsMainAxisDirectionHorizontal && this.d;
            c cVar = this.g;
            if (i3 == 1) {
                View childAt = getChildAt(getChildCount() - 1);
                this.j.e = this.l.getDecoratedEnd(childAt);
                int position = getPosition(childAt);
                View viewP = p(childAt, this.f.get(cVar.c[position]));
                b bVar = this.j;
                bVar.getClass();
                int i4 = position + 1;
                bVar.d = i4;
                int[] iArr = cVar.c;
                if (iArr.length <= i4) {
                    bVar.c = -1;
                } else {
                    bVar.c = iArr[i4];
                }
                if (z2) {
                    bVar.e = this.l.getDecoratedStart(viewP);
                    this.j.f = this.l.getStartAfterPadding() + (-this.l.getDecoratedStart(viewP));
                    b bVar2 = this.j;
                    int i5 = bVar2.f;
                    if (i5 < 0) {
                        i5 = 0;
                    }
                    bVar2.f = i5;
                } else {
                    bVar.e = this.l.getDecoratedEnd(viewP);
                    this.j.f = this.l.getDecoratedEnd(viewP) - this.l.getEndAfterPadding();
                }
                int i6 = this.j.c;
                if ((i6 == -1 || i6 > this.f.size() - 1) && this.j.d <= this.i.getItemCount()) {
                    b bVar3 = this.j;
                    int i7 = iAbs - bVar3.f;
                    c.a aVar = this.w;
                    aVar.a = null;
                    aVar.b = 0;
                    if (i7 > 0) {
                        if (zIsMainAxisDirectionHorizontal) {
                            this.g.b(aVar, iMakeMeasureSpec, iMakeMeasureSpec2, i7, bVar3.d, -1, this.f);
                        } else {
                            this.g.b(aVar, iMakeMeasureSpec2, iMakeMeasureSpec, i7, bVar3.d, -1, this.f);
                            iMakeMeasureSpec2 = iMakeMeasureSpec2;
                            iMakeMeasureSpec = iMakeMeasureSpec;
                        }
                        cVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.j.d);
                        cVar.u(this.j.d);
                    }
                }
            } else {
                View childAt2 = getChildAt(0);
                this.j.e = this.l.getDecoratedStart(childAt2);
                int position2 = getPosition(childAt2);
                View viewN = n(childAt2, this.f.get(cVar.c[position2]));
                b bVar4 = this.j;
                bVar4.getClass();
                int i8 = cVar.c[position2];
                if (i8 == -1) {
                    i8 = 0;
                }
                if (i8 > 0) {
                    this.j.d = position2 - this.f.get(i8 - 1).h;
                } else {
                    bVar4.d = -1;
                }
                b bVar5 = this.j;
                bVar5.c = i8 > 0 ? i8 - 1 : 0;
                if (z2) {
                    bVar5.e = this.l.getDecoratedEnd(viewN);
                    this.j.f = this.l.getDecoratedEnd(viewN) - this.l.getEndAfterPadding();
                    b bVar6 = this.j;
                    int i9 = bVar6.f;
                    if (i9 < 0) {
                        i9 = 0;
                    }
                    bVar6.f = i9;
                } else {
                    bVar5.e = this.l.getDecoratedStart(viewN);
                    this.j.f = this.l.getStartAfterPadding() + (-this.l.getDecoratedStart(viewN));
                }
            }
            b bVar7 = this.j;
            int i10 = bVar7.f;
            bVar7.a = iAbs - i10;
            int iL = l(recycler, state, bVar7) + i10;
            if (iL >= 0) {
                if (z) {
                    if (iAbs > iL) {
                        i2 = (-i3) * iL;
                    } else {
                        i2 = i;
                    }
                } else if (iAbs > iL) {
                    i2 = i3 * iL;
                } else {
                    i2 = i;
                }
                this.l.offsetChildren(-i2);
                this.j.g = i2;
                return i2;
            }
        }
        return 0;
    }

    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!isMainAxisDirectionHorizontal()) {
            int iS = s(i, recycler, state);
            this.s.clear();
            return iS;
        }
        int iT = t(i);
        this.k.d += iT;
        this.m.offsetChildren(-iT);
        return iT;
    }

    public final void scrollToPosition(int i) {
        this.o = i;
        this.p = Integer.MIN_VALUE;
        SavedState savedState = this.n;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (isMainAxisDirectionHorizontal()) {
            int iS = s(i, recycler, state);
            this.s.clear();
            return iS;
        }
        int iT = t(i);
        this.k.d += iT;
        this.m.offsetChildren(-iT);
        return iT;
    }

    @Override // com.google.android.flexbox.a
    public final void setFlexLines(List<com.google.android.flexbox.b> list) {
        this.f = list;
    }

    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int t(int i) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        k();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.u;
        int width = zIsMainAxisDirectionHorizontal ? view.getWidth() : view.getHeight();
        int width2 = zIsMainAxisDirectionHorizontal ? getWidth() : getHeight();
        int layoutDirection = getLayoutDirection();
        a aVar = this.k;
        if (layoutDirection == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((width2 + aVar.d) - width, iAbs);
            }
            int i2 = aVar.d;
            if (i2 + i > 0) {
                return -i2;
            }
        } else {
            if (i > 0) {
                return Math.min((width2 - aVar.d) - width, i);
            }
            int i3 = aVar.d;
            if (i3 + i < 0) {
                return -i3;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa A[SYNTHETIC] */
    public final void u(RecyclerView.Recycler recycler, b bVar) {
        int childCount;
        if (bVar.i) {
            int i = bVar.h;
            int i2 = -1;
            c cVar = this.g;
            if (i != -1) {
                if (bVar.f >= 0 && (childCount = getChildCount()) != 0) {
                    int i3 = cVar.c[getPosition(getChildAt(0))];
                    if (i3 == -1) {
                        return;
                    }
                    com.google.android.flexbox.b bVar2 = this.f.get(i3);
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        int i5 = bVar.f;
                        if (!isMainAxisDirectionHorizontal() && this.d) {
                            if (this.l.getEnd() - this.l.getDecoratedStart(childAt) > i5) {
                                break;
                            }
                            if (bVar2.p != getPosition(childAt)) {
                                if (i3 >= this.f.size() - 1) {
                                    i2 = i4;
                                    break;
                                } else {
                                    i3 += bVar.h;
                                    bVar2 = this.f.get(i3);
                                    i2 = i4;
                                }
                            }
                        } else {
                            if (this.l.getDecoratedEnd(childAt) > i5) {
                                break;
                            }
                            if (bVar2.p != getPosition(childAt)) {
                                if (i3 >= this.f.size() - 1) {
                                    i2 = i4;
                                    break;
                                } else {
                                    i3 += bVar.h;
                                    bVar2 = this.f.get(i3);
                                    i2 = i4;
                                }
                            }
                        }
                    }
                    while (i2 >= 0) {
                        removeAndRecycleViewAt(i2, recycler);
                        i2--;
                    }
                    return;
                }
                return;
            }
            if (bVar.f < 0) {
                return;
            }
            this.l.getEnd();
            int childCount2 = getChildCount();
            if (childCount2 == 0) {
                return;
            }
            int i6 = childCount2 - 1;
            int i7 = cVar.c[getPosition(getChildAt(i6))];
            if (i7 == -1) {
                return;
            }
            com.google.android.flexbox.b bVar3 = this.f.get(i7);
            for (int i8 = i6; i8 >= 0; i8--) {
                View childAt2 = getChildAt(i8);
                int i9 = bVar.f;
                if (!isMainAxisDirectionHorizontal() && this.d) {
                    if (this.l.getDecoratedEnd(childAt2) > i9) {
                        break;
                    }
                    if (bVar3.o != getPosition(childAt2)) {
                        if (i7 <= 0) {
                            childCount2 = i8;
                            break;
                        } else {
                            i7 += bVar.h;
                            bVar3 = this.f.get(i7);
                            childCount2 = i8;
                        }
                    }
                } else {
                    if (this.l.getDecoratedStart(childAt2) < this.l.getEnd() - i9) {
                        break;
                    }
                    if (bVar3.o != getPosition(childAt2)) {
                        if (i7 <= 0) {
                            childCount2 = i8;
                            break;
                        } else {
                            i7 += bVar.h;
                            bVar3 = this.f.get(i7);
                            childCount2 = i8;
                        }
                    }
                }
            }
            while (i6 >= childCount2) {
                removeAndRecycleViewAt(i6, recycler);
                i6--;
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public final void updateViewCache(int i, View view) {
        this.s.put(i, view);
    }

    public final void v() {
        int heightMode = isMainAxisDirectionHorizontal() ? getHeightMode() : getWidthMode();
        this.j.b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public final void w(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.l = null;
            this.m = null;
            this.f.clear();
            a aVar = this.k;
            a.b(aVar);
            aVar.d = 0;
            requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x(View view, int i, int i2, LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    public final void y(int i) {
        View viewQ = q(0, getChildCount());
        int position = viewQ == null ? -1 : getPosition(viewQ);
        View viewQ2 = q(getChildCount() - 1, -1);
        int position2 = viewQ2 != null ? getPosition(viewQ2) : -1;
        if (i >= position2) {
            return;
        }
        int childCount = getChildCount();
        c cVar = this.g;
        cVar.j(childCount);
        cVar.k(childCount);
        cVar.i(childCount);
        if (i >= cVar.c.length) {
            return;
        }
        this.v = i;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        if (position > i || i > position2) {
            this.o = getPosition(childAt);
            if (isMainAxisDirectionHorizontal() || !this.d) {
                this.p = this.l.getDecoratedStart(childAt) - this.l.getStartAfterPadding();
            } else {
                this.p = this.l.getEndPadding() + this.l.getDecoratedEnd(childAt);
            }
        }
    }

    public final void z(a aVar, boolean z, boolean z2) {
        int i;
        if (z2) {
            v();
        } else {
            this.j.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.d) {
            this.j.a = this.l.getEndAfterPadding() - aVar.c;
        } else {
            this.j.a = aVar.c - getPaddingRight();
        }
        b bVar = this.j;
        bVar.d = aVar.a;
        bVar.h = 1;
        bVar.e = aVar.c;
        bVar.f = Integer.MIN_VALUE;
        bVar.c = aVar.b;
        if (!z || this.f.size() <= 1 || (i = aVar.b) < 0 || i >= this.f.size() - 1) {
            return;
        }
        com.google.android.flexbox.b bVar2 = this.f.get(aVar.b);
        b bVar3 = this.j;
        bVar3.c++;
        bVar3.d += bVar2.h;
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        y(i);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        public static class a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            public final LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setAlignSelf(int i) {
            this.mAlignSelf = i;
        }

        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void setHeight(int i) {
            ((ViewGroup.MarginLayoutParams) this).height = i;
        }

        public void setMaxHeight(int i) {
            this.mMaxHeight = i;
        }

        public void setMaxWidth(int i) {
            this.mMaxWidth = i;
        }

        public void setMinHeight(int i) {
            this.mMinHeight = i;
        }

        public void setMinWidth(int i) {
            this.mMinWidth = i;
        }

        public void setOrder(int i) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void setWidth(int i) {
            ((ViewGroup.MarginLayoutParams) this).width = i;
        }

        public void setWrapBefore(boolean z) {
            this.mWrapBefore = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
