package androidx.window.core;

import android.annotation.SuppressLint;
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
    public final ClassLoader f4204a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ConsumerAdapter$ConsumerHandler;", "", "T", "Ljava/lang/reflect/InvocationHandler;", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ConsumerHandler<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<T> f4205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Lambda f4206b;

        /* JADX WARN: Multi-variable type inference failed */
        public ConsumerHandler(@NotNull d<T> clazz, @NotNull l<? super T, kotlin.l> lVar) {
            i.f(clazz, "clazz");
            this.f4205a = clazz;
            this.f4206b = (Lambda) lVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.jvm.internal.Lambda, kv1.l] */
        @Override // java.lang.reflect.InvocationHandler
        @NotNull
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            i.f(obj, "obj");
            i.f(method, "method");
            boolean zA = i.a(method.getName(), "accept");
            ?? r1 = this.f4206b;
            if (zA && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                e.a(this.f4205a, obj2);
                r1.invoke(obj2);
                return kotlin.l.f58020a;
            }
            if (i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(r1.hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return r1.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public ConsumerAdapter(@NotNull ClassLoader classLoader) {
        this.f4204a = classLoader;
    }

    public final <T> Object a(d<T> dVar, l<? super T, kotlin.l> lVar) {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f4204a, new Class[]{b()}, new ConsumerHandler(dVar, lVar));
        i.e(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        return objNewProxyInstance;
    }

    public final Class<?> b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f4204a.loadClass("java.util.function.Consumer");
        i.e(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
