package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        PendingIntent pendingIntent = null;
        String strG = null;
        String strG2 = null;
        ArrayList<String> arrayListI = null;
        String strG3 = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, i12, PendingIntent.CREATOR);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    arrayListI = SafeParcelReader.i(parcel, i12);
                    break;
                case 5:
                    strG3 = SafeParcelReader.g(parcel, i12);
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
        return new SaveAccountLinkingTokenRequest(pendingIntent, strG, strG2, arrayListI, strG3, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new SaveAccountLinkingTokenRequest[i12];
    }
}
