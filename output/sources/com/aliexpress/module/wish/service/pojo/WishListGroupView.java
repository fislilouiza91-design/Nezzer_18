package com.aliexpress.module.wish.service.pojo;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WishListGroupView implements Parcelable {
    public static final Parcelable.Creator<WishListGroupView> CREATOR = new Parcelable.Creator<WishListGroupView>() { // from class: com.aliexpress.module.wish.service.pojo.WishListGroupView.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WishListGroupView createFromParcel(Parcel parcel) {
            return new WishListGroupView(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WishListGroupView[] newArray(int i12) {
            return new WishListGroupView[i12];
        }
    };
    public static final String TYPE_PRIVATE = "N";
    public static final String TYPE_PUBLIC = "Y";
    public long id;
    public String name;
    public String type;

    public WishListGroupView() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.type);
    }

    public WishListGroupView(Parcel parcel) {
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.type = parcel.readString();
    }
}
