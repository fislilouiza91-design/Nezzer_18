package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r extends BaseAdapter {
    public static final int f = b0.h(null).getMaximum(4);
    public final Month a;
    public final DateSelector<?> b;
    public Collection<Long> c;
    public b d;
    public final CalendarConstraints e;

    public r(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.c = dateSelector.getSelectedDays();
    }

    @Override // android.widget.Adapter
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        Month month = this.a;
        if (i < month.h() || i > b()) {
            return null;
        }
        return Long.valueOf(month.i((i - month.h()) + 1));
    }

    public final int b() {
        Month month = this.a;
        return (month.h() + month.e) - 1;
    }

    public final void c(long j, @Nullable TextView textView) {
        a aVar;
        if (textView == null) {
            return;
        }
        if (this.e.getDateValidator().isValid(j)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.b.getSelectedDays().iterator();
            while (it.hasNext()) {
                if (b0.a(j) == b0.a(it.next().longValue())) {
                    aVar = this.d.b;
                }
            }
            aVar = b0.g().getTimeInMillis() == j ? this.d.c : this.d.a;
        } else {
            textView.setEnabled(false);
            aVar = this.d.g;
        }
        aVar.b(textView);
    }

    public final void d(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month monthD = Month.d(j);
        Month month = this.a;
        if (monthD.equals(month)) {
            Calendar calendarC = b0.c(month.a);
            calendarC.setTimeInMillis(j);
            c(j, (TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a.h() + (calendarC.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()));
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Month month = this.a;
        return month.e + month.h();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.a.d;
    }

    @Override // android.widget.Adapter
    @NonNull
    public final View getView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
        CharSequence charSequence;
        CharSequence charSequence2;
        Context context = viewGroup.getContext();
        if (this.d == null) {
            this.d = new b(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) ag0.i.a(viewGroup, 2131560151, viewGroup, false);
        }
        Month month = this.a;
        int iH = i - month.h();
        if (iH < 0 || iH >= month.e) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i2 = iH + 1;
            textView.setTag(month);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
            long jI = month.i(i2);
            if (month.c == new Month(b0.g()).c) {
                Locale locale = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                    instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                    charSequence2 = instanceForSkeleton.format(new Date(jI));
                } else {
                    charSequence2 = b0.d(0, locale).format(new Date(jI));
                }
                textView.setContentDescription(charSequence2);
            } else {
                Locale locale2 = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                    instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                    charSequence = instanceForSkeleton2.format(new Date(jI));
                } else {
                    charSequence = b0.d(0, locale2).format(new Date(jI));
                }
                textView.setContentDescription(charSequence);
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        c(item.longValue(), textView);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
