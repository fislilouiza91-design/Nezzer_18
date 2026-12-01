package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46121d;

    public static class a implements Parcelable.Creator<TimeModel> {
        @Override // android.os.Parcelable.Creator
        public final TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final TimeModel[] newArray(int i12) {
            return new TimeModel[i12];
        }
    }

    public TimeModel() {
        this(0, 0, 10, 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f46119b == timeModel.f46119b && this.f46120c == timeModel.f46120c && this.f46118a == timeModel.f46118a && this.f46121d == timeModel.f46121d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f46118a), Integer.valueOf(this.f46119b), Integer.valueOf(this.f46120c), Integer.valueOf(this.f46121d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.f46119b);
        parcel.writeInt(this.f46120c);
        parcel.writeInt(this.f46121d);
        parcel.writeInt(this.f46118a);
    }

    public TimeModel(int i12, int i13, int i14, int i15) {
        this.f46119b = i12;
        this.f46120c = i13;
        this.f46121d = i14;
        this.f46118a = i15;
    }
}
