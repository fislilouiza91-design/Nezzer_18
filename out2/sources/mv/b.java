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
    public static e a;
    public static m0 b;

    public static void a(Application application, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31471493")) {
            iSurgeon.surgeon$dispatch("-31471493", new Object[]{application, th});
        } else if (b != null) {
            f.a(th);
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
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                a = new d();
            } else if (i >= 26) {
                a = new c();
            } else if (i >= 24) {
                a = new nv.b();
            } else {
                a = new nv.a();
            }
            b = m0Var;
            b(application);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
