package com.aliexpress.common.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TimeTracer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class TimeRecord implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<TimeRecord> CREATOR = new a();
        String msg;
        long start;
        long time;

        public class a implements Parcelable.Creator<TimeRecord> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final TimeRecord createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1478373888") ? (TimeRecord) iSurgeon.surgeon$dispatch("-1478373888", new Object[]{this, parcel}) : new TimeRecord(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final TimeRecord[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1538374457") ? (TimeRecord[]) iSurgeon.surgeon$dispatch("1538374457", new Object[]{this, Integer.valueOf(i)}) : new TimeRecord[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "532758050")) {
                return ((Integer) iSurgeon.surgeon$dispatch("532758050", new Object[]{this})).intValue();
            }
            return 0;
        }

        public long getEnd() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "91551299") ? ((Long) iSurgeon.surgeon$dispatch("91551299", new Object[]{this})).longValue() : this.start + this.time;
        }

        public String getMessage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1833553443") ? (String) iSurgeon.surgeon$dispatch("-1833553443", new Object[]{this}) : this.msg;
        }

        public long getStart() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1725704220") ? ((Long) iSurgeon.surgeon$dispatch("1725704220", new Object[]{this})).longValue() : this.start;
        }

        public long getTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1162242425") ? ((Long) iSurgeon.surgeon$dispatch("-1162242425", new Object[]{this})).longValue() : this.time;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1341206807")) {
                iSurgeon.surgeon$dispatch("-1341206807", new Object[]{this, parcel, Integer.valueOf(i)});
                return;
            }
            parcel.writeLong(this.start);
            parcel.writeLong(this.time);
            parcel.writeString(this.msg);
        }

        public TimeRecord(long j, String str) {
            this.start = j;
            this.msg = str;
        }

        private TimeRecord(Parcel parcel) {
            this.start = parcel.readLong();
            this.time = parcel.readLong();
            this.msg = parcel.readString();
        }
    }

    public static TimeRecord a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562724555")) {
            return (TimeRecord) iSurgeon.surgeon$dispatch("-1562724555", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return new TimeRecord(InstrumentAPI.support(iSurgeon2, "1808990326") ? ((Long) iSurgeon2.surgeon$dispatch("1808990326", new Object[0])).longValue() : SystemClock.uptimeMillis(), str);
    }

    public static void b(TimeRecord timeRecord) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844491505")) {
            iSurgeon.surgeon$dispatch("-1844491505", new Object[]{timeRecord});
            return;
        }
        if (timeRecord != null) {
            long j = timeRecord.start;
            ISurgeon iSurgeon2 = $surgeonFlag;
            long jLongValue = InstrumentAPI.support(iSurgeon2, "1808990326") ? ((Long) iSurgeon2.surgeon$dispatch("1808990326", new Object[0])).longValue() : SystemClock.uptimeMillis();
            long j2 = jLongValue - j;
            timeRecord.time = j2;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "692463027")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("692463027", new Object[0])).booleanValue();
            } else if (y51.c.b().a() == null || !av0.b.a()) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                StringBuilder sb = new StringBuilder();
                sb.append(timeRecord.msg);
                sb.append("(start:");
                sb.append(j);
                sb.append(" end:");
                sb.append(jLongValue);
                sb.append(" cost:");
                com.aliexpress.service.utils.l.e("Route.TimeTracer", a50.a.d(sb, j2, ")"), new Object[0]);
            }
        }
    }
}
