package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHECalendarViewWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CalendarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MonthViewPager f5694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f5695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeekBar f5696d;

    public interface a {
    }

    public interface b {
    }

    public CalendarView(@NonNull Context context) {
        this(context, null);
    }

    public final boolean isInRange(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101311734")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2101311734", new Object[]{this, calendar})).booleanValue();
        }
        d dVar = this.f5693a;
        return dVar != null && com.ahe.android.hybridengine.widget.calander.b.m(calendar, dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478725969")) {
            iSurgeon.surgeon$dispatch("478725969", new Object[]{this});
        } else {
            super.onAttachedToWindow();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744751092")) {
            iSurgeon.surgeon$dispatch("-744751092", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int size = View.MeasureSpec.getSize(i11);
        d dVar = this.f5693a;
        if (dVar == null) {
            super.onMeasure(i10, i11);
        } else {
            setCalendarItemHeight((size - dVar.v()) / 6);
            super.onMeasure(i10, i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Calendar calendar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214059743")) {
            iSurgeon.surgeon$dispatch("-214059743", new Object[]{this, parcelable});
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        Calendar calendar2 = (Calendar) bundle.getSerializable("selected_calendar");
        d dVar = this.f5693a;
        dVar.C = calendar2;
        dVar.D = (Calendar) bundle.getSerializable("index_calendar");
        a aVar = dVar.f5736z;
        if (aVar != null && (calendar = dVar.C) != null) {
            ((AHECalendarViewWidgetNode.d) aVar).b(calendar, false);
        }
        Calendar calendar3 = dVar.D;
        if (calendar3 != null) {
            scrollToCalendar(calendar3.getYear(), dVar.D.getMonth(), dVar.D.getDay());
        }
        update();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135826030")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("1135826030", new Object[]{this});
        }
        d dVar = this.f5693a;
        if (dVar == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", dVar.C);
        bundle.putSerializable("index_calendar", dVar.D);
        return bundle;
    }

    public void scrollToCalendar(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "846251690")) {
            iSurgeon.surgeon$dispatch("846251690", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
        } else {
            scrollToCalendar(i10, i11, i12, false, true);
        }
    }

    public void scrollToCurrent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062794042")) {
            iSurgeon.surgeon$dispatch("2062794042", new Object[]{this});
        } else {
            scrollToCurrent(false);
        }
    }

    public void scrollToNext(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661911856")) {
            iSurgeon.surgeon$dispatch("-1661911856", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            MonthViewPager monthViewPager = this.f5694b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + 1, z10);
        }
    }

    public void scrollToPre(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528418812")) {
            iSurgeon.surgeon$dispatch("-1528418812", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            MonthViewPager monthViewPager = this.f5694b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() - 1, z10);
        }
    }

    public void setBackground(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992979205")) {
            iSurgeon.surgeon$dispatch("-992979205", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            this.f5696d.setBackgroundColor(i10);
            this.f5695c.setBackgroundColor(i11);
        }
    }

    public final void setCalendarItemHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492187438")) {
            iSurgeon.surgeon$dispatch("-1492187438", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        d dVar = this.f5693a;
        if (dVar.b() == i10) {
            return;
        }
        dVar.C(i10);
        this.f5694b.updateItemHeight();
    }

    public void setDayTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277439628")) {
            iSurgeon.surgeon$dispatch("277439628", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5693a.D(i10);
        }
    }

    public void setDisableRanges(List<Pair<Calendar, Calendar>> list) {
        MonthViewPager monthViewPager = this.f5694b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623577972")) {
            iSurgeon.surgeon$dispatch("623577972", new Object[]{this, list});
            return;
        }
        if (com.ahe.android.hybridengine.widget.calander.b.n(list)) {
            d dVar = this.f5693a;
            dVar.E(list);
            monthViewPager.notifyDataSetChanged();
            Calendar calendar = dVar.C;
            if (calendar != null && !isInRange(calendar)) {
                dVar.C = dVar.n();
                dVar.D = dVar.C;
            }
            monthViewPager.updateRange();
        }
    }

    public void setOnCalendarSelectListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903036611")) {
            iSurgeon.surgeon$dispatch("-903036611", new Object[]{this, aVar});
            return;
        }
        d dVar = this.f5693a;
        dVar.f5736z = aVar;
        if (aVar != null && dVar.s() == 0) {
            isInRange(dVar.C);
        }
    }

    public void setOnMonthChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406250913")) {
            iSurgeon.surgeon$dispatch("1406250913", new Object[]{this, bVar});
        } else {
            this.f5693a.B = bVar;
        }
    }

    public void setRange(int i10, int i11, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685175580")) {
            iSurgeon.surgeon$dispatch("-685175580", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
        } else {
            setRange(i10, i11, i12, i13, i14, i15, null);
        }
    }

    public void setTextColor(int i10, int i11, int i12, int i13, int i14) {
        MonthViewPager monthViewPager = this.f5694b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70911992")) {
            iSurgeon.surgeon$dispatch("70911992", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        d dVar = this.f5693a;
        if (dVar == null || monthViewPager == null) {
            return;
        }
        dVar.G(i10, i11, i12, i13, i14);
        monthViewPager.updateStyle();
    }

    public final void update() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084290634")) {
            iSurgeon.surgeon$dispatch("-2084290634", new Object[]{this});
        } else {
            this.f5696d.onWeekStartChange(this.f5693a.y());
            this.f5694b.updateScheme();
        }
    }

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        d dVar = new d(context, attributeSet);
        this.f5693a = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448853991")) {
            iSurgeon.surgeon$dispatch("-1448853991", new Object[]{this, context});
            return;
        }
        LayoutInflater.from(context).inflate(2131559037, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(2131363647);
        WeekBar weekBar = new WeekBar(context);
        this.f5696d = weekBar;
        frameLayout.addView(weekBar, 2);
        this.f5696d.setup(dVar);
        this.f5696d.onWeekStartChange(dVar.y());
        View viewFindViewById = findViewById(2131364538);
        this.f5695c = viewFindViewById;
        viewFindViewById.setBackgroundColor(dVar.w());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5695c.getLayoutParams();
        layoutParams.setMargins(dVar.x(), dVar.v(), dVar.x(), 0);
        this.f5695c.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(2131368534);
        this.f5694b = monthViewPager;
        WeekBar weekBar2 = this.f5696d;
        monthViewPager.mWeekBar = weekBar2;
        dVar.A = new c(this);
        weekBar2.onDateSelected(dVar.C, dVar.y(), false);
        this.f5694b.setup(dVar);
        this.f5694b.setCurrentItem(dVar.f5735y);
    }

    public void scrollToCalendar(int i10, int i11, int i12, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500520106")) {
            iSurgeon.surgeon$dispatch("1500520106", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z10), Boolean.valueOf(z11)});
        } else {
            scrollToCalendar(i10, i11, i12, z10, z11, true);
        }
    }

    public void scrollToCurrent(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477848358")) {
            iSurgeon.surgeon$dispatch("-477848358", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            scrollToCurrent(z10, false);
        }
    }

    public void setRange(int i10, int i11, int i12, int i13, int i14, int i15, List<Pair<Calendar, Calendar>> list) {
        MonthViewPager monthViewPager = this.f5694b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574008875")) {
            iSurgeon.surgeon$dispatch("-574008875", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), list});
            return;
        }
        if (com.ahe.android.hybridengine.widget.calander.b.a(i10, i11, i12, i13, i14, i15) > 0) {
            return;
        }
        if (list == null || com.ahe.android.hybridengine.widget.calander.b.n(list)) {
            this.f5693a.F(i10, i11, i12, i13, i14, i15);
            d dVar = this.f5693a;
            dVar.E(list);
            monthViewPager.notifyDataSetChanged();
            Calendar calendar = dVar.C;
            if (calendar != null && !isInRange(calendar)) {
                Calendar calendarN = dVar.n();
                dVar.C = calendarN;
                dVar.D = calendarN;
            }
            monthViewPager.updateRange();
        }
    }

    public void scrollToCalendar(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728471190")) {
            iSurgeon.surgeon$dispatch("-728471190", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)});
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        if (calendar.isAvailable() && isInRange(calendar)) {
            this.f5693a.getClass();
            this.f5694b.scrollToCalendar(i10, i11, i12, z10, z11, z12);
        }
    }

    public void scrollToCurrent(boolean z10, boolean z11) {
        MonthViewPager monthViewPager = this.f5694b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928351430")) {
            iSurgeon.surgeon$dispatch("-1928351430", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        d dVar = this.f5693a;
        if (isInRange(dVar.e())) {
            dVar.a();
            dVar.getClass();
            if (!z11) {
                dVar.C = dVar.a();
                Calendar calendar = dVar.C;
                dVar.D = calendar;
                this.f5696d.onDateSelected(calendar, dVar.y(), false);
            } else {
                dVar.C = null;
                dVar.D = null;
            }
            if (monthViewPager.getVisibility() == 0) {
                monthViewPager.scrollToCurrent(z10);
            }
        }
    }
}
