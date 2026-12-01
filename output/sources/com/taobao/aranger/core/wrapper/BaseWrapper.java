package com.taobao.aranger.core.wrapper;

import android.os.Parcel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BaseWrapper {
    private String mName;

    public String getName() {
        return this.mName;
    }

    public void readFromParcel(Parcel parcel) {
        this.mName = parcel.readString();
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.mName);
    }
}
