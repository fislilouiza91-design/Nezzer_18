package mtopsdk.xstate.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IXState extends IInterface {

    public static abstract class Stub extends Binder implements IXState {
        static final int TRANSACTION_getValue = 1;
        static final int TRANSACTION_init = 4;
        static final int TRANSACTION_removeKey = 2;
        static final int TRANSACTION_setValue = 3;
        static final int TRANSACTION_unInit = 5;

        public static class Proxy implements IXState {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f62422a;

            public Proxy(IBinder iBinder) {
                this.f62422a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62422a;
            }

            public String getInterfaceDescriptor() {
                return "mtopsdk.xstate.aidl.IXState";
            }

            @Override // mtopsdk.xstate.aidl.IXState
            public String getValue(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("mtopsdk.xstate.aidl.IXState");
                    parcelObtain.writeString(str);
                    this.f62422a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.aidl.IXState
            public void init() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("mtopsdk.xstate.aidl.IXState");
                    this.f62422a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.aidl.IXState
            public String removeKey(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("mtopsdk.xstate.aidl.IXState");
                    parcelObtain.writeString(str);
                    this.f62422a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.aidl.IXState
            public void setValue(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("mtopsdk.xstate.aidl.IXState");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f62422a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // mtopsdk.xstate.aidl.IXState
            public void unInit() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("mtopsdk.xstate.aidl.IXState");
                    this.f62422a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "mtopsdk.xstate.aidl.IXState");
        }

        public static IXState asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("mtopsdk.xstate.aidl.IXState");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IXState)) ? new Proxy(iBinder) : (IXState) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            if (i12 == 1) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                String value = getValue(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(value);
                return true;
            }
            if (i12 == 2) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                String strRemoveKey = removeKey(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strRemoveKey);
                return true;
            }
            if (i12 == 3) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                setValue(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i12 == 4) {
                parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
                init();
                parcel2.writeNoException();
                return true;
            }
            if (i12 != 5) {
                if (i12 != 1598968902) {
                    return super.onTransact(i12, parcel, parcel2, i13);
                }
                parcel2.writeString("mtopsdk.xstate.aidl.IXState");
                return true;
            }
            parcel.enforceInterface("mtopsdk.xstate.aidl.IXState");
            unInit();
            parcel2.writeNoException();
            return true;
        }
    }

    String getValue(String str) throws RemoteException;

    void init() throws RemoteException;

    String removeKey(String str) throws RemoteException;

    void setValue(String str, String str2) throws RemoteException;

    void unInit() throws RemoteException;
}
