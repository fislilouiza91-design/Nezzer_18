package com.uc.webview.internal.setup.component;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j1 implements InvocationHandler {
    public final w0 a;

    public j1(w0 w0Var) {
        this.a = w0Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Class cls = Void.TYPE;
        try {
            switch (method.getName()) {
                case "equals":
                    return Boolean.valueOf(obj == objArr[0]);
                case "hashCode":
                    return Integer.valueOf(hashCode());
                case "toString":
                    return "U4Pars.ParsPkgCB" + hashCode();
                case "onGetBundleInfo":
                    Object obj2 = objArr[0];
                    f1 f1Var = obj2 != null ? new f1(obj2) : null;
                    w0 w0Var = this.a;
                    if (f1Var != null) {
                        w0Var.a(i1.a(w0Var.f, w0Var.d));
                    } else {
                        w0Var.b(2);
                    }
                    return cls;
                case "onBegin":
                    this.a.a();
                    return cls;
                case "onProgress":
                    w0 w0Var2 = this.a;
                    Object obj3 = objArr[1];
                    w0Var2.onProgress(obj3 instanceof Integer ? ((Integer) obj3).intValue() : 0);
                    return cls;
                case "onFinish":
                    w0 w0Var3 = this.a;
                    boolean z = objArr[1] instanceof String;
                    w0Var3.getClass();
                    return cls;
                case "onError":
                    w0 w0Var4 = this.a;
                    Object obj4 = objArr[1];
                    w0Var4.a(obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0);
                    return cls;
                default:
                    return cls;
            }
        } catch (Throwable unused) {
            method.getName();
            if (objArr.length >= 1) {
                Object obj5 = objArr[0];
            }
            if (objArr.length >= 2) {
                Objects.toString(objArr[1]);
            }
        }
    }
}
