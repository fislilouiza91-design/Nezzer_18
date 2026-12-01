package com.taobao.process.interaction.data;

import aa0.z0;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCParameter implements Parcelable {
    public static final Parcelable.Creator<IPCParameter> CREATOR = new Parcelable.Creator<IPCParameter>() { // from class: com.taobao.process.interaction.data.IPCParameter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IPCParameter createFromParcel(Parcel parcel) {
            return new IPCParameter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IPCParameter[] newArray(int i12) {
            return new IPCParameter[i12];
        }
    };
    public static final byte SER_TYPE_PARCELABLE = 2;
    public static final byte SER_TYPE_SERIALIZE = 1;
    private static final String TAG = "IPCParameter";
    public String className;
    public String methodName;
    public String[] paramTypes;
    public List<byte[]> paramValues;
    public Parcelable parcelable;
    public String returnType;
    public byte serType;
    public String startTime;
    public String threadType;

    public IPCParameter() {
        this.threadType = "";
        this.className = "";
        this.methodName = "";
        this.serType = (byte) 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        try {
            this.threadType = parcel.readString();
            this.startTime = parcel.readString();
            this.serType = parcel.readByte();
            this.className = parcel.readString();
            this.methodName = parcel.readString();
            this.returnType = parcel.readString();
            String[] strArrCreateStringArray = parcel.createStringArray();
            this.paramTypes = strArrCreateStringArray;
            if (strArrCreateStringArray != null && strArrCreateStringArray.length != 0) {
                if (this.serType == 2) {
                    this.parcelable = parcel.readParcelable(getClass().getClassLoader());
                    return;
                }
                this.paramValues = new ArrayList(this.paramTypes.length);
                for (int i12 = 0; i12 < this.paramTypes.length; i12++) {
                    this.paramValues.add(parcel.createByteArray());
                }
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IPCParameter{className='");
        sb2.append(this.className);
        sb2.append("', methodName='");
        sb2.append(this.methodName);
        sb2.append("', paramTypes=");
        return z0.b(sb2, Arrays.toString(this.paramTypes), '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        try {
            parcel.writeString(this.threadType);
            parcel.writeString(this.startTime);
            parcel.writeByte(this.serType);
            parcel.writeString(this.className);
            parcel.writeString(this.methodName);
            parcel.writeString(this.returnType);
            String[] strArr = this.paramTypes;
            if (strArr == null || strArr.length == 0) {
                this.paramTypes = new String[0];
            }
            parcel.writeStringArray(this.paramTypes);
            if (this.serType == 2) {
                parcel.writeParcelable(this.parcelable, i12);
                return;
            }
            for (int i13 = 0; i13 < this.paramTypes.length; i13++) {
                parcel.writeByteArray(this.paramValues.get(i13));
            }
        } catch (Exception unused) {
        }
    }

    public IPCParameter(Parcel parcel) {
        this.threadType = "";
        this.className = "";
        this.methodName = "";
        readFromParcel(parcel);
    }
}
