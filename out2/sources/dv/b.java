package dv;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.IServiceManager;
import android.os.ServiceManager;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.tools.StaticHook;
import com.aliexpress.service.utils.u;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();
    public static boolean b;
    public static boolean c;

    public static Object a(String str, Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159045464")) {
            return iSurgeon.surgeon$dispatch("-159045464", new Object[]{str, obj, obj2, method, objArr});
        }
        i.f(str, "$service");
        i.f(method, "method");
        i.f(objArr, "args");
        String name = method.getName();
        if (i.a(name, "getService") && objArr.length > 0 && str.equals(objArr[0])) {
            return null;
        }
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            fv.a.c("ANRHacker", "closeMiuiANR invoke err", th, "mtdName", name);
            if (!(th instanceof InvocationTargetException) || th.getCause() == null) {
                throw th;
            }
            Throwable cause = th.getCause();
            i.c(cause);
            throw cause;
        }
    }

    public final void b() {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989194175")) {
            iSurgeon.surgeon$dispatch("989194175", new Object[]{this});
            return;
        }
        String str = Build.BRAND;
        if ("xiaomi".equalsIgnoreCase(str) || "redmi".equalsIgnoreCase(str)) {
            try {
                Class<?> cls = Class.forName("miui.mqsas.sdk.MQSEventManagerDelegate");
                Field fieldG = StaticHook.g(cls, "MQS_SERVICE_NAME");
                i.e(fieldG, "getStaticField(mqsCls, \"MQS_SERVICE_NAME\")");
                fieldG.setAccessible(true);
                final String string = fieldG.get(null).toString();
                fv.a.d("ANRHacker", "closeMiuiANR", "service", string);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Field fieldG2 = StaticHook.g(ServiceManager.class, "sServiceManager");
                i.e(fieldG2, "getStaticField(ServiceMa….java, \"sServiceManager\")");
                fieldG2.setAccessible(true);
                final Object obj = fieldG2.get(null);
                fieldG2.set(null, Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{IServiceManager.class}, new InvocationHandler() { // from class: dv.a
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj2, Method method, Object[] objArr) {
                        return b.a(string, obj, obj2, method, objArr);
                    }
                }));
                Field fieldE = StaticHook.e(cls);
                i.e(fieldE, "getInstanceField(mqsCls, \"mService\")");
                fieldE.setAccessible(true);
                Method methodD = StaticHook.d(cls, "getInstance", new Class[0]);
                i.e(methodD, "getDeclaredMethod(mqsCls, \"getInstance\")");
                Object objInvoke = methodD.invoke(null, new Object[0]);
                fieldE.set(objInvoke, null);
                Method methodD2 = StaticHook.d(cls, "getMQSService", new Class[0]);
                i.e(methodD2, "getDeclaredMethod(mqsCls, \"getMQSService\")");
                methodD2.setAccessible(true);
                if (methodD2.invoke(objInvoke, new Object[0]) != null) {
                    z = false;
                }
                c = z;
                fv.a.d("ANRHacker", i.l(z ? "success" : "failure", "closeMiuiANR "), new Object[0]);
            } catch (Throwable th) {
                fv.a.c("ANRHacker", "closeMiuiANR err", th, new Object[0]);
                th.printStackTrace();
            }
        }
    }

    public final void c(@NotNull Application application, boolean z) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187169960")) {
            iSurgeon.surgeon$dispatch("-187169960", new Object[]{this, application, Boolean.valueOf(z)});
            return;
        }
        i.f(application, "context");
        if (u.a(application)) {
            fv.a.a.e(z);
            SharedPreferences sharedPreferences = application.getSharedPreferences("safemode_native", 0);
            i.e(sharedPreferences, "sp");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1218152409")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1218152409", new Object[]{this, sharedPreferences})).booleanValue();
            } else {
                String string = sharedPreferences.getString("enableANRHacker", null);
                Boolean boolValueOf = string != null ? Boolean.valueOf(Boolean.parseBoolean(string)) : null;
                zBooleanValue = boolValueOf == null ? b : boolValueOf.booleanValue();
            }
            b = zBooleanValue;
            if (zBooleanValue) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                b();
                fv.a.d("ANRHacker", "closeMiuiANR", "cost: ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-640988070") ? ((Boolean) iSurgeon.surgeon$dispatch("-640988070", new Object[]{this})).booleanValue() : c;
    }
}
