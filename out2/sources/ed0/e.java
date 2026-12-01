package ed0;

import android.app.Activity;
import androidx.fragment.app.g0;
import com.alibaba.ha.bizerrorreporter.module.AggregationType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.app.BaseApplication;
import com.taobao.tao.log.TLog;
import dh0.v;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public final void a(@NotNull dd0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735201465")) {
            iSurgeon.surgeon$dispatch("-1735201465", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2075026866")) {
            iSurgeon2.surgeon$dispatch("2075026866", new Object[]{this, dVar});
            return;
        }
        if (dd0.b.a.a().d()) {
            StackTraceElement[] stackTraceElementArrE = dVar.e();
            Map<String, String> mapC = dVar.c();
            xk.a aVar = new xk.a();
            aVar.a = "HA_FULL_STAGE_BLOCK";
            aVar.b = AggregationType.STACK;
            aVar.c = dVar.a();
            aVar.l = null;
            aVar.e = "1.0.2";
            Throwable th = new Throwable("Main thread timeout.");
            th.setStackTrace(stackTraceElementArrE);
            aVar.k = th;
            HashMap map = new HashMap();
            aVar.i = map;
            map.put("collectType", "mainThreadBlock");
            map.put("cost", String.valueOf(dVar.b()));
            v.a aVar2 = v.a;
            map.put("deviceScore", Integer.valueOf(aVar2.b()));
            map.put("deviceLevel", Integer.valueOf(aVar2.a()));
            map.put("isSystemTrace", dVar.f() ? "1" : "0");
            BaseApplication baseApplication = com.aidc.immortal.a.a;
            if (!g0.b(baseApplication)) {
                baseApplication = null;
            }
            Boolean boolValueOf = baseApplication != null ? Boolean.valueOf(baseApplication.isApplicationForground()) : null;
            map.put("isForeground", String.valueOf(boolValueOf));
            if (i.a(boolValueOf, Boolean.TRUE)) {
                Activity topActivity = BaseApplication.getTopActivity();
                map.put("page", topActivity == null ? InitSecurityBridge.BLANK_STRING : topActivity.getClass().getName());
            }
            if (!mapC.isEmpty()) {
                map.putAll(mapC);
            }
            TLog.loge("AEJankBlockInfoReport", "exceptionArgs", map.toString());
            aVar.i = map;
            wk.b.a().b(com.aidc.immortal.a.a, aVar);
        }
    }
}
