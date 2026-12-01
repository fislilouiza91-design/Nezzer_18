package com.taobao.process.interaction.ipc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.process.interaction.api.IPCContextManager;
import com.taobao.process.interaction.api.IpcInitiator;
import com.taobao.process.interaction.api.MonitorService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.ipc.uniform.IIPCManager;
import com.taobao.process.interaction.ipc.uniform.UniformIpcUtils;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import com.taobao.process.interaction.utils.executor.RVExecutorService;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteCallClient {
    private static final String TAG = "RemoteCallClient";
    private static IpcCallClientHelper sIpcCallClientHelper;
    private static AtomicBoolean ipcInited = new AtomicBoolean(false);
    private static boolean hasPrepared = false;
    private static boolean sIsMainProcessAlive = false;

    public static class IpcCallConn implements ServiceConnection {
        private IIPCManager ipcManager = null;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            PLogger.d(RemoteCallClient.TAG, "IpcCallClientHelper onServiceConnected");
            if (iBinder == null) {
                RemoteCallClient.sIpcCallClientHelper.rebind();
                return;
            }
            try {
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.taobao.process.interaction.ipc.RemoteCallClient.IpcCallConn.1
                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        PLogger.e(RemoteCallClient.TAG, "Main process has dead");
                        boolean unused = RemoteCallClient.sIsMainProcessAlive = false;
                    }
                }, 0);
            } catch (Exception unused) {
            }
            this.ipcManager = IIPCManager.Stub.asInterface(iBinder);
            RemoteCallClient.sIpcCallClientHelper.setBind(true);
            try {
                UniformIpcUtils.init(ProcessUtils.getContext(), this.ipcManager);
                PLogger.d(RemoteCallClient.TAG, "IpcCallClientHelper startInit ipcManager " + this.ipcManager);
            } catch (Exception e12) {
                PLogger.d(RemoteCallClient.TAG, "IpcCallClientHelper startInit error " + Log.getStackTraceString(e12));
            }
            RemoteCallClient.ipcInited.set(true);
            synchronized (RemoteCallClient.class) {
                RemoteCallClient.class.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            PLogger.d(RemoteCallClient.TAG, "IpcCallClientHelper onServiceDisconnected");
            this.ipcManager = null;
            RemoteCallClient.sIpcCallClientHelper.setBind(false);
            RemoteCallClient.sIpcCallClientHelper.rebind();
            RemoteCallClient.ipcInited.set(false);
        }
    }

    public static <T> T getIpcProxy(Class<T> cls) throws IllegalStateException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            IpcCallClientHelper ipcCallClientHelper = sIpcCallClientHelper;
            if (ipcCallClientHelper == null || !ipcCallClientHelper.isBind()) {
                throw new IllegalStateException("IpcCallClientHelper.getIpcProxy should not call on main thread!!!");
            }
            PLogger.w(TAG, "IpcCallClientHelper.getIpcProxy should not call on main thread!!!");
        }
        if (!TextUtils.isEmpty(Thread.currentThread().getName()) && Thread.currentThread().getName().startsWith("launcher-")) {
            throw new IllegalStateException("IpcCallClientHelper.getIpcProxy should not call on launcher thread!!!");
        }
        if (!sIsMainProcessAlive) {
            if (!ProcessUtils.isMainProcessAlive(ProcessUtils.getContext())) {
                ((MonitorService) PRProxy.get(MonitorService.class)).monitorError("Main Process has dead, cancel this request");
                throw new IllegalStateException("Main Process has dead, cancel this request");
            }
            sIsMainProcessAlive = true;
        }
        waitBindedIfNeed();
        waitIpcIfNeed();
        IPCContextManager ipcContextManager = UniformIpcUtils.getIpcContextManager();
        if (ipcContextManager == null || ipcContextManager.getIpcCallManager() == null) {
            return null;
        }
        return (T) ipcContextManager.getIpcCallManager().getIpcProxy(cls);
    }

    public static boolean isBind() {
        IpcCallClientHelper ipcCallClientHelper = sIpcCallClientHelper;
        return ipcCallClientHelper != null && ipcCallClientHelper.isBind();
    }

    public static synchronized void prepare() {
        if (ProcessUtils.isMainProcess()) {
            PLogger.e(TAG, "IpcCallClientHelper must be in lite process. " + Log.getStackTraceString(new Throwable()));
        } else {
            if (hasPrepared) {
                return;
            }
            hasPrepared = true;
            ipcInited.set(false);
            PLogger.d(TAG, "IpcCallClientHelper prepare");
            sIpcCallClientHelper = new IpcCallClientHelper(((IpcInitiator) PRProxy.get(IpcInitiator.class)).getRemoteCallClass(), new IpcCallConn());
            ((RVExecutorService) PRProxy.get(RVExecutorService.class)).getExecutor(ExecutorType.NORMAL).execute(new Runnable() { // from class: com.taobao.process.interaction.ipc.RemoteCallClient.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ProcessUtils.isMainProcessAlive(ProcessUtils.getContext())) {
                        boolean unused = RemoteCallClient.sIsMainProcessAlive = true;
                    } else {
                        boolean unused2 = RemoteCallClient.sIsMainProcessAlive = false;
                    }
                    if (RemoteCallClient.sIsMainProcessAlive) {
                        RemoteCallClient.sIpcCallClientHelper.bind();
                    }
                }
            });
            PLogger.d(TAG, "IpcCallClientHelper prepare finish");
        }
    }

    private static void waitBindedIfNeed() {
        IpcCallClientHelper ipcCallClientHelper = sIpcCallClientHelper;
        if (ipcCallClientHelper == null) {
            PLogger.e(TAG, "IpcCallClientHelper waitBindedIfNeed but sIpcCallClientHelper is null");
            return;
        }
        if (ipcCallClientHelper.isBind()) {
            return;
        }
        synchronized (RemoteCallClient.class) {
            if (!sIpcCallClientHelper.isBind()) {
                if (!sIpcCallClientHelper.bind()) {
                    PLogger.e(TAG, "IpcCallClientHelper bind failed!!!");
                    return;
                }
                try {
                    PLogger.d(TAG, "IpcCallClientHelper begin wait bind");
                    RemoteCallClient.class.wait();
                    PLogger.d(TAG, "IpcCallClientHelper end wait bind");
                } catch (Exception e12) {
                    PLogger.e(TAG, "IpcCallClientHelper wait error " + Log.getStackTraceString(e12));
                }
            }
        }
    }

    private static void waitIpcIfNeed() {
        if (sIpcCallClientHelper == null) {
            PLogger.d(TAG, "IpcCallClientHelper not need waitIpcIfNeed");
            return;
        }
        if (ipcInited.get()) {
            return;
        }
        synchronized (RemoteCallClient.class) {
            if (!ipcInited.get()) {
                try {
                    PLogger.d(TAG, "IpcCallClientHelper begin wait ipc");
                    RemoteCallClient.class.wait();
                    PLogger.d(TAG, "IpcCallClientHelper end wait ipc");
                } catch (Exception e12) {
                    PLogger.e(TAG, "IpcCallClientHelper wait ipc error " + Log.getStackTraceString(e12));
                }
            }
        }
    }
}
