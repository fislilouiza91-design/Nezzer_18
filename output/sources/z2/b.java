package z2;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile z2.a f75064a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f75065b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f75066c = new a();

    public static class a implements z2.a {
    }

    /* JADX INFO: renamed from: z2.b$b, reason: collision with other inner class name */
    public static class C1114b {
    }

    public static z2.a a() {
        if (!f75065b) {
            return f75066c;
        }
        if (f75064a != null) {
            return f75064a;
        }
        synchronized (b.class) {
            if (f75064a != null) {
                return f75064a;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("anet.channel.assist.AssistManager").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                f75064a = (z2.a) declaredConstructor.newInstance(new Object[0]);
                return f75064a;
            } catch (Throwable unused) {
                f75065b = false;
                return f75066c;
            }
        }
    }
}
