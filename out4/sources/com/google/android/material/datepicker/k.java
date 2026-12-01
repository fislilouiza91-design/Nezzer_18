package com.google.android.material.datepicker;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends RecyclerView.OnScrollListener {
    public final /* synthetic */ t a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ MaterialCalendar c;

    public k(MaterialCalendar materialCalendar, t tVar, MaterialButton materialButton) {
        this.c = materialCalendar;
        this.a = tVar;
        this.b = materialButton;
    }

    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        MaterialCalendar materialCalendar = this.c;
        int iFindFirstVisibleItemPosition = i < 0 ? materialCalendar.i.getLayoutManager().findFirstVisibleItemPosition() : materialCalendar.i.getLayoutManager().findLastVisibleItemPosition();
        t tVar = this.a;
        CalendarConstraints calendarConstraints = tVar.b;
        Calendar calendarC = b0.c(calendarConstraints.getStart().a);
        calendarC.add(2, iFindFirstVisibleItemPosition);
        materialCalendar.e = new Month(calendarC);
        Calendar calendarC2 = b0.c(calendarConstraints.getStart().a);
        calendarC2.add(2, iFindFirstVisibleItemPosition);
        this.b.setText(new Month(calendarC2).j(tVar.a));
    }
}
