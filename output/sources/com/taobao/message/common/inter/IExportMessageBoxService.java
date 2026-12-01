package com.taobao.message.common.inter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IExportMessageBoxService extends IInterface {

    public static class Default implements IExportMessageBoxService {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.common.inter.IExportMessageBoxService
        public void addAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1391789889")) {
                iSurgeon.surgeon$dispatch("1391789889", new Object[]{this, iGetNonReadListener});
            }
        }

        @Override // com.taobao.message.common.inter.IExportMessageBoxService
        public void allNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-803925178")) {
                iSurgeon.surgeon$dispatch("-803925178", new Object[]{this, iGetNonReadListener});
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1809618465")) {
                return (IBinder) iSurgeon.surgeon$dispatch("1809618465", new Object[]{this});
            }
            return null;
        }

        @Override // com.taobao.message.common.inter.IExportMessageBoxService
        public void removeAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1646680830")) {
                iSurgeon.surgeon$dispatch("1646680830", new Object[]{this, iGetNonReadListener});
            }
        }

        @Override // com.taobao.message.common.inter.IExportMessageBoxService
        public void totalNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-934953917")) {
                iSurgeon.surgeon$dispatch("-934953917", new Object[]{this, iGetNonReadListener});
            }
        }
    }

    public static abstract class Stub extends Binder implements IExportMessageBoxService {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final String DESCRIPTOR = "com.taobao.message.common.inter.IExportMessageBoxService";
        static final int TRANSACTION_addAllNonReadNumberListener = 3;
        static final int TRANSACTION_allNonReadNumber = 2;
        static final int TRANSACTION_removeAllNonReadNumberListener = 4;
        static final int TRANSACTION_totalNonReadNumber = 1;

        public static class Proxy implements IExportMessageBoxService {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static IExportMessageBoxService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.taobao.message.common.inter.IExportMessageBoxService
            public void addAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1124531648")) {
                    iSurgeon.surgeon$dispatch("1124531648", new Object[]{this, iGetNonReadListener});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGetNonReadListener != null ? iGetNonReadListener.asBinder() : null);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().addAllNonReadNumberListener(iGetNonReadListener);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.taobao.message.common.inter.IExportMessageBoxService
            public void allNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1665386969")) {
                    iSurgeon.surgeon$dispatch("-1665386969", new Object[]{this, iGetNonReadListener});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGetNonReadListener != null ? iGetNonReadListener.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().allNonReadNumber(iGetNonReadListener);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1134071230") ? (IBinder) iSurgeon.surgeon$dispatch("-1134071230", new Object[]{this}) : this.mRemote;
            }

            public String getInterfaceDescriptor() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1049533115") ? (String) iSurgeon.surgeon$dispatch("1049533115", new Object[]{this}) : Stub.DESCRIPTOR;
            }

            @Override // com.taobao.message.common.inter.IExportMessageBoxService
            public void removeAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1669177313")) {
                    iSurgeon.surgeon$dispatch("-1669177313", new Object[]{this, iGetNonReadListener});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGetNonReadListener != null ? iGetNonReadListener.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().removeAllNonReadNumberListener(iGetNonReadListener);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.taobao.message.common.inter.IExportMessageBoxService
            public void totalNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "128953060")) {
                    iSurgeon.surgeon$dispatch("128953060", new Object[]{this, iGetNonReadListener});
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGetNonReadListener != null ? iGetNonReadListener.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().totalNonReadNumber(iGetNonReadListener);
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

        public static IExportMessageBoxService asInterface(IBinder iBinder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "21890444")) {
                return (IExportMessageBoxService) iSurgeon.surgeon$dispatch("21890444", new Object[]{iBinder});
            }
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IExportMessageBoxService)) ? new Proxy(iBinder) : (IExportMessageBoxService) iInterfaceQueryLocalInterface;
        }

        public static IExportMessageBoxService getDefaultImpl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-433435489") ? (IExportMessageBoxService) iSurgeon.surgeon$dispatch("-433435489", new Object[0]) : Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IExportMessageBoxService iExportMessageBoxService) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "866091141")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("866091141", new Object[]{iExportMessageBoxService})).booleanValue();
            }
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iExportMessageBoxService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iExportMessageBoxService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1590573096") ? (IBinder) iSurgeon.surgeon$dispatch("-1590573096", new Object[]{this}) : this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-674574852")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-674574852", new Object[]{this, Integer.valueOf(i12), parcel, parcel2, Integer.valueOf(i13)})).booleanValue();
            }
            if (i12 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                totalNonReadNumber(IGetNonReadListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i12 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                allNonReadNumber(IGetNonReadListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i12 == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                addAllNonReadNumberListener(IGetNonReadListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i12 != 4) {
                if (i12 != 1598968902) {
                    return super.onTransact(i12, parcel, parcel2, i13);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            removeAllNonReadNumberListener(IGetNonReadListener.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void addAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException;

    void allNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException;

    void removeAllNonReadNumberListener(IGetNonReadListener iGetNonReadListener) throws RemoteException;

    void totalNonReadNumber(IGetNonReadListener iGetNonReadListener) throws RemoteException;
}
