package lib.android.paypal.com.magnessdk.log;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f61099a = Boolean.valueOf(System.getProperty("magnes.debug.mode", Boolean.FALSE.toString())).booleanValue();

    /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.log.a$a, reason: collision with other inner class name */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0745a {
    }

    public static void a(Class cls, Throwable th2) {
        boolean z12 = f61099a;
        if (z12 && z12) {
            th2.getMessage();
        }
    }
}
