package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.module.feedback.service.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f45221d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Calendar f45222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45224c;

    static {
        f45221d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public g() {
        Calendar calendarH = b0.h(null);
        this.f45222a = calendarH;
        this.f45223b = calendarH.getMaximum(7);
        this.f45224c = calendarH.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f45223b;
    }

    @Override // android.widget.Adapter
    @Nullable
    public final Object getItem(int i12) {
        int i13 = this.f45223b;
        if (i12 >= i13) {
            return null;
        }
        int i14 = i12 + this.f45224c;
        if (i14 > i13) {
            i14 -= i13;
        }
        return Integer.valueOf(i14);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i12) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @Nullable
    @SuppressLint({"WrongConstant"})
    public final View getView(int i12, @Nullable View view, @NonNull ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) ag0.i.a(viewGroup, 2131560152, viewGroup, false);
        }
        int i13 = i12 + this.f45224c;
        int i14 = this.f45223b;
        if (i13 > i14) {
            i13 -= i14;
        }
        Calendar calendar = this.f45222a;
        calendar.set(7, i13);
        textView.setText(calendar.getDisplayName(7, f45221d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
