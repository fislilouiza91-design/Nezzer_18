package com.aliexpress.module.detail.data.kerneldata;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxyAmount implements Serializable, Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<GalaxyAmount> CREATOR = new a();
    public String amountCent;
    public String currencyCode;
    public double value;

    public static final class a implements Parcelable.Creator<GalaxyAmount> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final GalaxyAmount createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1208361738") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-1208361738", new Object[]{this, parcel}) : new GalaxyAmount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GalaxyAmount[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-763963277") ? (GalaxyAmount[]) iSurgeon.surgeon$dispatch("-763963277", new Object[]{this, Integer.valueOf(i12)}) : new GalaxyAmount[i12];
        }
    }

    public GalaxyAmount() {
    }

    public boolean amountEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180123416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("180123416", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value == galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public void clearValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303214059")) {
            iSurgeon.surgeon$dispatch("1303214059", new Object[]{this});
        } else {
            this.value = 0.0d;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900725027")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1900725027", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean isGreaterOrEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723733031")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723733031", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value >= galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public boolean isGreaterThanZero() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45853190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("45853190", new Object[]{this})).booleanValue();
        }
        return this.value > 0.0d;
    }

    public boolean isLessOrEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508807526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("508807526", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value <= galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public boolean isZero() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947269023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-947269023", new Object[]{this})).booleanValue();
        }
        return this.value <= 0.0d;
    }

    public GalaxyAmount subtract(GalaxyAmount galaxyAmount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035390099")) {
            return (GalaxyAmount) iSurgeon.surgeon$dispatch("-1035390099", new Object[]{this, galaxyAmount});
        }
        GalaxyAmount galaxyAmount2 = new GalaxyAmount();
        String str = this.currencyCode;
        if (str != null && str.equals(galaxyAmount.currencyCode)) {
            galaxyAmount2.value = this.value - galaxyAmount.value;
            galaxyAmount2.currencyCode = this.currencyCode;
        }
        return galaxyAmount2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93930098")) {
            iSurgeon.surgeon$dispatch("-93930098", new Object[]{this, parcel, Integer.valueOf(i12)});
        } else {
            parcel.writeString(this.currencyCode);
            parcel.writeDouble(this.value);
        }
    }

    public GalaxyAmount(Parcel parcel) {
        this.currencyCode = parcel.readString();
        this.value = parcel.readDouble();
    }
}
