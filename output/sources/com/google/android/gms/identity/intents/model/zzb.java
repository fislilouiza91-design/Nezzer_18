package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzb implements Parcelable.Creator<UserAddress> {
    @Override // android.os.Parcelable.Creator
    public final UserAddress createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        String strG11 = null;
        String strG12 = null;
        String strG13 = null;
        String strG14 = null;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 2:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    strG3 = SafeParcelReader.g(parcel, i12);
                    break;
                case 5:
                    strG4 = SafeParcelReader.g(parcel, i12);
                    break;
                case 6:
                    strG5 = SafeParcelReader.g(parcel, i12);
                    break;
                case 7:
                    strG6 = SafeParcelReader.g(parcel, i12);
                    break;
                case '\b':
                    strG7 = SafeParcelReader.g(parcel, i12);
                    break;
                case '\t':
                    strG8 = SafeParcelReader.g(parcel, i12);
                    break;
                case '\n':
                    strG9 = SafeParcelReader.g(parcel, i12);
                    break;
                case 11:
                    strG10 = SafeParcelReader.g(parcel, i12);
                    break;
                case '\f':
                    strG11 = SafeParcelReader.g(parcel, i12);
                    break;
                case '\r':
                    strG12 = SafeParcelReader.g(parcel, i12);
                    break;
                case 14:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 15:
                    strG13 = SafeParcelReader.g(parcel, i12);
                    break;
                case 16:
                    strG14 = SafeParcelReader.g(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new UserAddress(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, strG11, strG12, zM, strG13, strG14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UserAddress[] newArray(int i12) {
        return new UserAddress[i12];
    }
}
