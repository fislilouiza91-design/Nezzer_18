package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        int i2 = getServiceRequest.zzc;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = getServiceRequest.zzd;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = getServiceRequest.zze;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i4);
        ai1.a.k(parcel, 4, getServiceRequest.zzf, false);
        ai1.a.e(parcel, 5, getServiceRequest.zzg);
        ai1.a.n(parcel, 6, getServiceRequest.zzh, i);
        ai1.a.a(parcel, 7, getServiceRequest.zzi, false);
        ai1.a.j(parcel, 8, getServiceRequest.zzj, i, false);
        ai1.a.n(parcel, 10, getServiceRequest.zzk, i);
        ai1.a.n(parcel, 11, getServiceRequest.zzl, i);
        boolean z = getServiceRequest.zzm;
        ai1.a.r(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = getServiceRequest.zzn;
        ai1.a.r(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = getServiceRequest.zzo;
        ai1.a.r(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        ai1.a.k(parcel, 15, getServiceRequest.zza(), false);
        ai1.a.q(parcel, iP);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.zzb;
        Feature[] featureArr2 = featureArr;
        String strG = null;
        IBinder iBinderS = null;
        Account account = null;
        String strG2 = null;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        boolean zM = false;
        int iT4 = 0;
        boolean zM2 = false;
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
                    iT3 = SafeParcelReader.t(parcel, i);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    iBinderS = SafeParcelReader.s(parcel, i);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.j(parcel, i, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.b(parcel, i);
                    break;
                case '\b':
                    account = (Account) SafeParcelReader.f(parcel, i, Account.CREATOR);
                    break;
                case '\t':
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
                case '\n':
                    featureArr = (Feature[]) SafeParcelReader.j(parcel, i, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.j(parcel, i, Feature.CREATOR);
                    break;
                case '\f':
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case '\r':
                    iT4 = SafeParcelReader.t(parcel, i);
                    break;
                case 14:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 15:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GetServiceRequest(iT, iT2, iT3, strG, iBinderS, scopeArr, bundle, account, featureArr, featureArr2, zM, iT4, zM2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
