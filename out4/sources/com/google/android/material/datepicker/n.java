package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements View.OnClickListener {
    public final /* synthetic */ t a;
    public final /* synthetic */ MaterialCalendar b;

    public n(MaterialCalendar materialCalendar, t tVar) {
        this.b = materialCalendar;
        this.a = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialCalendar materialCalendar = this.b;
        int iFindLastVisibleItemPosition = materialCalendar.i.getLayoutManager().findLastVisibleItemPosition() - 1;
        if (iFindLastVisibleItemPosition >= 0) {
            Calendar calendarC = b0.c(this.a.b.getStart().a);
            calendarC.add(2, iFindLastVisibleItemPosition);
            materialCalendar.F2(new Month(calendarC));
        }
    }
}
