package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.a.a;
import com.google.android.a.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends b implements IGetInstallReferrerService {

        public static class Proxy extends a implements IGetInstallReferrerService {
            public Proxy(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            public final Bundle c(Bundle bundle) throws RemoteException {
                Parcel parcelA = a();
                int i12 = jh1.a.f57048a;
                parcelA.writeInt(1);
                bundle.writeToParcel(parcelA, 0);
                Parcel parcelB = b(parcelA);
                Bundle bundle2 = (Bundle) (parcelB.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelB));
                parcelB.recycle();
                return bundle2;
            }
        }

        public static IGetInstallReferrerService b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.a.b
        public final boolean a(int i12, Parcel parcel, Parcel parcel2) throws RemoteException {
            if (i12 != 1) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            int i13 = jh1.a.f57048a;
            Bundle bundleC = c((Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel)));
            parcel2.writeNoException();
            if (bundleC == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            bundleC.writeToParcel(parcel2, 1);
            return true;
        }
    }

    Bundle c(Bundle bundle) throws RemoteException;
}
