package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Calendar f45177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f45182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f45183g;

    public static class a implements Parcelable.Creator<Month> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final Month createFromParcel(@NonNull Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final Month[] newArray(int i12) {
            return new Month[i12];
        }
    }

    public Month(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = b0.c(calendar);
        this.f45177a = calendarC;
        this.f45178b = calendarC.get(2);
        this.f45179c = calendarC.get(1);
        this.f45180d = calendarC.getMaximum(7);
        this.f45181e = calendarC.getActualMaximum(5);
        this.f45182f = calendarC.getTimeInMillis();
    }

    @NonNull
    public static Month b(int i12, int i13) {
        Calendar calendarH = b0.h(null);
        calendarH.set(1, i12);
        calendarH.set(2, i13);
        return new Month(calendarH);
    }

    @NonNull
    public static Month d(long j12) {
        Calendar calendarH = b0.h(null);
        calendarH.setTimeInMillis(j12);
        return new Month(calendarH);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NonNull Month month) {
        return this.f45177a.compareTo(month.f45177a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f45178b == month.f45178b && this.f45179c == month.f45179c;
    }

    public final int h() {
        Calendar calendar = this.f45177a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f45180d : firstDayOfWeek;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f45178b), Integer.valueOf(this.f45179c)});
    }

    public final long i(int i12) {
        Calendar calendarC = b0.c(this.f45177a);
        calendarC.set(5, i12);
        return calendarC.getTimeInMillis();
    }

    @NonNull
    public final String j(Context context) {
        if (this.f45183g == null) {
            long timeInMillis = this.f45177a.getTimeInMillis();
            this.f45183g = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.f45183g;
    }

    public final int k(@NonNull Month month) {
        if (!(this.f45177a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f45178b - this.f45178b) + ((month.f45179c - this.f45179c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i12) {
        parcel.writeInt(this.f45179c);
        parcel.writeInt(this.f45178b);
    }
}
