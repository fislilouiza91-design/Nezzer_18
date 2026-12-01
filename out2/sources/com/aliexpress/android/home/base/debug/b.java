package com.aliexpress.android.home.base.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final LinkedList<String> b = new LinkedList<>();

    @NotNull
    public static final LinkedList<String> c = new LinkedList<>();
    public static final boolean d;

    static {
        IAppConfig iAppConfigA;
        y51.c cVarB = y51.c.b();
        boolean z = false;
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
            z = true;
        }
        d = z;
    }

    @NotNull
    public final LinkedList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236083038") ? (LinkedList) iSurgeon.surgeon$dispatch("236083038", new Object[]{this}) : c;
    }

    @NotNull
    public final LinkedList<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659494980") ? (LinkedList) iSurgeon.surgeon$dispatch("-1659494980", new Object[]{this}) : b;
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486709988")) {
            iSurgeon.surgeon$dispatch("-1486709988", new Object[]{this, str});
            return;
        }
        i.f(str, "msg");
        if (d) {
            System.out.println(i.l(str, "GopAutoTest "));
            b.add(str);
        }
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770201019")) {
            iSurgeon.surgeon$dispatch("770201019", new Object[]{this, str});
            return;
        }
        i.f(str, "msg");
        if (d) {
            System.out.println(i.l(str, "GopAutoTest "));
            c.add(str);
        }
    }
}
