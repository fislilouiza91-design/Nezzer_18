package u5;

import android.graphics.Typeface;
import android.os.Looper;
import android.util.LruCache;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<String, Typeface> f16408a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f16409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Typeface f16410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f16411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f16412d;

        public a(CountDownLatch countDownLatch, String str, int i10) {
            this.f16409a = countDownLatch;
            this.f16411c = str;
            this.f16412d = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.f16411c;
            CountDownLatch countDownLatch = this.f16409a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "493387490")) {
                iSurgeon.surgeon$dispatch("493387490", new Object[]{this});
                return;
            }
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(AHEngine.p().getAssets(), str);
                g.this.f16408a.put(str, typefaceCreateFromAsset);
                this.f16410b = Typeface.create(typefaceCreateFromAsset, this.f16412d);
                countDownLatch.countDown();
            } catch (Throwable th2) {
                try {
                    n4.a.b(th2);
                } finally {
                    countDownLatch.countDown();
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f16414a = new g();
    }

    public g() {
        this.f16408a = null;
        this.f16408a = new LruCache<>(5);
    }

    public static final g b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "758025877") ? (g) iSurgeon.surgeon$dispatch("758025877", new Object[0]) : b.f16414a;
    }

    public final Typeface a(int i10, String str) throws InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162222654")) {
            return (Typeface) iSurgeon.surgeon$dispatch("162222654", new Object[]{this, str, Integer.valueOf(i10)});
        }
        LruCache<String, Typeface> lruCache = this.f16408a;
        Typeface typeface = lruCache.get(str);
        if (typeface != null) {
            return typeface;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(AHEngine.p().getAssets(), str);
            lruCache.put(str, typefaceCreateFromAsset);
            return Typeface.create(typefaceCreateFromAsset, i10);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        a aVar = new a(countDownLatch, str, i10);
        s5.c.n(aVar);
        countDownLatch.await(2L, TimeUnit.SECONDS);
        return aVar.f16410b;
    }
}
