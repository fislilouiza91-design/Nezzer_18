package com.taobao.aranger.core.ipc.channel;

import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.mit.IPCMonitor;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseRemoteChannel implements IChannel {
    private void commitIPCState(IPCMonitor.IpcState ipcState, IPCException iPCException, long j, long j2) throws IPCException {
        ipcState.setResult(iPCException != null ? iPCException.getErrorCode() : 0);
        ipcState.setDegrade(MixRemoteChannel.isDegrade);
        ipcState.setCostTime(System.currentTimeMillis() - (j + j2));
        ipcState.setInvokeTime(j2);
        ipcState.commit();
        if (iPCException != null) {
            throw iPCException;
        }
    }

    public final void connect() throws IPCException {
        IPCMonitor.IpcState ipcState = new IPCMonitor.IpcState(6);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            internalConnect();
            e = null;
        } catch (IPCException e) {
            e = e;
        }
        commitIPCState(ipcState, e, jCurrentTimeMillis, 0L);
    }

    public abstract void internalConnect() throws IPCException;

    public abstract Reply internalSendCall(Call call) throws IPCException;

    public final void recycleRemote(List<String> list) throws IPCException {
        IPCException iPCException;
        IPCMonitor.IpcState ipcState = new IPCMonitor.IpcState(4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            internalRecycle(list);
            iPCException = null;
        } catch (IPCException e) {
            iPCException = e;
        }
        commitIPCState(ipcState, iPCException, jCurrentTimeMillis, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007f A[PHI: r3
      0x007f: PHI (r3v4 com.taobao.aranger.exception.IPCException) = 
      (r3v0 com.taobao.aranger.exception.IPCException)
      (r3v6 com.taobao.aranger.exception.IPCException)
      (r3v6 com.taobao.aranger.exception.IPCException)
     binds: [B:12:0x005d, B:14:0x0072, B:16:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Reply sendCall(Call call) throws IPCException {
        IPCMonitor.IpcState ipcState;
        IPCException iPCException;
        IPCException iPCException2;
        Reply reply;
        boolean z;
        int type = call.getServiceWrapper().getType();
        boolean z2 = true;
        if (type == 0) {
            ipcState = new IPCMonitor.IpcState(0);
        } else if (type != 1) {
            ipcState = new IPCMonitor.IpcState(2);
            ipcState.setMethodName(call.getMethodWrapper().getName());
        } else {
            ipcState = new IPCMonitor.IpcState(1);
            ipcState.setMethodName(call.getMethodWrapper().getName());
        }
        IPCMonitor.IpcState ipcState2 = ipcState;
        ipcState2.setServiceName(call.getServiceWrapper().getName());
        long jCurrentTimeMillis = System.currentTimeMillis();
        IPCException iPCException3 = null;
        long invokeTime = 0;
        try {
            Reply replyInternalSendCall = internalSendCall(call);
            try {
                ipcState2.setDataSize(call.getDataSize());
                invokeTime = replyInternalSendCall.getInvokeTime();
                if (replyInternalSendCall.isError()) {
                    iPCException3 = new IPCException(replyInternalSendCall.getErrorCode(), replyInternalSendCall.getErrorMessage());
                    z = (iPCException3.getErrorCode() == 22 && call.isAutoRecover()) ? false : true;
                }
                z2 = z;
                reply = replyInternalSendCall;
                iPCException2 = iPCException3;
            } catch (IPCException e) {
                iPCException = e;
                iPCException3 = replyInternalSendCall;
                iPCException2 = iPCException;
                reply = iPCException3;
            }
        } catch (IPCException e2) {
            iPCException = e2;
        }
        if (!z2) {
            throw iPCException2;
        }
        commitIPCState(ipcState2, iPCException2, jCurrentTimeMillis, invokeTime);
        return reply;
    }
}
