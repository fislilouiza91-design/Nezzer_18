package com.aliexpress.module.cointask.service.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CoinTaskBean implements Parcelable {
    public static final Parcelable.Creator<CoinTaskBean> CREATOR = new Parcelable.Creator<CoinTaskBean>() { // from class: com.aliexpress.module.cointask.service.pojo.CoinTaskBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinTaskBean createFromParcel(Parcel parcel) {
            return new CoinTaskBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinTaskBean[] newArray(int i12) {
            return new CoinTaskBean[i12];
        }
    };
    public boolean acquireCoinSuccess;
    public long acquiredCoinNum;
    public String actionButton;
    public String actionButtonUrl;
    public BadgeResultItem badgeItem;
    public String closeButton;
    public String contentCopy;
    public String contentUrl;
    public String errorCode;
    public String info;
    public ArrayList<FloorInfo> items;
    public String message;
    public int remainCoinChanceCount;
    public String taskType;
    public String title;

    public static class BadgeInfo implements Parcelable {
        public static final Parcelable.Creator<BadgeInfo> CREATOR = new Parcelable.Creator<BadgeInfo>() { // from class: com.aliexpress.module.cointask.service.pojo.CoinTaskBean.BadgeInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BadgeInfo createFromParcel(Parcel parcel) {
                return new BadgeInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BadgeInfo[] newArray(int i12) {
                return new BadgeInfo[i12];
            }
        };
        public String image;

        public BadgeInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            parcel.writeString(this.image);
        }

        public BadgeInfo(Parcel parcel) {
            this.image = parcel.readString();
        }
    }

    public static class BadgeResultItem implements Parcelable {
        public static final Parcelable.Creator<BadgeResultItem> CREATOR = new Parcelable.Creator<BadgeResultItem>() { // from class: com.aliexpress.module.cointask.service.pojo.CoinTaskBean.BadgeResultItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BadgeResultItem createFromParcel(Parcel parcel) {
                return new BadgeResultItem(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BadgeResultItem[] newArray(int i12) {
                return new BadgeResultItem[i12];
            }
        };
        public ArrayList<BadgeInfo> badgeInfos;
        public int currentIndex;
        public String taskDesc;

        public BadgeResultItem() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            parcel.writeString(this.taskDesc);
            parcel.writeInt(this.currentIndex);
            parcel.writeList(this.badgeInfos);
        }

        public BadgeResultItem(Parcel parcel) {
            this.taskDesc = parcel.readString();
            this.currentIndex = parcel.readInt();
            this.badgeInfos = parcel.readArrayList(BadgeInfo.class.getClassLoader());
        }
    }

    public static class CouponInfo implements Parcelable {
        public static final Parcelable.Creator<CouponInfo> CREATOR = new Parcelable.Creator<CouponInfo>() { // from class: com.aliexpress.module.cointask.service.pojo.CoinTaskBean.CouponInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CouponInfo createFromParcel(Parcel parcel) {
                return new CouponInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CouponInfo[] newArray(int i12) {
                return new CouponInfo[i12];
            }
        };
        public static final String PLATFORM_COUPON = "PLATFORM_COUPON";
        public static final String SELLER_COUPON = "SELLER_COUPON";
        public static final String SHOPPING_COUPON = "SHOPPING_COUPON";
        public String couponTitle;
        public String info;
        public String title;
        public String type;

        public CouponInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            parcel.writeString(this.type);
            parcel.writeString(this.info);
            parcel.writeString(this.title);
            parcel.writeString(this.couponTitle);
        }

        public CouponInfo(Parcel parcel) {
            this.type = parcel.readString();
            this.info = parcel.readString();
            this.title = parcel.readString();
            this.couponTitle = parcel.readString();
        }
    }

    public static class FloorInfo implements Parcelable {
        public static final Parcelable.Creator<FloorInfo> CREATOR = new Parcelable.Creator<FloorInfo>() { // from class: com.aliexpress.module.cointask.service.pojo.CoinTaskBean.FloorInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FloorInfo createFromParcel(Parcel parcel) {
                return new FloorInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FloorInfo[] newArray(int i12) {
                return new FloorInfo[i12];
            }
        };
        public long acquiredCoinNum;
        public ArrayList<CouponInfo> couponInfos;
        public String taskDesc;

        public FloorInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            parcel.writeLong(this.acquiredCoinNum);
            parcel.writeList(this.couponInfos);
            parcel.writeString(this.taskDesc);
        }

        public FloorInfo(Parcel parcel) {
            this.acquiredCoinNum = parcel.readLong();
            this.couponInfos = parcel.readArrayList(CouponInfo.class.getClassLoader());
            this.taskDesc = parcel.readString();
        }
    }

    public CoinTaskBean() {
        this.remainCoinChanceCount = Integer.MIN_VALUE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeByte(this.acquireCoinSuccess ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.acquiredCoinNum);
        parcel.writeString(this.actionButton);
        parcel.writeString(this.actionButtonUrl);
        parcel.writeString(this.closeButton);
        parcel.writeString(this.info);
        parcel.writeString(this.contentCopy);
        parcel.writeString(this.contentUrl);
        parcel.writeString(this.message);
        parcel.writeInt(this.remainCoinChanceCount);
        parcel.writeString(this.taskType);
        parcel.writeString(this.title);
        parcel.writeList(this.items);
        parcel.writeParcelable(this.badgeItem, i12);
        parcel.writeString(this.errorCode);
    }

    public CoinTaskBean(Parcel parcel) {
        this.remainCoinChanceCount = Integer.MIN_VALUE;
        this.acquireCoinSuccess = parcel.readByte() != 0;
        this.acquiredCoinNum = parcel.readLong();
        this.actionButton = parcel.readString();
        this.actionButtonUrl = parcel.readString();
        this.closeButton = parcel.readString();
        this.info = parcel.readString();
        this.contentCopy = parcel.readString();
        this.contentUrl = parcel.readString();
        this.message = parcel.readString();
        this.remainCoinChanceCount = parcel.readInt();
        this.taskType = parcel.readString();
        this.title = parcel.readString();
        this.items = parcel.readArrayList(FloorInfo.class.getClassLoader());
        this.badgeItem = (BadgeResultItem) parcel.readParcelable(BadgeResultItem.class.getClassLoader());
        this.errorCode = parcel.readString();
    }
}
