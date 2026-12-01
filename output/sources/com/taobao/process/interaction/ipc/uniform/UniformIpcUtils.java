package com.taobao.process.interaction.ipc.uniform;

import android.content.Context;
import android.util.Log;
import com.taobao.process.interaction.api.IPCContextManager;
import com.taobao.process.interaction.api.ServiceBeanManager;
import com.taobao.process.interaction.data.IPCApiFactory;
import com.taobao.process.interaction.utils.log.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UniformIpcUtils {
    public static final String TAG = "UniformIpcUtils";
    private static IPCContextManager mIpcContextManager;
    private static IIPCManager mIpcManager;

    public static IPCContextManager getIpcContextManager() {
        if (mIpcContextManager == null) {
            synchronized (UniformIpcUtils.class) {
                try {
                    if (mIpcContextManager == null) {
                        try {
                            mIpcContextManager = IPCApiFactory.getIPCContextManager();
                        } catch (Throwable th2) {
                            PLogger.e(TAG, Log.getStackTraceString(th2));
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return mIpcContextManager;
    }

    public static IIPCManager getIpcManager() {
        if (mIpcManager == null) {
            synchronized (UniformIpcUtils.class) {
                try {
                    if (mIpcManager == null) {
                        try {
                            mIpcManager = IPCApiFactory.getIPCManager();
                        } catch (Throwable th2) {
                            PLogger.e(TAG, Log.getStackTraceString(th2));
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return mIpcManager;
    }

    public static ServiceBeanManager getServiceBeanManager() {
        IPCContextManager ipcContextManager = getIpcContextManager();
        if (ipcContextManager != null) {
            return ipcContextManager.getServiceBeanManager();
        }
        return null;
    }

    public static void init(Context context, IIPCManager iIPCManager) {
        IPCContextManager ipcContextManager = getIpcContextManager();
        if (ipcContextManager != null) {
            ipcContextManager.init(context, iIPCManager);
        }
    }
}
