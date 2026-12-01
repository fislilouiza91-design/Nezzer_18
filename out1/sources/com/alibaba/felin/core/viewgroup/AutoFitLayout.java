package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.aliexpress.app.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoFitLayout extends ViewGroup {

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty(category = "layout")
        public final boolean f10308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10309b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.A);
            this.f10309b = typedArrayObtainStyledAttributes.getInt(0, 17);
            this.f10308a = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AutoFitLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int childCount = getChildCount();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.e.d(this) == 1) {
            i14 = childCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt((i15 * i16) + i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int i17 = paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                int i18 = layoutParams.f10309b & 112;
                int measuredHeight2 = i18 == 16 ? (measuredHeight - childAt.getMeasuredHeight()) >>> 1 : i18 == 80 ? measuredHeight - childAt.getMeasuredHeight() : 0;
                childAt.layout(i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop + measuredHeight2, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop + measuredHeight2);
                paddingLeft = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i17;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingRight;
        int i12;
        int i13;
        int childCount = getChildCount();
        View view = null;
        int i14 = 0;
        int measuredWidth = 0;
        int iMax = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                i12 = i10;
                i13 = i11;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.f10308a) {
                    i12 = i10;
                    i13 = i11;
                    measureChildWithMargins(childAt, i12, measuredWidth, i13, 0);
                    measuredWidth += childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    iMax = Math.max(childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, iMax);
                } else {
                    if (view != null) {
                        throw new IllegalStateException("AutoFitLayout Only Contain One Child which autoFit value True");
                    }
                    i12 = i10;
                    i13 = i11;
                    view = childAt;
                }
            }
            i14++;
            i10 = i12;
            i11 = i13;
        }
        int i15 = i10;
        int i16 = i11;
        if (view != null) {
            int size = View.MeasureSpec.getSize(i15);
            int mode = View.MeasureSpec.getMode(i15);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            if (mode == 0) {
                measureChild(view, i15, i16);
            } else {
                measureChild(view, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((size - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin), Integer.MIN_VALUE), i16);
            }
            iMax = Math.max(view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, iMax);
            paddingRight = Math.max(getPaddingRight() + getPaddingLeft() + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + measuredWidth, getSuggestedMinimumWidth());
        } else if (childCount == 0) {
            paddingRight = getSuggestedMinimumWidth();
        } else {
            paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        }
        setMeasuredDimension(View.resolveSize(paddingRight, i15), View.resolveSize(getPaddingBottom() + getPaddingTop() + iMax, i16));
    }

    public AutoFitLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public AutoFitLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
