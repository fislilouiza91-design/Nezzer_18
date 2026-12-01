package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface IRemoteNetworkGetter extends IInterface {

    public static abstract class Stub extends Binder implements IRemoteNetworkGetter {
        static final int TRANSACTION_get = 1;

        public static class Proxy implements IRemoteNetworkGetter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f4782a;

            public Proxy(IBinder iBinder) {
                this.f4782a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4782a;
            }

            @Override // anetwork.channel.aidl.IRemoteNetworkGetter
            public RemoteNetwork get(int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.IRemoteNetworkGetter");
                    parcelObtain.writeInt(i12);
                    this.f4782a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return RemoteNetwork.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "anetwork.channel.aidl.IRemoteNetworkGetter";
            }
        }

        public Stub() {
            attachInterface(this, "anetwork.channel.aidl.IRemoteNetworkGetter");
        }

        public static IRemoteNetworkGetter asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.IRemoteNetworkGetter");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRemoteNetworkGetter)) ? new Proxy(iBinder) : (IRemoteNetworkGetter) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            if (i12 != 1) {
                if (i12 != 1598968902) {
                    return super.onTransact(i12, parcel, parcel2, i13);
                }
                parcel2.writeString("anetwork.channel.aidl.IRemoteNetworkGetter");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.IRemoteNetworkGetter");
            RemoteNetwork remoteNetwork = get(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(remoteNetwork != null ? remoteNetwork.asBinder() : null);
            return true;
        }
    }

    RemoteNetwork get(int i12) throws RemoteException;
}
