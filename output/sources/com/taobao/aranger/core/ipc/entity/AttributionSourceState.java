package com.taobao.aranger.core.ipc.entity;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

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
        public AttributionSourceState[] newArray(int i12) {
            return new AttributionSourceState[i12];
        }
    };

    public final void readFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int i12 = parcel.readInt();
        if (i12 >= 0) {
            try {
                if (parcel.dataPosition() - iDataPosition < i12) {
                    parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i12) {
                        parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i12) {
                            parcel.readString();
                            if (parcel.dataPosition() - iDataPosition < i12) {
                                parcel.readString();
                                if (parcel.dataPosition() - iDataPosition < i12) {
                                    parcel.readStrongBinder();
                                    if (parcel.dataPosition() - iDataPosition < i12) {
                                        parcel.createStringArray();
                                        if (parcel.dataPosition() - iDataPosition < i12) {
                                            parcel.createTypedArray(CREATOR);
                                            if (iDataPosition > Integer.MAX_VALUE - i12) {
                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                            }
                                        } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                        }
                                    } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                    }
                                } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i12) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
            } catch (Throwable th2) {
                if (iDataPosition > Integer.MAX_VALUE - i12) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                parcel.setDataPosition(iDataPosition + i12);
                throw th2;
            }
        } else if (iDataPosition > Integer.MAX_VALUE - i12) {
            throw new BadParcelableException("Overflow in the size of parcelable");
        }
        parcel.setDataPosition(iDataPosition + i12);
    }
}
