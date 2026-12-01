package com.uflo.windowmanager;

import android.view.WindowManager;
import com.ugc.aaf.base.net.error.NetError;
import eu0.i;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class WindowManagerProxy$WindowSessionInvocationHandler implements InvocationHandler {
    public Object a;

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
                            layoutParams.type = NetError.CODE_SERVER_REFRESHTOKEN;
                        }
                    }
                }
            } catch (Exception e) {
                i.a("WindowManagerProxy_d", e);
            }
        }
        if ("relayout".equals(name) && objArr != null) {
            try {
                if (objArr.length > 3) {
                    Object obj3 = objArr[2];
                    if (obj3 instanceof WindowManager.LayoutParams) {
                        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) obj3;
                        if (layoutParams2.type == 2003) {
                            layoutParams2.type = NetError.CODE_SERVER_REFRESHTOKEN;
                        }
                    }
                }
            } catch (Exception e2) {
                i.a("WindowManagerProxy_g", e2);
            }
        }
        try {
            return method.invoke(this.a, objArr);
        } catch (Exception e3) {
            i.a("WindowManagerProxy_invoke", e3);
            return null;
        }
    }
}
