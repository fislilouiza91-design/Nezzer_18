package com.taobao.process.interaction.data;

import com.taobao.process.interaction.api.IPCContextManager;
import com.taobao.process.interaction.ipc.uniform.IIPCManager;
import com.taobao.process.interaction.ipc.uniform.IPCContextManagerImpl;
import com.taobao.process.interaction.ipc.uniform.IPCManagerService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class IPCApiFactory {
    private static final String IPC_MANAGER_CLASS = IPCManagerService.class.getCanonicalName();
    private static final String IPC_CONTEXT_MNG_CLASS = IPCContextManagerImpl.class.getCanonicalName();

    public static final IPCContextManager getIPCContextManager() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (IPCContextManager) Class.forName(IPC_CONTEXT_MNG_CLASS).newInstance();
    }

    public static final IIPCManager getIPCManager() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (IIPCManager) Class.forName(IPC_MANAGER_CLASS).newInstance();
    }
}
