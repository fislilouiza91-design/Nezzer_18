package com.alibaba.mtl.appmonitor;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import ii.a;
import java.util.UUID;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Transaction implements Parcelable {
    public static Parcelable.Creator<Transaction> CREATOR = new Parcelable.Creator<Transaction>() { // from class: com.alibaba.mtl.appmonitor.Transaction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Transaction createFromParcel(Parcel parcel) {
            return Transaction.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Transaction[] newArray(int i) {
            return new Transaction[i];
        }
    };
    public DimensionValueSet dimensionValues;
    public Integer eventId;
    private Object lock;
    public String module;
    public String monitorPoint;
    public String transactionId;

    public Transaction(Integer num, String str, String str2, DimensionValueSet dimensionValueSet) {
        this.eventId = num;
        this.module = str;
        this.monitorPoint = str2;
        this.transactionId = UUID.randomUUID().toString();
        this.dimensionValues = dimensionValueSet;
        this.lock = new Object();
    }

    public static Transaction readFromParcel(Parcel parcel) {
        Transaction transaction = new Transaction();
        try {
            transaction.dimensionValues = (DimensionValueSet) parcel.readParcelable(Transaction.class.getClassLoader());
            transaction.eventId = Integer.valueOf(parcel.readInt());
            transaction.module = parcel.readString();
            transaction.monitorPoint = parcel.readString();
            transaction.transactionId = parcel.readString();
            return transaction;
        } catch (Throwable th) {
            th.printStackTrace();
            return transaction;
        }
    }

    public void addDimensionValues(DimensionValueSet dimensionValueSet) {
        synchronized (this.lock) {
            try {
                DimensionValueSet dimensionValueSet2 = this.dimensionValues;
                if (dimensionValueSet2 == null) {
                    this.dimensionValues = dimensionValueSet;
                } else {
                    dimensionValueSet2.addValues(dimensionValueSet);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void begin(String str) {
        e.d();
        IAnalytics iAnalytics = AnalyticsMgr.b;
        if (iAnalytics == null) {
            return;
        }
        try {
            iAnalytics.transaction_begin(this, str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void end(String str) {
        e.d();
        IAnalytics iAnalytics = AnalyticsMgr.b;
        if (iAnalytics == null) {
            return;
        }
        try {
            iAnalytics.transaction_end(this, str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.dimensionValues, i);
        parcel.writeInt(this.eventId.intValue());
        parcel.writeString(this.module);
        parcel.writeString(this.monitorPoint);
        parcel.writeString(this.transactionId);
    }

    public void addDimensionValues(String str, String str2) {
        synchronized (this.lock) {
            try {
                if (this.dimensionValues == null) {
                    this.dimensionValues = (DimensionValueSet) a.b.c(DimensionValueSet.class, new Object[0]);
                }
                this.dimensionValues.setValue(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Transaction() {
    }
}
