package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Parcelable.Creator<GiftCardWalletObject> {
    @Override // android.os.Parcelable.Creator
    public final GiftCardWalletObject createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        CommonWalletObject commonWalletObject = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        long jV = 0;
        long jV2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    commonWalletObject = (CommonWalletObject) SafeParcelReader.f(parcel, i, CommonWalletObject.CREATOR);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 7:
                    strG4 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    jV2 = SafeParcelReader.v(parcel, i);
                    break;
                case '\t':
                    strG5 = SafeParcelReader.g(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GiftCardWalletObject(commonWalletObject, strG, strG2, strG3, jV, strG4, jV2, strG5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GiftCardWalletObject[] newArray(int i) {
        return new GiftCardWalletObject[i];
    }
}
