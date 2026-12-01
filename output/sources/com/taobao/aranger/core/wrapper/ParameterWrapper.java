package com.taobao.aranger.core.wrapper;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.SerializeUtils;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ParameterWrapper extends BaseWrapper implements Parcelable {
    public static final Parcelable.Creator<ParameterWrapper> CREATOR = new Parcelable.Creator<ParameterWrapper>() { // from class: com.taobao.aranger.core.wrapper.ParameterWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParameterWrapper createFromParcel(Parcel parcel) {
            ParameterWrapper parameterWrapperObtain = ParameterWrapper.obtain();
            parameterWrapperObtain.readFromParcel(parcel);
            return parameterWrapperObtain;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParameterWrapper[] newArray(int i12) {
            return new ParameterWrapper[i12];
        }
    };
    private static final String TAG = "ParameterWrapper";
    private IBinder mClientServiceBinder;
    private Object mData;
    private int mFlowFlag = 0;
    private String mTimeStamp;

    private ParameterWrapper() {
    }

    public static ParameterWrapper obtain() {
        return new ParameterWrapper();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IBinder getClientServiceBinder() {
        return this.mClientServiceBinder;
    }

    public Object getData() {
        return this.mData;
    }

    public int getFlowFlag() {
        return this.mFlowFlag;
    }

    public String getTimeStamp() {
        return this.mTimeStamp;
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper
    public void readFromParcel(Parcel parcel) {
        if (parcel.readByte() == 0) {
            super.readFromParcel(parcel);
        }
        this.mFlowFlag = parcel.readByte();
        if (parcel.readByte() == 0) {
            this.mTimeStamp = parcel.readString();
            this.mClientServiceBinder = parcel.readStrongBinder();
        }
        Object fromParcel = SerializeUtils.readFromParcel(getClass().getClassLoader(), parcel);
        this.mData = fromParcel;
        if (fromParcel == null || getName() != null) {
            return;
        }
        setName(this.mData.getClass().getName());
    }

    public ParameterWrapper setClientServiceBinder(IBinder iBinder) {
        this.mClientServiceBinder = iBinder;
        return this;
    }

    public ParameterWrapper setData(Object obj) {
        this.mData = obj;
        if (obj != null) {
            Class<?> cls = obj.getClass();
            if (this.mFlowFlag == 1) {
                if (cls.isArray()) {
                    if (cls.getComponentType() != null) {
                        this.mData = Array.newInstance(cls.getComponentType(), TypeUtils.getObjectArraySize(cls.getName(), this.mData));
                        return this;
                    }
                    this.mData = Array.newInstance((Class<?>) Object.class, TypeUtils.getObjectArraySize(cls.getName(), this.mData));
                    return this;
                }
                if (List.class.isAssignableFrom(cls)) {
                    this.mData = new ArrayList();
                    return this;
                }
                if (Map.class.isAssignableFrom(cls)) {
                    this.mData = new HashMap();
                    return this;
                }
                try {
                    this.mData = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    return this;
                } catch (Exception e12) {
                    IPCLog.e(TAG, "[setData][newInstance]", e12, new Object[0]);
                }
            }
        }
        return this;
    }

    public ParameterWrapper setFlowFlag(int i12) {
        this.mFlowFlag = i12;
        return this;
    }

    public ParameterWrapper setParameterName(String str) {
        setName(str);
        return this;
    }

    public ParameterWrapper setTimeStamp(String str) {
        this.mTimeStamp = str;
        return this;
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        Object obj = this.mData;
        if (obj == null || !obj.getClass().getName().equals(getName())) {
            parcel.writeByte((byte) 0);
            super.writeToParcel(parcel, i12);
        } else {
            parcel.writeByte((byte) 1);
        }
        parcel.writeByte((byte) this.mFlowFlag);
        if (this.mTimeStamp == null && this.mClientServiceBinder == null) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
            parcel.writeString(this.mTimeStamp);
            parcel.writeStrongBinder(this.mClientServiceBinder);
        }
        SerializeUtils.writeToParcel(parcel, this.mData, i12, false);
    }
}
