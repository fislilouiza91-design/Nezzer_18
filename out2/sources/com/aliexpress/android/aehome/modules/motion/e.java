package com.aliexpress.android.aehome.modules.motion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static volatile String b = "notReached";

    @NotNull
    public static volatile String c = "notReached";

    @NotNull
    public static volatile String d = "notReached";

    @NotNull
    public static volatile String e = "notReached";

    @NotNull
    public static volatile String f = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static volatile String g = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final Map<String, String> a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397874532")) {
            return (Map) iSurgeon.surgeon$dispatch("-1397874532", new Object[]{this, str});
        }
        i.f(str, "finalStatus");
        return i0.g(new Pair[]{new Pair("pageName", "Page_Home"), new Pair("stage1BizParam", b), new Pair("stage2TppInject", c), new Pair("stage3Chunk2", d), new Pair("stage4Position", e), new Pair("finalStatus", str), new Pair("isSuccess", str.equals("dataValid") ? "1" : "0"), new Pair("hasBootRecall", "0"), new Pair("itemId", f), new Pair("slotId", g)});
    }

    public final void b(Map map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323286714")) {
            iSurgeon.surgeon$dispatch("-323286714", new Object[]{this, "harnessHomeSplashMotionFunnel", map});
            return;
        }
        try {
            ke.i.u("harnessHomeSplashMotionFunnel", map);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null || !vw.e.a.f()) {
            return;
        }
        StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
        sb.append("[GYL] funnel commit threw event=harnessHomeSplashMotionFunnel: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
        System.out.println((Object) sb.toString());
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315666844")) {
            iSurgeon.surgeon$dispatch("-1315666844", new Object[]{this, str});
        } else {
            d = str;
        }
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91318624")) {
            iSurgeon.surgeon$dispatch("-91318624", new Object[]{this, str});
        } else {
            e = str;
        }
    }

    public final void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096323628")) {
            iSurgeon.surgeon$dispatch("2096323628", new Object[]{this, str});
            return;
        }
        i.f(str, "finalStatus");
        try {
            b(a(str));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                sb.append("[GYL] funnel report threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
        }
    }
}
