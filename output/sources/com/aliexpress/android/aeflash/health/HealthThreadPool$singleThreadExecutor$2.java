package com.aliexpress.android.aeflash.health;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;"}, k = 3, mv = {1, 5, 1}, xi = 48)
public final class HealthThreadPool$singleThreadExecutor$2 extends Lambda implements kv1.a<ScheduledThreadPoolExecutor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HealthThreadPool$singleThreadExecutor$2 INSTANCE = new HealthThreadPool$singleThreadExecutor$2();

    public HealthThreadPool$singleThreadExecutor$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final Thread m28invoke$lambda0(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1948337914") ? (Thread) iSurgeon.surgeon$dispatch("-1948337914", new Object[]{runnable}) : new Thread(runnable, "health-single");
    }

    @Override // kv1.a
    @NotNull
    public final ScheduledThreadPoolExecutor invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1535298722") ? (ScheduledThreadPoolExecutor) iSurgeon.surgeon$dispatch("-1535298722", new Object[]{this}) : new ScheduledThreadPoolExecutor(1, new r());
    }
}
