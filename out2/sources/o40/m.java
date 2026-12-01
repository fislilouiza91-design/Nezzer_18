package o40;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int i;

    @NotNull
    public static final m a = new m();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public static final HashMap<String, String> c = new HashMap<>();
    public static int d = -1;
    public static int e = -1;

    @NotNull
    public static final LinkedHashSet f = new LinkedHashSet();

    @NotNull
    public static final LinkedHashSet g = new LinkedHashSet();

    @NotNull
    public static final LinkedHashSet h = new LinkedHashSet();

    @NotNull
    public static String j = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static String k = InitSecurityBridge.BLANK_STRING;

    public final void a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805394420")) {
            iSurgeon.surgeon$dispatch("-1805394420", new Object[]{this, str, str2});
        } else {
            if (str == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            b.put(str, str2);
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "514662361") ? ((Integer) iSurgeon.surgeon$dispatch("514662361", new Object[]{this})).intValue() : e;
    }

    @NotNull
    public final Set<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-222938355") ? (Set) iSurgeon.surgeon$dispatch("-222938355", new Object[]{this}) : g;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393613891") ? ((Integer) iSurgeon.surgeon$dispatch("-1393613891", new Object[]{this})).intValue() : d;
    }

    @NotNull
    public final Set<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1568318008") ? (Set) iSurgeon.surgeon$dispatch("1568318008", new Object[]{this}) : h;
    }

    public final void f(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310904809")) {
            iSurgeon.surgeon$dispatch("1310904809", new Object[]{this, Integer.valueOf(i2)});
        } else {
            e = i2;
        }
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100690388")) {
            iSurgeon.surgeon$dispatch("1100690388", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            j = str;
        }
    }

    public final void h(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898105306")) {
            iSurgeon.surgeon$dispatch("1898105306", new Object[]{this, Integer.valueOf(i2)});
        } else {
            i = i2;
        }
    }

    public final void i(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011084155")) {
            iSurgeon.surgeon$dispatch("-2011084155", new Object[]{this, Integer.valueOf(i2)});
        } else {
            d = i2;
        }
    }

    public final void j(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340298077")) {
            iSurgeon.surgeon$dispatch("1340298077", new Object[]{this, str});
        } else {
            k = str;
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682575831")) {
            iSurgeon.surgeon$dispatch("682575831", new Object[]{this});
            return;
        }
        HashMap<String, String> map = c;
        x40.e eVar = x40.e.a;
        map.put("launchType", eVar.O() ? "1" : "2");
        map.put("flashType", (eVar.c0() ? "1" : "0").toString());
        map.put("isFirstOpenAfterInstall", String.valueOf(eVar.g0()));
        map.put("enableHomeScreenShot", String.valueOf(eVar.m()));
        j jVar = j.a;
        map.put("refreshByUser", String.valueOf(jVar.T()));
        map.put("startSPCountValidOptV2", String.valueOf(jVar.b0()));
        map.put("hitSPCountValidOptV2", String.valueOf(jVar.G()));
        map.put("interactiveTime", jVar.H());
        map.put("TTI", String.valueOf(jVar.p()));
        map.put("optSPCountValid", String.valueOf(x40.c.a.i("optSPCountValidV2", false)));
        nt.e eVar2 = nt.e.a;
        map.put("spDataReuseCount", String.valueOf(eVar2.f()));
        map.put("traceIds", h.toString());
        map.put("produceSPTaskErrorMsgList", b.toString());
        map.put("produceSPCount", String.valueOf(d));
        map.put("produceSkipFloorInfo", f.toString());
        map.put("produceFirstScreenCheckFailInfo", g.toString());
        map.put("produceFirstScreenDataSize", String.valueOf(i));
        map.put("produceHitSPCountOpt", String.valueOf(jVar.F()));
        map.put("produceHitSPCountOptV2", String.valueOf(jVar.G()));
        map.put("produceANCDataRemoteCount", String.valueOf(eVar2.b()));
        map.put("produceANCDataSPCount", String.valueOf(eVar2.h()));
        map.put("produceANCDataAHECount", String.valueOf(eVar2.d()));
        map.put("produceFirstScreenData", j);
        map.put("produceSPData", k);
        map.put("produceANCSavedResult", String.valueOf(eVar2.g()));
        map.put("produceANCSpMapSize", String.valueOf(eVar2.i()));
        if (eVar2.a() != null) {
            map.put("produceErrorMsgList", eVar2.a());
        }
        map.put("produceANDSPDataReady", eVar2.e() ? "0" : "1");
        map.put("consumeANCSPDataValid", String.valueOf(jVar.Y()));
        map.put("consumeSPCountValid", String.valueOf(x40.f.d.a("produceSPCountValid", false)));
        map.put("consumeSPDataReady", String.valueOf(eVar.l0()));
        map.put("consumeSPDataEmpty", String.valueOf(jVar.q0()));
        map.put("consumeSPCount", String.valueOf(e));
        map.put("consumeRetryLoadSPData", String.valueOf(eVar.f0()));
        map.put("consumeReloadSPCost", String.valueOf(jVar.a0()));
        Boolean boolJ = eVar.J();
        map.put("consumeRenderBySP", boolJ == null ? null : boolJ.toString());
        ke.i.u("Home_SP_Monitor", map);
        h hVar = h.a;
        String strC0 = jVar.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            sbB.append(kotlin.jvm.internal.i.l(map, "Home_SP_Monitor:: ancParams = "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(map, "Home_SP_Monitor:: ancParams = "));
            }
        }
    }
}
