package r9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import ec.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f15626a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f15627b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f15628c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashMap f15629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static AERequestPerformanceModel f15630e;

    static {
        new LinkedHashMap();
        f15629d = new HashMap();
    }

    public final void a(@Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664772892")) {
            iSurgeon.surgeon$dispatch("-1664772892", new Object[]{this, "Category_Page", lVar, "rcmd"});
            return;
        }
        if (lVar == null || lVar.f13161n == null || f15630e != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = lVar.f13161n;
        i.e(str, "netStatistic.eagleEyeTraceId");
        AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel("Category_Page", str, jCurrentTimeMillis);
        f15630e = aERequestPerformanceModel;
        aERequestPerformanceModel.setSubBiz("rcmd");
        AERequestPerformanceModel aERequestPerformanceModel2 = f15630e;
        if (aERequestPerformanceModel2 != null) {
            aERequestPerformanceModel2.setMtopName("mtop.relationrecommend.aliexpressrecommend.recommend");
        }
        AERequestPerformanceModel aERequestPerformanceModel3 = f15630e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1213600016")) {
            iSurgeon2.surgeon$dispatch("1213600016", new Object[]{this, lVar, aERequestPerformanceModel3});
        } else {
            HashMap map = new HashMap();
            map.put("serverRT", lVar.f13162o);
            map.put("firstDataRecTime", String.valueOf(lVar.f13156i));
            map.put("sendDataSize", String.valueOf(lVar.f13157j));
            map.put("recDataSize", String.valueOf(lVar.f13158k));
            map.put("connectionType", lVar.f13150c);
            map.putAll(f15629d);
            if (aERequestPerformanceModel3 != null) {
                aERequestPerformanceModel3.setCustomBizParams(map);
            }
        }
        AERequestPerformanceModel aERequestPerformanceModel4 = f15630e;
        if (aERequestPerformanceModel4 == null) {
            return;
        }
        aERequestPerformanceModel4.setRenderType("realData");
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588377000")) {
            iSurgeon.surgeon$dispatch("-588377000", new Object[]{this});
        } else if (f15628c <= 0) {
            f15628c = System.currentTimeMillis();
            if (f15627b) {
                return;
            }
            f15627b = true;
        }
    }
}
