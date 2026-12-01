package com.taobao.message.common.inter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.NonReadNumber;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IGetNonReadListener extends IInterface {

    public static class Default implements IGetNonReadListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-49601311")) {
                return (IBinder) iSurgeon.surgeon$dispatch("-49601311", new Object[]{this});
            }
            return null;
        }

        @Override // com.taobao.message.common.inter.IGetNonReadListener
        public void onError(String str, String str2) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-481479747")) {
                iSurgeon.surgeon$dispatch("-481479747", new Object[]{this, str, str2});
            }
        }

        @Override // com.taobao.message.common.inter.IGetNonReadListener
        public void onSuccess(int i12) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-381382539")) {
                iSurgeon.surgeon$dispatch("-381382539", new Object[]{this, Integer.valueOf(i12)});
            }
        }

        @Override // com.taobao.message.common.inter.IGetNonReadListener
        public void onSuccessData(NonReadNumber nonReadNumber) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "334542157")) {
                iSurgeon.surgeon$dispatch("334542157", new Object[]{this, nonReadNumber});
            }
        }
    }

    public static abstract class Stub extends Binder implements IGetNonReadListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final String DESCRIPTOR = "com.taobao.message.common.inter.IGetNonReadListener";
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onSuccess = 1;
        static final int TRANSACTION_onSuccessData = 2;

        public static class Proxy implements IGetNonReadListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static IGetNonReadListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1252168830") ? (IBinder) iSurgeon.surgeon$dispatch("-1252168830", new Object[]{this}) : this.mRemote;
            }

            public String getInterfaceDescriptor() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2112310277") ? (String) iSurgeon.surgeon$dispatch("-2112310277", new Object[]{this}) : Stub.DESCRIPTOR;
            }

            @Override // com.taobao.message.common.inter.IGetNonReadListener
            public void onError(String str, String str2) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-450357154")) {
                    iSurgeon.surgeon$dispatch("-450357154", new Object[]{this, str, str2});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onError(str, str2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.taobao.message.common.inter.IGetNonReadListener
            public void onSuccess(int i12) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1522454452")) {
                    iSurgeon.surgeon$dispatch("1522454452", new Object[]{this, Integer.valueOf(i12)});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i12);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSuccess(i12);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.taobao.message.common.inter.IGetNonReadListener
            public void onSuccessData(NonReadNumber nonReadNumber) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-166626164")) {
                    iSurgeon.surgeon$dispatch("-166626164", new Object[]{this, nonReadNumber});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (nonReadNumber != null) {
                        parcelObtain.writeInt(1);
                        nonReadNumber.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSuccessData(nonReadNumber);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGetNonReadListener asInterface(IBinder iBinder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2042630412")) {
                return (IGetNonReadListener) iSurgeon.surgeon$dispatch("2042630412", new Object[]{iBinder});
            }
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGetNonReadListener)) ? new Proxy(iBinder) : (IGetNonReadListener) iInterfaceQueryLocalInterface;
        }

        public static IGetNonReadListener getDefaultImpl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "714305433") ? (IGetNonReadListener) iSurgeon.surgeon$dispatch("714305433", new Object[0]) : Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IGetNonReadListener iGetNonReadListener) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-285843019")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-285843019", new Object[]{iGetNonReadListener})).booleanValue();
            }
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iGetNonReadListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iGetNonReadListener;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "594260248") ? (IBinder) iSurgeon.surgeon$dispatch("594260248", new Object[]{this}) : this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1356758204")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1356758204", new Object[]{this, Integer.valueOf(i12), parcel, parcel2, Integer.valueOf(i13)})).booleanValue();
            }
            if (i12 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onSuccess(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i12 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                onSuccessData(parcel.readInt() != 0 ? NonReadNumber.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i12 != 3) {
                if (i12 != 1598968902) {
                    return super.onTransact(i12, parcel, parcel2, i13);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            onError(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void onError(String str, String str2) throws RemoteException;

    void onSuccess(int i12) throws RemoteException;

    void onSuccessData(NonReadNumber nonReadNumber) throws RemoteException;
}
