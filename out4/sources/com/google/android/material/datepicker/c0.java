package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;

    public c0(d0 d0Var, int i) {
        this.b = d0Var;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        d0 d0Var = this.b;
        d0Var.a.F2(d0Var.a.d.clamp(Month.b(this.a, d0Var.a.e.b)));
        d0Var.a.G2(MaterialCalendar.CalendarSelector.DAY);
    }
}
