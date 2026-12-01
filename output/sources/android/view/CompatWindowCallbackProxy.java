package android.view;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CompatWindowCallbackProxy implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f1139a;

    public CompatWindowCallbackProxy(Window.Callback callback) {
        this.f1139a = callback;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        return method.invoke(this.f1139a, objArr);
    }
}
