package wu1;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends r {
    public final Handler b;

    public static final class a extends r.c {
        public final Handler a;
        public volatile boolean b;

        public a(Handler handler) {
            this.a = handler;
        }

        @Override // uu1.r.c
        @SuppressLint({"NewApi"})
        public final io.reactivex.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.b) {
                return EmptyDisposable.INSTANCE;
            }
            Handler handler = this.a;
            RunnableC0161b runnableC0161b = new RunnableC0161b(handler, runnable);
            Message messageObtain = Message.obtain(handler, runnableC0161b);
            messageObtain.obj = this;
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.b) {
                return runnableC0161b;
            }
            this.a.removeCallbacks(runnableC0161b);
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.b = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: wu1.b$b, reason: collision with other inner class name */
    public static final class RunnableC0161b implements Runnable, io.reactivex.disposables.b {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public RunnableC0161b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                bv1.a.b(th);
            }
        }
    }

    public b(Handler handler) {
        this.b = handler;
    }

    @Override // uu1.r
    public final r.c a() {
        return new a(this.b);
    }

    @Override // uu1.r
    @SuppressLint({"NewApi"})
    public final io.reactivex.disposables.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.b;
        RunnableC0161b runnableC0161b = new RunnableC0161b(handler, runnable);
        handler.sendMessageDelayed(Message.obtain(handler, runnableC0161b), timeUnit.toMillis(j));
        return runnableC0161b;
    }
}
