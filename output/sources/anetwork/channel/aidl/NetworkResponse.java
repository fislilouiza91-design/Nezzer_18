package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.util.ALog;
import anetwork.channel.l;
import anetwork.channel.statist.StatisticData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;
import u3.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NetworkResponse implements l, Parcelable {
    public static final Parcelable.Creator<NetworkResponse> CREATOR = new a();
    private static final String TAG = "anet.NetworkResponse";
    byte[] bytedata;
    private Map<String, List<String>> connHeadFields;
    private String desc;
    private Throwable error;
    int netErrorCode;
    private StatisticData statisticData;
    int statusCode;

    public static class a implements Parcelable.Creator<NetworkResponse> {
        @Override // android.os.Parcelable.Creator
        public final NetworkResponse createFromParcel(Parcel parcel) {
            return NetworkResponse.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final NetworkResponse[] newArray(int i12) {
            return new NetworkResponse[i12];
        }
    }

    public NetworkResponse() {
    }

    public static NetworkResponse readFromParcel(Parcel parcel) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            networkResponse.statusCode = parcel.readInt();
            networkResponse.desc = parcel.readString();
            int i12 = parcel.readInt();
            if (i12 > 0) {
                byte[] bArr = new byte[i12];
                networkResponse.bytedata = bArr;
                parcel.readByteArray(bArr);
            }
            networkResponse.connHeadFields = parcel.readHashMap(NetworkResponse.class.getClassLoader());
            try {
                networkResponse.statisticData = (StatisticData) parcel.readSerializable();
            } catch (Throwable unused) {
                ALog.f(TAG, "[readFromParcel] source.readSerializable() error", null, new Object[0]);
            }
            networkResponse.netErrorCode = parcel.readInt();
        } catch (Exception e12) {
            ALog.g(TAG, "[readFromParcel]", null, e12, new Object[0]);
        }
        return networkResponse;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anetwork.channel.l
    public byte[] getBytedata() {
        return this.bytedata;
    }

    @Override // anetwork.channel.l
    public Map<String, List<String>> getConnHeadFields() {
        return this.connHeadFields;
    }

    @Override // anetwork.channel.l
    public String getDesc() {
        return this.desc;
    }

    @Override // anetwork.channel.l
    public Throwable getError() {
        return this.error;
    }

    @Override // anetwork.channel.l
    public int getNetErrorCode() {
        return this.netErrorCode;
    }

    @Override // anetwork.channel.l
    public StatisticData getStatisticData() {
        return this.statisticData;
    }

    @Override // anetwork.channel.l
    public int getStatusCode() {
        return this.statusCode;
    }

    public void setBytedata(byte[] bArr) {
        this.bytedata = bArr;
    }

    public void setConnHeadFields(Map<String, List<String>> map) {
        this.connHeadFields = map;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setError(Throwable th2) {
        this.error = th2;
    }

    public void setNetErrorCode(int i12) {
        this.netErrorCode = i12;
    }

    public void setStatisticData(StatisticData statisticData) {
        this.statisticData = statisticData;
    }

    public void setStatusCode(int i12) {
        this.statusCode = i12;
        this.desc = g.a(i12);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkResponse [statusCode=");
        sb2.append(this.statusCode);
        sb2.append(", netErrorCode=");
        sb2.append(this.netErrorCode);
        sb2.append(", desc=");
        sb2.append(this.desc);
        sb2.append(", connHeadFields=");
        sb2.append(this.connHeadFields);
        sb2.append(", bytedata=");
        byte[] bArr = this.bytedata;
        sb2.append(bArr != null ? new String(bArr) : "");
        sb2.append(", error=");
        sb2.append(this.error);
        sb2.append(", statisticData=");
        sb2.append(this.statisticData);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.desc);
        byte[] bArr = this.bytedata;
        int length = bArr != null ? bArr.length : 0;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(this.bytedata);
        }
        parcel.writeMap(this.connHeadFields);
        StatisticData statisticData = this.statisticData;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
        parcel.writeInt(this.netErrorCode);
    }

    public NetworkResponse(int i12) {
        this.statusCode = i12;
        this.netErrorCode = i12;
        this.desc = g.a(i12);
        ALog.e(TAG, "NetworkResponse", null, HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(this.statusCode));
    }
}
