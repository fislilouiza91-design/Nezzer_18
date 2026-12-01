package op;

import android.app.ActivityManager;
import android.app.Application;
import android.os.SystemClock;
import androidx.fragment.app.g0;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.app.BaseApplication;
import ir.f;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0175a b = new C0175a();
    public long a;

    /* JADX INFO: renamed from: op.a$a, reason: collision with other inner class name */
    public static final class C0175a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField
        @Nullable
        public final Boolean a(@NotNull Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1553889112")) {
                return (Boolean) iSurgeon.surgeon$dispatch("1553889112", new Object[]{this, application});
            }
            i.f(application, "context");
            try {
                Object systemService = application.getSystemService("activity");
                i.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) systemService).getRunningAppProcesses()) {
                    String str = runningAppProcessInfo.processName;
                    i.e(str, "serviceInfo.processName");
                    if (!w.u(str, "sandboxed_privilege_process", false)) {
                        String str2 = runningAppProcessInfo.processName;
                        i.e(str2, "serviceInfo.processName");
                        if (w.u(str2, "gpu_process", false)) {
                        }
                    }
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
    }

    public static final class b implements BaseApplication.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onApplicationEnterBackground(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-476598012")) {
                iSurgeon.surgeon$dispatch("-476598012", new Object[]{this, application});
            }
        }

        public final void onApplicationEnterForeground(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-491813991")) {
                iSurgeon.surgeon$dispatch("-491813991", new Object[]{this, application});
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a aVar = a.this;
            long j = jElapsedRealtime - aVar.a;
            if (j > 5000) {
                com.aliexpress.adc.utils.d.z("onApplicationEnterForeground");
                a.b(aVar, (BaseApplication) application);
            } else {
                com.aliexpress.adc.utils.d.z("onApplicationEnterForeground ignored, elapsed=" + j + "ms");
            }
        }
    }

    public static void a(a aVar) {
        f fVarS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138748793")) {
            iSurgeon.surgeon$dispatch("-1138748793", new Object[]{aVar});
            return;
        }
        i.f(aVar, "this$0");
        com.aliexpress.adc.utils.d.z("do to try launch uc child process");
        if (!aVar.c() || (fVarS = ir.c.a().s()) == null) {
            return;
        }
        fVarS.d();
    }

    public static final void b(a aVar, BaseApplication baseApplication) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107494797")) {
            iSurgeon.surgeon$dispatch("2107494797", new Object[]{aVar, baseApplication});
            return;
        }
        if (baseApplication != null && e.a.n() && aVar.c() && i.a(b.a(baseApplication), Boolean.FALSE)) {
            com.aliexpress.adc.utils.d.z("do to try launch uc child process11");
            TaskUtil.m(new com.alibaba.aliexpress.android.search.core.ahe.holder.b(aVar, 4), null, null);
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-378063219") ? ((Boolean) iSurgeon.surgeon$dispatch("-378063219", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_launch_uc_service", true);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545574425")) {
            iSurgeon.surgeon$dispatch("-545574425", new Object[]{this});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        if (g0.b(aEApp)) {
            com.aliexpress.adc.utils.d.z("registerApplicationCallbacks");
            this.a = SystemClock.elapsedRealtime();
            aEApp.registerApplicationCallbacks(new b());
        }
    }
}
