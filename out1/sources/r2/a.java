package r2;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f15569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f15570b;

    @SuppressLint({"NewApi"})
    public static boolean a() {
        try {
            if (f15570b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f15570b == null) {
                f15569a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f15570b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f15570b.invoke(null, Long.valueOf(f15569a))).booleanValue();
        } catch (Exception e10) {
            if (!(e10 instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
