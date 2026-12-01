package com.taobao.accs.windvane;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.taobao.windvane.extra.jsbridge.WVACCSService;
import androidx.annotation.Keep;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.browser.ipc.ConnectInfoWrapper;
import com.taobao.browser.ipc.ExtraInfoWrapper;
import com.taobao.browser.ipc.ProcessUtils;
import com.taobao.browser.ipc.RemoteAccsStub;
import com.taobao.browser.ipc.RemoteWVACCSService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class BrowserACCSService extends WVACCSService {
    private static final String TAG = "BrowserACCSService";
    private InsideConnection mConnection;
    private volatile boolean mIsBinding;
    private volatile boolean mIsConnect;
    private RemoteAccsStub mStub = null;

    public class InsideConnection implements ServiceConnection {
        public InsideConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.d(BrowserACCSService.TAG, "onServiceConnected", new Object[0]);
            BrowserACCSService.this.mStub = RemoteAccsStub.Stub.asInterface(iBinder);
            BrowserACCSService.this.mIsConnect = true;
            BrowserACCSService.this.mIsBinding = false;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            BrowserACCSService.this.mIsConnect = false;
            BrowserACCSService.this.mIsBinding = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void checkConnection() {
        if (this.mStub == null || !this.mIsConnect) {
            if (this.mIsBinding) {
                return;
            }
            try {
                if (ProcessUtils.isMainProcess(this)) {
                    if (ProcessUtils.isProcessAlive(this, getPackageName() + ":wml1")) {
                        ALog.d(TAG, "Begin to bind sub process", new Object[0]);
                        this.mIsBinding = true;
                        this.mConnection = new InsideConnection();
                        Intent intent = new Intent();
                        intent.setClass(this, RemoteWVACCSService.class);
                        startService(intent);
                        bindService(intent, this.mConnection, 1);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        if (ProcessUtils.isMainProcess(this)) {
            if (ProcessUtils.isProcessAlive(this, getPackageName() + ":wml1")) {
                if (this.mStub == null || !this.mIsConnect) {
                    checkConnection();
                } else {
                    try {
                        ALog.d(TAG, "Transform onConnected()", new Object[0]);
                        this.mStub.onConnected(new ConnectInfoWrapper(connectInfo));
                    } catch (Throwable th) {
                        ALog.e(TAG, "onConnected error:", th, new Object[0]);
                    }
                }
            }
        }
        ALog.e(TAG, "onConnected()", new Object[0]);
        super.onConnected(connectInfo);
    }

    public void onCreate() {
        super.onCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (ProcessUtils.isMainProcess(this)) {
            if (ProcessUtils.isProcessAlive(this, getPackageName() + ":wml1")) {
                if (this.mStub == null || !this.mIsConnect) {
                    checkConnection();
                } else {
                    try {
                        ALog.d(TAG, "Transform onData()", new Object[0]);
                        try {
                            this.mStub.onData(str, str2, str3, bArr, new ExtraInfoWrapper(extraInfo));
                            str = str;
                            str2 = str2;
                            str3 = str3;
                            bArr = bArr;
                        } catch (Throwable th) {
                            th = th;
                            str = str;
                            str2 = str2;
                            str3 = str3;
                            bArr = bArr;
                            ALog.e(TAG, "onData error:", th, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        super.onData(str, str2, str3, bArr, extraInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        if (ProcessUtils.isMainProcess(this)) {
            if (ProcessUtils.isProcessAlive(this, getPackageName() + ":wml1")) {
                if (this.mStub == null || !this.mIsConnect) {
                    checkConnection();
                } else {
                    try {
                        ALog.d(TAG, "Transform onDisconnected()", new Object[0]);
                        this.mStub.onDisconnected(new ConnectInfoWrapper(connectInfo));
                    } catch (Throwable th) {
                        ALog.e(TAG, "onDisconnected error:", th, new Object[0]);
                    }
                }
            }
        }
        ALog.e(TAG, "onDisconnected()", new Object[0]);
        super.onDisconnected(connectInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int onStartCommand(Intent intent, int i, int i2) {
        checkConnection();
        return super/*com.taobao.accs.base.TaoBaseService*/.onStartCommand(intent, i, i2);
    }
}
