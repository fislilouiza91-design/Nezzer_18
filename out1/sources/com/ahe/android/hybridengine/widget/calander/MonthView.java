package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class MonthView extends BaseMonthView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public MonthView(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        MonthViewPager monthViewPager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946746862")) {
            iSurgeon.surgeon$dispatch("-1946746862", new Object[]{this, view});
            return;
        }
        if (this.isClick && (index = getIndex()) != null) {
            if (this.mDelegate.r() != 1 || index.isCurrentMonth()) {
                if (onCalendarIntercept(index)) {
                    this.mDelegate.getClass();
                    throw null;
                }
                if (!isInRange(index)) {
                    CalendarView.a aVar = this.mDelegate.f5736z;
                    if (aVar != null) {
                        ((AHECalendarViewWidgetNode.d) aVar).a(index);
                        return;
                    }
                    return;
                }
                this.mCurrentItem = this.mItems.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.mMonthViewPager) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.mMonthViewPager.setCurrentItem(this.mCurrentItem < 7 ? currentItem - 1 : currentItem + 1);
                }
                c cVar = this.mDelegate.A;
                if (cVar != null) {
                    cVar.a(index, true);
                }
                CalendarView.a aVar2 = this.mDelegate.f5736z;
                if (aVar2 != null) {
                    ((AHECalendarViewWidgetNode.d) aVar2).b(index, true);
                }
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        MonthView monthView = this;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1498789465")) {
            iSurgeon.surgeon$dispatch("-1498789465", new Object[]{monthView, canvas});
            return;
        }
        if (monthView.mLineCount == 0) {
            return;
        }
        monthView.mItemWidth = ((monthView.getWidth() - monthView.mDelegate.c()) - monthView.mDelegate.d()) / 7;
        monthView.onPreviewHook();
        int i10 = monthView.mLineCount * 7;
        int i11 = 0;
        int i12 = 0;
        while (i12 < monthView.mLineCount) {
            int i13 = i11;
            int i14 = 0;
            while (i14 < 7) {
                Calendar calendar = monthView.mItems.get(i13);
                if (monthView.mDelegate.r() == 1) {
                    if (i13 > monthView.mItems.size() - monthView.mNextDiff) {
                        return;
                    }
                    if (calendar.isCurrentMonth()) {
                    }
                    i13++;
                    i14++;
                    monthView = this;
                } else if (monthView.mDelegate.r() == 2 && i13 >= i10) {
                    return;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1640202616")) {
                    iSurgeon2.surgeon$dispatch("-1640202616", new Object[]{monthView, canvas, calendar, Integer.valueOf(i12), Integer.valueOf(i14), Integer.valueOf(i13)});
                } else {
                    int iC = monthView.mDelegate.c() + (monthView.mItemWidth * i14);
                    int i15 = i12 * monthView.mItemHeight;
                    monthView.onLoopStart(iC, i15);
                    boolean z10 = i13 == monthView.mCurrentItem;
                    if (z10) {
                        monthView.onDrawSelected(canvas, calendar, iC, i15, false);
                    }
                    onDrawText(canvas, calendar, iC, i15, false, z10);
                }
                i13++;
                i14++;
                monthView = this;
            }
            i12++;
            monthView = this;
            i11 = i13;
        }
    }

    public abstract boolean onDrawSelected(Canvas canvas, Calendar calendar, int i10, int i11, boolean z10);

    public abstract void onDrawText(Canvas canvas, Calendar calendar, int i10, int i11, boolean z10, boolean z11);

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700351866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("700351866", new Object[]{this, view})).booleanValue();
        }
        this.mDelegate.getClass();
        return false;
    }
}
