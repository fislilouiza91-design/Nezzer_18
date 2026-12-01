package com.taobao.process.interaction.ipc.uniform;

import android.os.DeadObjectException;
import com.taobao.process.interaction.data.IPCParameter;
import com.taobao.process.interaction.data.IPCResult;
import com.taobao.process.interaction.data.IPCResultDesc;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCCallable {
    private static final String TAG = "IPCCallable";
    private Lock callLock = new ReentrantLock();
    private IIPCManager ipcManager;

    public IPCCallable(IIPCManager iIPCManager) {
        this.ipcManager = iIPCManager;
    }

    public IPCResult call(IPCParameter iPCParameter) {
        try {
            this.callLock.lock();
            try {
                IPCResult iPCResultCall = this.ipcManager.call(iPCParameter);
                this.callLock.unlock();
                if (iPCResultCall != null) {
                    return iPCResultCall;
                }
                throw new IllegalStateException("remote return ipcResult is null!");
            } catch (Throwable th) {
                this.callLock.unlock();
                throw th;
            }
        } catch (Exception e) {
            PLogger.e(TAG, "IPCCallable call exception!", e);
            IPCResult iPCResult = new IPCResult();
            if (e instanceof DeadObjectException) {
                iPCResult.resultCode = 201;
                iPCResult.resultMsg = IPCResultDesc.DEAD_OBJECT_MSG;
            } else {
                iPCResult.resultCode = 200;
                iPCResult.resultMsg = e.getMessage();
            }
            return iPCResult;
        }
    }
}
