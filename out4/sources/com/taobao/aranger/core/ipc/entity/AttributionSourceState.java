package com.taobao.aranger.core.ipc.entity;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.huawei.hms.framework.common.NetworkUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class AttributionSourceState {
    public static final Parcelable.Creator<AttributionSourceState> CREATOR = new Parcelable.Creator<AttributionSourceState>() { // from class: com.taobao.aranger.core.ipc.entity.AttributionSourceState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AttributionSourceState createFromParcel(Parcel parcel) {
            AttributionSourceState attributionSourceState = new AttributionSourceState();
            attributionSourceState.readFromParcel(parcel);
            return attributionSourceState;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AttributionSourceState[] newArray(int i) {
            return new AttributionSourceState[i];
        }
    };

    public final void readFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int i = parcel.readInt();
        if (i >= 0) {
            try {
                if (parcel.dataPosition() - iDataPosition < i) {
                    parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            parcel.readString();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                parcel.readString();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    parcel.readStrongBinder();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        parcel.createStringArray();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            parcel.createTypedArray(CREATOR);
                                            if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                            }
                                        } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                        }
                                    } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                    }
                                } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
            } catch (Throwable th) {
                if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i);
                throw th;
            }
        } else if (iDataPosition > NetworkUtil.UNAVAILABLE - i) {
            throw new BadParcelableException("Overflow in the size of parcelable");
        }
        parcel.setDataPosition(iDataPosition + i);
    }
}
