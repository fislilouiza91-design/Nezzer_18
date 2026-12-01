package mc;

import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.MtopStreamRequestLogic;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14704a = dn.a.a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f14705b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mc.a$a, reason: collision with other inner class name */
    public static class C0162a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14706a = new a();
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "828406737") ? (a) iSurgeon.surgeon$dispatch("828406737", new Object[0]) : C0162a.f14706a;
    }

    public static String b(@NonNull com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077939051")) {
            return (String) iSurgeon.surgeon$dispatch("-1077939051", new Object[]{eVar});
        }
        StringBuilder sbB = v.b(eVar.getClass().getName(), "_");
        sbB.append(eVar.hashCode());
        return sbB.toString();
    }

    public final boolean c(@NonNull com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357926415")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1357926415", new Object[]{this, eVar})).booleanValue();
        }
        Boolean bool = (Boolean) f14705b.get(b(eVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void d(@NonNull com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240704303")) {
            iSurgeon.surgeon$dispatch("-240704303", new Object[]{this, eVar});
            return;
        }
        String strB = b(eVar);
        ConcurrentHashMap concurrentHashMap = f14705b;
        if (concurrentHashMap.containsKey(strB)) {
            return;
        }
        concurrentHashMap.put(strB, Boolean.TRUE);
    }

    public final void e(GdmOceanNetScene gdmOceanNetScene, nc.a aVar) throws GdmBaseException {
        char c10;
        String str;
        long jUptimeMillis;
        long j10;
        long j11;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534337162")) {
            iSurgeon.surgeon$dispatch("534337162", new Object[]{this, gdmOceanNetScene, aVar});
            return;
        }
        oc.a.f15058a.a();
        SystemClock.uptimeMillis();
        boolean z10 = f14704a;
        long jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : 0L;
        String strA = com.alibaba.aliexpress.gundam.ocean.c.a();
        StringBuilder sbA = androidx.appcompat.view.a.a("[", strA, "] request api ");
        sbA.append(gdmOceanNetScene.getApiName());
        l.j("Network.GdmMtopStreamApiImpl", sbA.toString(), new Object[0]);
        if (z10) {
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[", strA, "] request api ");
            c10 = 1;
            sbA2.append(gdmOceanNetScene.getApiName());
            sbA2.append(" getRequestId cost ");
            l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sbA2, jUptimeMillis3 - jUptimeMillis2, "ms"), new Object[0]);
        } else {
            c10 = 1;
        }
        gdmOceanNetScene.setReqId(strA);
        if (z10) {
            jUptimeMillis2 = SystemClock.uptimeMillis();
        }
        if (z10) {
            jUptimeMillis2 = SystemClock.uptimeMillis();
        }
        String strB = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(gdmOceanNetScene.getApiName(), gdmOceanNetScene.getApiVersion());
        if (z10) {
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            StringBuilder sbA3 = androidx.appcompat.view.a.a("[", strA, "] request api ");
            sbA3.append(gdmOceanNetScene.getApiName());
            sbA3.append(" getApiParseValue ");
            l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sbA3, jUptimeMillis4 - jUptimeMillis2, "ms"), new Object[0]);
        }
        boolean zIsMtopForce = gdmOceanNetScene.isMtopForce();
        TaskStats taskStats = gdmOceanNetScene.getTaskStats();
        boolean zF = com.alibaba.aliexpress.gundam.ocean.mtop.a.f(gdmOceanNetScene.getApiName(), gdmOceanNetScene.getApiVersion());
        if (!zF) {
            str = strB;
            if (str == null && taskStats != null) {
                taskStats.setName(gdmOceanNetScene.getApiName() + "$" + gdmOceanNetScene.getApiVersion());
            }
        } else if (taskStats != null) {
            StringBuilder sb2 = new StringBuilder();
            str = strB;
            sb2.append(gdmOceanNetScene.getApiName());
            sb2.append("$");
            sb2.append(gdmOceanNetScene.getApiVersion());
            taskStats.setName(sb2.toString());
        } else {
            str = strB;
        }
        if (i.b().interceptStreamRequest(gdmOceanNetScene, aVar)) {
            return;
        }
        if (str != null || zF || zIsMtopForce) {
            l.e("Network.GdmMtopStreamApiImpl", gdmOceanNetScene.getLogReqId() + "mtop request", new Object[0]);
            if (taskStats != null) {
                taskStats.doMtopRequestTime = SystemClock.uptimeMillis();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1778111785")) {
                Object[] objArr = new Object[3];
                objArr[0] = this;
                objArr[c10] = gdmOceanNetScene;
                objArr[2] = aVar;
                iSurgeon2.surgeon$dispatch("-1778111785", objArr);
            } else {
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                    j10 = jUptimeMillis;
                } else {
                    jUptimeMillis = 0;
                    j10 = 0;
                }
                i.b().onPreExecute(gdmOceanNetScene);
                MtopStreamRequestLogic mtopStreamRequestLogic = new MtopStreamRequestLogic(gdmOceanNetScene);
                if (z10) {
                    long jUptimeMillis5 = SystemClock.uptimeMillis();
                    StringBuilder sb3 = new StringBuilder("[");
                    sb3.append(gdmOceanNetScene.getReqId());
                    sb3.append("] request api ");
                    sb3.append(gdmOceanNetScene.getApiName());
                    sb3.append(" new MtopRequestBusiness cost ");
                    j11 = jUptimeMillis;
                    i10 = 0;
                    l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sb3, jUptimeMillis5 - j11, "ms"), new Object[0]);
                } else {
                    j11 = jUptimeMillis;
                    i10 = 0;
                }
                try {
                    mtopStreamRequestLogic.g(aVar);
                } catch (IllegalArgumentException e10) {
                    l.c("Network.GdmMtopStreamApiImpl", "some else for NetScene define", new Object[i10]);
                    String apiName = gdmOceanNetScene.getApiName();
                    String str2 = "mtop request IllegalArgumentException: " + e10.getMessage();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1945614791")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = this;
                        objArr2[c10] = apiName;
                        objArr2[2] = str2;
                    } else {
                        ec.l lVar = new ec.l();
                        lVar.f13148a = apiName;
                        lVar.f13151d = GdmEngineMode.MtopEngine;
                        lVar.f13149b = str2;
                    }
                }
                if (gdmOceanNetScene.isEnableThreadSwitchOpt()) {
                    b.a();
                }
                long jUptimeMillis6 = z10 ? SystemClock.uptimeMillis() : j11;
                if (z10) {
                    long jUptimeMillis7 = SystemClock.uptimeMillis();
                    StringBuilder sb4 = new StringBuilder("[");
                    sb4.append(gdmOceanNetScene.getReqId());
                    sb4.append("] request api ");
                    sb4.append(gdmOceanNetScene.getApiName());
                    sb4.append(" trackStartRequest cost ");
                    l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sb4, jUptimeMillis7 - jUptimeMillis6, "ms"), new Object[0]);
                }
                if (z10) {
                    long jUptimeMillis8 = SystemClock.uptimeMillis();
                    StringBuilder sb5 = new StringBuilder("[");
                    sb5.append(gdmOceanNetScene.getReqId());
                    sb5.append("] request api ");
                    sb5.append(gdmOceanNetScene.getApiName());
                    sb5.append(" doMtopRequest cost ");
                    l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sb5, jUptimeMillis8 - j10, "ms"), new Object[0]);
                }
            }
            if (taskStats != null) {
                taskStats.doMtopRequestEndTime = SystemClock.uptimeMillis();
            }
        }
        if (z10) {
            long jUptimeMillis9 = SystemClock.uptimeMillis();
            StringBuilder sbA4 = androidx.appcompat.view.a.a("[", strA, "]request api ");
            sbA4.append(gdmOceanNetScene.getApiName());
            sbA4.append(" doRequest cost ");
            l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sbA4, jUptimeMillis9 - jUptimeMillis2, "ms"), new Object[0]);
        }
        if (z10) {
            jUptimeMillis2 = SystemClock.uptimeMillis();
        }
        if (z10) {
            long jUptimeMillis10 = SystemClock.uptimeMillis();
            StringBuilder sbA5 = androidx.appcompat.view.a.a("[", strA, "] request api ");
            sbA5.append(gdmOceanNetScene.getApiName());
            sbA5.append(" InterceptorManager.get().onPostExecute cost ");
            l.e("Network.GdmMtopStreamApiImpl", a50.a.d(sbA5, jUptimeMillis10 - jUptimeMillis2, "ms"), new Object[0]);
        }
    }
}
