package com.taobao.message.common.inter.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NonReadNumber implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final Parcelable.Creator<NonReadNumber> CREATOR = new Parcelable.Creator<NonReadNumber>() { // from class: com.taobao.message.common.inter.service.model.NonReadNumber.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NonReadNumber createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2100010471") ? (NonReadNumber) iSurgeon.surgeon$dispatch("-2100010471", new Object[]{this, parcel}) : new NonReadNumber(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NonReadNumber[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1369405274") ? (NonReadNumber[]) iSurgeon.surgeon$dispatch("1369405274", new Object[]{this, Integer.valueOf(i12)}) : new NonReadNumber[i12];
        }
    };
    public static final int SESSION_TYPE_MERGE_ACCOUNT = 2;
    public static final int SESSION_TYPE_NORMAL = 0;
    public static final int SESSION_TYPE_OFFICIAL = 1;
    public static final int TYPE_DOT = 1;
    public static final int TYPE_NUMBER = 0;
    private int nonReadNum;
    private int sessionType;
    private int showType;

    public NonReadNumber(int i12, int i13, int i14) {
        this.showType = i12;
        this.sessionType = i13;
        this.nonReadNum = i14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957677695")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1957677695", new Object[]{this})).intValue();
        }
        return 0;
    }

    public int getNonReadNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1195007085") ? ((Integer) iSurgeon.surgeon$dispatch("-1195007085", new Object[]{this})).intValue() : this.nonReadNum;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "273095338") ? ((Integer) iSurgeon.surgeon$dispatch("273095338", new Object[]{this})).intValue() : this.sessionType;
    }

    public int getShowType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2133775041") ? ((Integer) iSurgeon.surgeon$dispatch("-2133775041", new Object[]{this})).intValue() : this.showType;
    }

    public void readFromParcel(Parcel parcel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253662875")) {
            iSurgeon.surgeon$dispatch("-1253662875", new Object[]{this, parcel});
            return;
        }
        this.showType = parcel.readInt();
        this.sessionType = parcel.readInt();
        this.nonReadNum = parcel.readInt();
    }

    public void setNonReadNum(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669363055")) {
            iSurgeon.surgeon$dispatch("669363055", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.nonReadNum = i12;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796084384")) {
            iSurgeon.surgeon$dispatch("796084384", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setShowType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811734461")) {
            iSurgeon.surgeon$dispatch("-811734461", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.showType = i12;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166600236")) {
            iSurgeon.surgeon$dispatch("1166600236", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeInt(this.showType);
        parcel.writeInt(this.sessionType);
        parcel.writeInt(this.nonReadNum);
    }

    public NonReadNumber(Parcel parcel) {
        this.showType = parcel.readInt();
        this.sessionType = parcel.readInt();
        this.nonReadNum = parcel.readInt();
    }
}
