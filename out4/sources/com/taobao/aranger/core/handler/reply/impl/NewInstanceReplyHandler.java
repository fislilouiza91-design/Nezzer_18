package com.taobao.aranger.core.handler.reply.impl;

import android.util.Pair;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.handler.reply.BaseReplyHandler;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.ServiceCenter;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NewInstanceReplyHandler extends BaseReplyHandler {
    private static final String TAG = "NewInstanceReplyHandler";
    private String mConstructorId;
    private Constructor<?> mDefaultConstructor;
    private final Class mServiceClass;
    private Constructor<?> mServiceProxyConstructor;
    private final String timeStamp;

    public NewInstanceReplyHandler(Call call) throws IPCException {
        Class<?> classType;
        boolean z;
        super(call);
        this.timeStamp = call.getServiceWrapper().getTimeStamp();
        Class<?> classType2 = TypeCenter.getInstance().getClassType(call.getServiceWrapper());
        this.mServiceClass = classType2;
        try {
            classType = TypeCenter.getInstance().getClassType(classType2.getName().concat(Constants.PROXY_SUFFIX));
            z = true;
        } catch (IPCException unused) {
            classType = null;
            z = false;
        }
        if (!z) {
            this.mDefaultConstructor = TypeUtils.getConstructor(this.mServiceClass, TypeCenter.getInstance().getClassTypes(call.getParameterWrappers()));
        } else {
            this.mConstructorId = TypeUtils.getMethodId(this.mServiceClass.getSimpleName(), call.getParameterWrappers());
            this.mServiceProxyConstructor = TypeUtils.getConstructor(classType, new Class[0]);
        }
    }

    @Override // com.taobao.aranger.core.handler.reply.BaseReplyHandler
    public Object invoke(Object[] objArr) throws IPCException {
        Object objNewInstance;
        try {
            Constructor<?> constructor = this.mServiceProxyConstructor;
            if (constructor != null) {
                objNewInstance = constructor.newInstance(new Object[0]);
                ((IServiceProxy) objNewInstance).create(this.mConstructorId, objArr);
            } else {
                objNewInstance = objArr.length == 0 ? this.mDefaultConstructor.newInstance(new Object[0]) : this.mDefaultConstructor.newInstance(objArr);
            }
            ServiceCenter.getInstance().putService(this.timeStamp, new Pair<>(this.mServiceClass, objNewInstance));
            return null;
        } catch (Exception e) {
            IPCLog.e(TAG, "[NewInstanceReplyHandler][invoke]", e, "timeStamp", this.timeStamp);
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            throw new IPCException(23, e);
        }
    }
}
