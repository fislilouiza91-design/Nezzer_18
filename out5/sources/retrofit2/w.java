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
    public static final w c;
    public final boolean a;

    @Nullable
    public final Constructor<MethodHandles.Lookup> b;

    public static final class a extends w {

        /* JADX INFO: renamed from: retrofit2.w$a$a, reason: collision with other inner class name */
        public static final class ExecutorC0150a implements Executor {
            public final Handler a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.post(runnable);
            }
        }

        @Override // retrofit2.w
        public final Executor a() {
            return new ExecutorC0150a();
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
        c = wVar;
    }

    public w(boolean z) {
        this.a = z;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z) {
            try {
                declaredConstructor = com.aliexpress.app.util.f.b().getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.b = declaredConstructor;
    }

    @Nullable
    public Executor a() {
        return null;
    }

    @Nullable
    @IgnoreJRERequirement
    public Object b(Class cls, Object obj, Method method, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.b;
        return com.google.android.gms.common.d.b(com.aliexpress.app.util.g.b(androidx.appcompat.app.i.b(constructor != null ? androidx.appcompat.app.h.b(constructor.newInstance(cls, -1)) : ah.q.c(), method, cls), obj), objArr);
    }
}
