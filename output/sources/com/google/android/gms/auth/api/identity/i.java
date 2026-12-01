package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        ArrayList<String> arrayListI = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    zM2 = SafeParcelReader.m(parcel, i12);
                    break;
                case 5:
                    strG3 = SafeParcelReader.g(parcel, i12);
                    break;
                case 6:
                    arrayListI = SafeParcelReader.i(parcel, i12);
                    break;
                case 7:
                    zM3 = SafeParcelReader.m(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new BeginSignInRequest.GoogleIdTokenRequestOptions(zM, strG, strG2, zM2, strG3, arrayListI, zM3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new BeginSignInRequest.GoogleIdTokenRequestOptions[i12];
    }
}
