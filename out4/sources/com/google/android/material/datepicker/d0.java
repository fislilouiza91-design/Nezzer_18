package com.google.android.material.datepicker;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 extends RecyclerView.Adapter<a> {
    public final MaterialCalendar<?> a;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;

        public a(TextView textView) {
            super(textView);
            this.a = textView;
        }
    }

    public d0(MaterialCalendar<?> materialCalendar) {
        this.a = materialCalendar;
    }

    public final int getItemCount() {
        return this.a.d.getYearSpan();
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        MaterialCalendar<?> materialCalendar = this.a;
        int i2 = materialCalendar.d.getStart().c + i;
        String string = aVar.a.getContext().getString(2131889700);
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
        TextView textView = aVar.a;
        textView.setText(str);
        textView.setContentDescription(String.format(string, Integer.valueOf(i2)));
        b bVar = materialCalendar.g;
        Calendar calendarG = b0.g();
        com.google.android.material.datepicker.a aVar2 = calendarG.get(1) == i2 ? bVar.f : bVar.d;
        Iterator<Long> it = materialCalendar.c.getSelectedDays().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == i2) {
                aVar2 = bVar.e;
            }
        }
        aVar2.b(textView);
        textView.setOnClickListener(new c0(this, i2));
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a((TextView) ag0.i.a(viewGroup, 2131560160, viewGroup, false));
    }
}
