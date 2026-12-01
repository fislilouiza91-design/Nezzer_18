package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements Parcelable.Creator<IsReadyToPayRequest> {
    @Override // android.os.Parcelable.Creator
    public final IsReadyToPayRequest createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList<Integer> arrayListE = null;
        String strG = null;
        String strG2 = null;
        ArrayList<Integer> arrayListE2 = null;
        String strG3 = null;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 2:
                    arrayListE = SafeParcelReader.e(parcel, i12);
                    break;
                case 3:
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 6:
                    arrayListE2 = SafeParcelReader.e(parcel, i12);
                    break;
                case 7:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case '\b':
                    strG3 = SafeParcelReader.g(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new IsReadyToPayRequest(arrayListE, strG, strG2, arrayListE2, zM, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ IsReadyToPayRequest[] newArray(int i12) {
        return new IsReadyToPayRequest[i12];
    }
}
