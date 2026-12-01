package nt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static String b = "";
    public static boolean c = false;

    @Nullable
    public static f d = null;
    public static int e = 0;
    public static int f = 0;
    public static int g = 0;
    public static int h = 0;

    @NotNull
    public static String i = "";
    public static boolean j;

    @Nullable
    public static String l;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final HashMap<String, String> k = new HashMap<>();

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1376946881") ? (String) iSurgeon.surgeon$dispatch("1376946881", new Object[]{this}) : l;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632545197") ? ((Integer) iSurgeon.surgeon$dispatch("-1632545197", new Object[]{this})).intValue() : e;
    }

    @Nullable
    public final f c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727039032") ? (f) iSurgeon.surgeon$dispatch("1727039032", new Object[]{this}) : d;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880604691")) {
            return ((Integer) iSurgeon.surgeon$dispatch("880604691", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1235261030") ? ((Boolean) iSurgeon.surgeon$dispatch("-1235261030", new Object[]{this})).booleanValue() : c;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1652446615") ? ((Integer) iSurgeon.surgeon$dispatch("-1652446615", new Object[]{this})).intValue() : h;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148130587") ? ((Boolean) iSurgeon.surgeon$dispatch("1148130587", new Object[]{this})).booleanValue() : j;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1156988953") ? ((Integer) iSurgeon.surgeon$dispatch("1156988953", new Object[]{this})).intValue() : g;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294939685") ? ((Integer) iSurgeon.surgeon$dispatch("1294939685", new Object[]{this})).intValue() : f;
    }

    public final void j(int i2, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337340515")) {
            iSurgeon.surgeon$dispatch("-337340515", new Object[]{this, str, Integer.valueOf(i2)});
            return;
        }
        i.f(str, "key");
        HashMap<String, String> map = k;
        if (i2 == 0) {
            map.put("renderingfloor", str);
            map.put("renderingfloorTime", String.valueOf(System.currentTimeMillis()));
        } else if (i2 != 1) {
            map.put("spfloor", str);
            map.put("spfloorTime", String.valueOf(System.currentTimeMillis()));
        } else {
            map.put("renderFinishfloor", str);
            map.put("renderFinishfloorTime", String.valueOf(System.currentTimeMillis()));
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036271873")) {
            iSurgeon.surgeon$dispatch("-1036271873", new Object[]{this});
        } else {
            g = 0;
            l = null;
        }
    }

    public final void l(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078697190")) {
            iSurgeon.surgeon$dispatch("2078697190", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        HashMap<String, String> map = k;
        map.put("spDataReady", c ? "0" : "1");
        map.put("spBizType", b);
        map.put("savedDataRemoteCount", String.valueOf(e));
        map.put("savedDataSPCount", String.valueOf(g));
        map.put("savedDataAHECount", String.valueOf(0));
        map.put("dataSavedResult", String.valueOf(j));
        map.put("spMapSize", String.valueOf(f));
        map.put("spIsCompensating", String.valueOf(z));
        map.put("spHistoryResult", i);
        String str = l;
        if (str != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "1111350549") ? (HashMap) iSurgeon2.surgeon$dispatch("1111350549", new Object[]{a}) : map).put("errorMsg", str);
        }
        map.put("savedTime", String.valueOf(System.currentTimeMillis()));
        ke.i.u("ADC_SP_APM", map);
    }

    public final void m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146647491")) {
            iSurgeon.surgeon$dispatch("-146647491", new Object[]{this, str});
        } else {
            l = str;
        }
    }

    public final void n(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414797393")) {
            iSurgeon.surgeon$dispatch("-414797393", new Object[]{this, Integer.valueOf(i2)});
        } else {
            e = i2;
        }
    }

    public final void o(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650450368")) {
            iSurgeon.surgeon$dispatch("-650450368", new Object[]{this, fVar});
        } else {
            d = fVar;
        }
    }

    public final void p(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721399832")) {
            iSurgeon.surgeon$dispatch("1721399832", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            b = str;
        }
    }

    public final void q(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281693042")) {
            iSurgeon.surgeon$dispatch("1281693042", new Object[]{this, Boolean.valueOf(z)});
        } else {
            c = z;
        }
    }

    public final void r(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928903079")) {
            iSurgeon.surgeon$dispatch("-1928903079", new Object[]{this, Integer.valueOf(i2)});
        } else {
            h = i2;
        }
    }

    public final void s(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010339927")) {
            iSurgeon.surgeon$dispatch("-1010339927", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        j = z;
        i = i.l(z ? "1" : "0", i);
    }

    public final void t(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944726615")) {
            iSurgeon.surgeon$dispatch("-1944726615", new Object[]{this, Integer.valueOf(i2)});
        } else {
            g = i2;
        }
    }

    public final void u(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342988411")) {
            iSurgeon.surgeon$dispatch("-342988411", new Object[]{this, Integer.valueOf(i2)});
        } else {
            f = i2;
        }
    }
}
