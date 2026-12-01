package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator<CommonWalletObject> {
    @Override // android.os.Parcelable.Creator
    public final CommonWalletObject createFromParcel(Parcel parcel) {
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
        TimeInterval timeInterval = null;
        String strG9 = null;
        String strG10 = null;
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
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 11:
                    arrayListK = SafeParcelReader.k(parcel, i, WalletObjectMessage.CREATOR);
                    break;
                case '\f':
                    timeInterval = (TimeInterval) SafeParcelReader.f(parcel, i, TimeInterval.CREATOR);
                    break;
                case '\r':
                    arrayListK2 = SafeParcelReader.k(parcel, i, LatLng.CREATOR);
                    break;
                case 14:
                    strG9 = SafeParcelReader.g(parcel, i);
                    break;
                case 15:
                    strG10 = SafeParcelReader.g(parcel, i);
                    break;
                case 16:
                    arrayListK3 = SafeParcelReader.k(parcel, i, LabelValueRow.CREATOR);
                    break;
                case 17:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 18:
                    arrayList4 = SafeParcelReader.k(parcel, i, UriData.CREATOR);
                    break;
                case 19:
                    arrayList5 = SafeParcelReader.k(parcel, i, TextModuleData.CREATOR);
                    break;
                case 20:
                    arrayList6 = SafeParcelReader.k(parcel, i, UriData.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CommonWalletObject(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, iT, arrayListK, timeInterval, arrayListK2, strG9, strG10, arrayListK3, zM, arrayList4, arrayList5, arrayList6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CommonWalletObject[] newArray(int i) {
        return new CommonWalletObject[i];
    }
}
