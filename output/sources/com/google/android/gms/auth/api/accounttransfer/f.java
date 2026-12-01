package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList<String> arrayListI = null;
        ArrayList<String> arrayListI2 = null;
        ArrayList<String> arrayListI3 = null;
        ArrayList<String> arrayListI4 = null;
        ArrayList<String> arrayListI5 = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i12);
                    break;
                case 2:
                    arrayListI = SafeParcelReader.i(parcel, i12);
                    break;
                case 3:
                    arrayListI2 = SafeParcelReader.i(parcel, i12);
                    break;
                case 4:
                    arrayListI3 = SafeParcelReader.i(parcel, i12);
                    break;
                case 5:
                    arrayListI4 = SafeParcelReader.i(parcel, i12);
                    break;
                case 6:
                    arrayListI5 = SafeParcelReader.i(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzs(iT, arrayListI, arrayListI2, arrayListI3, arrayListI4, arrayListI5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzs[i12];
    }
}
