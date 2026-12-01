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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f20768a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedList<String> f20769b = new LinkedList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedList<String> f20770c = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f20771d;

    static {
        IAppConfig iAppConfigA;
        y51.c cVarB = y51.c.b();
        boolean z12 = false;
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
            z12 = true;
        }
        f20771d = z12;
    }

    @NotNull
    public final LinkedList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236083038") ? (LinkedList) iSurgeon.surgeon$dispatch("236083038", new Object[]{this}) : f20770c;
    }

    @NotNull
    public final LinkedList<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659494980") ? (LinkedList) iSurgeon.surgeon$dispatch("-1659494980", new Object[]{this}) : f20769b;
    }

    public final void c(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486709988")) {
            iSurgeon.surgeon$dispatch("-1486709988", new Object[]{this, msg});
            return;
        }
        i.f(msg, "msg");
        if (f20771d) {
            System.out.println(i.l(msg, "GopAutoTest "));
            f20769b.add(msg);
        }
    }

    public final void d(@NotNull String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770201019")) {
            iSurgeon.surgeon$dispatch("770201019", new Object[]{this, msg});
            return;
        }
        i.f(msg, "msg");
        if (f20771d) {
            System.out.println(i.l(msg, "GopAutoTest "));
            f20770c.add(msg);
        }
    }
}
