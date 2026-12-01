package com.aliexpress.module.shippingaddress.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PickupPointMailingAddress extends MailingAddress {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<PickupPointMailingAddress> CREATOR = new Parcelable.Creator<PickupPointMailingAddress>() { // from class: com.aliexpress.module.shippingaddress.pojo.PickupPointMailingAddress.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickupPointMailingAddress createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1170860131") ? (PickupPointMailingAddress) iSurgeon.surgeon$dispatch("1170860131", new Object[]{this, parcel}) : new PickupPointMailingAddress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PickupPointMailingAddress[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-131311784") ? (PickupPointMailingAddress[]) iSurgeon.surgeon$dispatch("-131311784", new Object[]{this, Integer.valueOf(i12)}) : new PickupPointMailingAddress[i12];
        }
    };
    public double distance;
    public String distanceString;
    public long selfPickUpPointId;
    public String selfPickupPointName;
    public String selfPickupPointOfficeTime;
    public String selfPickupPointPhone;

    public PickupPointMailingAddress() {
    }

    @Override // com.aliexpress.framework.pojo.MailingAddress, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677136921")) {
            iSurgeon.surgeon$dispatch("-1677136921", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        super.writeToParcel(parcel, i12);
        parcel.writeLong(this.selfPickUpPointId);
        parcel.writeDouble(this.distance);
        parcel.writeString(this.distanceString);
        parcel.writeString(this.selfPickupPointName);
        parcel.writeString(this.selfPickupPointOfficeTime);
        parcel.writeString(this.selfPickupPointPhone);
    }

    public PickupPointMailingAddress(Parcel parcel) {
        super(parcel);
        this.selfPickUpPointId = parcel.readLong();
        this.distance = parcel.readDouble();
        this.distanceString = parcel.readString();
        this.selfPickupPointName = parcel.readString();
        this.selfPickupPointOfficeTime = parcel.readString();
        this.selfPickupPointPhone = parcel.readString();
    }
}
