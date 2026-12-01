package pl1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f65861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f65862b;

    public s(a aVar, boolean z12) {
        y yVar = y.f65872e;
        this.f65861a = aVar;
        this.f65862b = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = y.f65872e.f65876d;
        a aVar = this.f65861a;
        z zVar = new z(g0Var, this.f65862b);
        g0Var.getClass();
        e0 e0Var = new e0(g0Var, zVar, aVar);
        i iVar = i.f65814d;
        if (iVar.f65816b == null) {
            synchronized (iVar.f65817c) {
                if (iVar.f65816b == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    iVar.f65816b = threadPoolExecutor;
                }
            }
        }
        iVar.f65816b.execute(e0Var);
    }
}
