package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Integer numU = null;
        Double dP = null;
        Uri uri = null;
        byte[] bArrC = null;
        ArrayList arrayListK = null;
        ChannelIdValue channelIdValue = null;
        String strG = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    numU = SafeParcelReader.u(parcel, i);
                    break;
                case 3:
                    dP = SafeParcelReader.p(parcel, i);
                    break;
                case 4:
                    uri = (Uri) SafeParcelReader.f(parcel, i, Uri.CREATOR);
                    break;
                case 5:
                    bArrC = SafeParcelReader.c(parcel, i);
                    break;
                case 6:
                    arrayListK = SafeParcelReader.k(parcel, i, RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (ChannelIdValue) SafeParcelReader.f(parcel, i, ChannelIdValue.CREATOR);
                    break;
                case '\b':
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new SignRequestParams(numU, dP, uri, bArrC, arrayListK, channelIdValue, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SignRequestParams[i];
    }
}
