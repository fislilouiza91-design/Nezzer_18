package com.taobao.process.interaction.service;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.taobao.process.interaction.IpcChannelManager;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.process.interaction.ipc.uniform.IIPCManager;
import com.taobao.process.interaction.ipc.uniform.IIpcChannel;
import com.taobao.process.interaction.ipc.uniform.UniformIpcUtils;
import com.taobao.process.interaction.lifecycle.MainProcessLifeManager;
import com.taobao.process.interaction.utils.log.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteCallService extends Service {
    private static final String TAG = "RemoteCallService";
    private IIPCManager mIpcManager;

    public class InsideConnection implements ServiceConnection {
        int mPid;
        int mTargetIndex;

        public InsideConnection(int i, int i2) {
            this.mTargetIndex = i2;
            this.mPid = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            PLogger.d(RemoteCallService.TAG, "Finish main->sub connect:" + this.mTargetIndex);
            IpcChannelManager.getInstance().registerClientChannel((long) this.mTargetIndex, IIpcChannel.Stub.asInterface(iBinder));
            try {
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.taobao.process.interaction.service.RemoteCallService.InsideConnection.1
                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        MainProcessLifeManager.getInstance().onProcessDestroyed(InsideConnection.this.mPid);
                    }
                }, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            IpcChannelManager.getInstance().unRegisterClientChannel(this.mTargetIndex);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(final Intent intent) {
        new Thread(new Runnable() { // from class: com.taobao.process.interaction.service.RemoteCallService.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intExtra = intent.getIntExtra(IpcMessageConstants.EXTRA_LPID, 0);
                    int intExtra2 = intent.getIntExtra(IpcMessageConstants.EXTRA_PID, 0);
                    if (intExtra == 1) {
                        RemoteCallService.this.bindService(new Intent(RemoteCallService.this, (Class<?>) RemoteStubService.RemoteStubService1.class), RemoteCallService.this.new InsideConnection(intExtra2, intExtra), 1);
                        return;
                    }
                    if (intExtra == 2) {
                        RemoteCallService.this.bindService(new Intent(RemoteCallService.this, (Class<?>) RemoteStubService.RemoteStubService2.class), RemoteCallService.this.new InsideConnection(intExtra2, intExtra), 1);
                        return;
                    }
                    if (intExtra == 3) {
                        RemoteCallService.this.bindService(new Intent(RemoteCallService.this, (Class<?>) RemoteStubService.RemoteStubService3.class), RemoteCallService.this.new InsideConnection(intExtra2, intExtra), 1);
                    } else if (intExtra == 4) {
                        RemoteCallService.this.bindService(new Intent(RemoteCallService.this, (Class<?>) RemoteStubService.RemoteStubService4.class), RemoteCallService.this.new InsideConnection(intExtra2, intExtra), 1);
                    } else {
                        if (intExtra != 5) {
                            return;
                        }
                        RemoteCallService.this.bindService(new Intent(RemoteCallService.this, (Class<?>) RemoteStubService.RemoteStubService5.class), RemoteCallService.this.new InsideConnection(intExtra2, intExtra), 1);
                    }
                } catch (Exception unused) {
                }
            }
        }).start();
        return (IBinder) this.mIpcManager;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        IIPCManager ipcManager = UniformIpcUtils.getIpcManager();
        this.mIpcManager = ipcManager;
        UniformIpcUtils.init(this, ipcManager);
    }
}
