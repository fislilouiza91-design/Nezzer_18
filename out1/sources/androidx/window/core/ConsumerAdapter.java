package androidx.window.core;

import android.annotation.SuppressLint;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class ConsumerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f3676a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ConsumerAdapter$ConsumerHandler;", CodeInputView.EMPTY_TEXT, "T", "Ljava/lang/reflect/InvocationHandler;", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ConsumerHandler<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<T> f3677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Lambda f3678b;

        public ConsumerHandler(@NotNull d<T> dVar, @NotNull l<? super T, kotlin.l> lVar) {
            i.f(dVar, "clazz");
            this.f3677a = dVar;
            this.f3678b = (Lambda) lVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        @NotNull
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            i.f(obj, "obj");
            i.f(method, WVPluginManager.KEY_METHOD);
            boolean zA = i.a(method.getName(), "accept");
            Lambda lambda = this.f3678b;
            if (zA && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                e.a(this.f3677a, obj2);
                lambda.invoke(obj2);
                return kotlin.l.a;
            }
            if (i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(lambda.hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return lambda.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public ConsumerAdapter(@NotNull ClassLoader classLoader) {
        this.f3676a = classLoader;
    }

    public final <T> Object a(d<T> dVar, l<? super T, kotlin.l> lVar) {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f3676a, new Class[]{b()}, new ConsumerHandler(dVar, lVar));
        i.e(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        return objNewProxyInstance;
    }

    public final Class<?> b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f3676a.loadClass("java.util.function.Consumer");
        i.e(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
