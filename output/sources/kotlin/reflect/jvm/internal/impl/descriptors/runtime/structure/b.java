package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static a f58346a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Method f58347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Method f58348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Method f58349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Method f58350d;

        public a(@Nullable Method method, @Nullable Method method2, @Nullable Method method3, @Nullable Method method4) {
            this.f58347a = method;
            this.f58348b = method2;
            this.f58349c = method3;
            this.f58350d = method4;
        }
    }

    public static a a() {
        a aVar;
        a aVar2 = f58346a;
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            aVar = new a(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            aVar = new a(null, null, null, null);
        }
        f58346a = aVar;
        return aVar;
    }
}
