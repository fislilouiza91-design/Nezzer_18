package com.aliexpress.turtle.base.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TraceTime {

    public static class TimeRecord implements Parcelable {
        public static final Parcelable.Creator<TimeRecord> CREATOR = new a();
        String msg;
        long start;
        long time;

        public static class a implements Parcelable.Creator<TimeRecord> {
            @Override // android.os.Parcelable.Creator
            public final TimeRecord createFromParcel(Parcel parcel) {
                return new TimeRecord(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final TimeRecord[] newArray(int i12) {
                return new TimeRecord[i12];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public long getEnd() {
            return this.start + this.time;
        }

        public String getMessage() {
            return this.msg;
        }

        public long getStart() {
            return this.start;
        }

        public long getTime() {
            return this.time;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            parcel.writeLong(this.start);
            parcel.writeLong(this.time);
            parcel.writeString(this.msg);
        }

        public TimeRecord(long j12, String str) {
            this.start = j12;
            this.msg = str;
        }

        private TimeRecord(Parcel parcel) {
            this.start = parcel.readLong();
            this.time = parcel.readLong();
            this.msg = parcel.readString();
        }
    }

    public static TimeRecord a(String str) {
        return new TimeRecord(SystemClock.uptimeMillis(), str);
    }

    public static void b(TimeRecord timeRecord) {
        if (timeRecord != null) {
            timeRecord.time = SystemClock.uptimeMillis() - timeRecord.start;
        }
    }
}
