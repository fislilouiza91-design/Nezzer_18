package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anetwork.channel.h;
import com.alibaba.fastjson.serializer.b;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DefaultProgressEvent implements h, Parcelable {
    public static final Parcelable.Creator<DefaultProgressEvent> CREATOR = new a();
    private static final String TAG = "anet.DefaultProgressEvent";
    Object context;
    int index;
    byte[] out;
    int size;
    int total;

    public static class a implements Parcelable.Creator<DefaultProgressEvent> {
        @Override // android.os.Parcelable.Creator
        public final DefaultProgressEvent createFromParcel(Parcel parcel) {
            return DefaultProgressEvent.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DefaultProgressEvent[] newArray(int i10) {
            return new DefaultProgressEvent[i10];
        }
    }

    public DefaultProgressEvent() {
    }

    public static DefaultProgressEvent readFromParcel(Parcel parcel) {
        DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent();
        try {
            defaultProgressEvent.index = parcel.readInt();
            defaultProgressEvent.size = parcel.readInt();
            defaultProgressEvent.total = parcel.readInt();
            int i10 = parcel.readInt();
            if (i10 > 0) {
                byte[] bArr = new byte[i10];
                parcel.readByteArray(bArr);
                defaultProgressEvent.out = bArr;
            }
        } catch (Exception unused) {
        }
        return defaultProgressEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anetwork.channel.h
    public byte[] getBytedata() {
        return this.out;
    }

    public Object getContext() {
        return this.context;
    }

    public String getDesc() {
        return CodeInputView.EMPTY_TEXT;
    }

    public int getIndex() {
        return this.index;
    }

    @Override // anetwork.channel.h
    public int getSize() {
        return this.size;
    }

    @Override // anetwork.channel.h
    public int getTotal() {
        return this.total;
    }

    public void setContext(Object obj) {
        this.context = obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultProgressEvent [index=");
        sb2.append(this.index);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", total=");
        return b.c(this.total, "]", sb2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.index);
        parcel.writeInt(this.size);
        parcel.writeInt(this.total);
        byte[] bArr = this.out;
        parcel.writeInt(bArr != null ? bArr.length : 0);
        parcel.writeByteArray(this.out);
    }

    public DefaultProgressEvent(int i10, int i11, int i12, byte[] bArr) {
        this.index = i10;
        this.size = i11;
        this.total = i12;
        this.out = bArr;
    }
}
