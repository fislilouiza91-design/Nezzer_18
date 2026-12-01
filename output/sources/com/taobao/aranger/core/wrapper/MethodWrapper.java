package com.taobao.aranger.core.wrapper;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MethodWrapper extends BaseWrapper implements Parcelable {
    public static final Parcelable.Creator<MethodWrapper> CREATOR = new Parcelable.Creator<MethodWrapper>() { // from class: com.taobao.aranger.core.wrapper.MethodWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MethodWrapper createFromParcel(Parcel parcel) {
            MethodWrapper methodWrapperObtain = MethodWrapper.obtain();
            methodWrapperObtain.readFromParcel(parcel);
            return methodWrapperObtain;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MethodWrapper[] newArray(int i12) {
            return new MethodWrapper[i12];
        }
    };
    private boolean isVoid;
    private String mReturnType;

    private MethodWrapper() {
    }

    public static MethodWrapper obtain() {
        return new MethodWrapper();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getReturnType() {
        return this.mReturnType;
    }

    public boolean isVoid() {
        return this.isVoid;
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        if (parcel.readByte() == 0) {
            this.mReturnType = parcel.readString();
        } else {
            this.isVoid = true;
        }
    }

    public MethodWrapper setMethodName(String str) {
        setName(str);
        return this;
    }

    public void setReturnType(String str) {
        this.mReturnType = str;
    }

    public MethodWrapper setVoid(boolean z12) {
        this.isVoid = z12;
        return this;
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        super.writeToParcel(parcel, i12);
        if (this.isVoid) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
            parcel.writeString(this.mReturnType);
        }
    }
}
