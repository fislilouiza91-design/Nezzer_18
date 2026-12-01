package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class BaseMonthView extends BaseView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected int mHeight;
    protected int mLineCount;
    protected int mMonth;
    MonthViewPager mMonthViewPager;
    protected int mNextDiff;
    protected int mYear;

    public BaseMonthView(Context context) {
        super(context);
    }

    public Object getClickCalendarPaddingObject(float f10, float f11, Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435090169")) {
            return iSurgeon.surgeon$dispatch("-1435090169", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), calendar});
        }
        return null;
    }

    public Calendar getIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488975287")) {
            return (Calendar) iSurgeon.surgeon$dispatch("-488975287", new Object[]{this});
        }
        if (this.mItemWidth != 0 && this.mItemHeight != 0) {
            if (this.mX > this.mDelegate.c() && this.mX < getWidth() - this.mDelegate.d()) {
                int iC = ((int) (this.mX - this.mDelegate.c())) / this.mItemWidth;
                if (iC >= 7) {
                    iC = 6;
                }
                int i10 = ((((int) this.mY) / this.mItemHeight) * 7) + iC;
                if (i10 < 0 || i10 >= this.mItems.size()) {
                    return null;
                }
                return this.mItems.get(i10);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1875625848")) {
                iSurgeon2.surgeon$dispatch("-1875625848", new Object[]{this});
            } else {
                this.mDelegate.getClass();
            }
        }
        return null;
    }

    public final int getSelectedIndex(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359536709") ? ((Integer) iSurgeon.surgeon$dispatch("359536709", new Object[]{this, calendar})).intValue() : this.mItems.indexOf(calendar);
    }

    public final void initMonthWithDate(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472973036")) {
            iSurgeon.surgeon$dispatch("-1472973036", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mYear = i10;
        this.mMonth = i11;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1870043484")) {
            iSurgeon2.surgeon$dispatch("-1870043484", new Object[]{this});
        } else {
            this.mNextDiff = b.g(this.mYear, this.mMonth, this.mDelegate.y());
            int iJ = b.j(this.mYear, this.mMonth, this.mDelegate.y());
            int iF = b.f(this.mYear, this.mMonth);
            List<Calendar> listL = b.l(this.mYear, this.mMonth, this.mDelegate.e(), this.mDelegate.y());
            this.mItems = listL;
            if (listL.contains(this.mDelegate.e())) {
                this.mCurrentItem = this.mItems.indexOf(this.mDelegate.e());
            } else {
                this.mCurrentItem = this.mItems.indexOf(this.mDelegate.C);
            }
            if (this.mCurrentItem > 0) {
                this.mDelegate.getClass();
            }
            if (this.mDelegate.r() == 0) {
                this.mLineCount = 6;
            } else {
                this.mLineCount = ((iJ + iF) + this.mNextDiff) / 7;
            }
            invalidate();
        }
        this.mHeight = b.i(i10, i11, this.mItemHeight, this.mDelegate.y(), this.mDelegate.r());
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseView
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523598019")) {
            iSurgeon.surgeon$dispatch("-523598019", new Object[]{this});
        }
    }

    public void onLoopStart(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649442873")) {
            iSurgeon.surgeon$dispatch("649442873", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274318713")) {
            iSurgeon.surgeon$dispatch("274318713", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (this.mLineCount != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseView
    public void onPreviewHook() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863127436")) {
            iSurgeon.surgeon$dispatch("863127436", new Object[]{this});
        }
    }

    public final void setSelectedCalendar(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676985382")) {
            iSurgeon.surgeon$dispatch("676985382", new Object[]{this, calendar});
        } else {
            this.mCurrentItem = this.mItems.indexOf(calendar);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseView
    public void updateCurrentDate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097876934")) {
            iSurgeon.surgeon$dispatch("-1097876934", new Object[]{this});
            return;
        }
        List<Calendar> list = this.mItems;
        if (list == null) {
            return;
        }
        if (list.contains(this.mDelegate.e())) {
            Iterator<Calendar> it = this.mItems.iterator();
            while (it.hasNext()) {
                it.next().setCurrentDay(false);
            }
            this.mItems.get(this.mItems.indexOf(this.mDelegate.e())).setCurrentDay(true);
        }
        invalidate();
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseView
    public void updateItemHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421910865")) {
            iSurgeon.surgeon$dispatch("-1421910865", new Object[]{this});
        } else {
            super.updateItemHeight();
            this.mHeight = b.i(this.mYear, this.mMonth, this.mItemHeight, this.mDelegate.y(), this.mDelegate.r());
        }
    }
}
