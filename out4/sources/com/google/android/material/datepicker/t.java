package com.google.android.material.datepicker;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t extends RecyclerView.Adapter<a> {
    public final ContextThemeWrapper a;

    @NonNull
    public final CalendarConstraints b;
    public final DateSelector<?> c;
    public final MaterialCalendar.c d;
    public final int e;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final MaterialCalendarGridView b;

        public a(@NonNull LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(2131365076);
            this.a = textView;
            WeakHashMap weakHashMap = ViewCompat.a;
            new r0(2131366688, Boolean.class, 0, 28).c(textView, Boolean.TRUE);
            this.b = (MaterialCalendarGridView) linearLayout.findViewById(2131365071);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public t(@NonNull ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, @NonNull CalendarConstraints calendarConstraints, MaterialCalendar.c cVar) {
        Month start = calendarConstraints.getStart();
        Month end = calendarConstraints.getEnd();
        Month openAt = calendarConstraints.getOpenAt();
        if (start.compareTo(openAt) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (openAt.compareTo(end) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(2131166090) * r.f;
        int dimensionPixelSize2 = MaterialDatePicker.F2(R.attr.windowFullscreen, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(2131166090) : 0;
        this.a = contextThemeWrapper;
        this.e = dimensionPixelSize + dimensionPixelSize2;
        this.b = calendarConstraints;
        this.c = dateSelector;
        this.d = cVar;
        setHasStableIds(true);
    }

    public final int getItemCount() {
        return this.b.getMonthSpan();
    }

    public final long getItemId(int i) {
        Calendar calendarC = b0.c(this.b.getStart().a);
        calendarC.add(2, i);
        return new Month(calendarC).a.getTimeInMillis();
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        CalendarConstraints calendarConstraints = this.b;
        Calendar calendarC = b0.c(calendarConstraints.getStart().a);
        calendarC.add(2, i);
        Month month = new Month(calendarC);
        aVar.a.setText(month.j(((RecyclerView.ViewHolder) aVar).itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.b.findViewById(2131365071);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().a)) {
            r rVar = new r(month, this.c, calendarConstraints);
            materialCalendarGridView.setNumColumns(month.d);
            materialCalendarGridView.setAdapter((ListAdapter) rVar);
        } else {
            materialCalendarGridView.invalidate();
            r rVarA = materialCalendarGridView.a();
            Iterator<Long> it = rVarA.c.iterator();
            while (it.hasNext()) {
                rVarA.d(materialCalendarGridView, it.next().longValue());
            }
            DateSelector<?> dateSelector = rVarA.b;
            if (dateSelector != null) {
                Iterator<Long> it2 = dateSelector.getSelectedDays().iterator();
                while (it2.hasNext()) {
                    rVarA.d(materialCalendarGridView, it2.next().longValue());
                }
                rVarA.c = dateSelector.getSelectedDays();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new s(this, materialCalendarGridView));
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) ag0.i.a(viewGroup, 2131560156, viewGroup, false);
        if (!MaterialDatePicker.F2(R.attr.windowFullscreen, viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.e));
        return new a(linearLayout, true);
    }
}
