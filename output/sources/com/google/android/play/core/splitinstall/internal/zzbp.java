package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzbp extends zzl implements zzbq {
    public zzbp() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzl
    public final boolean zza(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
        switch (i12) {
            case 2:
                int i14 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzi(i14, bundle);
                return true;
            case 3:
                int i15 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle2 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzj(i15, bundle2);
                return true;
            case 4:
                int i16 = parcel.readInt();
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle3 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzb(i16, bundle3);
                return true;
            case 5:
                int i17 = parcel.readInt();
                Parcelable.Creator creator4 = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzg(i17, bundle4);
                return true;
            case 6:
                Parcelable.Creator creator5 = Bundle.CREATOR;
                Bundle bundle5 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzl(bundle5);
                return true;
            case 7:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                s0.b(parcel);
                zzh(arrayListCreateTypedArrayList);
                return true;
            case 8:
                Parcelable.Creator creator6 = Bundle.CREATOR;
                Bundle bundle6 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzf(bundle6);
                return true;
            case 9:
                Parcelable.Creator creator7 = Bundle.CREATOR;
                Bundle bundle7 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzc(bundle7);
                return true;
            case 10:
                Parcelable.Creator creator8 = Bundle.CREATOR;
                Bundle bundle8 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzm(bundle8);
                return true;
            case 11:
                Parcelable.Creator creator9 = Bundle.CREATOR;
                Bundle bundle9 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzk(bundle9);
                return true;
            case 12:
                Parcelable.Creator creator10 = Bundle.CREATOR;
                Bundle bundle10 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zzd(bundle10);
                return true;
            case 13:
                Parcelable.Creator creator11 = Bundle.CREATOR;
                Bundle bundle11 = (Bundle) s0.a(parcel);
                s0.b(parcel);
                zze(bundle11);
                return true;
            default:
                return false;
        }
    }
}
