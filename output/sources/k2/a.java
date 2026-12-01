package k2;

import android.content.Context;
import android.os.AsyncTask;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.OperationCanceledException;
import androidx.loader.content.ModernAsyncTask;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<D> extends c<D> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f57413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile a<D>.RunnableC0670a f57414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile a<D>.RunnableC0670a f57415k;

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    public final class RunnableC0670a extends ModernAsyncTask<D> implements Runnable {
        public RunnableC0670a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final D a() {
            try {
                return (D) a.this.k();
            } catch (OperationCanceledException e12) {
                if (this.f3519c.get()) {
                    return null;
                }
                throw e12;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void b(D d12) {
            a aVar = a.this;
            aVar.l(d12);
            if (aVar.f57415k == this) {
                if (aVar.f57432h) {
                    aVar.d();
                }
                SystemClock.uptimeMillis();
                aVar.f57415k = null;
                aVar.j();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void c(D d12) {
            a aVar = a.this;
            if (aVar.f57414j == this) {
                if (aVar.f57429e) {
                    aVar.l(d12);
                    return;
                }
                aVar.f57432h = false;
                SystemClock.uptimeMillis();
                aVar.f57414j = null;
                aVar.a(d12);
                return;
            }
            aVar.l(d12);
            if (aVar.f57415k == this) {
                if (aVar.f57432h) {
                    aVar.d();
                }
                SystemClock.uptimeMillis();
                aVar.f57415k = null;
                aVar.j();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.j();
        }
    }

    public a(@NonNull Context context) {
        this.f57428d = false;
        this.f57429e = false;
        this.f57430f = true;
        this.f57431g = false;
        this.f57432h = false;
        this.f57427c = context.getApplicationContext();
    }

    @Override // k2.c
    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.b(str, fileDescriptor, printWriter, strArr);
        if (this.f57414j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f57414j);
            printWriter.print(" waiting=");
            this.f57414j.getClass();
            printWriter.println(false);
        }
        if (this.f57415k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f57415k);
            printWriter.print(" waiting=");
            this.f57415k.getClass();
            printWriter.println(false);
        }
    }

    @Override // k2.c
    public final boolean c() {
        if (this.f57414j == null) {
            return false;
        }
        if (!this.f57428d) {
            d();
        }
        if (this.f57415k != null) {
            this.f57414j.getClass();
            this.f57414j = null;
            return false;
        }
        this.f57414j.getClass();
        a<D>.RunnableC0670a runnableC0670a = this.f57414j;
        runnableC0670a.f3519c.set(true);
        boolean zCancel = runnableC0670a.f3517a.cancel(false);
        if (zCancel) {
            this.f57415k = this.f57414j;
            i();
        }
        this.f57414j = null;
        return zCancel;
    }

    @Override // k2.c
    public final void e() {
        c();
        this.f57414j = new RunnableC0670a();
        j();
    }

    public final void j() {
        if (this.f57415k != null || this.f57414j == null) {
            return;
        }
        this.f57414j.getClass();
        if (this.f57413i == null) {
            this.f57413i = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        a<D>.RunnableC0670a runnableC0670a = this.f57414j;
        Executor executor = this.f57413i;
        if (runnableC0670a.f3518b == ModernAsyncTask.Status.PENDING) {
            runnableC0670a.f3518b = ModernAsyncTask.Status.RUNNING;
            executor.execute(runnableC0670a.f3517a);
            return;
        }
        int i12 = ModernAsyncTask.d.f3525a[runnableC0670a.f3518b.ordinal()];
        if (i12 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i12 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    @Nullable
    public abstract D k();

    public void i() {
    }

    public void l(@Nullable D d12) {
    }
}
