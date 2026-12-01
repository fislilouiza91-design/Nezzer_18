package com.aliexpress.android.aeflash.health;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class BackgroundKiller$startTask$1 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundKiller$startTask$1(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m156invoke$lambda0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083794085")) {
            iSurgeon.surgeon$dispatch("-1083794085", new Object[0]);
        } else if (a.d) {
            new HealthWatcher.a("bk_kill").run();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m157invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m157invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968545151")) {
            iSurgeon.surgeon$dispatch("-968545151", new Object[]{this});
            return;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.this$0.a;
        if (scheduledThreadPoolExecutor != null) {
            scheduledThreadPoolExecutor.execute(new HealthWatcher.a("bk_start"));
        }
        ScheduledFuture<?> scheduledFuture = this.this$0.b;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ScheduledFuture<?> scheduledFuture2 = this.this$0.c;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
        a aVar = this.this$0;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = aVar.a;
        aVar.b = scheduledThreadPoolExecutor2 == null ? null : scheduledThreadPoolExecutor2.schedule(new c(), a.k - ((long) 5), TimeUnit.SECONDS);
        a aVar2 = this.this$0;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = aVar2.a;
        aVar2.c = scheduledThreadPoolExecutor3 != null ? scheduledThreadPoolExecutor3.schedule(new a.b(), a.k, TimeUnit.SECONDS) : null;
    }
}
