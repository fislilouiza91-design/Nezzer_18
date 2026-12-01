package com.taobao.message.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.IExportMessageBoxService;
import com.taobao.message.common.inter.IGetNonReadListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageBox {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SERVICE_NAME = "com.lazada.msg.LazMessageRemoteService";
    private static volatile IExportMessageBoxService mExportMessageBoxService;

    public interface IServiceBindCallback {
        void callback();
    }

    public static void addAllNonReadNumberListener(Context context, final IGetNonReadListener iGetNonReadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799154535")) {
            iSurgeon.surgeon$dispatch("-1799154535", new Object[]{context, iGetNonReadListener});
        } else {
            if (context == null || iGetNonReadListener == null) {
                return;
            }
            ensureServiceBinded(context, new IServiceBindCallback() { // from class: com.taobao.message.aidl.MessageBox.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.aidl.MessageBox.IServiceBindCallback
                public void callback() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-987784566")) {
                        iSurgeon2.surgeon$dispatch("-987784566", new Object[]{this});
                    } else if (MessageBox.mExportMessageBoxService != null) {
                        try {
                            MessageBox.mExportMessageBoxService.addAllNonReadNumberListener(iGetNonReadListener);
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    public static void allNonReadNumber(Context context, final IGetNonReadListener iGetNonReadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202200380")) {
            iSurgeon.surgeon$dispatch("202200380", new Object[]{context, iGetNonReadListener});
        } else {
            if (context == null || iGetNonReadListener == null) {
                return;
            }
            ensureServiceBinded(context, new IServiceBindCallback() { // from class: com.taobao.message.aidl.MessageBox.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.aidl.MessageBox.IServiceBindCallback
                public void callback() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1998901816")) {
                        iSurgeon2.surgeon$dispatch("-1998901816", new Object[]{this});
                        return;
                    }
                    if (MessageBox.mExportMessageBoxService == null) {
                        try {
                            iGetNonReadListener.onError(null, null);
                            return;
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    try {
                        MessageBox.mExportMessageBoxService.allNonReadNumber(iGetNonReadListener);
                    } catch (RemoteException e13) {
                        e13.printStackTrace();
                        try {
                            iGetNonReadListener.onError(null, e13.getMessage());
                        } catch (RemoteException e14) {
                            e14.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    private static void ensureServiceBinded(Context context, final IServiceBindCallback iServiceBindCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4029866")) {
            iSurgeon.surgeon$dispatch("4029866", new Object[]{context, iServiceBindCallback});
            return;
        }
        if (mExportMessageBoxService != null) {
            iServiceBindCallback.callback();
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, SERVICE_NAME);
        try {
            context.bindService(intent, new ServiceConnection() { // from class: com.taobao.message.aidl.MessageBox.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1637486306")) {
                        iSurgeon2.surgeon$dispatch("-1637486306", new Object[]{this, componentName, iBinder});
                        return;
                    }
                    try {
                        IExportMessageBoxService unused = MessageBox.mExportMessageBoxService = (IExportMessageBoxService) iBinder;
                    } catch (Exception unused2) {
                        IExportMessageBoxService unused3 = MessageBox.mExportMessageBoxService = null;
                    }
                    iServiceBindCallback.callback();
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1522436161")) {
                        iSurgeon2.surgeon$dispatch("1522436161", new Object[]{this, componentName});
                    } else {
                        IExportMessageBoxService unused = MessageBox.mExportMessageBoxService = null;
                        iServiceBindCallback.callback();
                    }
                }
            }, 1);
        } catch (Exception e12) {
            e12.printStackTrace();
            iServiceBindCallback.callback();
        }
    }

    public static void removeAllNonReadNumberListener(Context context, final IGetNonReadListener iGetNonReadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131652220")) {
            iSurgeon.surgeon$dispatch("-131652220", new Object[]{context, iGetNonReadListener});
        } else {
            if (context == null || iGetNonReadListener == null) {
                return;
            }
            ensureServiceBinded(context, new IServiceBindCallback() { // from class: com.taobao.message.aidl.MessageBox.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.aidl.MessageBox.IServiceBindCallback
                public void callback() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1493343191")) {
                        iSurgeon2.surgeon$dispatch("-1493343191", new Object[]{this});
                    } else if (MessageBox.mExportMessageBoxService != null) {
                        try {
                            MessageBox.mExportMessageBoxService.removeAllNonReadNumberListener(iGetNonReadListener);
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    public static void totalNonReadNumber(Context context, final IGetNonReadListener iGetNonReadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211381793")) {
            iSurgeon.surgeon$dispatch("-211381793", new Object[]{context, iGetNonReadListener});
        } else {
            if (context == null || iGetNonReadListener == null) {
                return;
            }
            ensureServiceBinded(context, new IServiceBindCallback() { // from class: com.taobao.message.aidl.MessageBox.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.aidl.MessageBox.IServiceBindCallback
                public void callback() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1790506855")) {
                        iSurgeon2.surgeon$dispatch("1790506855", new Object[]{this});
                        return;
                    }
                    if (MessageBox.mExportMessageBoxService == null) {
                        try {
                            iGetNonReadListener.onError(null, null);
                            return;
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    try {
                        MessageBox.mExportMessageBoxService.totalNonReadNumber(iGetNonReadListener);
                    } catch (RemoteException e13) {
                        e13.printStackTrace();
                        try {
                            iGetNonReadListener.onError(null, e13.getMessage());
                        } catch (RemoteException e14) {
                            e14.printStackTrace();
                        }
                    }
                }
            });
        }
    }
}
