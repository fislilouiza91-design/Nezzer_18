package mv;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import com.ahe.android.hybridengine.animation.m0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;
import kv.f;
import nv.c;
import nv.d;
import nv.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f62482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static m0 f62483b;

    public static void a(Application application, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31471493")) {
            iSurgeon.surgeon$dispatch("-31471493", new Object[]{application, th2});
        } else if (f62483b != null) {
            f.a(th2);
        }
    }

    public static void b(Application application) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198240272")) {
            iSurgeon.surgeon$dispatch("-1198240272", new Object[]{application});
            return;
        }
        Class<?> cls = Class.forName("android.app.ActivityThread");
        Object objInvoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        Field declaredField = cls.getDeclaredField("mH");
        declaredField.setAccessible(true);
        Handler handler = (Handler) declaredField.get(objInvoke);
        Field declaredField2 = Handler.class.getDeclaredField("mCallback");
        declaredField2.setAccessible(true);
        declaredField2.set(handler, new a((Handler.Callback) declaredField2.get(handler), application));
    }

    public static void c(Application application, m0 m0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506518333")) {
            iSurgeon.surgeon$dispatch("1506518333", new Object[]{application, m0Var});
            return;
        }
        try {
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 28) {
                f62482a = new d();
            } else if (i12 >= 26) {
                f62482a = new c();
            } else if (i12 >= 24) {
                f62482a = new nv.b();
            } else {
                f62482a = new nv.a();
            }
            f62483b = m0Var;
            b(application);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
