package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DataBuffer implements Parcelable {
    public static final Parcelable.Creator<DataBuffer> CREATOR = new a();
    public String URI;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f47026b;
    public Bundle header;

    public static class a implements Parcelable.Creator<DataBuffer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataBuffer createFromParcel(Parcel parcel) {
            return new DataBuffer(parcel, (a) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataBuffer[] newArray(int i12) {
            return new DataBuffer[i12];
        }
    }

    public /* synthetic */ DataBuffer(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static ClassLoader a(Class cls) {
        return cls.getClassLoader();
    }

    public DataBuffer addBody(Bundle bundle) {
        this.f47026b = bundle;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getBody() {
        return this.f47026b;
    }

    public int getBodySize() {
        return this.f47026b == null ? 0 : 1;
    }

    public int getProtocol() {
        return this.f47025a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.f47025a);
        parcel.writeString(this.URI);
        parcel.writeBundle(this.header);
        parcel.writeBundle(this.f47026b);
    }

    private DataBuffer(Parcel parcel) {
        this.header = null;
        this.f47025a = 1;
        this.f47026b = null;
        a(parcel);
    }

    private void a(Parcel parcel) {
        this.f47025a = parcel.readInt();
        this.URI = parcel.readString();
        this.header = parcel.readBundle(a(Bundle.class));
        this.f47026b = parcel.readBundle(a(Bundle.class));
    }

    public DataBuffer() {
        this.header = null;
        this.f47025a = 1;
        this.f47026b = null;
    }

    public DataBuffer(String str) {
        this.header = null;
        this.f47025a = 1;
        this.f47026b = null;
        this.URI = str;
    }

    public DataBuffer(String str, int i12) {
        this.header = null;
        this.f47026b = null;
        this.URI = str;
        this.f47025a = i12;
    }
}
