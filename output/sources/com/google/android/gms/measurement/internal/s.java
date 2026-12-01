package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Parcelable.Creator {
    public static void a(zzau zzauVar, Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, zzauVar.zza, false);
        ai1.a.j(parcel, 3, zzauVar.zzb, i12, false);
        ai1.a.k(parcel, 4, zzauVar.zzc, false);
        long j12 = zzauVar.zzd;
        ai1.a.r(parcel, 5, 8);
        parcel.writeLong(j12);
        ai1.a.q(parcel, iP);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        long jV = 0;
        String strG = null;
        zzas zzasVar = null;
        String strG2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 3) {
                zzasVar = (zzas) SafeParcelReader.f(parcel, i12, zzas.CREATOR);
            } else if (c12 == 4) {
                strG2 = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                jV = SafeParcelReader.v(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzau(strG, zzasVar, strG2, jV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzau[i12];
    }
}
