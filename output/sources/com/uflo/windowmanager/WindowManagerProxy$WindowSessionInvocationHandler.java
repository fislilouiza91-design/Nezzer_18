package com.uflo.windowmanager;

import android.view.WindowManager;
import eu0.i;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class WindowManagerProxy$WindowSessionInvocationHandler implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f50314a;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if ("addToDisplay".equals(name) && objArr != null) {
            try {
                if (objArr.length > 3) {
                    Object obj2 = objArr[2];
                    if (obj2 instanceof WindowManager.LayoutParams) {
                        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj2;
                        if (layoutParams.type == 2003) {
                            layoutParams.type = 2005;
                        }
                    }
                }
            } catch (Exception e12) {
                i.a("WindowManagerProxy_d", e12);
            }
        }
        if ("relayout".equals(name) && objArr != null) {
            try {
                if (objArr.length > 3) {
                    Object obj3 = objArr[2];
                    if (obj3 instanceof WindowManager.LayoutParams) {
                        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) obj3;
                        if (layoutParams2.type == 2003) {
                            layoutParams2.type = 2005;
                        }
                    }
                }
            } catch (Exception e13) {
                i.a("WindowManagerProxy_g", e13);
            }
        }
        try {
            return method.invoke(this.f50314a, objArr);
        } catch (Exception e14) {
            i.a("WindowManagerProxy_invoke", e14);
            return null;
        }
    }
}
