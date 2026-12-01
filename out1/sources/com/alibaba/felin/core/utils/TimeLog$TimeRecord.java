package com.alibaba.felin.core.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TimeLog$TimeRecord implements Parcelable {
    public static final Parcelable.Creator<TimeLog$TimeRecord> CREATOR = new a();
    String msg;
    final long time;

    public static class a implements Parcelable.Creator<TimeLog$TimeRecord> {
        @Override // android.os.Parcelable.Creator
        public final TimeLog$TimeRecord createFromParcel(Parcel parcel) {
            return new TimeLog$TimeRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final TimeLog$TimeRecord[] newArray(int i10) {
            return new TimeLog$TimeRecord[i10];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return this.msg;
    }

    public TimeLog$TimeRecord setMessage(String str) {
        this.msg = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.time);
        parcel.writeString(this.msg);
    }

    public TimeLog$TimeRecord(long j10, String str) {
        this.time = j10;
        this.msg = str;
    }

    private TimeLog$TimeRecord(Parcel parcel) {
        this.time = parcel.readLong();
        this.msg = parcel.readString();
    }
}
