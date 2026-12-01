package com.uflo.windowmanager;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.ugc.aaf.base.net.error.NetError;
import eu0.i;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements a {
    public static WindowManager a;

    @Override // com.uflo.windowmanager.a
    public final d a(View view, WindowManager.LayoutParams layoutParams, String str) {
        try {
            layoutParams.type = NetError.CODE_SERVER_REFRESHTOKEN;
            b(view.getContext()).addView(view, layoutParams);
            return new d(0, "SessionMode");
        } catch (Exception e) {
            i.a("SessionMode_addView", e);
            e.printStackTrace();
            sf.a.a("push_flow_headsUp", "SessionMode addView exception: " + e.getMessage());
            return new d(1, ah1.d.a(e, new StringBuilder("SessionMode: ")));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public final WindowManager b(Context context) {
        Object obj;
        if (a == null) {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getApplicationContext().getSystemService("window");
            Object obj2 = null;
            try {
                Field declaredField = windowManager.getClass().getDeclaredField("mGlobal");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    obj = declaredField.get(windowManager);
                    if (obj == null) {
                        obj = null;
                    }
                } else {
                    obj = null;
                }
            } catch (Exception e) {
                i.a("WindowManagerProxy_getMGlobal", e);
            }
            if (obj != null) {
                try {
                    obj.getClass().getMethod("getWindowSession", new Class[0]).invoke(null, new Object[0]);
                    Field declaredField2 = obj.getClass().getDeclaredField("sWindowSession");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                        Object obj3 = declaredField2.get(obj);
                        if (obj3 != null) {
                            obj2 = obj3;
                        }
                    }
                } catch (Exception e2) {
                    i.a("WindowManagerProxy_getWindowSession", e2);
                }
                if (obj2 != null) {
                    WindowManagerProxy$WindowSessionInvocationHandler windowManagerProxy$WindowSessionInvocationHandler = new WindowManagerProxy$WindowSessionInvocationHandler();
                    windowManagerProxy$WindowSessionInvocationHandler.a = obj2;
                    Object objNewProxyInstance = Proxy.newProxyInstance(obj2.getClass().getClassLoader(), obj2.getClass().getInterfaces(), windowManagerProxy$WindowSessionInvocationHandler);
                    try {
                        Field declaredField3 = obj.getClass().getDeclaredField("sWindowSession");
                        if (declaredField3 != null) {
                            declaredField3.setAccessible(true);
                            declaredField3.set(obj, objNewProxyInstance);
                        }
                    } catch (Exception e3) {
                        i.a("WindowManagerProxy_replaceWindowSession", e3);
                    }
                }
            }
            a = windowManager;
        }
        return a;
    }

    @Override // com.uflo.windowmanager.a
    public final void removeView(View view) {
        try {
            b(view.getContext()).removeViewImmediate(view);
        } catch (Exception e) {
            i.a("SessionMode_removeView", e);
            e.printStackTrace();
        }
    }
}
