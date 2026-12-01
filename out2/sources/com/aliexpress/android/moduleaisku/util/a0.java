package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a0 a = new a0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416876802")) {
            iSurgeon.surgeon$dispatch("-416876802", new Object[]{this});
            return;
        }
        try {
            ICoinAccountService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
            Result.constructor-impl(serviceInstance != null ? serviceInstance.grantCoins("PDP") : null);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812865262")) {
            iSurgeon.surgeon$dispatch("-1812865262", new Object[]{this});
        } else if (b.compareAndSet(true, false)) {
            a();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007811196")) {
            iSurgeon.surgeon$dispatch("2007811196", new Object[]{this});
        } else {
            b.set(true);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218502908")) {
            iSurgeon.surgeon$dispatch("218502908", new Object[]{this});
        } else {
            b.set(false);
        }
    }
}
