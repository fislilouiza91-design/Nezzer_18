package com.aliexpress.module.memory.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hs0.c;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;"}, k = 3, mv = {1, 5, 1}, xi = 48)
public final class MemOrangeCenter$threadExecutor$2 extends Lambda implements a<ScheduledThreadPoolExecutor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final MemOrangeCenter$threadExecutor$2 INSTANCE = new MemOrangeCenter$threadExecutor$2();

    public MemOrangeCenter$threadExecutor$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final Thread m119invoke$lambda0(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-802953260") ? (Thread) iSurgeon.surgeon$dispatch("-802953260", new Object[]{runnable}) : new Thread(runnable, "ae-oom-monitor");
    }

    @Override // kv1.a
    @NotNull
    public final ScheduledThreadPoolExecutor invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1398729168") ? (ScheduledThreadPoolExecutor) iSurgeon.surgeon$dispatch("1398729168", new Object[]{this}) : new ScheduledThreadPoolExecutor(1, new c());
    }
}
