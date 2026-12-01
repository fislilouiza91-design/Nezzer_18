package com.alibaba.aliexpresshd.home.splash;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.util.Pair;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f0 implements d61.b<Pair<Integer, Bitmap>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f8372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f8374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f8375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f8376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8377f;

    public f0(Ref.LongRef longRef, int i10, Ref.LongRef longRef2, a0 a0Var, CountDownLatch countDownLatch, MainActivity mainActivity) {
        this.f8372a = longRef;
        this.f8373b = i10;
        this.f8374c = longRef2;
        this.f8375d = a0Var;
        this.f8376e = countDownLatch;
        this.f8377f = mainActivity;
    }

    public static void c(long j10, a0 a0Var, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339403965")) {
            iSurgeon.surgeon$dispatch("1339403965", new Object[]{Long.valueOf(j10), a0Var, mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "loadScreenMultipleImages end, try showScreen, showScreenWithBitmap: " + a0Var.f8352z + ", handler.post cost: " + (SystemClock.elapsedRealtime() - j10) + "ms", new Object[0]);
        if (a0Var.f8352z) {
            return;
        }
        a0Var.a0(mainActivity);
    }

    public final void a(@NotNull d61.a<Pair<Integer, Bitmap>> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780323377")) {
            iSurgeon.surgeon$dispatch("780323377", new Object[]{this, aVar});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NotNull d61.a<Pair<Integer, Bitmap>> aVar) throws InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135949020")) {
            iSurgeon.surgeon$dispatch("-1135949020", new Object[]{this, aVar});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreenMultipleImages index: " + this.f8373b + " end, step12Cost: " + this.f8374c.element + "ms, step23Cost: " + (SystemClock.elapsedRealtime() - this.f8372a.element) + "ms", new Object[0]);
        Pair pair = (Pair) aVar.get();
        final a0 a0Var = this.f8375d;
        Bitmap[] bitmapArr = a0Var.C;
        if (bitmapArr != null) {
            F f10 = pair.f1868a;
            kotlin.jvm.internal.i.e(f10, "r.first");
            bitmapArr[((Number) f10).intValue()] = (Bitmap) pair.f1869b;
        }
        CountDownLatch countDownLatch = this.f8376e;
        countDownLatch.countDown();
        countDownLatch.await();
        if (a0Var.F.compareAndSet(false, true)) {
            com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "loadScreenMultipleImages end, showScreenMultipleImages false", new Object[0]);
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            Handler handler = a0Var.f8328b;
            final MainActivity mainActivity = this.f8377f;
            handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.splash.e0
                @Override // java.lang.Runnable
                public final void run() {
                    f0.c(jElapsedRealtime, a0Var, mainActivity);
                }
            });
        }
    }
}
