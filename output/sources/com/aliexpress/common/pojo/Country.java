package com.aliexpress.common.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Country implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<Country> CREATOR = new Parcelable.Creator<Country>() { // from class: com.aliexpress.common.pojo.Country.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Country createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-183012448") ? (Country) iSurgeon.surgeon$dispatch("-183012448", new Object[]{this, parcel}) : new Country(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Country[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "981149113") ? (Country[]) iSurgeon.surgeon$dispatch("981149113", new Object[]{this, Integer.valueOf(i12)}) : new Country[i12];
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25290c;
    public int countryFlagRes;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f25291n;

    public Country() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661046930")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1661046930", new Object[]{this})).intValue();
        }
        return 0;
    }

    public String getC() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "805954569") ? (String) iSurgeon.surgeon$dispatch("805954569", new Object[]{this}) : this.f25290c;
    }

    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517731739") ? ((Integer) iSurgeon.surgeon$dispatch("-1517731739", new Object[]{this})).intValue() : this.countryFlagRes;
    }

    public String getN() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164152684") ? (String) iSurgeon.surgeon$dispatch("-1164152684", new Object[]{this}) : this.f25291n;
    }

    public void setC(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472806003")) {
            iSurgeon.surgeon$dispatch("-1472806003", new Object[]{this, str});
        } else {
            this.f25290c = str;
        }
    }

    public void setCountryFlagRes(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563770147")) {
            iSurgeon.surgeon$dispatch("-1563770147", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.countryFlagRes = i12;
        }
    }

    public void setN(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878378594")) {
            iSurgeon.surgeon$dispatch("1878378594", new Object[]{this, str});
        } else {
            this.f25291n = str;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252684921")) {
            iSurgeon.surgeon$dispatch("252684921", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.f25291n);
        parcel.writeString(this.f25290c);
        parcel.writeInt(this.countryFlagRes);
    }

    public Country(Parcel parcel) {
        this.f25291n = parcel.readString();
        this.f25290c = parcel.readString();
        this.countryFlagRes = parcel.readInt();
    }
}
