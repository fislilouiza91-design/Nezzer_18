package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.wobs.LabelValueRow;
import com.google.android.gms.wallet.wobs.LoyaltyPoints;
import com.google.android.gms.wallet.wobs.TextModuleData;
import com.google.android.gms.wallet.wobs.TimeInterval;
import com.google.android.gms.wallet.wobs.UriData;
import com.google.android.gms.wallet.wobs.WalletObjectMessage;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements Parcelable.Creator<LoyaltyWalletObject> {
    @Override // android.os.Parcelable.Creator
    public final LoyaltyWalletObject createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListK = arrayList;
        ArrayList arrayListK2 = arrayList2;
        ArrayList arrayListK3 = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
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
        TimeInterval timeInterval = null;
        String strG11 = null;
        String strG12 = null;
        LoyaltyPoints loyaltyPoints = null;
        int iT = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    strG4 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    strG5 = SafeParcelReader.g(parcel, i);
                    break;
                case 7:
                    strG6 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    strG7 = SafeParcelReader.g(parcel, i);
                    break;
                case '\t':
                    strG8 = SafeParcelReader.g(parcel, i);
                    break;
                case '\n':
                    strG9 = SafeParcelReader.g(parcel, i);
                    break;
                case 11:
                    strG10 = SafeParcelReader.g(parcel, i);
                    break;
                case '\f':
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case '\r':
                    arrayListK = SafeParcelReader.k(parcel, i, WalletObjectMessage.CREATOR);
                    break;
                case 14:
                    timeInterval = (TimeInterval) SafeParcelReader.f(parcel, i, TimeInterval.CREATOR);
                    break;
                case 15:
                    arrayListK2 = SafeParcelReader.k(parcel, i, LatLng.CREATOR);
                    break;
                case 16:
                    strG11 = SafeParcelReader.g(parcel, i);
                    break;
                case 17:
                    strG12 = SafeParcelReader.g(parcel, i);
                    break;
                case 18:
                    arrayListK3 = SafeParcelReader.k(parcel, i, LabelValueRow.CREATOR);
                    break;
                case 19:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 20:
                    arrayList4 = SafeParcelReader.k(parcel, i, UriData.CREATOR);
                    break;
                case 21:
                    arrayList5 = SafeParcelReader.k(parcel, i, TextModuleData.CREATOR);
                    break;
                case 22:
                    arrayList6 = SafeParcelReader.k(parcel, i, UriData.CREATOR);
                    break;
                case 23:
                    loyaltyPoints = (LoyaltyPoints) SafeParcelReader.f(parcel, i, LoyaltyPoints.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new LoyaltyWalletObject(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, iT, arrayListK, timeInterval, arrayListK2, strG11, strG12, arrayListK3, zM, arrayList4, arrayList5, arrayList6, loyaltyPoints);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LoyaltyWalletObject[] newArray(int i) {
        return new LoyaltyWalletObject[i];
    }
}
