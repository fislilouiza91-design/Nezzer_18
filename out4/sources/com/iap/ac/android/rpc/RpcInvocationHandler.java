package com.iap.ac.android.rpc;

import android.taobao.windvane.embed.a;
import android.taobao.windvane.extra.uc.m;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.mobile.common.rpc.RpcException;
import com.alipay.mobile.framework.service.ext.SimpleRpcService;
import com.iap.ac.android.common.json.JsonUtils;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.rpc.RPCProxyHost;
import com.iap.ac.android.common.rpc.RpcRequest;
import com.iap.ac.android.common.rpc.interfaces.FacadeInvoker;
import com.iap.ac.android.common.rpc.interfaces.RpcInterceptor;
import com.iap.ac.android.common.rpc.model.RpcExceptionInterceptResult;
import com.iap.ac.android.rpc.utils.RpcUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcInvocationHandler implements InvocationHandler {
    private static final String TAG = "Rpc";
    private String bizCode;
    private RPCProxyHost.RpcInvocationHandlerListener handlerListener;

    public RpcInvocationHandler(@NonNull String str) {
        this.bizCode = str;
    }

    private Object invokeRpc(Method method, Object[] objArr) throws RpcException {
        Object obj;
        RpcExceptionInterceptResult rpcExceptionInterceptResultOnExceptionOccurred;
        Object objInvokeMethod;
        String name = method.getName();
        if (RpcUtils.isMainThread()) {
            throw new IllegalThreadStateException(a.c("can't call Rpc in main thread. methodName = ", name));
        }
        if (objArr == null) {
            throw new RpcException((Integer) 9, "Rpc request args is null!");
        }
        if (objArr.length == 0) {
            throw new RpcException((Integer) 9, "Rpc request args.length == 0!");
        }
        String rpcOperationType = RpcProxyImpl.getRpcOperationType(method);
        if (TextUtils.equals(SimpleRpcService.OPERATION_TYPE, rpcOperationType)) {
            rpcOperationType = (String) objArr[0];
            obj = objArr[1];
        } else {
            obj = objArr[0];
        }
        if (TextUtils.isEmpty(rpcOperationType)) {
            throw new RpcException(Integer.valueOf(RpcException.ErrorCode.SERVER_OPERATIONTYPEMISSED), a.c("Cannot find operationType for: ", name));
        }
        RpcRequest rpcRequest = new RpcRequest(rpcOperationType, obj);
        RPCProxyHost.RpcInvocationHandlerListener rpcInvocationHandlerListener = this.handlerListener;
        if (rpcInvocationHandlerListener != null) {
            rpcInvocationHandlerListener.onBeforeSend(rpcRequest);
        }
        Iterator<RpcInterceptor> it = RpcProxyImpl.getInstance(this.bizCode).getRpcInterceptors().iterator();
        while (it.hasNext()) {
            it.next().onBeforeSend(rpcRequest);
        }
        FacadeInvoker rpcFacadeInvoker = RpcProxyImpl.getInstance(this.bizCode).getRpcFacadeInvoker(rpcOperationType);
        ACLog.i(TAG, m.a("\nWill invoke RPC:\n\toperationType = ", rpcOperationType, "\n\trequest = ", JsonUtils.toJson(obj), "\n"));
        Class<?> returnType = method.getReturnType();
        try {
            objInvokeMethod = rpcFacadeInvoker.invokeMethod(method, rpcRequest);
        } catch (RpcException e) {
            Iterator<RpcInterceptor> it2 = RpcProxyImpl.getInstance(this.bizCode).getRpcInterceptors().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    rpcExceptionInterceptResultOnExceptionOccurred = null;
                    break;
                }
                rpcExceptionInterceptResultOnExceptionOccurred = it2.next().onExceptionOccurred(rpcRequest, e, rpcFacadeInvoker, method);
                if (rpcExceptionInterceptResultOnExceptionOccurred != null && rpcExceptionInterceptResultOnExceptionOccurred.isHandled) {
                    break;
                }
            }
            if (rpcExceptionInterceptResultOnExceptionOccurred == null) {
                throw e;
            }
            objInvokeMethod = returnType.isInstance(rpcExceptionInterceptResultOnExceptionOccurred.response) ? rpcExceptionInterceptResultOnExceptionOccurred.response : null;
        }
        Iterator<RpcInterceptor> it3 = RpcProxyImpl.getInstance(this.bizCode).getRpcInterceptors().iterator();
        while (it3.hasNext()) {
            Object objOnAfterReceive = it3.next().onAfterReceive(rpcRequest, objInvokeMethod, rpcFacadeInvoker, method);
            if (returnType.isInstance(objOnAfterReceive)) {
                objInvokeMethod = objOnAfterReceive;
            }
        }
        ACLog.i(TAG, m.a("\nRpc response:\n\toperationType = ", rpcOperationType, "\n\tresponse = ", JsonUtils.toJson(objInvokeMethod), "\n"));
        return objInvokeMethod;
    }

    @Override // java.lang.reflect.InvocationHandler
    public synchronized Object invoke(Object obj, Method method, Object[] objArr) throws RpcException {
        String name = method.getName();
        ACLog.d(TAG, "ThreadId=[" + Thread.currentThread().getId() + "] invoke.object=[" + method.getDeclaringClass().getName() + "]  methodName=[" + name + "]");
        if ("toString".equals(name)) {
            return "Rpc-proxy-facade";
        }
        return invokeRpc(method, objArr);
    }

    public RpcInvocationHandler(@NonNull String str, RPCProxyHost.RpcInvocationHandlerListener rpcInvocationHandlerListener) {
        this.bizCode = str;
        this.handlerListener = rpcInvocationHandlerListener;
    }
}
