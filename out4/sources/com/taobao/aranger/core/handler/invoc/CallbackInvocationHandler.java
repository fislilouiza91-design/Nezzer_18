package com.taobao.aranger.core.handler.invoc;

import android.os.IBinder;
import androidx.annotation.Keep;
import com.taobao.aranger.annotation.method.oneway;
import com.taobao.aranger.core.entity.Callback;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.ipc.ChannelManager;
import com.taobao.aranger.core.ipc.channel.BaseClientChannel;
import com.taobao.aranger.core.wrapper.MethodWrapper;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.utils.ParameterTransformer;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CallbackInvocationHandler extends BaseInvocationHandler {
    private final BaseClientChannel mBaseClientChannel;
    private final int mHashCode;
    private final String mTimeStamp;

    public CallbackInvocationHandler(IBinder iBinder, String str, int i) {
        this.mTimeStamp = str;
        this.mHashCode = i;
        this.mBaseClientChannel = ChannelManager.getClientChannel(iBinder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hashCode() == obj.hashCode();
    }

    public int hashCode() {
        return this.mHashCode;
    }

    @Override // com.taobao.aranger.core.handler.invoc.BaseInvocationHandler
    public Reply internalInvoke(Method method, Object[] objArr) throws IPCException {
        ParameterWrapper[] parameterWrapperArrWrapperParameters = ParameterTransformer.wrapperParameters(method, objArr);
        MethodWrapper methodWrapper = MethodWrapper.obtain().setMethodName(method.getName()).setVoid(TypeUtils.isVoid(method.getReturnType()));
        if (!methodWrapper.isVoid()) {
            methodWrapper.setReturnType(TypeUtils.getClassId(method.getReturnType()));
        }
        return this.mBaseClientChannel.sendCallback(Callback.obtain().setParameterWrappers(parameterWrapperArrWrapperParameters).setMethodWrapper(methodWrapper).setTimeStamp(this.mTimeStamp).setOneWay(method.getAnnotation(oneway.class) != null));
    }

    @Override // com.taobao.aranger.core.handler.invoc.BaseInvocationHandler, java.lang.reflect.InvocationHandler
    @Keep
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) throws IPCException {
        return super.invoke(obj, method, objArr);
    }
}
