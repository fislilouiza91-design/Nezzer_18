package ed0;

import com.alibaba.ha.bizerrorreporter.module.AggregationType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.TLog;
import dh0.v;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull dd0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126497099")) {
            iSurgeon.surgeon$dispatch("-126497099", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1601395195")) {
            iSurgeon2.surgeon$dispatch("1601395195", new Object[]{this, dVar});
        } else {
            StackTraceElement[] stackTraceElementArrE = dVar.e();
            if (stackTraceElementArrE != null && stackTraceElementArrE.length != 0) {
                HashMap map = new HashMap();
                String strB = dd0.g.b(stackTraceElementArrE);
                i.e(strB, "stackTraceStr");
                map.put("stack", strB);
                map.put("cost", String.valueOf(dVar.b()));
                String strA = dVar.a();
                if (strA == null) {
                    byte[] bytes = strB.getBytes(kotlin.text.d.b);
                    i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                    strA = ph.f.a(bytes);
                }
                i.e(strA, "blockInfo.getAggregation…ckTraceStr.toByteArray())");
                map.put("uniqueId", strA);
                map.put("isSystemTrace", dVar.f() ? "1" : "0");
                map.putAll(dVar.c());
                ke.i.u("AE_MainThread_Block_Canary", map);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-15598432")) {
            iSurgeon3.surgeon$dispatch("-15598432", new Object[]{this, dVar});
            return;
        }
        if (dd0.b.a.a().c()) {
            StackTraceElement[] stackTraceElementArrE2 = dVar.e();
            Map<String, String> mapC = dVar.c();
            if (stackTraceElementArrE2 == null || stackTraceElementArrE2.length == 0 || !mapC.containsKey("page") || !mapC.containsKey("pageStage")) {
                return;
            }
            xk.a aVar = new xk.a();
            aVar.a = "HA_MAIN_THREAD_BLOCK_METHOD";
            aVar.b = AggregationType.STACK;
            aVar.c = dVar.a();
            aVar.l = null;
            aVar.e = "1.0.2";
            Throwable th = new Throwable("Main thread blocked.");
            th.setStackTrace(stackTraceElementArrE2);
            aVar.k = th;
            HashMap map2 = new HashMap();
            aVar.i = map2;
            map2.put("collectType", "mainThreadBlockMethod");
            map2.put("cost", String.valueOf(dVar.b()));
            v.a aVar2 = v.a;
            map2.put("deviceScore", Integer.valueOf(aVar2.b()));
            map2.put("deviceLevel", Integer.valueOf(aVar2.a()));
            map2.put("isSystemTrace", dVar.f() ? "1" : "0");
            if (!mapC.isEmpty()) {
                map2.putAll(mapC);
            }
            TLog.loge("AEApmBlockInfoReport", "exceptionArgs", map2.toString());
            aVar.i = map2;
            wk.b.a().b(com.aidc.immortal.a.a, aVar);
        }
    }
}
