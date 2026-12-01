package com.aliexpress.adc.bridge.systemwebview.net.adapter;

import as.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k0.g;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Future<f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ExecutorService e = Executors.newCachedThreadPool();

    @NotNull
    public final zp.a a;

    @NotNull
    public final AtomicReference<f> b = new AtomicReference<>(null);

    @NotNull
    public final CountDownLatch c = new CountDownLatch(1);
    public boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1] */
    public b(@NotNull a aVar, @NotNull String str, @Nullable Map map, @NotNull zp.a aVar2) {
        this.a = aVar2;
        aVar.a(str, map, aVar2, new l<f, kotlin.l>() { // from class: com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable f fVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-598361554")) {
                    iSurgeon.surgeon$dispatch("-598361554", new Object[]{this, fVar});
                    return;
                }
                b bVar = this.this$0;
                if (bVar.d) {
                    return;
                }
                bVar.b.set(fVar);
                this.this$0.c.countDown();
            }
        });
        e.execute(new com.alibaba.global.payment.cards.b(this, 1));
    }

    public static void a(b bVar) throws InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861365069")) {
            iSurgeon.surgeon$dispatch("861365069", new Object[]{bVar});
            return;
        }
        i.f(bVar, "this$0");
        CountDownLatch countDownLatch = bVar.c;
        if (countDownLatch.getCount() > 0) {
            countDownLatch.await(5L, TimeUnit.SECONDS);
            countDownLatch.countDown();
        }
    }

    @Override // java.util.concurrent.Future
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final f get(long j, @NotNull TimeUnit timeUnit) throws InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303738753")) {
            return (f) iSurgeon.surgeon$dispatch("1303738753", new Object[]{this, Long.valueOf(j), timeUnit});
        }
        i.f(timeUnit, "unit");
        this.c.await(j, timeUnit);
        return this.b.get();
    }

    @Nullable
    public final f c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2043016078") ? (f) iSurgeon.surgeon$dispatch("-2043016078", new Object[]{this}) : get(5L, TimeUnit.SECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223613706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("223613706", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        }
        this.d = true;
        this.c.countDown();
        return true;
    }

    public final void d(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974291749")) {
            iSurgeon.surgeon$dispatch("-974291749", new Object[]{this, gVar});
        } else {
            i.f(gVar, "perInfo");
            this.a.e(gVar);
        }
    }

    @Override // java.util.concurrent.Future
    public final f get() throws InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430332427")) {
            return (f) iSurgeon.surgeon$dispatch("-430332427", new Object[]{this});
        }
        this.c.await();
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "931869663") ? ((Boolean) iSurgeon.surgeon$dispatch("931869663", new Object[]{this})).booleanValue() : this.d;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842960640")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1842960640", new Object[]{this})).booleanValue();
        }
        return this.c.getCount() == 0;
    }
}
