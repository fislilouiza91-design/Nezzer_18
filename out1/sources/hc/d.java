package hc;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.NetWorkUtil;
import com.aliexpress.service.utils.l;
import com.facebook.m;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d extends b61.c<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Handler f13744v = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.aliexpress.service.task.task.async.a f13745u;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TaskStats f13746a;

        public a(TaskStats taskStats) {
            this.f13746a = taskStats;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TaskStats taskStats = this.f13746a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1125221288")) {
                iSurgeon.surgeon$dispatch("-1125221288", new Object[]{this});
                return;
            }
            try {
                HashMap map = new HashMap();
                map.put(AHECanIUseDataParser.AHE_API_TYPE, taskStats.name);
                map.put("country", Locale.getDefault().getCountry());
                map.put("ret", String.valueOf(taskStats.resultCode));
                map.put("connType", NetWorkUtil.d());
                map.put("connectionType", taskStats.connectionType);
                map.put("deviceModel", Build.MODEL);
                map.put("deviceLevel", sc.b.a());
                map.put("version", com.aliexpress.service.utils.a.k(com.aidc.immortal.a.f6247a));
                map.put("isMainThreadCallback", String.valueOf(taskStats.isMainThreadCallback));
                map.put("isSyncRequestMtop", String.valueOf(taskStats.isSyncRequestMtop));
                map.put("isSessionExpired", String.valueOf(taskStats.isSessionExpired));
                map.put("isSSL", String.valueOf(taskStats.isSSL));
                HashMap map2 = new HashMap();
                map2.put("createTime-scheduleExecuteTime", Double.valueOf(taskStats.scheduleExecuteTime - taskStats.createTime));
                map2.put("totalTime", Double.valueOf(taskStats.callbackTime - taskStats.scheduleExecuteTime));
                map2.put("bussinessTotalTime", Double.valueOf(taskStats.callbackEndTime - taskStats.scheduleExecuteTime));
                map2.put("absTotalTime", Double.valueOf(taskStats.callbackEndTime - taskStats.createTime));
                map2.put("executeTime", Double.valueOf(taskStats.executeEndTime - taskStats.executeTime));
                map2.put("netsceneRequestTime", Double.valueOf(taskStats.netsceneRequestEndTime - taskStats.netsceneRequestTime));
                map2.put("gdmnetRequestTime", Double.valueOf(taskStats.gdmnetRequestEndTime - taskStats.gdmnetRequestTime));
                map2.put("doMtopRequestTime", Double.valueOf(taskStats.doMtopRequestEndTime - taskStats.doMtopRequestTime));
                map2.put("mtopRequestTime", Double.valueOf(taskStats.mtopRequestEndTime - taskStats.mtopRequestTime));
                map2.put("mtopJsonParseTime", Double.valueOf(taskStats.mtopJsonParseEndTime - taskStats.mtopJsonParseTime));
                map2.put("parseResponseTime", Double.valueOf(taskStats.parseResponseEndTime - taskStats.parseResponseTime));
                map2.put("taskDoneCallbackProcessTime", Double.valueOf(taskStats.taskDoneCallbackEndTime - taskStats.taskDoneCallbackTime));
                map2.put("scheduleWaitTime", Double.valueOf(taskStats.executeTime - taskStats.submitTime));
                map2.put("bussinessProcessTime", Double.valueOf(taskStats.callbackEndTime - taskStats.callbackTime));
                map2.put("deviceScore", Double.valueOf(sc.b.b()));
                map2.put("mtopTotalTime", Double.valueOf(taskStats.mtopTotalTime));
                map2.put("mtopNetTotalTime", Double.valueOf(taskStats.mtopNetTotalTime));
                map2.put("mtopWaitExecuteTime", Double.valueOf(taskStats.mtopWaitExecuteTime));
                map2.put("mtopComputeWuaTime", Double.valueOf(taskStats.mtopComputeWuaTime));
                map2.put("mtopComputeMiniWuaTime", Double.valueOf(taskStats.mtopComputeMiniWuaTime));
                map2.put("firstDataTime", Double.valueOf(taskStats.firstDataTime));
                map2.put("serverRT", Double.valueOf(taskStats.serverRT));
                map2.put("recDataTime", Double.valueOf(taskStats.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(taskStats.oneWayTime_ANet));
                map2.put("sendWaitTime", Double.valueOf(taskStats.sendWaitTime));
                map2.put("processTime", Double.valueOf(taskStats.processTime));
                map2.put("sendSize", Double.valueOf(taskStats.sendSize));
                map2.put("recvSize", Double.valueOf(taskStats.recvSize));
                map2.put("dataSpeed", Double.valueOf(taskStats.dataSpeed));
                map2.put("retryTimes", Double.valueOf(taskStats.retryTimes));
                l.e("gdmsdk", "gdmStats dimensions:" + map, new Object[0]);
                l.e("gdmsdk", "gdmStats measures:" + map2, new Object[0]);
                d.t(d.this, taskStats);
                rc.b.a(map, map2);
            } catch (Throwable th2) {
                l.d("gdmsdk", th2, new Object[0]);
            }
        }
    }

    public d() {
        this(null, -1, null, false);
    }

    public static void t(d dVar, TaskStats taskStats) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316157376")) {
            iSurgeon.surgeon$dispatch("-1316157376", new Object[]{dVar, taskStats});
            return;
        }
        if (GdmNetConfig.e().l()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-864900224")) {
                iSurgeon2.surgeon$dispatch("-864900224", new Object[]{dVar, taskStats});
                return;
            }
            long j10 = taskStats.createTime;
            if (j10 > 0) {
                long j11 = taskStats.scheduleExecuteTime;
                if (j11 > 0 && taskStats.submitTime > 0 && taskStats.executeTime > 0 && taskStats.netsceneRequestTime > 0 && taskStats.gdmnetRequestTime > 0 && taskStats.doMtopRequestTime > 0 && taskStats.mtopRequestTime > 0 && taskStats.mtopRequestEndTime > 0 && taskStats.mtopJsonParseTime > 0 && taskStats.mtopJsonParseEndTime > 0 && taskStats.doMtopRequestEndTime > 0 && taskStats.parseResponseTime > 0 && taskStats.parseResponseEndTime > 0 && taskStats.gdmnetRequestEndTime > 0 && taskStats.scheduleFinishTime > 0 && taskStats.taskDoneCallbackTime > 0 && taskStats.taskDoneCallbackEndTime > 0 && taskStats.executeEndTime > 0 && taskStats.callbackTime > 0 && taskStats.callbackEndTime > 0) {
                    if (j11 < j10) {
                        StringBuilder sb2 = new StringBuilder("Error scheduleExecuteTime=");
                        sb2.append(taskStats.scheduleExecuteTime);
                        sb2.append(", createTime=");
                        sb2.append(taskStats.createTime);
                        sb2.append(", createTime-scheduleExecuteTime=");
                        l.c("gdmsdk", m.a(taskStats.scheduleExecuteTime, taskStats.createTime, sb2), new Object[0]);
                    }
                    if (taskStats.callbackTime < taskStats.scheduleExecuteTime) {
                        StringBuilder sb3 = new StringBuilder("Error callbackTime=");
                        sb3.append(taskStats.callbackTime);
                        sb3.append(", scheduleExecuteTime=");
                        sb3.append(taskStats.scheduleExecuteTime);
                        sb3.append(", totalTime=");
                        l.c("gdmsdk", m.a(taskStats.callbackTime, taskStats.scheduleExecuteTime, sb3), new Object[0]);
                    }
                    if (taskStats.callbackEndTime < taskStats.scheduleExecuteTime) {
                        StringBuilder sb4 = new StringBuilder("Error callbackEndTime=");
                        sb4.append(taskStats.callbackEndTime);
                        sb4.append(", scheduleExecuteTime=");
                        sb4.append(taskStats.scheduleExecuteTime);
                        sb4.append(", bussinessTotalTime=");
                        l.c("gdmsdk", m.a(taskStats.callbackEndTime, taskStats.scheduleExecuteTime, sb4), new Object[0]);
                    }
                    if (taskStats.callbackEndTime < taskStats.createTime) {
                        StringBuilder sb5 = new StringBuilder("Error callbackEndTime=");
                        sb5.append(taskStats.callbackEndTime);
                        sb5.append(", createTime=");
                        sb5.append(taskStats.createTime);
                        sb5.append(", absTotalTime=");
                        l.c("gdmsdk", m.a(taskStats.callbackEndTime, taskStats.createTime, sb5), new Object[0]);
                    }
                    if (taskStats.executeEndTime < taskStats.executeTime) {
                        StringBuilder sb6 = new StringBuilder("Error executeEndTime=");
                        sb6.append(taskStats.executeEndTime);
                        sb6.append(", executeTime=");
                        sb6.append(taskStats.executeTime);
                        sb6.append(", executeTime=");
                        l.c("gdmsdk", m.a(taskStats.executeEndTime, taskStats.executeTime, sb6), new Object[0]);
                    }
                    if (taskStats.netsceneRequestEndTime < taskStats.netsceneRequestTime) {
                        StringBuilder sb7 = new StringBuilder("Error netsceneRequestEndTime=");
                        sb7.append(taskStats.netsceneRequestEndTime);
                        sb7.append(", netsceneRequestTime=");
                        sb7.append(taskStats.netsceneRequestTime);
                        sb7.append(", netsceneRequestTime=");
                        l.c("gdmsdk", m.a(taskStats.netsceneRequestEndTime, taskStats.netsceneRequestTime, sb7), new Object[0]);
                    }
                    if (taskStats.gdmnetRequestEndTime < taskStats.gdmnetRequestTime) {
                        StringBuilder sb8 = new StringBuilder("Error gdmnetRequestEndTime=");
                        sb8.append(taskStats.gdmnetRequestEndTime);
                        sb8.append(", gdmnetRequestTime=");
                        sb8.append(taskStats.gdmnetRequestTime);
                        sb8.append(", gdmnetRequestTime=");
                        l.c("gdmsdk", m.a(taskStats.gdmnetRequestEndTime, taskStats.gdmnetRequestTime, sb8), new Object[0]);
                    }
                    if (taskStats.doMtopRequestEndTime < taskStats.doMtopRequestTime) {
                        StringBuilder sb9 = new StringBuilder("Error doMtopRequestEndTime=");
                        sb9.append(taskStats.doMtopRequestEndTime);
                        sb9.append(", doMtopRequestTime=");
                        sb9.append(taskStats.doMtopRequestTime);
                        sb9.append(", doMtopRequestTime=");
                        l.c("gdmsdk", m.a(taskStats.doMtopRequestEndTime, taskStats.doMtopRequestTime, sb9), new Object[0]);
                    }
                    if (taskStats.mtopRequestEndTime < taskStats.mtopRequestTime) {
                        StringBuilder sb10 = new StringBuilder("Error mtopRequestEndTime=");
                        sb10.append(taskStats.mtopRequestEndTime);
                        sb10.append(", mtopRequestTime=");
                        sb10.append(taskStats.mtopRequestTime);
                        sb10.append(", mtopRequestTime=");
                        l.c("gdmsdk", m.a(taskStats.mtopRequestEndTime, taskStats.mtopRequestTime, sb10), new Object[0]);
                    }
                    if (taskStats.mtopJsonParseEndTime < taskStats.mtopJsonParseTime) {
                        StringBuilder sb11 = new StringBuilder("Error mtopJsonParseEndTime=");
                        sb11.append(taskStats.mtopJsonParseEndTime);
                        sb11.append(", mtopJsonParseTime=");
                        sb11.append(taskStats.mtopJsonParseTime);
                        sb11.append(", mtopJsonParseTime=");
                        l.c("gdmsdk", m.a(taskStats.mtopJsonParseEndTime, taskStats.mtopJsonParseTime, sb11), new Object[0]);
                    }
                    if (taskStats.parseResponseEndTime < taskStats.parseResponseTime) {
                        StringBuilder sb12 = new StringBuilder("Error parseResponseEndTime=");
                        sb12.append(taskStats.parseResponseEndTime);
                        sb12.append(", parseResponseTime=");
                        sb12.append(taskStats.parseResponseTime);
                        sb12.append(", parseResponseTime=");
                        l.c("gdmsdk", m.a(taskStats.parseResponseEndTime, taskStats.parseResponseTime, sb12), new Object[0]);
                    }
                    if (taskStats.taskDoneCallbackEndTime < taskStats.taskDoneCallbackTime) {
                        StringBuilder sb13 = new StringBuilder("Error taskDoneCallbackEndTime=");
                        sb13.append(taskStats.taskDoneCallbackEndTime);
                        sb13.append(", taskDoneCallbackTime=");
                        sb13.append(taskStats.taskDoneCallbackTime);
                        sb13.append(", taskDoneCallbackProcessTime=");
                        l.c("gdmsdk", m.a(taskStats.taskDoneCallbackEndTime, taskStats.taskDoneCallbackTime, sb13), new Object[0]);
                    }
                    if (taskStats.executeTime < taskStats.submitTime) {
                        StringBuilder sb14 = new StringBuilder("Error executeTime=");
                        sb14.append(taskStats.executeTime);
                        sb14.append(", submitTime=");
                        sb14.append(taskStats.submitTime);
                        sb14.append(", scheduleWaitTime=");
                        l.c("gdmsdk", m.a(taskStats.executeTime, taskStats.submitTime, sb14), new Object[0]);
                    }
                    if (taskStats.callbackEndTime < taskStats.callbackTime) {
                        StringBuilder sb15 = new StringBuilder("Error callbackEndTime=");
                        sb15.append(taskStats.callbackEndTime);
                        sb15.append(", callbackTime=");
                        sb15.append(taskStats.callbackTime);
                        sb15.append(", bussinessProcessTime=");
                        l.c("gdmsdk", m.a(taskStats.callbackEndTime, taskStats.callbackTime, sb15), new Object[0]);
                        return;
                    }
                    return;
                }
            }
            l.c("gdmsdk", "Error TaskStats:" + taskStats.toString(), new Object[0]);
        }
    }

    public final void b(d61.a<c> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962432970")) {
            iSurgeon.surgeon$dispatch("962432970", new Object[]{this, aVar});
            return;
        }
        super.b(aVar);
        com.aliexpress.service.task.task.async.a aVar2 = this.f13745u;
        if (aVar2 != null) {
            aVar2.c(this);
        }
    }

    public final void p(TaskStats taskStats) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520134164")) {
            iSurgeon.surgeon$dispatch("1520134164", new Object[]{this, taskStats});
        } else {
            f13744v.post(new a(taskStats));
            super.p(taskStats);
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620443445")) {
            iSurgeon.surgeon$dispatch("-620443445", new Object[]{this});
            return;
        }
        b bVar = b.f13737a;
        if (bVar.d()) {
            bVar.b(this);
        } else {
            d(new hc.a());
        }
    }

    public d(com.aliexpress.service.task.task.async.a aVar, int i10, b61.b bVar, boolean z10) {
        super(i10, bVar, z10);
        this.f13745u = aVar;
        if (aVar != null) {
            aVar.a(this);
        }
        l(d61.e.a());
    }
}
