package xh1;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<a> f73052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f73053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f73054c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f73055d = false;

    public c(a aVar, long j12) {
        this.f73052a = new WeakReference<>(aVar);
        this.f73053b = j12;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        a aVar;
        WeakReference<a> weakReference = this.f73052a;
        try {
            if (this.f73054c.await(this.f73053b, TimeUnit.MILLISECONDS) || (aVar = weakReference.get()) == null) {
                return;
            }
            aVar.b();
            this.f73055d = true;
        } catch (InterruptedException unused) {
            a aVar2 = weakReference.get();
            if (aVar2 != null) {
                aVar2.b();
                this.f73055d = true;
            }
        }
    }
}
