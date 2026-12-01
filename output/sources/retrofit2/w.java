package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f67319c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Constructor<MethodHandles.Lookup> f67321b;

    public static final class a extends w {

        /* JADX INFO: renamed from: retrofit2.w$a$a, reason: collision with other inner class name */
        public static final class ExecutorC0894a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f67322a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f67322a.post(runnable);
            }
        }

        @Override // retrofit2.w
        public final Executor a() {
            return new ExecutorC0894a();
        }

        @Override // retrofit2.w
        @Nullable
        public final Object b(Class cls, Object obj, Method method, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.b(cls, obj, method, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    static {
        w wVar;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            wVar = new a(Build.VERSION.SDK_INT >= 24);
        } else {
            wVar = new w(true);
        }
        f67319c = wVar;
    }

    public w(boolean z12) {
        this.f67320a = z12;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z12) {
            try {
                declaredConstructor = com.aliexpress.app.util.f.b().getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f67321b = declaredConstructor;
    }

    @Nullable
    public Executor a() {
        return null;
    }

    @Nullable
    @IgnoreJRERequirement
    public Object b(Class cls, Object obj, Method method, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.f67321b;
        return (constructor != null ? androidx.appcompat.app.h.b(constructor.newInstance(cls, -1)) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
