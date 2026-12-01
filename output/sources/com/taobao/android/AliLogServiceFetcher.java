package com.taobao.android;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliLogServiceFetcher {
    private static AliLogInterface _serviceIMP;

    public static <T> T getAliInfrastructureService(Class<T> cls) {
        T t7 = (T) _serviceIMP;
        if (t7 != null) {
            return t7;
        }
        T t12 = (T) getDefaultServiceIMP(cls);
        if (t12 != null) {
            _serviceIMP = (AliLogInterface) t12;
        }
        return t12;
    }

    private static <T> T getDefaultServiceIMP(Class<T> cls) {
        String name = cls.getName();
        try {
            Class<?> cls2 = Class.forName(name.endsWith("Interface") ? name.replace("Interface", "Imp") : name.concat("Imp"));
            try {
                Method declaredMethod = cls2.getDeclaredMethod("getInstance", new Class[0]);
                if (declaredMethod != null) {
                    return (T) declaredMethod.invoke(null, new Object[0]);
                }
                return null;
            } catch (Exception e12) {
                e12.printStackTrace();
                try {
                    return (T) cls2.newInstance();
                } catch (Exception unused) {
                    e12.printStackTrace();
                    return null;
                }
            }
        } catch (Exception e13) {
            e13.printStackTrace();
            return null;
        }
    }

    public static AliLogInterface getLogService() {
        Object aliInfrastructureService = getAliInfrastructureService(AliLogInterface.class);
        if (aliInfrastructureService instanceof AliLogInterface) {
            return (AliLogInterface) aliInfrastructureService;
        }
        return null;
    }

    public static void setLogService(AliLogInterface aliLogInterface) {
        _serviceIMP = aliLogInterface;
    }
}
