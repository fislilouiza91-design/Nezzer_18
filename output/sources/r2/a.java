package r2;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f66992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f66993b;

    @SuppressLint({"NewApi"})
    public static boolean a() {
        try {
            if (f66993b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f66993b == null) {
                f66992a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f66993b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f66993b.invoke(null, Long.valueOf(f66992a))).booleanValue();
        } catch (Exception e12) {
            if (!(e12 instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
