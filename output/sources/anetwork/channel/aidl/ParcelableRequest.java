package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.request.BodyEntry;
import anet.channel.util.ALog;
import anetwork.channel.j;
import anetwork.channel.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ParcelableRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableRequest> CREATOR = new a();
    private static final String TAG = "anet.ParcelableRequest";
    public boolean allowRedirect;
    public String bizId;
    public BodyEntry bodyEntry;
    public String charset;
    public int connectTimeout;
    public Map<String, String> extProperties;
    public Map<String, String> headers;
    public String method;
    public Map<String, String> params;
    public int readTimeout;
    public k request;
    public int retryTime;
    public String seqNo;
    public String url;

    public static class a implements Parcelable.Creator<ParcelableRequest> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableRequest createFromParcel(Parcel parcel) {
            return ParcelableRequest.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableRequest[] newArray(int i12) {
            return new ParcelableRequest[i12];
        }
    }

    public ParcelableRequest(k kVar) {
        this.headers = null;
        this.params = null;
        this.request = kVar;
        if (kVar != null) {
            this.url = kVar.j();
            this.retryTime = kVar.f();
            this.charset = kVar.m();
            this.allowRedirect = kVar.e();
            this.method = kVar.getMethod();
            List<anetwork.channel.a> headers = kVar.getHeaders();
            if (headers != null) {
                this.headers = new HashMap();
                for (anetwork.channel.a aVar : headers) {
                    this.headers.put(aVar.getName(), aVar.getValue());
                }
            }
            List<j> params = kVar.getParams();
            if (params != null) {
                this.params = new HashMap();
                for (j jVar : params) {
                    this.params.put(jVar.getKey(), jVar.getValue());
                }
            }
            this.bodyEntry = kVar.n();
            this.connectTimeout = kVar.a();
            this.readTimeout = kVar.getReadTimeout();
            this.bizId = kVar.getBizId();
            this.seqNo = kVar.o();
            this.extProperties = kVar.l();
        }
    }

    public static ParcelableRequest readFromParcel(Parcel parcel) {
        ParcelableRequest parcelableRequest = new ParcelableRequest();
        try {
            parcelableRequest.retryTime = parcel.readInt();
            parcelableRequest.url = parcel.readString();
            parcelableRequest.charset = parcel.readString();
            boolean z12 = true;
            if (parcel.readInt() != 1) {
                z12 = false;
            }
            parcelableRequest.allowRedirect = z12;
            parcelableRequest.method = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.headers = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            if (parcel.readInt() != 0) {
                parcelableRequest.params = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            parcelableRequest.bodyEntry = (BodyEntry) parcel.readParcelable(ParcelableRequest.class.getClassLoader());
            parcelableRequest.connectTimeout = parcel.readInt();
            parcelableRequest.readTimeout = parcel.readInt();
            parcelableRequest.bizId = parcel.readString();
            parcelableRequest.seqNo = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.extProperties = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
                return parcelableRequest;
            }
        } catch (Throwable th2) {
            ALog.g(TAG, "[readFromParcel]", null, th2, new Object[0]);
        }
        return parcelableRequest;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getExtProperty(String str) {
        Map<String, String> map = this.extProperties;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        k kVar = this.request;
        if (kVar == null) {
            return;
        }
        try {
            parcel.writeInt(kVar.f());
            parcel.writeString(this.url);
            parcel.writeString(this.request.m());
            parcel.writeInt(this.request.e() ? 1 : 0);
            parcel.writeString(this.request.getMethod());
            parcel.writeInt(this.headers == null ? 0 : 1);
            Map<String, String> map = this.headers;
            if (map != null) {
                parcel.writeMap(map);
            }
            parcel.writeInt(this.params == null ? 0 : 1);
            Map<String, String> map2 = this.params;
            if (map2 != null) {
                parcel.writeMap(map2);
            }
            parcel.writeParcelable(this.bodyEntry, 0);
            parcel.writeInt(this.request.a());
            parcel.writeInt(this.request.getReadTimeout());
            parcel.writeString(this.request.getBizId());
            parcel.writeString(this.request.o());
            HashMap mapL = this.request.l();
            parcel.writeInt(mapL == null ? 0 : 1);
            if (mapL != null) {
                parcel.writeMap(mapL);
            }
        } catch (Throwable th2) {
            ALog.g(TAG, "[writeToParcel]", null, th2, new Object[0]);
        }
    }

    public ParcelableRequest() {
        this.headers = null;
        this.params = null;
    }
}
