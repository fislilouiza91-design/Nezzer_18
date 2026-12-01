package hb0;

import androidx.annotation.NonNull;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.service.utils.l;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(rc.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1653792776")) {
                iSurgeon.surgeon$dispatch("1653792776", new Object[]{dVar});
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("apiname", dVar.a);
            dimensionValueSetCreate.setValue("protocal", dVar.c);
            dimensionValueSetCreate.setValue("ip", dVar.b);
            dimensionValueSetCreate.setValue("connectchain", dVar.h);
            dimensionValueSetCreate.setValue("netEngine", dVar.i);
            dimensionValueSetCreate.setValue("mtopDownLevel", dVar.j);
            dimensionValueSetCreate.setValue("isFromCache", dVar.k ? "true" : "false");
            dimensionValueSetCreate.setValue("hasSentRequest", dVar.l ? "true" : "false");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("costtime", dVar.e);
            measureValueSetCreate.setValue("totalcosttime", dVar.d);
            measureValueSetCreate.setValue("recvsize", dVar.g);
            measureValueSetCreate.setValue("requestsize", dVar.f);
            AppMonitor.Stat.commit(ManifestProperty.FetchType.NETWORK, "api", dimensionValueSetCreate, measureValueSetCreate);
            l.a("Network.Monitor", String.format("[%s]:[%s]:[%s]:[%s]: %d|%d|%d|%d|", dVar.a, dVar.c, dVar.b, dVar.h, Long.valueOf(dVar.d), Long.valueOf(dVar.e), Long.valueOf(dVar.g), Long.valueOf(dVar.f)), new Object[0]);
        }

        public static void b(rc.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1221032092")) {
                iSurgeon.surgeon$dispatch("-1221032092", new Object[]{dVar});
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("apiname", dVar.a);
            dimensionValueSetCreate.setValue("protocal", dVar.c);
            dimensionValueSetCreate.setValue("ip", dVar.b);
            dimensionValueSetCreate.setValue("connectchain", dVar.h);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("costtime", dVar.e);
            measureValueSetCreate.setValue("recvsize", dVar.g);
            measureValueSetCreate.setValue("requestsize", dVar.f);
            AppMonitor.Stat.commit(ManifestProperty.FetchType.NETWORK, "COSMOS_API", dimensionValueSetCreate, (MeasureValueSet) null);
        }

        public static void c(rc.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-646452948")) {
                iSurgeon.surgeon$dispatch("-646452948", new Object[]{dVar});
                return;
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setValue("apiname", dVar.a);
                dimensionValueSetCreate.setValue("protocal", dVar.c);
                dimensionValueSetCreate.setValue("ip", dVar.b);
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                measureValueSetCreate.setValue("costtime", dVar.e);
                measureValueSetCreate.setValue("recvsize", dVar.g);
                measureValueSetCreate.setValue("requestsize", dVar.f);
                AppMonitor.Stat.commit(ManifestProperty.FetchType.NETWORK, "mtopApiStat", dimensionValueSetCreate, measureValueSetCreate);
                l.a("Network.Monitor", String.format("[%s]:[%s]:[%s]:[%s]: %d|%d|%d|%d|", dVar.a, dVar.c, dVar.b, dVar.h, Long.valueOf(dVar.d), Long.valueOf(dVar.e), Long.valueOf(dVar.g), Long.valueOf(dVar.f)), new Object[0]);
            } catch (Exception e) {
                l.d("monitor", e, new Object[0]);
            }
        }

        public static void d(c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1736575795")) {
                iSurgeon.surgeon$dispatch("-1736575795", new Object[]{cVar});
                return;
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setValue("apiname", cVar.a);
                dimensionValueSetCreate.setValue("errorMsg", cVar.e);
                dimensionValueSetCreate.setValue("serverErrorCode", cVar.d);
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                measureValueSetCreate.setValue("totalcosttime", cVar.b);
                measureValueSetCreate.setValue("netCode", cVar.c);
                AppMonitor.Stat.commit(ManifestProperty.FetchType.NETWORK, "cosmosApiStat", dimensionValueSetCreate, measureValueSetCreate);
                String str = cVar.a;
                int i = cVar.c;
                String str2 = cVar.e;
                String str3 = cVar.d;
                long j = cVar.b;
                l.a("Network.MonitorError", "[" + str + "]:[" + i + "]:[" + str2 + "]:[" + str3 + "]: " + j + "|" + j + "|", new Object[0]);
            } catch (Exception e) {
                l.d("monitor", e, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: hb0.b$b, reason: collision with other inner class name */
    public static class C0132b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2089692781")) {
                iSurgeon.surgeon$dispatch("-2089692781", new Object[]{dVar});
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("key", dVar.a);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("prepare", dVar.b);
            measureValueSetCreate.setValue(ManifestProperty.FetchType.NETWORK, dVar.c);
            measureValueSetCreate.setValue("render", dVar.d);
            measureValueSetCreate.setValue("all_cost", dVar.a());
            AppMonitor.Stat.commit("Page", PerformanceApi.NAME, dimensionValueSetCreate, measureValueSetCreate);
            String.format("[%s]:%d|%d|%d|%d|%d", dVar.a, Long.valueOf(dVar.a()), Long.valueOf(dVar.b), Long.valueOf(dVar.c), Long.valueOf(dVar.d), 0L);
        }
    }

    public static void a(@NonNull String str, @NonNull String str2, @NonNull HashMap map, @NonNull HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299409139")) {
            iSurgeon.surgeon$dispatch("-1299409139", new Object[]{str, str2, map, map2});
            return;
        }
        try {
            map.put("AppVersionCode", String.valueOf(wa0.b.b()));
            AppMonitor.Stat.commit(str, str2, DimensionValueSet.fromStringMap(map), MeasureValueSet.fromStringMap(map2));
        } catch (Exception e) {
            l.d("MonitorUtil", e, new Object[0]);
        }
    }
}
