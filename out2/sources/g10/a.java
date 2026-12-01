package g10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import f10.c;
import gk.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225572492")) {
            return (String) iSurgeon.surgeon$dispatch("225572492", new Object[]{this, cVar});
        }
        i.f(cVar, "state");
        long jH = cVar.h() - cVar.i();
        long jC = cVar.c() - cVar.d();
        long j = cVar.j() - cVar.k();
        long jF = cVar.f() - cVar.g();
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"parseCostTime\":" + jH);
        sb.append(",\"headerRenderCostTime\":" + jC);
        sb.append(",\"renderCostTime\":" + j);
        sb.append(",\"loadCostTime_Image\":" + jF);
        sb.append(",\"serverCost\":\"" + g(cVar.m()) + '\"');
        return b.a(sb, ",\"pageCreateCostTime\":0}", "StringBuilder().apply(builderAction).toString()");
    }

    @NotNull
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001940587")) {
            return (String) iSurgeon.surgeon$dispatch("1001940587", new Object[]{this, str});
        }
        i.f(str, "costTrackData");
        return str.length() == 0 ? InitSecurityBridge.BLANK_STRING : str;
    }

    @NotNull
    public final String c(@NotNull ArrayList arrayList) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096094806")) {
            return (String) iSurgeon.surgeon$dispatch("-1096094806", new Object[]{this, arrayList});
        }
        if (arrayList.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f10.a aVar = (f10.a) it.next();
            if (!z) {
                sb.append(",");
            }
            sb.append("\"" + aVar.d() + "\":{");
            sb.append("\"imageURL\":\"" + g(aVar.c()) + '\"');
            StringBuilder sb2 = new StringBuilder(",\"startTime\":");
            sb2.append(aVar.f());
            sb.append(sb2.toString());
            sb.append(",\"finishTime\":" + aVar.b());
            sb.append(",\"costTime\":" + aVar.a());
            sb.append(",\"renderType\":\"" + g(aVar.e()) + '\"');
            sb.append("}");
            z = false;
        }
        return b.a(sb, "}", "StringBuilder().apply(builderAction).toString()");
    }

    public final long d(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475790903") ? ((Long) iSurgeon.surgeon$dispatch("475790903", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).longValue() : j - j2;
    }

    public final long e(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "448740881") ? ((Long) iSurgeon.surgeon$dispatch("448740881", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).longValue() : j - j2;
    }

    public final long f(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881499828") ? ((Long) iSurgeon.surgeon$dispatch("-881499828", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).longValue() : j - j2;
    }

    public final String g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1987193692") ? (String) iSurgeon.surgeon$dispatch("-1987193692", new Object[]{this, str}) : t.p(t.p(t.p(t.p(t.p(str, "\\", "\\\\"), "\"", "\\\""), "\n", "\\n"), "\r", "\\r"), "\t", "\\t");
    }

    @NotNull
    public final String h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1160168885")) {
            return (String) iSurgeon.surgeon$dispatch("1160168885", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? "STREAM" : "DEFAULT";
    }

    public final boolean i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252810732")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-252810732", new Object[]{this, str})).booleanValue();
        }
        i.f(str, "threadName");
        return t.t(str, "preload", true);
    }

    public final boolean j(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722897891")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1722897891", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return i <= 100 || i2 <= 100;
    }
}
