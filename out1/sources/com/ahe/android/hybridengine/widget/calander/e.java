package com.ahe.android.hybridengine.widget.calander;

import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MonthViewPager f5737a;

    public e(MonthViewPager monthViewPager) {
        this.f5737a = monthViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public final void onPageScrollStateChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039974858")) {
            iSurgeon.surgeon$dispatch("2039974858", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public final void onPageScrolled(int i10, float f10, int i11) {
        float f11;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992771479")) {
            iSurgeon.surgeon$dispatch("-992771479", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
            return;
        }
        MonthViewPager monthViewPager = this.f5737a;
        if (monthViewPager.f5702c.r() == 0) {
            return;
        }
        if (i10 < monthViewPager.getCurrentItem()) {
            f11 = (1.0f - f10) * monthViewPager.f5704e;
            i12 = monthViewPager.f5705f;
        } else {
            f11 = (1.0f - f10) * monthViewPager.f5705f;
            i12 = monthViewPager.f5703d;
        }
        int i13 = (int) ((i12 * f10) + f11);
        ViewGroup.LayoutParams layoutParams = monthViewPager.getLayoutParams();
        layoutParams.height = i13;
        monthViewPager.setLayoutParams(layoutParams);
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public final void onPageSelected(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-332152939")) {
            iSurgeon.surgeon$dispatch("-332152939", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        MonthViewPager monthViewPager = this.f5737a;
        Calendar calendarE = b.e(i10, monthViewPager.f5702c);
        if (monthViewPager.getVisibility() == 0) {
            if (monthViewPager.f5702c.D != null && calendarE.getYear() != monthViewPager.f5702c.D.getYear()) {
                monthViewPager.f5702c.getClass();
            }
            monthViewPager.f5702c.D = calendarE;
        }
        if (monthViewPager.f5702c.B != null) {
            ((AHECalendarViewWidgetNode.c) monthViewPager.f5702c.B).a(calendarE.getYear(), calendarE.getMonth());
        }
        if (monthViewPager.f5702c.s() == 0) {
            if (calendarE.isCurrentMonth()) {
                monthViewPager.f5702c.C = b.k(calendarE, monthViewPager.f5702c);
            } else {
                monthViewPager.f5702c.C = calendarE;
            }
            monthViewPager.f5702c.D = monthViewPager.f5702c.C;
        } else if (calendarE.isSameMonth(monthViewPager.f5702c.C)) {
            monthViewPager.f5702c.D = monthViewPager.f5702c.C;
        }
        if (!monthViewPager.f5706g && monthViewPager.f5702c.s() == 0) {
            monthViewPager.mWeekBar.onDateSelected(monthViewPager.f5702c.C, monthViewPager.f5702c.y(), false);
            if (monthViewPager.f5702c.f5736z != null && monthViewPager.f5702c.C != null) {
                ((AHECalendarViewWidgetNode.d) monthViewPager.f5702c.f5736z).b(monthViewPager.f5702c.C, false);
            }
        }
        BaseMonthView baseMonthView = (BaseMonthView) monthViewPager.findViewWithTag(Integer.valueOf(i10));
        if (baseMonthView != null) {
            int selectedIndex = baseMonthView.getSelectedIndex(monthViewPager.f5702c.D);
            if (monthViewPager.f5702c.s() == 0) {
                baseMonthView.mCurrentItem = selectedIndex;
            }
            baseMonthView.invalidate();
        }
        monthViewPager.a(calendarE.getYear(), calendarE.getMonth());
        monthViewPager.f5706g = false;
    }
}
