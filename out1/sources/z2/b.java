package z2;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile z2.a f17372a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17373b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17374c = new a();

    public static class a implements z2.a {
    }

    /* JADX INFO: renamed from: z2.b$b, reason: collision with other inner class name */
    public static class C0237b {
    }

    public static z2.a a() {
        if (!f17373b) {
            return f17374c;
        }
        if (f17372a != null) {
            return f17372a;
        }
        synchronized (b.class) {
            if (f17372a != null) {
                return f17372a;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("anet.channel.assist.AssistManager").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                f17372a = (z2.a) declaredConstructor.newInstance(new Object[0]);
                return f17372a;
            } catch (Throwable unused) {
                f17373b = false;
                return f17374c;
            }
        }
    }
}
