package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        zzlk zzlkVar = null;
        String strG3 = null;
        zzau zzauVar = null;
        zzau zzauVar2 = null;
        zzau zzauVar3 = null;
        long jV = 0;
        long jV2 = 0;
        long jV3 = 0;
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
                    zzlkVar = (zzlk) SafeParcelReader.f(parcel, i, zzlk.CREATOR);
                    break;
                case 5:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    zzauVar = (zzau) SafeParcelReader.f(parcel, i, zzau.CREATOR);
                    break;
                case '\t':
                    jV2 = SafeParcelReader.v(parcel, i);
                    break;
                case '\n':
                    zzauVar2 = (zzau) SafeParcelReader.f(parcel, i, zzau.CREATOR);
                    break;
                case 11:
                    jV3 = SafeParcelReader.v(parcel, i);
                    break;
                case '\f':
                    zzauVar3 = (zzau) SafeParcelReader.f(parcel, i, zzau.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzac(strG, strG2, zzlkVar, jV, zM, strG3, zzauVar, jV2, zzauVar2, jV3, zzauVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzac[i];
    }
}
