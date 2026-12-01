package t90;

import android.app.Application;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import com.taobao.android.launcher.config.Generator;
import dh0.o;
import dh0.p;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    public static void a(Application application, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235553628")) {
            iSurgeon.surgeon$dispatch("-235553628", new Object[]{application, str});
        } else {
            r90.d.a.a(application, str);
        }
    }

    @NotNull
    public final Generator b(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684340960")) {
            return (Generator) iSurgeon.surgeon$dispatch("-1684340960", new Object[]{this, application});
        }
        kotlin.jvm.internal.i.f(application, "context");
        String strC = u.c(application);
        if (strC == null) {
            return (com.aliexpress.app.optimize.startup.abtest.d.a.e() && u.a(application)) ? new pr0.a() : new z90.a();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (p.h()) {
                o.b.b(new com.aliexpress.module.navigation.ahe.d(application, strC, 1));
            } else {
                r90.d.a.a(application, strC);
            }
        }
        if (strC.equals("com.alibaba.aliexpresshd")) {
            return com.aliexpress.app.optimize.startup.abtest.d.a.e() ? new pr0.a() : new z90.a();
        }
        if (strC.equals("com.alibaba.aliexpresshd:channel")) {
            return new a();
        }
        if (strC.equals("com.alibaba.aliexpresshd:leakcanary")) {
            return new i();
        }
        if (strC.equals("com.alibaba.aliexpresshd:gpu_process") || t.t(strC, "com.alibaba.aliexpresshd:sandboxed_privilege_process", false)) {
            return new k();
        }
        if (strC.equals("com.alibaba.aliexpresshd:pushservice")) {
            return new j();
        }
        if (strC.equals("com.alibaba.aliexpresshd:tool") || strC.equals("com.alibaba.aliexpresshd:support")) {
            return new b();
        }
        yr0.b.a.a("GeneratorFactory", "get Generator for Invalid Process: " + u.c(application));
        return new j();
    }
}
