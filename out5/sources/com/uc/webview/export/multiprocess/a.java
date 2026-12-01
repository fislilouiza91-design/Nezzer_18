package com.uc.webview.export.multiprocess;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements IChildProcessSetup {
    public static IChildProcessSetup b;
    public final IBinder a;

    public a(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // com.uc.webview.export.multiprocess.IChildProcessSetup
    public final IBinder preSetupConnection(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IChildProcessSetup.DESCRIPTOR);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && IChildProcessSetup.Stub.getDefaultImpl() != null) {
                return IChildProcessSetup.Stub.getDefaultImpl().preSetupConnection(bundle);
            }
            parcelObtain2.readException();
            return parcelObtain2.readStrongBinder();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
