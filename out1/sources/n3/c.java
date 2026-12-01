package n3;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.keepalive.reflect.Restriction;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f14850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f14851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f14852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f14853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f14854e;

    static {
        try {
            Class.forName("com.taobao.keepalive.reflect.Restriction");
            f14853d = true;
        } catch (Throwable unused) {
            f14853d = false;
        }
        try {
            f14850a = Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]);
            f14851b = Class.class.getDeclaredMethod("getMethods", new Class[0]);
            Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]);
            f14852c = Class.class.getDeclaredMethod("getConstructors", new Class[0]);
            f14854e = true;
        } catch (Throwable unused2) {
            f14854e = false;
        }
    }

    public static Constructor a(Class cls, Class... clsArr) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767295512")) {
            return (Constructor) iSurgeon.surgeon$dispatch("1767295512", new Object[]{cls, clsArr});
        }
        if (f14854e) {
            for (Constructor constructor : (Constructor[]) f14852c.invoke(cls, new Object[0])) {
                if (Arrays.deepEquals(constructor.getParameterTypes(), clsArr)) {
                    return constructor;
                }
            }
        }
        throw new NoSuchMethodException();
    }

    public static Method b(Class cls, String str, Class... clsArr) throws Exception {
        Method declaredMethod;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049871922")) {
            return (Method) iSurgeon.surgeon$dispatch("1049871922", new Object[]{cls, str, clsArr});
        }
        if (f14853d && (declaredMethod = Restriction.getDeclaredMethod(cls, str, clsArr)) != null) {
            return declaredMethod;
        }
        if (f14854e) {
            for (Method method : (Method[]) f14850a.invoke(cls, new Object[0])) {
                if (method.getName().equals(str) && Arrays.deepEquals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        }
        throw new NoSuchMethodException();
    }

    public static Method c(Class cls, String str, Class... clsArr) throws Exception {
        Method method;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422076968")) {
            return (Method) iSurgeon.surgeon$dispatch("-1422076968", new Object[]{cls, str, clsArr});
        }
        if (f14853d && (method = Restriction.getMethod(cls, str, clsArr)) != null) {
            return method;
        }
        if (f14854e) {
            for (Method method2 : (Method[]) f14851b.invoke(cls, new Object[0])) {
                if (method2.getName().equals(str) && Arrays.deepEquals(method2.getParameterTypes(), clsArr)) {
                    return method2;
                }
            }
        }
        throw new NoSuchMethodException();
    }
}
