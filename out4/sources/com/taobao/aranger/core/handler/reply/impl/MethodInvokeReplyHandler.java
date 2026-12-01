package com.taobao.aranger.core.handler.reply.impl;

import android.util.Pair;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.handler.reply.BaseReplyHandler;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.ServiceCenter;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MethodInvokeReplyHandler extends BaseReplyHandler {
    private static final String TAG = "MethodInvokeReplyHandler";
    private Method invokeMethod;
    private String mMethodId;
    private final Object mService;
    private final String timeStamp;

    public MethodInvokeReplyHandler(Call call) throws IPCException {
        super(call);
        String timeStamp = call.getServiceWrapper().getTimeStamp();
        this.timeStamp = timeStamp;
        Pair<Class, Object> service = ServiceCenter.getInstance().getService(timeStamp);
        if (service == null) {
            IPCLog.e(TAG, "[MethodInvokeReplyHandler][invoke] proxy is null", "timeStamp", timeStamp);
            throw new IPCException(22, "can't find ipc object proxy");
        }
        Class<?> cls = (Class) service.first;
        Object obj = service.second;
        this.mService = obj;
        if (obj instanceof IServiceProxy) {
            this.mMethodId = TypeUtils.getMethodId(call.getMethodWrapper().getName(), call.getParameterWrappers());
        } else {
            this.invokeMethod = TypeCenter.getInstance().getMethod(cls, call.getMethodWrapper(), call.getParameterWrappers());
        }
    }

    @Override // com.taobao.aranger.core.handler.reply.BaseReplyHandler
    public Object invoke(Object[] objArr) throws IPCException {
        try {
            Object obj = this.mService;
            return obj instanceof IServiceProxy ? ((IServiceProxy) obj).invoke(this.mMethodId, objArr) : this.invokeMethod.invoke(obj, objArr);
        } catch (Exception e) {
            IPCLog.e(TAG, "[MethodInvokeReplyHandler][invoke]", e, "timeStamp", this.timeStamp);
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            throw new IPCException(3, e);
        }
    }
}
