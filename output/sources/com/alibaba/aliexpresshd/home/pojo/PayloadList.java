package com.alibaba.aliexpresshd.home.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PayloadList implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<PayloadList> CREATOR = new Parcelable.Creator<PayloadList>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayloadList createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1093485215") ? (PayloadList) iSurgeon.surgeon$dispatch("1093485215", new Object[]{this, parcel}) : new PayloadList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayloadList[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2121387944") ? (PayloadList[]) iSurgeon.surgeon$dispatch("-2121387944", new Object[]{this, Integer.valueOf(i12)}) : new PayloadList[i12];
        }
    };
    public Payload payload;
    public int version;

    public static class Payload implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<Payload> CREATOR = new Parcelable.Creator<Payload>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.Payload.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Payload createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1727539083") ? (Payload) iSurgeon.surgeon$dispatch("1727539083", new Object[]{this, parcel}) : new Payload(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Payload[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1344589160") ? (Payload[]) iSurgeon.surgeon$dispatch("-1344589160", new Object[]{this, Integer.valueOf(i12)}) : new Payload[i12];
            }
        };
        public List<Tab> tabs;

        public Payload() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1258056072")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1258056072", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "902393171")) {
                iSurgeon.surgeon$dispatch("902393171", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeTypedList(this.tabs);
            }
        }

        public Payload(Parcel parcel) {
            this.tabs = parcel.createTypedArrayList(Tab.CREATOR);
        }
    }

    public static class Tab implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<Tab> CREATOR = new Parcelable.Creator<Tab>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.Tab.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Tab createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1764417213") ? (Tab) iSurgeon.surgeon$dispatch("1764417213", new Object[]{this, parcel}) : new Tab(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Tab[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-338615432") ? (Tab[]) iSurgeon.surgeon$dispatch("-338615432", new Object[]{this, Integer.valueOf(i12)}) : new Tab[i12];
            }
        };
        public String name;

        public Tab() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1178673967")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1178673967", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "419071002")) {
                iSurgeon.surgeon$dispatch("419071002", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeString(this.name);
            }
        }

        public Tab(Parcel parcel) {
            this.name = parcel.readString();
        }
    }

    public PayloadList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719849726")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1719849726", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596802569")) {
            iSurgeon.surgeon$dispatch("596802569", new Object[]{this, parcel, Integer.valueOf(i12)});
        } else {
            parcel.writeParcelable(this.payload, i12);
            parcel.writeInt(this.version);
        }
    }

    public PayloadList(Parcel parcel) {
        this.payload = (Payload) parcel.readParcelable(Payload.class.getClassLoader());
        this.version = parcel.readInt();
    }
}
