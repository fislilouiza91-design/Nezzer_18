package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.statist.RequestStatistic;
import anetwork.channel.g;
import anetwork.channel.statist.StatisticData;
import l3.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DefaultFinishEvent implements g, Parcelable {
    public static final Parcelable.Creator<DefaultFinishEvent> CREATOR = new a();
    int code;
    Object context;
    String desc;
    int netErrorCode;
    public final c request;
    public final RequestStatistic rs;
    StatisticData statisticData;

    public static class a implements Parcelable.Creator<DefaultFinishEvent> {
        @Override // android.os.Parcelable.Creator
        public final DefaultFinishEvent createFromParcel(Parcel parcel) {
            return DefaultFinishEvent.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DefaultFinishEvent[] newArray(int i10) {
            return new DefaultFinishEvent[i10];
        }
    }

    public DefaultFinishEvent(int i10) {
        this(i10, null, null, null);
    }

    public static DefaultFinishEvent readFromParcel(Parcel parcel) {
        DefaultFinishEvent defaultFinishEvent = new DefaultFinishEvent(0);
        try {
            defaultFinishEvent.code = parcel.readInt();
            defaultFinishEvent.desc = parcel.readString();
            defaultFinishEvent.statisticData = (StatisticData) parcel.readSerializable();
        } catch (Throwable unused) {
        }
        return defaultFinishEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object getContext() {
        return this.context;
    }

    @Override // anetwork.channel.g
    public String getDesc() {
        return this.desc;
    }

    @Override // anetwork.channel.g
    public int getHttpCode() {
        return this.code;
    }

    @Override // anetwork.channel.g
    public int getNetErrorCode() {
        return this.netErrorCode;
    }

    @Override // anetwork.channel.g
    public StatisticData getStatisticData() {
        return this.statisticData;
    }

    public void setContext(Object obj) {
        this.context = obj;
    }

    public String toString() {
        return "DefaultFinishEvent [code=" + this.code + ", netErrorCode=" + this.netErrorCode + ", desc=" + this.desc + ", context=" + this.context + ", statisticData=" + this.statisticData + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.code);
        parcel.writeString(this.desc);
        StatisticData statisticData = this.statisticData;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }

    public DefaultFinishEvent(int i10, String str, RequestStatistic requestStatistic) {
        this(i10, str, null, requestStatistic);
    }

    public DefaultFinishEvent(int i10, String str, c cVar) {
        this(i10, str, cVar, cVar != null ? cVar.f14529r : null);
    }

    private DefaultFinishEvent(int i10, String str, c cVar, RequestStatistic requestStatistic) {
        this.statisticData = new StatisticData();
        this.code = i10;
        this.netErrorCode = i10;
        this.desc = str == null ? u3.g.a(i10) : str;
        this.request = cVar;
        this.rs = requestStatistic;
        if (requestStatistic == null || requestStatistic.netErrorCode == 0) {
            return;
        }
        this.netErrorCode = requestStatistic.netErrorCode;
    }
}
