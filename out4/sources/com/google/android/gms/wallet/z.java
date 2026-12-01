package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements Parcelable.Creator<PaymentDataRequest> {
    @Override // android.os.Parcelable.Creator
    public final PaymentDataRequest createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        CardRequirements cardRequirements = null;
        ShippingAddressRequirements shippingAddressRequirements = null;
        ArrayList<Integer> arrayListE = null;
        PaymentMethodTokenizationParameters paymentMethodTokenizationParameters = null;
        TransactionInfo transactionInfo = null;
        String strG = null;
        Bundle bundleB = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = true;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 2:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 3:
                    cardRequirements = (CardRequirements) SafeParcelReader.f(parcel, i, CardRequirements.CREATOR);
                    break;
                case 4:
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 5:
                    shippingAddressRequirements = (ShippingAddressRequirements) SafeParcelReader.f(parcel, i, ShippingAddressRequirements.CREATOR);
                    break;
                case 6:
                    arrayListE = SafeParcelReader.e(parcel, i);
                    break;
                case 7:
                    paymentMethodTokenizationParameters = (PaymentMethodTokenizationParameters) SafeParcelReader.f(parcel, i, PaymentMethodTokenizationParameters.CREATOR);
                    break;
                case '\b':
                    transactionInfo = (TransactionInfo) SafeParcelReader.f(parcel, i, TransactionInfo.CREATOR);
                    break;
                case '\t':
                    zM4 = SafeParcelReader.m(parcel, i);
                    break;
                case '\n':
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 11:
                    bundleB = SafeParcelReader.b(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PaymentDataRequest(zM, zM2, cardRequirements, zM3, shippingAddressRequirements, arrayListE, paymentMethodTokenizationParameters, transactionInfo, zM4, strG, bundleB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PaymentDataRequest[] newArray(int i) {
        return new PaymentDataRequest[i];
    }
}
