package w;

import android.content.Context;
import android.view.CompatWindowCallbackProxy;
import android.view.Window;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static boolean a(Context context, Window window, CompatWindowCallbackProxy compatWindowCallbackProxy) {
        if (context != null && window != null && compatWindowCallbackProxy != null) {
            try {
                Window.Callback callback = (Window.Callback) Proxy.newProxyInstance(context.getClass().getClassLoader(), new Class[]{Window.Callback.class}, compatWindowCallbackProxy);
                if (callback != null) {
                    window.setCallback(callback);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
