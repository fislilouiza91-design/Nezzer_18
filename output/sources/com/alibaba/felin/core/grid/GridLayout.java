package com.alibaba.felin.core.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.uc.webview.export.extension.UCCore;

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
    public int f11721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorDrawable f11728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11730j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11731k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11732l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11733m;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, int i12, int i13, int i14) {
        this.f11728h.setBounds(i13, i12, i14 + i13 + this.f11730j, this.f11731k + i12);
        this.f11728h.draw(canvas);
    }

    public void attachRecycleableView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null && (layoutParams = generateDefaultLayoutParams()) == null) {
            throw new IllegalArgumentException("generateDefaultLayoutParams() cannot return null");
        }
        attachRecycleableView(view, -1, layoutParams);
    }

    public final void b(Canvas canvas, int i12, int i13, int i14) {
        this.f11728h.setBounds(i13, i12, this.f11730j + i13, i14 + i12 + this.f11731k);
        this.f11728h.draw(canvas);
    }

    public final boolean c(int i12) {
        if (i12 == 0) {
            if ((this.f11732l & 1) == 0) {
                return false;
            }
        } else if (i12 == this.f11721a) {
            if ((this.f11732l & 4) == 0) {
                return false;
            }
        } else if ((this.f11732l & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final boolean d(int i12, int i13) {
        if (i12 == 0) {
            if ((this.f11732l & 1) == 0) {
                return false;
            }
        } else if (i12 == i13) {
            if ((this.f11732l & 4) == 0) {
                return false;
            }
        } else if ((this.f11732l & 2) == 0) {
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
        int i12;
        int childCount;
        int childCount2;
        super.dispatchDraw(canvas);
        if (this.f11732l == 0 || this.f11728h == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount3 = getChildCount();
        if (childCount3 > 0) {
            int i13 = this.f11721a;
            float f12 = childCount3 / i13;
            int i14 = (int) f12;
            if (f12 != i14) {
                i14++;
            }
            int i15 = 0;
            while (i15 < i14) {
                int i16 = paddingLeft;
                int i17 = 0;
                int i18 = 0;
                while (i17 < i13) {
                    int i19 = (i15 * i13) + i17;
                    if (i19 >= childCount3) {
                        break;
                    }
                    View childAt = getChildAt(i19);
                    if (childAt.getVisibility() == 8) {
                        paddingLeft = paddingLeft;
                        paddingTop = paddingTop;
                    } else {
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        if (i18 < measuredHeight) {
                            i18 = measuredHeight;
                        }
                        if (d(i15, i14)) {
                            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                            int top = (childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f11731k;
                            if (top < getTop()) {
                                top = getTop();
                            }
                            a(canvas, top, i16 - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, measuredWidth);
                        }
                        if (i15 == i14 - 1 && d(i15, i14)) {
                            LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                            int bottom = (childAt.getBottom() - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f11731k;
                            if (bottom < getBottom() - this.f11731k) {
                                bottom = getBottom() - this.f11731k;
                            }
                            a(canvas, bottom, i16 - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, measuredWidth);
                        }
                        if (c(i17)) {
                            LayoutParams layoutParams3 = (LayoutParams) childAt.getLayoutParams();
                            b(canvas, paddingTop - ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin, (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - this.f11730j, measuredHeight);
                        }
                        if (i17 == i13 - 1 && c(i13)) {
                            LayoutParams layoutParams4 = (LayoutParams) childAt.getLayoutParams();
                            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                            int i22 = paddingTop - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                            if (right >= getWidth() - this.f11730j) {
                                right = getWidth() - this.f11730j;
                            }
                            b(canvas, i22, right, measuredHeight);
                        }
                        i16 += measuredWidth + this.f11726f;
                    }
                    i17++;
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                }
                int i23 = paddingLeft;
                paddingTop = i18 + this.f11727g + paddingTop;
                i15++;
                paddingLeft = i23;
            }
            if (!this.f11733m || i14 < 1 || (childCount2 = (childCount = getChildCount()) % (i12 = this.f11721a)) == 0) {
                return;
            }
            View childAt2 = getChildAt(childCount - 1);
            int paddingLeft2 = getPaddingLeft();
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i24 = ((this.f11726f + measuredWidth2) * childCount2) + paddingLeft2;
            LayoutParams layoutParams5 = (LayoutParams) childAt2.getLayoutParams();
            b(canvas, childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin, (i24 - ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin) - this.f11730j, measuredHeight2);
            while (childCount2 < i12) {
                a(canvas, (childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin) - this.f11731k, i24 - ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin, measuredWidth2);
                i24 += this.f11726f + measuredWidth2;
                childCount2++;
            }
        }
    }

    public int getColumnWidth() {
        return this.f11722b;
    }

    public int getDividerWidth() {
        return this.f11730j;
    }

    public int getHorizontalSpacing() {
        return this.f11726f;
    }

    public int getNumColumns() {
        return this.f11721a;
    }

    public int getRequestedNumColumns() {
        return this.f11724d;
    }

    public int getShowDividers() {
        return this.f11732l;
    }

    public int getStretchMode() {
        return this.f11725e;
    }

    public int getVerticalSpacing() {
        return this.f11727g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (childCount > 0) {
            int i16 = this.f11721a;
            int i17 = paddingLeft;
            int i18 = 0;
            int i19 = 0;
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt = getChildAt(i22);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    childAt.layout(i17, paddingTop, i17 + measuredWidth, paddingTop + measuredHeight);
                    if (i18 < measuredHeight) {
                        i18 = measuredHeight;
                    }
                    i17 += measuredWidth + this.f11727g;
                    i19++;
                    if (i19 >= i16) {
                        paddingTop = this.f11726f + i18 + paddingTop;
                        i19 = 0;
                        i17 = paddingLeft;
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
    public void onMeasure(int i12, int i13) {
        boolean z12;
        int childCount;
        int i14;
        int i15;
        int verticalFadingEdgeLength;
        int i16;
        int verticalFadingEdgeLength2;
        int i17;
        int i18;
        int i19;
        int i22;
        int i23;
        int i24;
        View childAt;
        LayoutParams layoutParamsGenerateDefaultLayoutParams;
        int i25;
        int i26;
        int i27;
        int i28;
        int measuredHeight;
        int i29;
        int mode = View.MeasureSpec.getMode(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i13);
        if (mode == 0) {
            int i32 = this.f11722b;
            size = (i32 > 0 ? getPaddingRight() + getPaddingLeft() + i32 : getPaddingLeft() + getPaddingRight()) + getVerticalScrollbarWidth();
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i33 = this.f11727g;
        int i34 = this.f11725e;
        int i35 = this.f11723c;
        int i36 = this.f11724d;
        if (i36 != -1) {
            this.f11721a = i36;
        } else if (i35 > 0) {
            this.f11721a = (paddingLeft + i33) / (i35 + i33);
        } else {
            this.f11721a = 2;
        }
        if (this.f11721a <= 0) {
            this.f11721a = 1;
        }
        int i37 = 4;
        if (i34 != 0) {
            if (i34 != 4) {
                int i38 = this.f11721a;
                int i39 = i38 - 1;
                int i42 = (paddingLeft - (i38 * i35)) - (i39 * i33);
                z12 = i42 < 0;
                if (i34 == 1) {
                    this.f11722b = i35;
                    if (i38 > 1) {
                        this.f11727g = (i42 / i39) + i33;
                    } else {
                        this.f11727g = i33 + i42;
                    }
                } else if (i34 == 2) {
                    this.f11722b = (i42 / i38) + i35;
                    this.f11727g = i33;
                } else if (i34 == 3) {
                    this.f11722b = i35;
                    if (i38 > 1) {
                        this.f11727g = (i42 / (i38 + 1)) + i33;
                    } else {
                        this.f11727g = i33 + i42;
                    }
                }
            } else {
                int i43 = this.f11721a;
                int i44 = (paddingLeft - ((i43 - 1) * i33)) / i43;
                if (i35 > i44) {
                    i35 = i44;
                }
                this.f11722b = i35;
                this.f11727g = i33;
            }
            childCount = getChildCount();
            if (childCount > 0) {
                i17 = this.f11721a;
                i18 = 0;
                i19 = 0;
                i22 = 0;
                i23 = 0;
                i24 = 0;
                while (i18 < childCount) {
                    childAt = getChildAt(i18);
                    if (childAt.getVisibility() == 8) {
                        i22++;
                        if (i22 <= i17 && i23 != 0) {
                            i19 = i19 + i23 + this.f11727g;
                            i23 = 0;
                        }
                        if (i22 < i17 || i18 == childCount - 1) {
                            i24++;
                            i27 = size2;
                            i28 = paddingLeft;
                            i22 = 0;
                            i23 = 0;
                        } else {
                            i27 = size2;
                            i28 = paddingLeft;
                        }
                    } else {
                        layoutParamsGenerateDefaultLayoutParams = (LayoutParams) childAt.getLayoutParams();
                        if (layoutParamsGenerateDefaultLayoutParams == null) {
                            layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                            childAt.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                        }
                        i25 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width;
                        i26 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).height;
                        i27 = size2;
                        if (this.f11725e == i37 && (((i25 > (i29 = this.f11722b) && childCount > 1) || i25 > paddingLeft) && i25 > 0)) {
                            if (i26 > 0) {
                                i26 = (int) ((i29 / i25) * i26);
                            }
                            i25 = -1;
                        }
                        i28 = paddingLeft;
                        childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.f11722b, UCCore.VERIFY_POLICY_QUICK), 0, i25), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, i26));
                        measuredHeight = childAt.getMeasuredHeight();
                        if (i23 < measuredHeight) {
                            i23 = measuredHeight;
                        }
                        i22++;
                        if (i22 < i17 || i18 == childCount - 1) {
                            i19 += i23;
                            if (i24 > 0) {
                                i19 += this.f11727g;
                            }
                            i24++;
                            i22 = 0;
                            i23 = 0;
                        }
                    }
                    i18++;
                    paddingLeft = i28;
                    size2 = i27;
                    i37 = 4;
                }
                i14 = size2;
                i15 = i19;
            } else {
                i14 = size2;
                i15 = 0;
            }
            if (mode2 == 0) {
                verticalFadingEdgeLength = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i15;
            } else {
                verticalFadingEdgeLength = i14;
            }
            if (mode2 == Integer.MIN_VALUE) {
                verticalFadingEdgeLength2 = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i15;
                if (verticalFadingEdgeLength > verticalFadingEdgeLength2) {
                    verticalFadingEdgeLength = verticalFadingEdgeLength2;
                }
            }
            if (mode == Integer.MIN_VALUE && (i16 = this.f11724d) != -1) {
                if (getPaddingRight() + getPaddingLeft() + ((i16 - 1) * this.f11727g) + (this.f11722b * i16) <= size || z12) {
                    size |= 16777216;
                }
            }
            setMeasuredDimension(size, verticalFadingEdgeLength);
        }
        this.f11722b = i35;
        this.f11727g = i33;
        z12 = false;
        childCount = getChildCount();
        if (childCount > 0) {
            i17 = this.f11721a;
            i18 = 0;
            i19 = 0;
            i22 = 0;
            i23 = 0;
            i24 = 0;
            while (i18 < childCount) {
                childAt = getChildAt(i18);
                if (childAt.getVisibility() == 8) {
                    i22++;
                    if (i22 <= i17) {
                        i19 = i19 + i23 + this.f11727g;
                        i23 = 0;
                    }
                    if (i22 < i17) {
                    }
                    i24++;
                    i27 = size2;
                    i28 = paddingLeft;
                    i22 = 0;
                    i23 = 0;
                } else {
                    layoutParamsGenerateDefaultLayoutParams = (LayoutParams) childAt.getLayoutParams();
                    if (layoutParamsGenerateDefaultLayoutParams == null) {
                        layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                        childAt.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                    }
                    i25 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width;
                    i26 = ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).height;
                    i27 = size2;
                    if (this.f11725e == i37) {
                        if (i26 > 0) {
                            i26 = (int) ((i29 / i25) * i26);
                        }
                        i25 = -1;
                    }
                    i28 = paddingLeft;
                    childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.f11722b, UCCore.VERIFY_POLICY_QUICK), 0, i25), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, i26));
                    measuredHeight = childAt.getMeasuredHeight();
                    if (i23 < measuredHeight) {
                        i23 = measuredHeight;
                    }
                    i22++;
                    if (i22 < i17) {
                    }
                    i19 += i23;
                    if (i24 > 0) {
                        i19 += this.f11727g;
                    }
                    i24++;
                    i22 = 0;
                    i23 = 0;
                }
                i18++;
                paddingLeft = i28;
                size2 = i27;
                i37 = 4;
            }
            i14 = size2;
            i15 = i19;
        } else {
            i14 = size2;
            i15 = 0;
        }
        if (mode2 == 0) {
            verticalFadingEdgeLength = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i15;
        } else {
            verticalFadingEdgeLength = i14;
        }
        if (mode2 == Integer.MIN_VALUE) {
            verticalFadingEdgeLength2 = (getVerticalFadingEdgeLength() * 2) + getPaddingBottom() + getPaddingTop() + i15;
            if (verticalFadingEdgeLength > verticalFadingEdgeLength2) {
                verticalFadingEdgeLength = verticalFadingEdgeLength2;
            }
        }
        if (mode == Integer.MIN_VALUE) {
            if (getPaddingRight() + getPaddingLeft() + ((i16 - 1) * this.f11727g) + (this.f11722b * i16) <= size) {
                size |= 16777216;
            } else {
                size |= 16777216;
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

    public void setColumnWidth(int i12) {
        if (i12 != this.f11723c) {
            this.f11723c = i12;
            requestLayoutIfNecessary();
        }
    }

    public void setDividerColor(int i12) {
        float f12 = getResources().getDisplayMetrics().density * 1.0f;
        int i13 = (int) f12;
        float f13 = i13;
        int i14 = f12 == f13 ? i13 : i13 + 1;
        if (f12 != f13) {
            i13++;
        }
        setDividerColor(i12, i14, i13);
    }

    public void setFixLastRowDivider(boolean z12) {
        this.f11733m = z12;
    }

    public void setHorizontalSpacing(int i12) {
        if (i12 != this.f11726f) {
            this.f11726f = i12;
            requestLayoutIfNecessary();
        }
    }

    public void setNumColumns(int i12) {
        if (i12 != this.f11724d) {
            this.f11724d = i12;
            requestLayoutIfNecessary();
        }
    }

    public void setShowDividers(int i12) {
        if (i12 != this.f11732l) {
            requestLayout();
        }
        this.f11732l = i12;
    }

    public void setStretchMode(int i12) {
        if (i12 != this.f11725e) {
            this.f11725e = i12;
            requestLayoutIfNecessary();
        }
    }

    public void setVerticalSpacing(int i12) {
        if (i12 != this.f11727g) {
            this.f11727g = i12;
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

    public GridLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11721a = -1;
        this.f11725e = 2;
        this.f11726f = 0;
        this.f11727g = 0;
        this.f11732l = 0;
        this.f11733m = true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setDividerColor(int i12, int i13, int i14) {
        if (this.f11729i == i12) {
            return;
        }
        this.f11729i = i12;
        this.f11728h = new ColorDrawable(this.f11729i);
        this.f11730j = i13;
        this.f11731k = i14;
        setWillNotDraw(false);
        requestLayout();
    }

    public void attachRecycleableView(View view, ViewGroup.LayoutParams layoutParams) {
        attachRecycleableView(view, -1, layoutParams);
    }

    public void attachRecycleableView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        view.onFinishTemporaryDetach();
        attachViewToParent(view, i12, layoutParams);
        requestLayout();
    }
}
