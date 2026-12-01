package com.huawei.hms.support.account.result;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AccountIcon implements Parcelable {
    public static final Parcelable.Creator<AccountIcon> CREATOR = new Parcelable.Creator<AccountIcon>() { // from class: com.huawei.hms.support.account.result.AccountIcon.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountIcon createFromParcel(Parcel parcel) {
            return new AccountIcon(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountIcon[] newArray(int i12) {
            return new AccountIcon[i12];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f47579b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.f47578a;
    }

    public Bitmap getIcon() {
        return this.f47579b;
    }

    public void setDescription(String str) {
        this.f47578a = str;
    }

    public void setIcon(Bitmap bitmap) {
        this.f47579b = bitmap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.f47578a);
        parcel.writeParcelable(this.f47579b, i12);
    }

    public AccountIcon() {
    }

    private AccountIcon(Parcel parcel) {
        this.f47578a = parcel.readString();
        this.f47579b = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
    }

    public AccountIcon(String str, Bitmap bitmap) {
        this.f47578a = str;
        this.f47579b = bitmap;
    }
}
