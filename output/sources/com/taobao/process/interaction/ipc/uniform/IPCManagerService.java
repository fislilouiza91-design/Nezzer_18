package com.taobao.process.interaction.ipc.uniform;

import android.os.RemoteException;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.taobao.process.interaction.api.LocalCallManager;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.data.IPCParameter;
import com.taobao.process.interaction.data.IPCResult;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import com.taobao.process.interaction.utils.executor.RVExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCManagerService extends IIPCManager.Stub {
    private static final String TAG = "IPCManagerService";
    private LocalCallManager localCallManager;

    @Override // com.taobao.process.interaction.ipc.uniform.IIPCManager
    public IPCResult call(final IPCParameter iPCParameter) throws RemoteException {
        if (!TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC.equals(iPCParameter.threadType)) {
            return this.localCallManager.call(iPCParameter);
        }
        ((RVExecutorService) PRProxy.get(RVExecutorService.class)).getExecutor(ExecutorType.WORKER).execute(new Runnable() { // from class: com.taobao.process.interaction.ipc.uniform.IPCManagerService.1
            @Override // java.lang.Runnable
            public void run() {
                IPCManagerService.this.localCallManager.call(iPCParameter);
            }
        });
        IPCResult iPCResult = new IPCResult();
        iPCResult.serType = (byte) 2;
        iPCResult.resultMsg = "Async call";
        return iPCResult;
    }

    public void setLocalCallManager(LocalCallManager localCallManager) {
        this.localCallManager = localCallManager;
    }
}
