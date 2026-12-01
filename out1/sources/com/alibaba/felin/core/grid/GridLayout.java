package com.alibaba.felin.core.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GridLayout extends ViewGroup {
    public static final int AUTO_FIT = -1;
    public static final int NO_STRETCH = 0;
    public static final int NO_STRETCH_NO_EXCEED = 4;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int STRETCH_COLUMN_WIDTH = 2;
    public static final int STRETCH_SPACING = 1;
    public static final int STRETCH_SPACING_UNIFORM = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorDrawable f9619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9624m;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, int i10, int i11, int i12) {
        this.f9619h.setBounds(i11, i10, i12 + i11 + this.f9621j, this.f9622k + i10);
        this.f9619h.draw(canvas);
    }

    public void attachRecycleableView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null && (layoutParams = generateDefaultLayoutParams()) == null) {
            throw new IllegalArgumentException("generateDefaultLayoutParams() cannot return null");
        }
        attachRecycleableView(view, -1, layoutParams);
    }

    public final void b(Canvas canvas, int i10, int i11, int i12) {
        this.f9619h.setBounds(i11, i10, this.f9621j + i11, i12 + i10 + this.f9622k);
        this.f9619h.draw(canvas);
    }

    public final boolean c(int i10) {
        if (i10 == 0) {
            if ((this.f9623l & 1) == 0) {
                return false;
            }
        } else if (i10 == this.f9612a) {
            if ((this.f9623l & 4) == 0) {
                return false;
            }
        } else if ((this.f9623l & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final boolean d(int i10, int i11) {
        if (i10 == 0) {
            if ((this.f9623l & 1) == 0) {
                return false;
            }
        } else if (i10 == i11) {
            if ((this.f9623l & 4) == 0) {
                return false;
            }
        } else if ((this.f9623l & 2) == 0) {
            return false;
        }
        return true;
    }

    public void detachRecycleableView(View view) {
        if (view == null) {
            return;
        }
        view.onStartTemporaryDetach();
        detachViewFromParent(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i10;
        int childCount;
        int childCount2;
        super.dispatchDraw(canvas);
        if (this.f9623l == 0 || this.f9619h == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount3 = getChildCount();
        if (childCount3 > 0) {
            int i11 = this.f9612a;
            float f10 = childCount3 / i11;
            int i12 = (int) f10;
            if (f10 != i12) {
                i12++;
            }
            int i13 = 0;
            while (i13 < i12) {
                int i14 = paddingLeft;
                int i15 = 0;
                int i16 = 0;
                while (i15 < i11) {
                    int i17 = (i13 * i11) + i15;
                    if (i17 >= childCount3) {
                        break;
                    }
                    View childAt = getChildAt(i17);
                    if (childAt.getVisibility() == 8) {
                        paddingLeft = paddingLeft;
                        paddingTop = paddingTop;
                    } else {
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        if (i16 < measuredHeight) {
                            i16 = measuredHeight;
                        }
                        if (d(i13, i12)) {
                            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                            int top = (childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f9622k;
                            if (top < getTop()) {
                                top = getTop();
                            }
                            a(canvas, top, i14 - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, measuredWidth);
                        }
                        if (i13 == i12 - 1 && d(i13, i12)) {
                            LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                            int bottom = (childAt.getBottom() - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f9622k;
                            if (bottom < getBottom() - this.f9622k) {
                                bottom = getBottom() - this.f9622k;
                            }
                            a(canvas, bottom, i14 - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, measuredWidth);
                        }
                        if (c(i15)) {
                            LayoutParams layoutParams3 = (LayoutParams) childAt.getLayoutParams();
                            b(canvas, paddingTop - ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin, (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - this.f9621j, measuredHeight);
                        }
                        if (i15 == i11 - 1 && c(i11)) {
                            LayoutParams layoutParams4 = (LayoutParams) childAt.getLayoutParams();
                            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                            int i18 = paddingTop - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                            if (right >= getWidth() - this.f9621j) {
                                right = getWidth() - this.f9621j;
                            }
                            b(canvas, i18, right, measuredHeight);
                        }
                        i14 += measuredWidth + this.f9617f;
                    }
                    i15++;
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                }
                int i19 = paddingLeft;
                paddingTop = i16 + this.f9618g + paddingTop;
                i13++;
                paddingLeft = i19;
            }
            if (!this.f9624m || i12 < 1 || (childCount2 = (childCount = getChildCount()) % (i10 = this.f9612a)) == 0) {
                return;
            }
            View childAt2 = getChildAt(childCount - 1);
            int paddingLeft2 = getPaddingLeft();
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = ((this.f9617f + measuredWidth2) * childCount2) + paddingLeft2;
            LayoutParams layoutParams5 = (LayoutParams) childAt2.getLayoutParams();
            b(canvas, childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin, (i20 - ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin) - this.f9621j, measuredHeight2);
            while (childCount2 < i10) {
                a(canvas, (childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin) - this.f9622k, i20 - ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin, measuredWidth2);
                i20 += this.f9617f + measuredWidth2;
                childCount2++;
            }
        }
    }

    public int getColumnWidth() {
        return this.f9613b;
    }

    public int getDividerWidth() {
        return this.f9621j;
    }

    public int getHorizontalSpacing() {
        return this.f9617f;
    }

    public int getNumColumns() {
        return this.f9612a;
    }

    public int getRequestedNumColumns() {
        return this.f9615d;
    }

    public int getShowDividers() {
        return this.f9623l;
    }

    public int getStretchMode() {
        return this.f9616e;
    }

    public int getVerticalSpacing() {
        return this.f9618g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (childCount > 0) {
            int i14 = this.f9612a;
            int i15 = paddingLeft;
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = getChildAt(i18);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    childAt.layout(i15, paddingTop, i15 + measuredWidth, paddingTop + measuredHeight);
                    if (i16 < measuredHeight) {
                        i16 = measuredHeight;
                    }
                    i15 += measuredWidth + this.f9618g;
                    i17++;
                    if (i17 >= i14) {
                        paddingTop = this.f9617f + i16 + paddingTop;
                        i17 = 0;
                        i15 = paddingLeft;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x0178  */
    /* JADX WARN: Code duplicated, block: B:93:0x018a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0190  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a3  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        int childCount;
        int i12;
        int i13;
        int verticalFadingEdgeLength;
        int i14;
        int verticalFadingEdgeLength2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        View childAt;
        LayoutParams layoutParamsGenerateDefaultLayoutParams;
        int i21;
        int i22;
        int i23;
        int i24;
        int measuredHeight;
        int i25;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            int i26 = this.f9613b;
            size = (i26 > 0 ? getPaddingRight() + getPaddingLeft() + i26 : getPaddingLeft() + getPaddingRight()) + getVerticalScrollbarWidth();
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i27 = this.f9618g;
        int i28 = this.f9616e;
        int i29 = this.f9614c;
        int i30 = this.f9615d;
        if (i30 != -1) {
            this.f9612a = i30;
        } else if (i29 > 0) {
            this.f9612a = (paddingLeft + i27) / (i29 + i27);
        } else {
            this.f9612a = 2;
        }
        if (this.f9612a <= 0) {
            this.f9612a = 1;
        }
        int i31 = 4;
        if (i28 != 0) {
            if (i28 != 4) {
                int i32 = this.f9612a;
                int i33 = i32 - 1;
                int i34 = (paddingLeft - (i32 * i29)) - (i33 * i27);
                z10 = i34 < 0;
                if (i28 == 1) {
                    this.f9613b = i29;
                    if (i32 > 1) {
                        this.f9618g = (i34 / i33) + i27;
                    } else {
                        this.f9618g = i27 + i34;
                    }
                } else if (i28 == 2) {
                    this.f9613b = (i34 / i32) + i29;
                    this.f9618g = i27;
                } else if (i28 == 3) {
                    this.f9613b = i29;
                    if (i32 > 1) {
                        this.f9618g = (i34 / (i32 + 1)) + i27;
                    } else {
                        this.f9618g = i27 + i34;
                    }
                }
            } else {
                int i35 = this.f9612a;
                int i36 = (paddingLeft - ((i35 - 1) * i27)) / i35;
                if (i29 > i36) {
                    i29 = i36;
                }
                this.f9613b = i29;
                this.f9618g = i27;
            }
            childCount = getChildCount();
            if (childCount > 0) {
                i15 = this.f9612a;
                i16 = 0;
                i17 = 0;
                i18 = 0;
                i19 = 0;
                i20 = 0;
                while (i16 < childCount) {
                    childAt = getChildAt(i16);
                    if (childAt.getVisibility() == 8) {
                        i18++;
                        if (i18 <= i15 && i19 != 0) {
                            i17 = i17 + i19 + this.f9618g;
                            i19 = 0;
                        }
                        if (i18 < i15 || i16 == childCount - 1) {
                            i20++;
                            i23 = size2;
                            i24 = paddingLeft;
                            i18 = 0;
                            i19 = 0;
                        } else {
                            i23 = size2;
                            i24 = paddingLeft;
                        }
                    } else {
                        layoutParamsGenerateDefaultLayoutParams = (LayoutParams) childAt.getLayoutParams();
                        if (layoutParamsGenerateDefaultLayoutParams == null) {
                            layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                            childAt.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                        }
                        i21 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width;
                        i22 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).height;
                        i23 = size2;
                        if (this.f9616e == i31 && (((i21 > (i25 = this.f9613b) && childCount > 1) || i21 > paddingLeft) && i21 > 0)) {
                            if (i22 > 0) {
                                i22 = (int) ((i25 / i21) * i22);
                            }
                            i21 = -1;
                        }
                        i24 = paddingLeft;
                        childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.f9613b, 1073741824), 0, i21), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, i22));
                        measuredHeight = childAt.getMeasuredHeight();
                        if (i19 < measuredHeight) {
                            i19 = measuredHeight;
                        }
                        i18++;
                        if (i18 < i15 || i16 == childCount - 1) {
                            i17 += i19;
                            if (i20 > 0) {
                                i17 += this.f9618g;
                            }
                            i20++;
                            i18 = 0;
                            i19 = 0;
                        }
                    }
                    i16++;
                    paddingLeft = i24;
                    size2 = i23;
                    i31 = 4;
                }
                i12 = size2;
                i13 = i17;
            } else {
                i12 = size2;
                i13 = 0;
            }
            if (mode2 == 0) {
                verticalFadingEdgeLength = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i13;
            } else {
                verticalFadingEdgeLength = i12;
            }
            if (mode2 == Integer.MIN_VALUE) {
                verticalFadingEdgeLength2 = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i13;
                if (verticalFadingEdgeLength > verticalFadingEdgeLength2) {
                    verticalFadingEdgeLength = verticalFadingEdgeLength2;
                }
            }
            if (mode == Integer.MIN_VALUE && (i14 = this.f9615d) != -1) {
                if (getPaddingRight() + getPaddingLeft() + ((i14 - 1) * this.f9618g) + (this.f9613b * i14) <= size || z10) {
                    size |= AHEWidgetNode.MEASURED_STATE_TOO_SMALL;
                }
            }
            setMeasuredDimension(size, verticalFadingEdgeLength);
        }
        this.f9613b = i29;
        this.f9618g = i27;
        z10 = false;
        childCount = getChildCount();
        if (childCount > 0) {
            i15 = this.f9612a;
            i16 = 0;
            i17 = 0;
            i18 = 0;
            i19 = 0;
            i20 = 0;
            while (i16 < childCount) {
                childAt = getChildAt(i16);
                if (childAt.getVisibility() == 8) {
                    i18++;
                    if (i18 <= i15) {
                        i17 = i17 + i19 + this.f9618g;
                        i19 = 0;
                    }
                    if (i18 < i15) {
                    }
                    i20++;
                    i23 = size2;
                    i24 = paddingLeft;
                    i18 = 0;
                    i19 = 0;
                } else {
                    layoutParamsGenerateDefaultLayoutParams = (LayoutParams) childAt.getLayoutParams();
                    if (layoutParamsGenerateDefaultLayoutParams == null) {
                        layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                        childAt.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                    }
                    i21 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width;
                    i22 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).height;
                    i23 = size2;
                    if (this.f9616e == i31) {
                        if (i22 > 0) {
                            i22 = (int) ((i25 / i21) * i22);
                        }
                        i21 = -1;
                    }
                    i24 = paddingLeft;
                    childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.f9613b, 1073741824), 0, i21), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, i22));
                    measuredHeight = childAt.getMeasuredHeight();
                    if (i19 < measuredHeight) {
                        i19 = measuredHeight;
                    }
                    i18++;
                    if (i18 < i15) {
                    }
                    i17 += i19;
                    if (i20 > 0) {
                        i17 += this.f9618g;
                    }
                    i20++;
                    i18 = 0;
                    i19 = 0;
                }
                i16++;
                paddingLeft = i24;
                size2 = i23;
                i31 = 4;
            }
            i12 = size2;
            i13 = i17;
        } else {
            i12 = size2;
            i13 = 0;
        }
        if (mode2 == 0) {
            verticalFadingEdgeLength = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i13;
        } else {
            verticalFadingEdgeLength = i12;
        }
        if (mode2 == Integer.MIN_VALUE) {
            verticalFadingEdgeLength2 = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i13;
            if (verticalFadingEdgeLength > verticalFadingEdgeLength2) {
                verticalFadingEdgeLength = verticalFadingEdgeLength2;
            }
        }
        if (mode == Integer.MIN_VALUE) {
            if (getPaddingRight() + getPaddingLeft() + ((i14 - 1) * this.f9618g) + (this.f9613b * i14) <= size) {
                size |= AHEWidgetNode.MEASURED_STATE_TOO_SMALL;
            } else {
                size |= AHEWidgetNode.MEASURED_STATE_TOO_SMALL;
            }
        }
        setMeasuredDimension(size, verticalFadingEdgeLength);
    }

    public final void requestLayoutIfNecessary() {
        if (getChildCount() > 0) {
            requestLayout();
            invalidate();
        }
    }

    public void setColumnWidth(int i10) {
        if (i10 != this.f9614c) {
            this.f9614c = i10;
            requestLayoutIfNecessary();
        }
    }

    public void setDividerColor(int i10) {
        float f10 = getResources().getDisplayMetrics().density * 1.0f;
        int i11 = (int) f10;
        float f11 = i11;
        int i12 = f10 == f11 ? i11 : i11 + 1;
        if (f10 != f11) {
            i11++;
        }
        setDividerColor(i10, i12, i11);
    }

    public void setFixLastRowDivider(boolean z10) {
        this.f9624m = z10;
    }

    public void setHorizontalSpacing(int i10) {
        if (i10 != this.f9617f) {
            this.f9617f = i10;
            requestLayoutIfNecessary();
        }
    }

    public void setNumColumns(int i10) {
        if (i10 != this.f9615d) {
            this.f9615d = i10;
            requestLayoutIfNecessary();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f9623l) {
            requestLayout();
        }
        this.f9623l = i10;
    }

    public void setStretchMode(int i10) {
        if (i10 != this.f9616e) {
            this.f9616e = i10;
            requestLayoutIfNecessary();
        }
    }

    public void setVerticalSpacing(int i10) {
        if (i10 != this.f9618g) {
            this.f9618g = i10;
            requestLayoutIfNecessary();
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9612a = -1;
        this.f9616e = 2;
        this.f9617f = 0;
        this.f9618g = 0;
        this.f9623l = 0;
        this.f9624m = true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setDividerColor(int i10, int i11, int i12) {
        if (this.f9620i == i10) {
            return;
        }
        this.f9620i = i10;
        this.f9619h = new ColorDrawable(this.f9620i);
        this.f9621j = i11;
        this.f9622k = i12;
        setWillNotDraw(false);
        requestLayout();
    }

    public void attachRecycleableView(View view, ViewGroup.LayoutParams layoutParams) {
        attachRecycleableView(view, -1, layoutParams);
    }

    public void attachRecycleableView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        view.onFinishTemporaryDetach();
        attachViewToParent(view, i10, layoutParams);
        requestLayout();
    }
}
