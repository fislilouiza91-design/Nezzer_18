package com.taobao.android;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ObjectFetcher {
    public static <T> T getObjectFromClassName(Class<T> cls, String str) {
        try {
            Class<?> cls2 = Class.forName(str);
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
}
