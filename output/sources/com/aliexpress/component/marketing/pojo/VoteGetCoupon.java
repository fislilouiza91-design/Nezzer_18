package com.aliexpress.component.marketing.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VoteGetCoupon implements Parcelable {
    public static final Parcelable.Creator<VoteGetCoupon> CREATOR = new Parcelable.Creator<VoteGetCoupon>() { // from class: com.aliexpress.component.marketing.pojo.VoteGetCoupon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoteGetCoupon createFromParcel(Parcel parcel) {
            return new VoteGetCoupon(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoteGetCoupon[] newArray(int i12) {
            return new VoteGetCoupon[i12];
        }
    };
    public String couponDenomination;
    public String couponTitle;
    public String couponValidity;
    public String description;
    public Date endDate;
    public String errorCode;
    public String errorMessage;
    public String imageUrl;
    public String leftButtonAction;
    public String leftButtonCopy;
    public boolean result;
    public String rightButtonCopy;
    public String shareActionUrl;
    public String shareButtonCopy;
    public String shareContent;
    public String shareTitle;
    public String shoppingCouponId;
    public String shoppingCouponPromotionId;
    public Date startDate;
    public String subTitle;
    public String title;

    public VoteGetCoupon() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void mock() {
        this.couponTitle = "couponTitle";
        this.title = "title";
        this.shareButtonCopy = "shareButtonCopy";
        this.rightButtonCopy = DataflowMonitorModel.METHOD_NAME_CLOSE;
        this.subTitle = "subTitle";
        this.description = "description";
        this.result = true;
        this.couponValidity = "couponValidity";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeString(this.couponDenomination);
        parcel.writeString(this.couponTitle);
        parcel.writeString(this.couponValidity);
        parcel.writeString(this.description);
        parcel.writeString(this.imageUrl);
        parcel.writeByte(this.result ? (byte) 1 : (byte) 0);
        parcel.writeString(this.rightButtonCopy);
        parcel.writeString(this.leftButtonCopy);
        parcel.writeString(this.leftButtonAction);
        parcel.writeString(this.shareButtonCopy);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.title);
        parcel.writeSerializable(this.startDate);
        parcel.writeSerializable(this.endDate);
        parcel.writeString(this.shareTitle);
        parcel.writeString(this.shareContent);
        parcel.writeString(this.shareActionUrl);
        parcel.writeString(this.shoppingCouponId);
        parcel.writeString(this.shoppingCouponPromotionId);
        parcel.writeString(this.errorCode);
        parcel.writeString(this.errorMessage);
    }

    public VoteGetCoupon(Parcel parcel) {
        this.couponDenomination = parcel.readString();
        this.couponTitle = parcel.readString();
        this.couponValidity = parcel.readString();
        this.description = parcel.readString();
        this.imageUrl = parcel.readString();
        this.result = parcel.readByte() != 0;
        this.rightButtonCopy = parcel.readString();
        this.leftButtonCopy = parcel.readString();
        this.leftButtonAction = parcel.readString();
        this.shareButtonCopy = parcel.readString();
        this.subTitle = parcel.readString();
        this.title = parcel.readString();
        this.startDate = (Date) parcel.readSerializable();
        this.endDate = (Date) parcel.readSerializable();
        this.shareTitle = parcel.readString();
        this.shareContent = parcel.readString();
        this.shareActionUrl = parcel.readString();
        this.shoppingCouponId = parcel.readString();
        this.shoppingCouponPromotionId = parcel.readString();
        this.errorCode = parcel.readString();
        this.errorMessage = parcel.readString();
    }
}
