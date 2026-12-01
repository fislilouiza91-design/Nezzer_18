package com.aidc.immortal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
class DaemonParams implements Parcelable {
    public static final Parcelable.Creator<DaemonParams> CREATOR = new a();
    public int apiLevel;
    public Uri contentUri;
    public String[] fileList;
    public String processName;
    public String tmpDirPath;

    public static class a implements Parcelable.Creator<DaemonParams> {
        @Override // android.os.Parcelable.Creator
        public final DaemonParams createFromParcel(Parcel parcel) {
            return new DaemonParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DaemonParams[] newArray(int i12) {
            return new DaemonParams[i12];
        }
    }

    public DaemonParams() {
    }

    public static DaemonParams parse(String str) {
        Parcel parcelObtain = Parcel.obtain();
        byte[] bArrDecode = Base64.decode(str, 2);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
        DaemonParams daemonParamsCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return daemonParamsCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        Parcel parcelObtain = Parcel.obtain();
        writeToParcel(parcelObtain, 0);
        String strEncodeToString = Base64.encodeToString(parcelObtain.marshall(), 2);
        parcelObtain.recycle();
        return strEncodeToString;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeStringArray(this.fileList);
        parcel.writeString(this.processName);
        parcel.writeString(this.tmpDirPath);
        parcel.writeParcelable(this.contentUri, i12);
        parcel.writeInt(this.apiLevel);
    }

    public DaemonParams(Parcel parcel) {
        this.fileList = parcel.createStringArray();
        this.processName = parcel.readString();
        this.tmpDirPath = parcel.readString();
        this.contentUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.apiLevel = parcel.readInt();
    }
}
