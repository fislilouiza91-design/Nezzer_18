package com.aliexpress.android.globalhouyi.trigger;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FutureEvent implements Serializable, Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<FutureEvent> CREATOR = new a();
    private String param;
    private long popEndTimeStamp;
    private String popPageParamContains;
    private String[] popPageUris;
    private String uri;

    public class a implements Parcelable.Creator<FutureEvent> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final FutureEvent createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-705861373") ? (FutureEvent) iSurgeon.surgeon$dispatch("-705861373", new Object[]{this, parcel}) : new FutureEvent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final FutureEvent[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "105525788") ? (FutureEvent[]) iSurgeon.surgeon$dispatch("105525788", new Object[]{this, Integer.valueOf(i12)}) : new FutureEvent[i12];
        }
    }

    public FutureEvent(String str, String str2, String[] strArr, String str3, long j12) {
        this.uri = str;
        this.param = str2;
        this.popPageUris = strArr;
        this.popPageParamContains = str3;
        this.popEndTimeStamp = j12;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054462510")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1054462510", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286225477")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1286225477", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof FutureEvent) {
            FutureEvent futureEvent = (FutureEvent) obj;
            if (!TextUtils.isEmpty(this.uri) && !TextUtils.isEmpty(this.param)) {
                return this.uri.equals(futureEvent.uri) && this.param.equals(futureEvent.param);
            }
        }
        return super.equals(obj);
    }

    public String getParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264267891") ? (String) iSurgeon.surgeon$dispatch("264267891", new Object[]{this}) : this.param;
    }

    public long getPopEndTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1308164510") ? ((Long) iSurgeon.surgeon$dispatch("-1308164510", new Object[]{this})).longValue() : this.popEndTimeStamp;
    }

    public String getPopPageParamContains() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1645441276") ? (String) iSurgeon.surgeon$dispatch("1645441276", new Object[]{this}) : this.popPageParamContains;
    }

    public String[] getPopPageUris() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1898854978") ? (String[]) iSurgeon.surgeon$dispatch("1898854978", new Object[]{this}) : this.popPageUris;
    }

    public String getUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1735337326") ? (String) iSurgeon.surgeon$dispatch("-1735337326", new Object[]{this}) : this.uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644795079")) {
            iSurgeon.surgeon$dispatch("-644795079", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.uri);
        parcel.writeString(this.param);
        parcel.writeStringArray(this.popPageUris);
        parcel.writeString(this.popPageParamContains);
        parcel.writeLong(this.popEndTimeStamp);
    }

    public FutureEvent(Parcel parcel) {
        this.uri = parcel.readString();
        this.param = parcel.readString();
        this.popPageUris = parcel.createStringArray();
        this.popPageParamContains = parcel.readString();
        this.popEndTimeStamp = parcel.readLong();
    }
}
