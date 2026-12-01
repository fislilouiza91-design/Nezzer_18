package com.aliexpress.module.product.service.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UpsaleRecommendationsInfo implements Serializable, Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<UpsaleRecommendationsInfo> CREATOR = new Parcelable.Creator<UpsaleRecommendationsInfo>() { // from class: com.aliexpress.module.product.service.pojo.UpsaleRecommendationsInfo.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpsaleRecommendationsInfo createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1649591888") ? (UpsaleRecommendationsInfo) iSurgeon.surgeon$dispatch("1649591888", new Object[]{this, parcel}) : new UpsaleRecommendationsInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpsaleRecommendationsInfo[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-131875177") ? (UpsaleRecommendationsInfo[]) iSurgeon.surgeon$dispatch("-131875177", new Object[]{this, Integer.valueOf(i12)}) : new UpsaleRecommendationsInfo[i12];
        }
    };

    @Nullable
    public String detail;

    @Nullable
    public String iconUrl;

    @Nullable
    public String itemMinPrice;

    @Nullable
    public String storeHome;

    @Nullable
    public String text;

    @Nullable
    public String title;

    @Nullable
    public String type;

    public UpsaleRecommendationsInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900399755")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1900399755", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571962976")) {
            iSurgeon.surgeon$dispatch("-1571962976", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.text);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.detail);
        parcel.writeString(this.type);
        parcel.writeString(this.storeHome);
        parcel.writeString(this.title);
        parcel.writeString(this.itemMinPrice);
    }

    public UpsaleRecommendationsInfo(Parcel parcel) {
        this.text = parcel.readString();
        this.iconUrl = parcel.readString();
        this.detail = parcel.readString();
        this.type = parcel.readString();
        this.storeHome = parcel.readString();
        this.title = parcel.readString();
        this.itemMinPrice = parcel.readString();
    }
}
