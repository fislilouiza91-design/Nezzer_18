package com.taobao.process.interaction.ipc.uniform;

import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.process.interaction.api.IPCCallManager;
import com.taobao.process.interaction.api.IPCRetryHandler;
import com.taobao.process.interaction.api.MonitorService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.data.IPCException;
import com.taobao.process.interaction.data.IPCParameter;
import com.taobao.process.interaction.data.IPCResult;
import com.taobao.process.interaction.data.IPCResultDesc;
import com.taobao.process.interaction.data.RemoteCallArgs;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.log.PLogger;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCCallManagerImpl implements IPCCallManager {
    private static final String TAG = "IPCCallManagerImpl";
    private IIPCManager ipcManager;
    private IPCRetryHandler ipcRetryHandler;

    public class IPCCallProxyHandler implements InvocationHandler {
        private IPCCallProxyHandler() {
        }

        private Object doInvoke(Method method, Object[] objArr, int i) throws IOException, ClassNotFoundException {
            if (IPCCallManagerImpl.this.ipcManager == null) {
                PLogger.d(IPCCallManagerImpl.TAG, "IPCCallManagerImpl IPCCallProxyHandler#invoke, ipcManager==null.");
                IPCException iPCException = new IPCException("You must set IIPCManager. example: IPCCallManager#setIIPCManager");
                iPCException.errorCode = 2;
                iPCException.errorMsg = IPCResultDesc.IPC_NO_BINDER_MSG;
                if (IPCCallManagerImpl.this.ipcRetryHandler == null || !IPCCallManagerImpl.this.ipcRetryHandler.retryIPCCall(method, objArr, iPCException, i)) {
                    throw iPCException;
                }
                if (IPCCallManagerImpl.this.ipcManager == null) {
                    PLogger.w(IPCCallManagerImpl.TAG, "IPCCallManagerImpl IPCCallProxyHandler#invoke, retry later, ipcManager still is null.");
                    throw iPCException;
                }
            }
            PLogger.d(IPCCallManagerImpl.TAG, "doInvoke: " + method);
            for (Object obj : objArr) {
                PLogger.e(IPCCallManagerImpl.TAG, "args:" + obj);
            }
            Class<?> declaringClass = method.getDeclaringClass();
            Class<?>[] parameterTypes = method.getParameterTypes();
            IPCParameter iPCParameter = new IPCParameter();
            iPCParameter.startTime = String.valueOf(SystemClock.elapsedRealtime());
            iPCParameter.className = declaringClass.getName();
            iPCParameter.methodName = method.getName();
            iPCParameter.returnType = method.getReturnType().getName();
            iPCParameter.threadType = "sync";
            iPCParameter.paramTypes = new String[parameterTypes.length];
            if (IPCCallManagerImpl.this.jugeParamsSupportParcelable(parameterTypes)) {
                iPCParameter.serType = (byte) 2;
                iPCParameter.paramTypes[0] = parameterTypes[0].getName();
                iPCParameter.paramValues = new ArrayList(iPCParameter.paramTypes.length);
                iPCParameter.parcelable = (Parcelable) objArr[0];
            } else {
                IPCCallManagerImpl.this.fillParams(objArr, parameterTypes, iPCParameter);
            }
            int parcelSizeInBytes = ProcessUtils.getParcelSizeInBytes(iPCParameter);
            Parcelable parcelable = iPCParameter.parcelable;
            if (parcelable == null || !(parcelable instanceof RemoteCallArgs)) {
                PLogger.e(IPCCallManagerImpl.TAG, "IPCCallManagerImpl start ipc call. ipcParameter=[" + iPCParameter.toString() + "], size:" + parcelSizeInBytes);
            } else {
                String methodName = ((RemoteCallArgs) parcelable).getMethodName();
                PLogger.e(IPCCallManagerImpl.TAG, "Async IPCCallManagerImpl start ipc call. ipcParameter=[" + methodName + "], size:" + parcelSizeInBytes);
                if (!TextUtils.isEmpty(methodName) && ("sendNormal".equals(methodName) || "toUTNormal".equals(methodName))) {
                    iPCParameter.threadType = "async";
                }
            }
            Object obj2 = objArr[0];
            if (obj2 == null || !(obj2 instanceof RemoteCallArgs)) {
                ((MonitorService) PRProxy.get(MonitorService.class)).monitorApiCallCount("default", parcelSizeInBytes);
            } else {
                ((MonitorService) PRProxy.get(MonitorService.class)).monitorApiCallCount(((RemoteCallArgs) objArr[0]).getClassName() + " " + ((RemoteCallArgs) objArr[0]).getMethodName(), parcelSizeInBytes);
            }
            IPCResult iPCResultCall = new IPCCallable(IPCCallManagerImpl.this.ipcManager).call(iPCParameter);
            try {
                if (iPCResultCall == null) {
                    throw new IPCException(106, IPCResultDesc.RETURN_IPCRESULT_IS_NULL_MSG);
                }
                if (iPCResultCall.resultCode != 0) {
                    throw new IPCException(iPCResultCall.resultCode, iPCResultCall.resultMsg);
                }
                if (method.getGenericReturnType() == Void.TYPE) {
                    return null;
                }
                return iPCResultCall.serType == 2 ? iPCResultCall.parcelable : ObjSerializUtil.deserializ(iPCResultCall.resultValue, method.getReturnType().getClassLoader());
            } catch (IPCException e) {
                if (IPCCallManagerImpl.this.ipcRetryHandler == null || !IPCCallManagerImpl.this.ipcRetryHandler.retryIPCCall(method, objArr, e, i)) {
                    throw e;
                }
                return doInvoke(method, objArr, i);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return doInvoke(method, objArr, 0);
            } catch (Throwable th) {
                if (th instanceof IPCException) {
                    ((MonitorService) PRProxy.get(MonitorService.class)).monitorError(th.errorMsg);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillParams(Object[] objArr, Class<?>[] clsArr, IPCParameter iPCParameter) throws IOException {
        for (int i = 0; i < clsArr.length; i++) {
            iPCParameter.paramTypes[i] = clsArr[i].getName();
        }
        if (iPCParameter.paramTypes.length > 0) {
            iPCParameter.paramValues = new ArrayList(iPCParameter.paramTypes.length);
            for (int i2 = 0; i2 < iPCParameter.paramTypes.length; i2++) {
                iPCParameter.paramValues.add(ObjSerializUtil.serializ((Serializable) objArr[i2]));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jugeParamsSupportParcelable(Class<?>[] clsArr) throws IPCException {
        int length = clsArr.length;
        if (length == 0) {
            return false;
        }
        if (length == 1) {
            return Parcelable.class.isAssignableFrom(clsArr[0]);
        }
        int i = 0;
        for (Class<?> cls : clsArr) {
            if (Parcelable.class.isAssignableFrom(cls)) {
                i++;
            }
        }
        if (i == 0) {
            return false;
        }
        IPCException iPCException = new IPCException("parameter more than one,and not all Serialize,not support");
        iPCException.errorCode = 3;
        iPCException.errorMsg = IPCResultDesc.IPC_PARAMER_ERROR_MSG;
        throw iPCException;
    }

    @Override // com.taobao.process.interaction.api.IPCCallManager
    public <T> T getIpcProxy(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new IPCCallProxyHandler());
    }

    @Override // com.taobao.process.interaction.api.IPCCallManager
    public synchronized void setIIPCManager(IIPCManager iIPCManager) {
        try {
            this.ipcManager = iIPCManager;
            PLogger.d(TAG, "IPCCallManagerImpl [setIIPCManager] Finished. ".concat(iIPCManager == null ? " ipcManager is null" : ""));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.process.interaction.api.IPCCallManager
    public void setIPCCallRetryHandler(IPCRetryHandler iPCRetryHandler) {
        this.ipcRetryHandler = iPCRetryHandler;
    }
}
