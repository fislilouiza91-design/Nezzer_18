package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.f(parcel, i, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 3:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 4:
                    iArrD = SafeParcelReader.d(parcel, i);
                    break;
                case 5:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 6:
                    iArrD2 = SafeParcelReader.d(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zM, zM2, iArrD, iT, iArrD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
