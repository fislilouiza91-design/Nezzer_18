package com.ahe.android.hybridengine.widget.calander;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MonthViewPager extends ViewPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f5702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5706g;
    WeekBar mWeekBar;

    public final class a extends androidx.viewpager.widget.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.viewpager.widget.a
        public final void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-829947174")) {
                iSurgeon.surgeon$dispatch("-829947174", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
                return;
            }
            BaseView baseView = (BaseView) obj;
            baseView.onDestroy();
            viewGroup.removeView(baseView);
        }

        @Override // androidx.viewpager.widget.a
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-44291727") ? ((Integer) iSurgeon.surgeon$dispatch("-44291727", new Object[]{this})).intValue() : MonthViewPager.this.f5701b;
        }

        @Override // androidx.viewpager.widget.a
        public final int getItemPosition(@NonNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-833692240")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-833692240", new Object[]{this, obj})).intValue();
            }
            if (MonthViewPager.this.f5700a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.a
        @NonNull
        public final Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1122105476")) {
                return iSurgeon.surgeon$dispatch("1122105476", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            MonthViewPager monthViewPager = MonthViewPager.this;
            int iO = monthViewPager.f5702c.o() + (((monthViewPager.f5702c.q() + i10) - 1) / 12);
            int iQ = (((monthViewPager.f5702c.q() + i10) - 1) % 12) + 1;
            CustomMonthView customMonthView = new CustomMonthView(monthViewPager.getContext());
            customMonthView.mMonthViewPager = monthViewPager;
            customMonthView.setup(monthViewPager.f5702c);
            customMonthView.setTag(Integer.valueOf(i10));
            customMonthView.initMonthWithDate(iO, iQ);
            customMonthView.setSelectedCalendar(monthViewPager.f5702c.C);
            viewGroup.addView(customMonthView);
            return customMonthView;
        }

        @Override // androidx.viewpager.widget.a
        public final boolean isViewFromObject(View view, @NonNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-844056333") ? ((Boolean) iSurgeon.surgeon$dispatch("-844056333", new Object[]{this, view, obj})).booleanValue() : view.equals(obj);
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    public final void a(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387969341")) {
            iSurgeon.surgeon$dispatch("-1387969341", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (this.f5702c.r() == 0) {
            this.f5705f = this.f5702c.b() * 6;
            getLayoutParams().height = this.f5705f;
            return;
        }
        this.f5705f = b.i(i10, i11, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        if (i11 == 1) {
            this.f5704e = b.i(i10 - 1, 12, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            this.f5703d = b.i(i10, 2, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            return;
        }
        this.f5704e = b.i(i10, i11 - 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        if (i11 == 12) {
            this.f5703d = b.i(i10 + 1, 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        } else {
            this.f5703d = b.i(i10, i11 + 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        }
    }

    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120913151")) {
            iSurgeon.surgeon$dispatch("2120913151", new Object[]{this});
            return;
        }
        this.f5701b = this.f5702c.m() + (((this.f5702c.k() - this.f5702c.o()) * 12) - this.f5702c.q()) + 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1549539804")) {
            iSurgeon2.surgeon$dispatch("-1549539804", new Object[]{this});
        } else {
            if (getAdapter() == null) {
                return;
            }
            getAdapter().notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109423489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1109423489", new Object[]{this, motionEvent})).booleanValue();
        }
        return this.f5702c.B() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107518083")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1107518083", new Object[]{this, motionEvent})).booleanValue();
        }
        return this.f5702c.B() && super.onTouchEvent(motionEvent);
    }

    public void scrollToCalendar(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082150543")) {
            iSurgeon.surgeon$dispatch("1082150543", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)});
            return;
        }
        this.f5706g = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        calendar.setCurrentDay(calendar.equals(this.f5702c.e()));
        if (z12) {
            d dVar = this.f5702c;
            dVar.D = calendar;
            dVar.C = calendar;
        }
        int month = (calendar.getMonth() + ((calendar.getYear() - this.f5702c.o()) * 12)) - this.f5702c.q();
        if (getCurrentItem() == month) {
            this.f5706g = false;
        }
        setCurrentItem(month, z10);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(month));
        if (baseMonthView != null && z12) {
            baseMonthView.setSelectedCalendar(this.f5702c.D);
            baseMonthView.invalidate();
        }
        CalendarView.a aVar = this.f5702c.f5736z;
        if (aVar != null && z11 && z12) {
            ((AHECalendarViewWidgetNode.d) aVar).b(calendar, false);
        }
        c cVar = this.f5702c.A;
        if (cVar != null && z12) {
            cVar.a(calendar, false);
        }
        updateSelected();
    }

    public void scrollToCurrent(boolean z10) {
        d dVar;
        Calendar calendar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829207617")) {
            iSurgeon.surgeon$dispatch("-1829207617", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f5706g = true;
        int month = (this.f5702c.e().getMonth() + ((this.f5702c.e().getYear() - this.f5702c.o()) * 12)) - this.f5702c.q();
        if (getCurrentItem() == month) {
            this.f5706g = false;
        }
        setCurrentItem(month, z10);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(month));
        if (baseMonthView != null && this.f5702c.e().equals(this.f5702c.C)) {
            baseMonthView.setSelectedCalendar(this.f5702c.e());
            baseMonthView.invalidate();
        }
        if (this.f5702c.f5736z == null || getVisibility() != 0 || (calendar = (dVar = this.f5702c).C) == null) {
            return;
        }
        ((AHECalendarViewWidgetNode.d) dVar.f5736z).b(calendar, false);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915965527")) {
            iSurgeon.surgeon$dispatch("-1915965527", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setCurrentItem(i10, true);
        }
    }

    public void setup(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138610160")) {
            iSurgeon.surgeon$dispatch("138610160", new Object[]{this, dVar});
            return;
        }
        this.f5702c = dVar;
        a(dVar.e().getYear(), this.f5702c.e().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f5705f;
        setLayoutParams(layoutParams);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1830055692")) {
            iSurgeon2.surgeon$dispatch("-1830055692", new Object[]{this});
            return;
        }
        this.f5701b = this.f5702c.m() + (((this.f5702c.k() - this.f5702c.o()) * 12) - this.f5702c.q()) + 1;
        setAdapter(new a());
        addOnPageChangeListener(new e(this));
    }

    public final void updateItemHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151183585")) {
            iSurgeon.surgeon$dispatch("1151183585", new Object[]{this});
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i10);
            baseMonthView.updateItemHeight();
            baseMonthView.requestLayout();
        }
        d dVar = this.f5702c;
        Calendar calendarN = dVar.D;
        if (calendarN == null) {
            calendarN = dVar.e();
        }
        if (!b.m(calendarN, this.f5702c)) {
            calendarN = this.f5702c.n();
        }
        int year = calendarN.getYear();
        int month = calendarN.getMonth();
        this.f5705f = b.i(year, month, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        if (month == 1) {
            this.f5704e = b.i(year - 1, 12, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            this.f5703d = b.i(year, 2, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
        } else {
            this.f5704e = b.i(year, month - 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            if (month == 12) {
                this.f5703d = b.i(year + 1, 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            } else {
                this.f5703d = b.i(year, month + 1, this.f5702c.b(), this.f5702c.y(), this.f5702c.r());
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f5705f;
        setLayoutParams(layoutParams);
    }

    public final void updateRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112957550")) {
            iSurgeon.surgeon$dispatch("-1112957550", new Object[]{this});
            return;
        }
        this.f5700a = true;
        notifyDataSetChanged();
        this.f5700a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f5706g = false;
        d dVar = this.f5702c;
        Calendar calendarN = dVar.C;
        if (calendarN == null) {
            calendarN = dVar.e();
        }
        if (!b.m(calendarN, this.f5702c)) {
            calendarN = this.f5702c.n();
        }
        int month = (calendarN.getMonth() + ((calendarN.getYear() - this.f5702c.o()) * 12)) - this.f5702c.q();
        setCurrentItem(month, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(month));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f5702c.D);
            baseMonthView.invalidate();
        }
        d dVar2 = this.f5702c;
        Calendar calendar = dVar2.C;
        if (calendar != null) {
            c cVar = dVar2.A;
            if (cVar != null) {
                cVar.a(calendar, false);
            }
            d dVar3 = this.f5702c;
            CalendarView.a aVar = dVar3.f5736z;
            if (aVar != null) {
                ((AHECalendarViewWidgetNode.d) aVar).b(dVar3.C, false);
            }
        }
        updateSelected();
    }

    public void updateScheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458110582")) {
            iSurgeon.surgeon$dispatch("458110582", new Object[]{this});
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((BaseMonthView) getChildAt(i10)).update();
        }
    }

    public void updateSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967887808")) {
            iSurgeon.surgeon$dispatch("-967887808", new Object[]{this});
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i10);
            baseMonthView.setSelectedCalendar(this.f5702c.C);
            baseMonthView.invalidate();
        }
    }

    public final void updateStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632091806")) {
            iSurgeon.surgeon$dispatch("632091806", new Object[]{this});
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i10);
            baseMonthView.updateStyle();
            baseMonthView.invalidate();
        }
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5706g = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734656587")) {
            iSurgeon.surgeon$dispatch("734656587", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else if (Math.abs(getCurrentItem() - i10) > 1) {
            super.setCurrentItem(i10, false);
        } else {
            super.setCurrentItem(i10, z10);
        }
    }
}
