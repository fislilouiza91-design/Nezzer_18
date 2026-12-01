package wu1;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f72512b;

    public static final class a extends r.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f72513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f72514b;

        public a(Handler handler) {
            this.f72513a = handler;
        }

        @Override // uu1.r.c
        @SuppressLint({"NewApi"})
        public final io.reactivex.disposables.b b(Runnable runnable, long j12, TimeUnit timeUnit) {
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f72514b) {
                return EmptyDisposable.INSTANCE;
            }
            Handler handler = this.f72513a;
            RunnableC1047b runnableC1047b = new RunnableC1047b(handler, runnable);
            Message messageObtain = Message.obtain(handler, runnableC1047b);
            messageObtain.obj = this;
            this.f72513a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j12));
            if (!this.f72514b) {
                return runnableC1047b;
            }
            this.f72513a.removeCallbacks(runnableC1047b);
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.f72514b = true;
            this.f72513a.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.f72514b;
        }
    }

    /* JADX INFO: renamed from: wu1.b$b, reason: collision with other inner class name */
    public static final class RunnableC1047b implements Runnable, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f72515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f72516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f72517c;

        public RunnableC1047b(Handler handler, Runnable runnable) {
            this.f72515a = handler;
            this.f72516b = runnable;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.f72515a.removeCallbacks(this);
            this.f72517c = true;
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.f72517c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f72516b.run();
            } catch (Throwable th2) {
                bv1.a.b(th2);
            }
        }
    }

    public b(Handler handler) {
        this.f72512b = handler;
    }

    @Override // uu1.r
    public final r.c a() {
        return new a(this.f72512b);
    }

    @Override // uu1.r
    @SuppressLint({"NewApi"})
    public final io.reactivex.disposables.b d(Runnable runnable, long j12, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f72512b;
        RunnableC1047b runnableC1047b = new RunnableC1047b(handler, runnable);
        handler.sendMessageDelayed(Message.obtain(handler, runnableC1047b), timeUnit.toMillis(j12));
        return runnableC1047b;
    }
}
