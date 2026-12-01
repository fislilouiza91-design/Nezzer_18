package okhttp3;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n {
    public ThreadPoolExecutor a;
    public final ArrayDeque<okhttp3.internal.connection.e.a> b = new ArrayDeque<>();
    public final ArrayDeque<okhttp3.internal.connection.e.a> c = new ArrayDeque<>();
    public final ArrayDeque<okhttp3.internal.connection.e> d = new ArrayDeque<>();

    @JvmName(name = "executorService")
    @NotNull
    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.a == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String name = wy1.d.g + " Dispatcher";
                kotlin.jvm.internal.i.f(name, "name");
                this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new wy1.c(name, false));
            }
            threadPoolExecutor = this.a;
            kotlin.jvm.internal.i.c(threadPoolExecutor);
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public final void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            kotlin.l lVar = kotlin.l.a;
        }
        d();
    }

    public final void c(@NotNull okhttp3.internal.connection.e.a aVar) {
        aVar.a.decrementAndGet();
        b(this.c, aVar);
    }

    public final void d() {
        byte[] bArr = wy1.d.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<okhttp3.internal.connection.e.a> it = this.b.iterator();
                kotlin.jvm.internal.i.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    okhttp3.internal.connection.e.a next = it.next();
                    if (this.c.size() >= 64) {
                        break;
                    }
                    if (next.a.get() < 5) {
                        it.remove();
                        next.a.incrementAndGet();
                        arrayList.add(next);
                        this.c.add(next);
                    }
                }
                e();
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            okhttp3.internal.connection.e.a aVar = (okhttp3.internal.connection.e.a) arrayList.get(i);
            ExecutorService executorServiceA = a();
            aVar.getClass();
            okhttp3.internal.connection.e eVar = okhttp3.internal.connection.e.this;
            n nVar = eVar.o.a;
            byte[] bArr2 = wy1.d.a;
            try {
                try {
                    ((ThreadPoolExecutor) executorServiceA).execute(aVar);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    eVar.f(interruptedIOException);
                    aVar.b.a(eVar, interruptedIOException);
                    eVar.o.a.c(aVar);
                }
            } catch (Throwable th2) {
                eVar.o.a.c(aVar);
                throw th2;
            }
        }
    }

    public final synchronized int e() {
        return this.c.size() + this.d.size();
    }
}
