package com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GalaxyAmount implements Serializable, Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<GalaxyAmount> CREATOR = new a();
    public String amountCent;
    public String currencyCode;
    public double value;

    public class a implements Parcelable.Creator<GalaxyAmount> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final GalaxyAmount createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-792319404") ? (GalaxyAmount) iSurgeon.surgeon$dispatch("-792319404", new Object[]{this, parcel}) : new GalaxyAmount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GalaxyAmount[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "901486767") ? (GalaxyAmount[]) iSurgeon.surgeon$dispatch("901486767", new Object[]{this, Integer.valueOf(i12)}) : new GalaxyAmount[i12];
        }
    }

    public GalaxyAmount() {
    }

    public boolean amountEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452276662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("452276662", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value == galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public void clearValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43728886")) {
            iSurgeon.surgeon$dispatch("-43728886", new Object[]{this});
        } else {
            this.value = 0.0d;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118667844")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2118667844", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean isGreaterOrEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691989091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1691989091", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value >= galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public boolean isGreaterThanZero() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879560455")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1879560455", new Object[]{this})).booleanValue();
        }
        return this.value > 0.0d;
    }

    public boolean isLessOrEquals(GalaxyAmount galaxyAmount) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456675644")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1456675644", new Object[]{this, galaxyAmount})).booleanValue();
        }
        return galaxyAmount != null && (str = this.currencyCode) != null && this.value <= galaxyAmount.value && str.equals(galaxyAmount.currencyCode);
    }

    public boolean isZero() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456131072")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("456131072", new Object[]{this})).booleanValue();
        }
        return this.value <= 0.0d;
    }

    public GalaxyAmount subtract(GalaxyAmount galaxyAmount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1431292248")) {
            return (GalaxyAmount) iSurgeon.surgeon$dispatch("-1431292248", new Object[]{this, galaxyAmount});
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
        if (InstrumentAPI.support(iSurgeon, "-2127641969")) {
            iSurgeon.surgeon$dispatch("-2127641969", new Object[]{this, parcel, Integer.valueOf(i12)});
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
