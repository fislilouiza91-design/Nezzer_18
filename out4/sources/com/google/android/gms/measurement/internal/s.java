package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Parcelable.Creator {
    public static void a(zzau zzauVar, Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, zzauVar.zza, false);
        ai1.a.j(parcel, 3, zzauVar.zzb, i, false);
        ai1.a.k(parcel, 4, zzauVar.zzc, false);
        long j = zzauVar.zzd;
        ai1.a.r(parcel, 5, 8);
        parcel.writeLong(j);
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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 3) {
                zzasVar = (zzas) SafeParcelReader.f(parcel, i, zzas.CREATOR);
            } else if (c == 4) {
                strG2 = SafeParcelReader.g(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                jV = SafeParcelReader.v(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzau(strG, zzasVar, strG2, jV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzau[i];
    }
}
