package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y implements Parcelable.Creator<PaymentData> {
    @Override // android.os.Parcelable.Creator
    public final PaymentData createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        CardInfo cardInfo = null;
        UserAddress userAddress = null;
        PaymentMethodToken paymentMethodToken = null;
        String strG2 = null;
        Bundle bundleB = null;
        String strG3 = null;
        Bundle bundleB2 = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 2:
                    cardInfo = (CardInfo) SafeParcelReader.f(parcel, i, CardInfo.CREATOR);
                    break;
                case 3:
                    userAddress = (UserAddress) SafeParcelReader.f(parcel, i, UserAddress.CREATOR);
                    break;
                case 4:
                    paymentMethodToken = (PaymentMethodToken) SafeParcelReader.f(parcel, i, PaymentMethodToken.CREATOR);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    bundleB = SafeParcelReader.b(parcel, i);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    bundleB2 = SafeParcelReader.b(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PaymentData(strG, cardInfo, userAddress, paymentMethodToken, strG2, bundleB, strG3, bundleB2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PaymentData[] newArray(int i) {
        return new PaymentData[i];
    }
}
