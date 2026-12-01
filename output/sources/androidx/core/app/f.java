package androidx.core.app;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2238b;

    public f(Object obj, Object obj2) {
        this.f2237a = obj;
        this.f2238b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = g.f2243d;
            Object obj = this.f2238b;
            Object obj2 = this.f2237a;
            if (method != null) {
                method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
            } else {
                g.f2244e.invoke(obj2, obj, Boolean.FALSE);
            }
        } catch (RuntimeException e12) {
            if (e12.getClass() == RuntimeException.class && e12.getMessage() != null && e12.getMessage().startsWith("Unable to stop")) {
                throw e12;
            }
        } catch (Throwable unused) {
        }
    }
}
