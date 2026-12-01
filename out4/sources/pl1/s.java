package pl1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Runnable {
    public final /* synthetic */ a a;
    public final /* synthetic */ boolean b;

    public s(a aVar, boolean z) {
        y yVar = y.e;
        this.a = aVar;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = y.e.d;
        a aVar = this.a;
        z zVar = new z(g0Var, this.b);
        g0Var.getClass();
        e0 e0Var = new e0(g0Var, zVar, aVar);
        i iVar = i.d;
        if (iVar.b == null) {
            synchronized (iVar.c) {
                if (iVar.b == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    iVar.b = threadPoolExecutor;
                }
            }
        }
        iVar.b.execute(e0Var);
    }
}
