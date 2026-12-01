package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {
    public final /* synthetic */ MaterialDatePicker a;

    public o(MaterialDatePicker materialDatePicker) {
        this.a = materialDatePicker;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialDatePicker materialDatePicker = this.a;
        materialDatePicker.q.setEnabled(materialDatePicker.f.isSelectionComplete());
        materialDatePicker.o.toggle();
        materialDatePicker.I2(materialDatePicker.o);
        materialDatePicker.G2();
    }
}
