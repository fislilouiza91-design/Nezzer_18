package com.huawei.hms.support.api.entity.hwid;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LabelInfo implements Parcelable {
    public static final Parcelable.Creator<LabelInfo> CREATOR = new Parcelable.Creator<LabelInfo>() { // from class: com.huawei.hms.support.api.entity.hwid.LabelInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LabelInfo createFromParcel(Parcel parcel) {
            return new LabelInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LabelInfo[] newArray(int i12) {
            return new LabelInfo[i12];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47617b;

    public LabelInfo() {
        this.f47616a = -1;
        this.f47617b = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getLabelName() {
        return this.f47617b;
    }

    public int getLabelType() {
        return this.f47616a;
    }

    public boolean isEquals(LabelInfo labelInfo) {
        return labelInfo != null && getLabelType() == labelInfo.getLabelType() && getLabelName().equals(labelInfo.getLabelName());
    }

    public void setLabelName(String str) {
        this.f47617b = str;
    }

    public void setLabelType(int i12) {
        this.f47616a = i12;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.f47616a);
        parcel.writeString(this.f47617b);
    }

    public LabelInfo(Parcel parcel) {
        this.f47616a = parcel.readInt();
        this.f47617b = parcel.readString();
    }
}
