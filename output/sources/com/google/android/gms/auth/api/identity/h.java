package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        boolean zM = false;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 2:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    strG3 = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    strG4 = SafeParcelReader.g(parcel, i12);
                    break;
                case 5:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 6:
                    iT = SafeParcelReader.t(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GetSignInIntentRequest(strG, strG2, strG3, strG4, zM, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new GetSignInIntentRequest[i12];
    }
}
