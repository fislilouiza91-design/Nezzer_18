package com.taobao.aranger.core.handler.invoc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.aranger.annotation.parameter.inout;
import com.taobao.aranger.annotation.parameter.out;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IDataFlow;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class BaseInvocationHandler implements InvocationHandler {
    private static final String TAG = "com.taobao.aranger.core.handler.invoc.BaseInvocationHandler";

    private Object processReply(Reply reply, Method method, Object[] objArr) throws IPCException {
        if (reply.getFlowParameterWrappers() != null && reply.getFlowParameterWrappers().length != 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            int i = 0;
            for (int i2 = 0; i2 < objArr.length; i2++) {
                try {
                    if (TypeUtils.arrayContainsAnnotation(parameterAnnotations[i2], out.class) || TypeUtils.arrayContainsAnnotation(parameterAnnotations[i2], inout.class)) {
                        int i3 = i + 1;
                        Object data = reply.getFlowParameterWrappers()[i].getData();
                        if (objArr[i2] == null) {
                            objArr[i2] = data;
                        } else if (parameterTypes[i2].isArray()) {
                            TypeUtils.convertObjectToArray(parameterTypes[i2].getName(), objArr[i2], data);
                        } else if (List.class.isAssignableFrom(parameterTypes[i2])) {
                            Collections.copy((List) objArr[i2], (List) data);
                        } else if (Map.class.isAssignableFrom(parameterTypes[i2])) {
                            Map map = (Map) data;
                            Map map2 = (Map) objArr[i2];
                            map2.clear();
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    map2.put(entry.getKey(), entry.getValue());
                                }
                            }
                        } else if (IDataFlow.class.isAssignableFrom(parameterTypes[i2])) {
                            ((IDataFlow) objArr[i2]).readFromObject(data);
                        } else if (Parcelable.class.isAssignableFrom(parameterTypes[i2])) {
                            Method declaredMethod = parameterTypes[i2].getDeclaredMethod("readFromParcel", Parcel.class);
                            declaredMethod.setAccessible(true);
                            Parcel parcelObtain = Parcel.obtain();
                            ((Parcelable) data).writeToParcel(parcelObtain, 0);
                            parcelObtain.setDataPosition(0);
                            declaredMethod.invoke(objArr[i2], parcelObtain);
                            parcelObtain.recycle();
                        }
                        i = i3;
                    }
                } catch (Exception e) {
                    IPCLog.e(TAG, "[processReply]", e, new Object[0]);
                    throw new IPCException(26, e);
                }
            }
        }
        if (reply.getResult() == null && method.getReturnType().isPrimitive()) {
            IPCLog.e(TAG, "[processReply] the primitive result is null!", new Object[0]);
            throw new IPCException(31, "the primitive result is null!");
        }
        if (reply.getResult() == null || TypeUtils.classMatch(method.getReturnType(), reply.getResult().getClass()) || method.getReturnType().isAssignableFrom(reply.getResult().getClass())) {
            return reply.getResult();
        }
        throw new IPCException(32, reply.getResult().getClass().getName() + " can't cast to " + method.getReturnType());
    }

    public abstract Reply internalInvoke(Method method, Object[] objArr) throws IPCException;

    @Override // java.lang.reflect.InvocationHandler
    @Keep
    public Object invoke(Object obj, Method method, Object[] objArr) throws IPCException {
        if (method.getDeclaringClass() == Object.class) {
            try {
                return method.invoke(this, objArr);
            } catch (Exception e) {
                IPCLog.e(TAG, "[BaseInvocationHandler][invoke]", e, new Object[0]);
                throw new IPCException(18, e);
            }
        }
        Reply replyInternalInvoke = internalInvoke(method, objArr);
        if (TypeUtils.isVoid(method.getReturnType())) {
            return null;
        }
        return processReply(replyInternalInvoke, method, objArr);
    }
}
