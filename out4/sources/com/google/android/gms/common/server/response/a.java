package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.converter.zaa;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        zaa zaaVar = null;
        int iT = 0;
        int iT2 = 0;
        boolean zM = false;
        int iT3 = 0;
        boolean zM2 = false;
        int iT4 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    iT2 = SafeParcelReader.t(parcel, i);
                    break;
                case 3:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 4:
                    iT3 = SafeParcelReader.t(parcel, i);
                    break;
                case 5:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 6:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 7:
                    iT4 = SafeParcelReader.t(parcel, i);
                    break;
                case '\b':
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case '\t':
                    zaaVar = (zaa) SafeParcelReader.f(parcel, i, zaa.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new FastJsonResponse.Field(iT, iT2, zM, iT3, zM2, strG, iT4, strG2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new FastJsonResponse.Field[i];
    }
}
