package com.alibaba.ut.abtest;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class EmptyVariation implements Variation {
    public static final Parcelable.Creator<EmptyVariation> CREATOR = new a();
    private static final String TAG = "EmptyVariation";
    private final String name;
    private final String value;

    public static class a implements Parcelable.Creator<EmptyVariation> {
        @Override // android.os.Parcelable.Creator
        public final EmptyVariation createFromParcel(Parcel parcel) {
            return new EmptyVariation(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final EmptyVariation[] newArray(int i) {
            return new EmptyVariation[i];
        }
    }

    public EmptyVariation() {
        this.name = InitSecurityBridge.BLANK_STRING;
        this.value = InitSecurityBridge.BLANK_STRING;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public String getName() {
        return this.name;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public Object getValue(Object obj) {
        return obj;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public boolean getValueAsBoolean(boolean z) {
        return z;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public double getValueAsDouble(double d) {
        return d;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public float getValueAsFloat(float f) {
        return f;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public int getValueAsInt(int i) {
        return i;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public long getValueAsLong(long j) {
        return j;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public short getValueAsShort(short s) {
        return s;
    }

    @Override // com.alibaba.ut.abtest.Variation
    public String getValueAsString(String str) {
        String str2 = this.value;
        return (str2 == null || str2.length() == 0) ? str : this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeString(this.name);
            parcel.writeString(this.value);
        } catch (Throwable unused) {
        }
    }

    public EmptyVariation(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
