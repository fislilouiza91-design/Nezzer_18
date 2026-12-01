package androidx.window.core;

import android.annotation.SuppressLint;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.Pair;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class PredicateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f3679a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/PredicateAdapter$BaseHandler;", CodeInputView.EMPTY_TEXT, "T", "Ljava/lang/reflect/InvocationHandler;", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class BaseHandler<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<T> f3680a;

        public BaseHandler(@NotNull d<T> dVar) {
            i.f(dVar, "clazz");
            this.f3680a = dVar;
        }

        public abstract boolean a(@NotNull Object obj, @NotNull T t7);

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        @NotNull
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            i.f(obj, "obj");
            i.f(method, WVPluginManager.KEY_METHOD);
            boolean zA = i.a(method.getName(), "test");
            Class cls = Boolean.TYPE;
            if (zA && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                e.a(this.f3680a, obj2);
                return Boolean.valueOf(a(obj, obj2));
            }
            if (i.a(method.getName(), "equals") && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                Object obj3 = objArr[0];
                i.c(obj3);
                return Boolean.valueOf(obj == obj3);
            }
            if (i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0004¨\u0006\u0006"}, d2 = {"Landroidx/window/core/PredicateAdapter$PairPredicateStubHandler;", CodeInputView.EMPTY_TEXT, "T", "U", "Landroidx/window/core/PredicateAdapter$BaseHandler;", "Landroid/util/Pair;", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PairPredicateStubHandler<T, U> extends BaseHandler<Pair<?, ?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final d<T> f3681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final d<U> f3682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Lambda f3683d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairPredicateStubHandler(@NotNull d<T> dVar, @NotNull d<U> dVar2, @NotNull p<? super T, ? super U, Boolean> pVar) {
            super(l.a.getOrCreateKotlinClass(Pair.class));
            i.f(dVar, "clazzT");
            i.f(dVar2, "clazzU");
            this.f3681b = dVar;
            this.f3682c = dVar2;
            this.f3683d = (Lambda) pVar;
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public final boolean a(Object obj, Pair<?, ?> pair) {
            Pair<?, ?> pair2 = pair;
            Object obj2 = pair2.first;
            e.a(this.f3681b, obj2);
            Object obj3 = pair2.second;
            e.a(this.f3682c, obj3);
            return ((Boolean) this.f3683d.invoke(obj2, obj3)).booleanValue();
        }

        public final int hashCode() {
            return this.f3683d.hashCode();
        }

        @NotNull
        public final String toString() {
            return this.f3683d.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/PredicateAdapter$PredicateStubHandler;", CodeInputView.EMPTY_TEXT, "T", "Landroidx/window/core/PredicateAdapter$BaseHandler;", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PredicateStubHandler<T> extends BaseHandler<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Lambda f3684b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PredicateStubHandler(@NotNull d<T> dVar, @NotNull kv1.l<? super T, Boolean> lVar) {
            super(dVar);
            i.f(dVar, "clazzT");
            this.f3684b = (Lambda) lVar;
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public final boolean a(@NotNull Object obj, @NotNull T t7) {
            return ((Boolean) this.f3684b.invoke(t7)).booleanValue();
        }

        public final int hashCode() {
            return this.f3684b.hashCode();
        }

        @NotNull
        public final String toString() {
            return this.f3684b.toString();
        }
    }

    public PredicateAdapter(@NotNull ClassLoader classLoader) {
        this.f3679a = classLoader;
    }

    @NotNull
    public final <T, U> Object a(@NotNull d<T> dVar, @NotNull d<U> dVar2, @NotNull p<? super T, ? super U, Boolean> pVar) throws ClassNotFoundException {
        i.f(dVar, "firstClazz");
        i.f(dVar2, "secondClazz");
        PairPredicateStubHandler pairPredicateStubHandler = new PairPredicateStubHandler(dVar, dVar2, pVar);
        ClassLoader classLoader = this.f3679a;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Predicate");
        i.e(clsLoadClass, "loader.loadClass(\"java.util.function.Predicate\")");
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, pairPredicateStubHandler);
        i.e(objNewProxyInstance, "newProxyInstance(loader,…row()), predicateHandler)");
        return objNewProxyInstance;
    }

    @NotNull
    public final <T> Object b(@NotNull d<T> dVar, @NotNull kv1.l<? super T, Boolean> lVar) throws ClassNotFoundException {
        i.f(dVar, "clazz");
        PredicateStubHandler predicateStubHandler = new PredicateStubHandler(dVar, lVar);
        ClassLoader classLoader = this.f3679a;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Predicate");
        i.e(clsLoadClass, "loader.loadClass(\"java.util.function.Predicate\")");
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, predicateStubHandler);
        i.e(objNewProxyInstance, "newProxyInstance(loader,…row()), predicateHandler)");
        return objNewProxyInstance;
    }
}
