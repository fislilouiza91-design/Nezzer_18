package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ParcelableBodyHandler extends IInterface {

    public static abstract class Stub extends Binder implements ParcelableBodyHandler {
        static final int TRANSACTION_isCompleted = 2;
        static final int TRANSACTION_read = 1;

        public static class Proxy implements ParcelableBodyHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f4788a;

            public Proxy(IBinder iBinder) {
                this.f4788a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4788a;
            }

            public String getInterfaceDescriptor() {
                return "anetwork.channel.aidl.ParcelableBodyHandler";
            }

            @Override // anetwork.channel.aidl.ParcelableBodyHandler
            public boolean isCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableBodyHandler");
                    this.f4788a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.ParcelableBodyHandler
            public int read(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("anetwork.channel.aidl.ParcelableBodyHandler");
                    parcelObtain.writeByteArray(bArr);
                    this.f4788a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i12 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    return i12;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "anetwork.channel.aidl.ParcelableBodyHandler");
        }

        public static ParcelableBodyHandler asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("anetwork.channel.aidl.ParcelableBodyHandler");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ParcelableBodyHandler)) ? new Proxy(iBinder) : (ParcelableBodyHandler) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            if (i12 == 1) {
                parcel.enforceInterface("anetwork.channel.aidl.ParcelableBodyHandler");
                byte[] bArrCreateByteArray = parcel.createByteArray();
                int i14 = read(bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeInt(i14);
                parcel2.writeByteArray(bArrCreateByteArray);
                return true;
            }
            if (i12 != 2) {
                if (i12 != 1598968902) {
                    return super.onTransact(i12, parcel, parcel2, i13);
                }
                parcel2.writeString("anetwork.channel.aidl.ParcelableBodyHandler");
                return true;
            }
            parcel.enforceInterface("anetwork.channel.aidl.ParcelableBodyHandler");
            boolean zIsCompleted = isCompleted();
            parcel2.writeNoException();
            parcel2.writeInt(zIsCompleted ? 1 : 0);
            return true;
        }
    }

    boolean isCompleted() throws RemoteException;

    int read(byte[] bArr) throws RemoteException;
}
