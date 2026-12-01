package com.taobao.monitor.impl.common;

import android.os.Build;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ActivityManagerProxy extends Observable implements InvocationHandler {
    private final Object real;

    public ActivityManagerProxy(Object obj) {
        this.real = obj;
    }

    private void printStack() {
        try {
            Throwable th = new Throwable();
            Thread threadCurrentThread = Thread.currentThread();
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                sb.append("\tat " + stackTraceElement);
            }
            DataLoggerUtils.log("ActivityManagerProxy", threadCurrentThread.getName(), sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().contains("startActivity")) {
            if (Build.VERSION.SDK_INT <= 28) {
                GlobalStats.jumpTime = TimeUtils.currentTimeMillis();
            }
            if (DynamicConstants.needStartActivityTrace) {
                printStack();
            }
        }
        try {
            return method.invoke(this.real, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException != null && (targetException instanceof IllegalArgumentException) && method.getName().equals("reportSizeConfigurations") && DynamicConstants.openBadTokenHook) {
                setChanged();
                notifyObservers(targetException);
                return null;
            }
            if (targetException != null && method.getName().equals("isTopOfTask") && (targetException instanceof IllegalArgumentException) && DynamicConstants.openBadTokenHook) {
                return Boolean.FALSE;
            }
            throw targetException;
        }
    }
}
