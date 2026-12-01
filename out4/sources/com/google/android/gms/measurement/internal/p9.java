package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p9 implements Parcelable.Creator {
    public static void a(zzlk zzlkVar, Parcel parcel) {
        int iP = ai1.a.p(parcel, 20293);
        int i = zzlkVar.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i);
        ai1.a.k(parcel, 2, zzlkVar.zzb, false);
        long j = zzlkVar.zzc;
        ai1.a.r(parcel, 3, 8);
        parcel.writeLong(j);
        ai1.a.i(parcel, 4, zzlkVar.zzd);
        ai1.a.k(parcel, 6, zzlkVar.zze, false);
        ai1.a.k(parcel, 7, zzlkVar.zzf, false);
        ai1.a.c(parcel, 8, zzlkVar.zzg);
        ai1.a.q(parcel, iP);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        Long lW = null;
        Float fR = null;
        String strG2 = null;
        String strG3 = null;
        Double dP = null;
        long jV = 0;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 3:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 4:
                    lW = SafeParcelReader.w(parcel, i);
                    break;
                case 5:
                    fR = SafeParcelReader.r(parcel, i);
                    break;
                case 6:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    dP = SafeParcelReader.p(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzlk(iT, strG, jV, lW, fR, strG2, strG3, dP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzlk[i];
    }
}
