package com.taobao.process.interaction.ipc.uniform;

import android.content.Context;
import com.taobao.process.interaction.api.IPCCallManager;
import com.taobao.process.interaction.api.IPCContextManager;
import com.taobao.process.interaction.api.LocalCallManager;
import com.taobao.process.interaction.api.ServiceBeanManager;
import com.taobao.process.interaction.utils.log.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCContextManagerImpl implements IPCContextManager {
    private static final String TAG = "IPCContextManagerImpl";
    private Context context;
    private IIPCManager iIpcManager;
    private IPCCallManager ipcCallManager;
    private LocalCallManager localCallManager;
    private ServiceBeanManager serviceBeanManager;

    @Override // com.taobao.process.interaction.api.IPCContextManager
    public IPCCallManager getIpcCallManager() {
        IPCCallManager iPCCallManager = this.ipcCallManager;
        if (iPCCallManager != null) {
            return iPCCallManager;
        }
        synchronized (this) {
            try {
                IPCCallManager iPCCallManager2 = this.ipcCallManager;
                if (iPCCallManager2 != null) {
                    return iPCCallManager2;
                }
                IPCCallManagerImpl iPCCallManagerImpl = new IPCCallManagerImpl();
                this.ipcCallManager = iPCCallManagerImpl;
                return iPCCallManagerImpl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.process.interaction.api.IPCContextManager
    public LocalCallManager getLocalCallManager() {
        LocalCallManager localCallManager = this.localCallManager;
        if (localCallManager != null) {
            return localCallManager;
        }
        synchronized (this) {
            try {
                LocalCallManager localCallManager2 = this.localCallManager;
                if (localCallManager2 != null) {
                    return localCallManager2;
                }
                LocalCallManagerImpl localCallManagerImpl = new LocalCallManagerImpl(getServiceBeanManager());
                this.localCallManager = localCallManagerImpl;
                return localCallManagerImpl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.process.interaction.api.IPCContextManager
    public ServiceBeanManager getServiceBeanManager() {
        ServiceBeanManager serviceBeanManager = this.serviceBeanManager;
        if (serviceBeanManager != null) {
            return serviceBeanManager;
        }
        synchronized (this) {
            try {
                ServiceBeanManager serviceBeanManager2 = this.serviceBeanManager;
                if (serviceBeanManager2 != null) {
                    return serviceBeanManager2;
                }
                ServiceBeanManagerImpl serviceBeanManagerImpl = new ServiceBeanManagerImpl();
                this.serviceBeanManager = serviceBeanManagerImpl;
                return serviceBeanManagerImpl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.process.interaction.api.IPCContextManager
    public void init(Context context, IIPCManager iIPCManager) {
        this.context = context;
        context.getClass();
        this.iIpcManager = iIPCManager;
        getIpcCallManager().setIIPCManager(this.iIpcManager);
        IIPCManager iIPCManager2 = this.iIpcManager;
        if (iIPCManager2 instanceof IPCManagerService) {
            ((IPCManagerService) iIPCManager2).setLocalCallManager(getLocalCallManager());
        }
    }

    @Override // com.taobao.process.interaction.api.IPCContextManager
    public synchronized void resetIIPCManager() {
        PLogger.d(TAG, "IPCContextManagerImpl resetIIPCManager !");
        this.iIpcManager = null;
        getIpcCallManager().setIIPCManager(null);
        PLogger.d(TAG, "IPCContextManagerImpl [resetIIPCManager] reset iIpcManager to null.");
    }
}
