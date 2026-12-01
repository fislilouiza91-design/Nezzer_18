package com.uc.webview.export.multiprocess;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface IChildProcessSetup extends IInterface {
    public static final String DESCRIPTOR = "com.uc.webview.export.multiprocess.IChildProcessSetup";

    @Api
    public static abstract class Stub extends Binder implements IChildProcessSetup {
        static final int TRANSACTION_preSetupConnection = 1;

        public Stub() {
            attachInterface(this, IChildProcessSetup.DESCRIPTOR);
        }

        public static IChildProcessSetup asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IChildProcessSetup.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IChildProcessSetup)) ? new a(iBinder) : (IChildProcessSetup) iInterfaceQueryLocalInterface;
        }

        public static IChildProcessSetup getDefaultImpl() {
            return a.f49324b;
        }

        public static boolean setDefaultImpl(IChildProcessSetup iChildProcessSetup) {
            if (a.f49324b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iChildProcessSetup == null) {
                return false;
            }
            a.f49324b = iChildProcessSetup;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            if (i12 == 1598968902) {
                parcel2.writeString(IChildProcessSetup.DESCRIPTOR);
                return true;
            }
            if (i12 != 1) {
                return super.onTransact(i12, parcel, parcel2, i13);
            }
            parcel.enforceInterface(IChildProcessSetup.DESCRIPTOR);
            IBinder iBinderPreSetupConnection = preSetupConnection(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeStrongBinder(iBinderPreSetupConnection);
            return true;
        }
    }

    IBinder preSetupConnection(Bundle bundle) throws RemoteException;
}
