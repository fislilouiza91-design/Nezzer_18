package com.ahe.android.hybridengine.widget.calander;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CalendarView f5710a;

    public c(CalendarView calendarView) {
        this.f5710a = calendarView;
    }

    public final void a(Calendar calendar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753482367")) {
            iSurgeon.surgeon$dispatch("1753482367", new Object[]{this, calendar, Boolean.valueOf(z10)});
            return;
        }
        int year = calendar.getYear();
        CalendarView calendarView = this.f5710a;
        if (year == calendarView.f5693a.e().getYear() && calendar.getMonth() == calendarView.f5693a.e().getMonth() && calendarView.f5694b.getCurrentItem() != calendarView.f5693a.f5735y) {
            return;
        }
        calendarView.f5693a.D = calendar;
        if (calendarView.f5693a.s() == 0 || z10) {
            calendarView.f5693a.C = calendar;
        }
        calendarView.f5694b.updateSelected();
        if (calendarView.f5696d != null) {
            if (calendarView.f5693a.s() == 0 || z10) {
                calendarView.f5696d.onDateSelected(calendar, calendarView.f5693a.y(), z10);
            }
        }
    }
}
