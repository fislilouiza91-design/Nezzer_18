package com.taobao.aranger.utils;

import android.text.TextUtils;
import com.taobao.aranger.core.wrapper.BaseWrapper;
import com.taobao.aranger.core.wrapper.MethodWrapper;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TypeCenter {
    private static volatile TypeCenter sInstance;
    private final ConcurrentHashMap<String, Class<?>> mRawClassMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, Method>> mRawMethodMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Constructor<?>> mRawConstructorMap = new ConcurrentHashMap<>();

    private TypeCenter() {
    }

    public static TypeCenter getInstance() {
        if (sInstance == null) {
            synchronized (TypeCenter.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new TypeCenter();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public Class<?> getClassType(String str) throws IPCException {
        Class<?> cls;
        Class<?> cls2 = this.mRawClassMap.get(str);
        if (cls2 != null) {
            return cls2;
        }
        str.getClass();
        switch (str) {
            case "double":
                cls = Double.TYPE;
                break;
            case "int":
                cls = Integer.TYPE;
                break;
            case "byte":
                cls = Byte.TYPE;
                break;
            case "char":
                cls = Character.TYPE;
                break;
            case "long":
                cls = Long.TYPE;
                break;
            case "void":
                cls = Void.TYPE;
                break;
            case "boolean":
                cls = Boolean.TYPE;
                break;
            case "float":
                cls = Float.TYPE;
                break;
            case "short":
                cls = Short.TYPE;
                break;
            default:
                try {
                    cls = Class.forName(str);
                    break;
                } catch (ClassNotFoundException e12) {
                    throw new IPCException(21, e12);
                }
                break;
        }
        this.mRawClassMap.putIfAbsent(str, cls);
        return cls;
    }

    public Class<?>[] getClassTypes(ParameterWrapper[] parameterWrapperArr) throws IPCException {
        if (parameterWrapperArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[parameterWrapperArr.length];
        for (int i12 = 0; i12 < parameterWrapperArr.length; i12++) {
            clsArr[i12] = getClassType(parameterWrapperArr[i12]);
        }
        return clsArr;
    }

    public Constructor getConstructor(String str) {
        if (this.mRawConstructorMap.containsKey(str)) {
            return this.mRawConstructorMap.get(str);
        }
        return null;
    }

    public Method getMethod(Class<?> cls, MethodWrapper methodWrapper, ParameterWrapper[] parameterWrapperArr) throws IPCException {
        String methodId = TypeUtils.getMethodId(methodWrapper.getName(), parameterWrapperArr);
        ConcurrentHashMap<String, Method> concurrentHashMap = this.mRawMethodMap.get(cls.getName());
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        }
        Method method = concurrentHashMap.get(methodId);
        if (method != null) {
            return method;
        }
        Method method2 = TypeUtils.getMethod(cls, methodId.substring(0, methodId.indexOf(40)), getClassTypes(parameterWrapperArr), getClassType(methodWrapper.isVoid() ? "void" : methodWrapper.getReturnType()));
        if (method2 != null) {
            concurrentHashMap.putIfAbsent(methodId, method2);
            this.mRawMethodMap.putIfAbsent(cls.getName(), concurrentHashMap);
            return method2;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("Method not found: ", methodId, " in class ");
        sbA.append(cls.getName());
        throw new IPCException(12, sbA.toString());
    }

    public void registerConstructor(String str, Constructor constructor) {
        this.mRawConstructorMap.putIfAbsent(str, constructor);
    }

    public Class<?> getClassType(BaseWrapper baseWrapper) throws IPCException {
        String name = baseWrapper.getName();
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        return getClassType(name);
    }
}
