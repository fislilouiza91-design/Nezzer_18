package com.taobao.aranger.utils;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.util.Pair;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.annotation.parameter.WeakRef;
import com.taobao.aranger.annotation.parameter.inout;
import com.taobao.aranger.annotation.parameter.out;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.core.handler.invoc.CallbackInvocationHandler;
import com.taobao.aranger.core.ipc.provider.ClientServiceProvider;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ParameterTransformer {
    public static Object[] unWrapperParameters(ParameterWrapper[] parameterWrapperArr, List<Integer> list) throws IPCException {
        if (parameterWrapperArr == null) {
            return new Object[0];
        }
        int length = parameterWrapperArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            ParameterWrapper parameterWrapper = parameterWrapperArr[i];
            if (parameterWrapper == null) {
                objArr[i] = null;
            } else {
                Class<?> classType = TypeCenter.getInstance().getClassType(parameterWrapper);
                if (classType != null && classType.isInterface() && classType.getAnnotation(Callback.class) != null) {
                    String[] strArrSplit = parameterWrapper.getTimeStamp().split(";");
                    String str = strArrSplit[0];
                    objArr[i] = Proxy.newProxyInstance(classType.getClassLoader(), new Class[]{classType}, new CallbackInvocationHandler(parameterWrapper.getClientServiceBinder(), str, Integer.parseInt(strArrSplit[1])));
                    IPCRecycle.getInstance().register(parameterWrapper.getClientServiceBinder(), str, objArr[i]);
                } else if (classType == null || !Context.class.isAssignableFrom(classType)) {
                    if (parameterWrapper.getFlowFlag() != 0) {
                        list.add(Integer.valueOf(i));
                    }
                    objArr[i] = classType != null ? parameterWrapper.getData() : null;
                } else {
                    objArr[i] = ARanger.getContext();
                }
            }
        }
        return objArr;
    }

    public static ParameterWrapper[] wrapperParameters(Method method, Object[] objArr) {
        if (objArr == null) {
            return new ParameterWrapper[0];
        }
        ParameterWrapper[] parameterWrapperArr = new ParameterWrapper[objArr.length];
        Class<?>[] parameterTypes = method.getParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        for (int i = 0; i < objArr.length; i++) {
            Class<?> cls = parameterTypes[i];
            if (cls != null && cls.isInterface() && parameterTypes[i].getAnnotation(Callback.class) != null) {
                Object obj = objArr[i];
                String timeStamp = TimeStampGenerator.getTimeStamp();
                if (obj != null) {
                    ParameterWrapper clientServiceBinder = ParameterWrapper.obtain().setParameterName(parameterTypes[i].getName()).setClientServiceBinder(ClientServiceProvider.getClientService());
                    StringBuilder sbB = v.b(timeStamp, ";");
                    sbB.append(obj.hashCode());
                    parameterWrapperArr[i] = clientServiceBinder.setTimeStamp(sbB.toString());
                    CallbackManager.getInstance().addCallback(timeStamp, obj, TypeUtils.arrayContainsAnnotation(parameterAnnotations[i], WeakRef.class));
                } else {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(parameterTypes[i].getName());
                }
            } else if (objArr[i] instanceof Context) {
                parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(Context.class.getName());
            } else {
                boolean zArrayContainsAnnotation = TypeUtils.arrayContainsAnnotation(parameterAnnotations[i], out.class);
                boolean zArrayContainsAnnotation2 = TypeUtils.arrayContainsAnnotation(parameterAnnotations[i], inout.class);
                if (!zArrayContainsAnnotation && !zArrayContainsAnnotation2) {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(parameterTypes[i].getName()).setData(objArr[i]);
                } else if (zArrayContainsAnnotation2) {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(parameterTypes[i].getName()).setFlowFlag(2).setData(objArr[i]);
                } else {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(parameterTypes[i].getName()).setFlowFlag(1).setData(objArr[i]);
                }
            }
        }
        return parameterWrapperArr;
    }

    public static ParameterWrapper[] wrapperParameters(Pair<Class<?>, Object>[] pairArr) throws IPCException {
        Object obj;
        if (pairArr == null) {
            return new ParameterWrapper[0];
        }
        ParameterWrapper[] parameterWrapperArr = new ParameterWrapper[pairArr.length];
        for (int i = 0; i < pairArr.length; i++) {
            Pair<Class<?>, Object> pair = pairArr[i];
            if (pair != null && (obj = pair.first) != null) {
                Class cls = (Class) obj;
                Object obj2 = pair.second;
                if (obj2 != null && !cls.isAssignableFrom(obj2.getClass())) {
                    throw new IPCException(39, "the parameter object " + obj2.getClass().getName() + " is not the instance of the " + cls.getName() + ", please check if you pair's value are correct!");
                }
                if (cls.isInterface() && cls.getAnnotation(Callback.class) != null) {
                    String timeStamp = TimeStampGenerator.getTimeStamp();
                    if (obj2 != null) {
                        ParameterWrapper clientServiceBinder = ParameterWrapper.obtain().setParameterName(cls.getName()).setClientServiceBinder(ClientServiceProvider.getClientService());
                        StringBuilder sbB = v.b(timeStamp, ";");
                        sbB.append(obj2.hashCode());
                        parameterWrapperArr[i] = clientServiceBinder.setTimeStamp(sbB.toString());
                        CallbackManager.getInstance().addCallback(timeStamp, obj2, false);
                    } else {
                        parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(cls.getName());
                    }
                } else if (Context.class.isAssignableFrom(cls)) {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(Context.class.getName());
                } else if (obj2 != null) {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(cls.getName()).setData(obj2);
                } else {
                    parameterWrapperArr[i] = ParameterWrapper.obtain().setParameterName(cls.getName());
                }
            } else {
                throw new IPCException(34, "the pair and parameter class can't be null!");
            }
        }
        return parameterWrapperArr;
    }
}
