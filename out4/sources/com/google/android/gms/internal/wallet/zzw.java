package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.wallet.CreateWalletObjectsRequest;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentDataRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzw extends zzb implements zzt {
    public zzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IOwService");
    }

    @Override // com.google.android.gms.internal.wallet.zzt
    public final void zza(CreateWalletObjectsRequest createWalletObjectsRequest, Bundle bundle, zzv zzvVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        b.b(parcelObtainAndWriteInterfaceToken, createWalletObjectsRequest);
        b.b(parcelObtainAndWriteInterfaceToken, bundle);
        if (zzvVar == null) {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(null);
        } else {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(zzvVar.asBinder());
        }
        zza(6, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzt
    public final void zza(IsReadyToPayRequest isReadyToPayRequest, Bundle bundle, zzv zzvVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        b.b(parcelObtainAndWriteInterfaceToken, isReadyToPayRequest);
        b.b(parcelObtainAndWriteInterfaceToken, bundle);
        if (zzvVar == null) {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(null);
        } else {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(zzvVar.asBinder());
        }
        zza(14, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzt
    public final void zza(PaymentDataRequest paymentDataRequest, Bundle bundle, zzv zzvVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        b.b(parcelObtainAndWriteInterfaceToken, paymentDataRequest);
        b.b(parcelObtainAndWriteInterfaceToken, bundle);
        if (zzvVar == null) {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(null);
        } else {
            parcelObtainAndWriteInterfaceToken.writeStrongBinder(zzvVar.asBinder());
        }
        zza(19, parcelObtainAndWriteInterfaceToken);
    }
}
