package com.alibaba.aliexpress.android.search.activate.nav.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FlowLayoutV2 extends FlowLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public FlowLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.view.FlowLayout
    public void calculateLines(int i10, int i11, int i12) {
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260044185")) {
            iSurgeon.surgeon$dispatch("260044185", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            return;
        }
        if (!za.a.f17434a.r()) {
            super.calculateLines(i10, i11, i12);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i15 = measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            if (i15 > i10) {
                i15 = i10;
            }
            if (i15 + i11 > i10 && this.mAllViews.size() < this.mMaxLines) {
                this.mLineHeight.add(Integer.valueOf(i12));
                this.mLineWidth.add(Integer.valueOf(i11));
                this.mAllViews.add(arrayList);
                arrayList = new ArrayList();
                i11 = 0;
                i12 = 0;
            }
            i11 += i15;
            i12 = Math.max(i12, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            if (childAt != this.mTailView) {
                arrayList.add(childAt);
            }
        }
        if (this.mAllViews.size() < this.mMaxLines || (this.mAllViews.size() == this.mMaxLines && arrayList.size() == 0)) {
            if (arrayList.size() > 0) {
                this.mLineHeight.add(Integer.valueOf(i12));
                this.mLineWidth.add(Integer.valueOf(i11));
                this.mAllViews.add(arrayList);
            }
            this.mHasHiddenArea = false;
        } else {
            this.mHasHiddenArea = true;
        }
        if (this.mHasHiddenArea && this.mTailView != null && this.mAllViews.size() > 0) {
            List list = (List) androidx.appcompat.view.menu.a.a(1, this.mAllViews);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTailView.getLayoutParams();
            int measuredWidth2 = this.mTailView.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
            int measuredWidth3 = getMeasuredWidth();
            if (measuredWidth3 < measuredWidth2) {
                return;
            }
            List<Integer> list2 = this.mLineWidth;
            int iIntValue = list2.remove(list2.size() - 1).intValue();
            while (true) {
                i13 = iIntValue + measuredWidth2;
                if (i13 <= measuredWidth3) {
                    break;
                }
                View view = (View) androidx.appcompat.view.menu.a.a(1, list);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth4 = view.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                if (measuredWidth4 > measuredWidth3) {
                    measuredWidth4 = measuredWidth3;
                }
                list.remove(list.size() - 1);
                iIntValue -= measuredWidth4;
            }
            List<Integer> list3 = this.mLineHeight;
            this.mLineHeight.add(Integer.valueOf(Math.max(list3.remove(list3.size() - 1).intValue(), this.mTailView.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin)));
            this.mLineWidth.add(Integer.valueOf(i13));
            list.add(this.mTailView);
        }
        View view2 = this.mTailView;
        if (view2 != null) {
            view2.setVisibility(this.mHasHiddenArea ? 0 : 8);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.view.FlowLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037082376")) {
            iSurgeon.surgeon$dispatch("1037082376", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (!za.a.f17434a.r()) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int childCount = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            measureChild(childAt, i10, i11);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int i17 = size2;
            int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int i18 = childCount;
            int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            if (measuredWidth > size) {
                measuredWidth = size;
            }
            int i19 = i13 + measuredWidth;
            if (i19 > size) {
                iMax = Math.max(i13, measuredWidth);
                i15++;
                if (i15 <= this.mMaxLines) {
                    i16 += i14;
                }
                i13 = measuredWidth;
            } else {
                measuredHeight = Math.max(i14, measuredHeight);
                i13 = i19;
            }
            i14 = measuredHeight;
            if (i12 == i18 - 1 && (childAt != this.mTailView || measuredWidth != i13)) {
                int iMax2 = Math.max(iMax, i13);
                i15++;
                if (i15 <= this.mMaxLines) {
                    i16 += i14;
                }
                iMax = iMax2;
            }
            i12++;
            size2 = i17;
            childCount = i18;
        }
        int i20 = size2;
        if (mode != 1073741824) {
            size = iMax;
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? i20 : i16);
    }
}
