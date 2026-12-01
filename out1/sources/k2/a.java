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
    public Executor f14303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile a<D>.RunnableC0145a f14304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile a<D>.RunnableC0145a f14305k;

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    public final class RunnableC0145a extends ModernAsyncTask<D> implements Runnable {
        public RunnableC0145a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final D a() {
            try {
                return (D) a.this.k();
            } catch (OperationCanceledException e10) {
                if (this.f2991c.get()) {
                    return null;
                }
                throw e10;
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void b(D d10) {
            a aVar = a.this;
            aVar.l(d10);
            if (aVar.f14305k == this) {
                if (aVar.f14322h) {
                    aVar.d();
                }
                SystemClock.uptimeMillis();
                aVar.f14305k = null;
                aVar.j();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        public final void c(D d10) {
            a aVar = a.this;
            if (aVar.f14304j == this) {
                if (aVar.f14319e) {
                    aVar.l(d10);
                    return;
                }
                aVar.f14322h = false;
                SystemClock.uptimeMillis();
                aVar.f14304j = null;
                aVar.a(d10);
                return;
            }
            aVar.l(d10);
            if (aVar.f14305k == this) {
                if (aVar.f14322h) {
                    aVar.d();
                }
                SystemClock.uptimeMillis();
                aVar.f14305k = null;
                aVar.j();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.j();
        }
    }

    public a(@NonNull Context context) {
        this.f14318d = false;
        this.f14319e = false;
        this.f14320f = true;
        this.f14321g = false;
        this.f14322h = false;
        this.f14317c = context.getApplicationContext();
    }

    @Override // k2.c
    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.b(str, fileDescriptor, printWriter, strArr);
        if (this.f14304j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f14304j);
            printWriter.print(" waiting=");
            this.f14304j.getClass();
            printWriter.println(false);
        }
        if (this.f14305k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f14305k);
            printWriter.print(" waiting=");
            this.f14305k.getClass();
            printWriter.println(false);
        }
    }

    @Override // k2.c
    public final boolean c() {
        if (this.f14304j == null) {
            return false;
        }
        if (!this.f14318d) {
            d();
        }
        if (this.f14305k != null) {
            this.f14304j.getClass();
            this.f14304j = null;
            return false;
        }
        this.f14304j.getClass();
        a<D>.RunnableC0145a runnableC0145a = this.f14304j;
        runnableC0145a.f2991c.set(true);
        boolean zCancel = runnableC0145a.f2989a.cancel(false);
        if (zCancel) {
            this.f14305k = this.f14304j;
            i();
        }
        this.f14304j = null;
        return zCancel;
    }

    @Override // k2.c
    public final void e() {
        c();
        this.f14304j = new RunnableC0145a();
        j();
    }

    public final void j() {
        if (this.f14305k != null || this.f14304j == null) {
            return;
        }
        this.f14304j.getClass();
        if (this.f14303i == null) {
            this.f14303i = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        a<D>.RunnableC0145a runnableC0145a = this.f14304j;
        Executor executor = this.f14303i;
        if (runnableC0145a.f2990b == ModernAsyncTask.Status.PENDING) {
            runnableC0145a.f2990b = ModernAsyncTask.Status.RUNNING;
            executor.execute(runnableC0145a.f2989a);
            return;
        }
        int i10 = ModernAsyncTask.d.f2997a[runnableC0145a.f2990b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    @Nullable
    public abstract D k();

    public void i() {
    }

    public void l(@Nullable D d10) {
    }
}
