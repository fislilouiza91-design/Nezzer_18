package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements View.OnClickListener {
    public final /* synthetic */ t a;
    public final /* synthetic */ MaterialCalendar b;

    public m(MaterialCalendar materialCalendar, t tVar) {
        this.b = materialCalendar;
        this.a = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialCalendar materialCalendar = this.b;
        int iFindFirstVisibleItemPosition = materialCalendar.i.getLayoutManager().findFirstVisibleItemPosition() + 1;
        if (iFindFirstVisibleItemPosition < materialCalendar.i.getAdapter().getItemCount()) {
            Calendar calendarC = b0.c(this.a.b.getStart().a);
            calendarC.add(2, iFindFirstVisibleItemPosition);
            materialCalendar.F2(new Month(calendarC));
        }
    }
}
