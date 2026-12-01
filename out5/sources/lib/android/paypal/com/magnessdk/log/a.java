package lib.android.paypal.com.magnessdk.log;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final boolean a = Boolean.valueOf(System.getProperty("magnes.debug.mode", Boolean.FALSE.toString())).booleanValue();

    /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.log.a$a, reason: collision with other inner class name */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0122a {
    }

    public static void a(Class cls, Throwable th) {
        boolean z = a;
        if (z && z) {
            th.getMessage();
        }
    }
}
