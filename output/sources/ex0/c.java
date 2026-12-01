package ex0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c extends r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f52456b;

    public static final class a extends r.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f52457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f52458b;

        public a(Handler handler) {
            this.f52457a = handler;
        }

        @Override // uu1.r.c
        @SuppressLint({"NewApi"})
        public final io.reactivex.disposables.b b(Runnable runnable, long j12, TimeUnit timeUnit) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1411026929")) {
                return (io.reactivex.disposables.b) iSurgeon.surgeon$dispatch("1411026929", new Object[]{this, runnable, Long.valueOf(j12), timeUnit});
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f52458b) {
                return EmptyDisposable.INSTANCE;
            }
            Handler handler = this.f52457a;
            b bVar = new b(handler, runnable);
            if (handler.getLooper() == Looper.myLooper() && timeUnit.toMillis(j12) <= 0) {
                bVar.run();
                return EmptyDisposable.INSTANCE;
            }
            Message messageObtain = Message.obtain(this.f52457a, bVar);
            messageObtain.obj = this;
            this.f52457a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j12));
            if (!this.f52458b) {
                return bVar;
            }
            this.f52457a.removeCallbacks(bVar);
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1187600881")) {
                iSurgeon.surgeon$dispatch("1187600881", new Object[]{this});
            } else {
                this.f52458b = true;
                this.f52457a.removeCallbacksAndMessages(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "548845775") ? ((Boolean) iSurgeon.surgeon$dispatch("548845775", new Object[]{this})).booleanValue() : this.f52458b;
        }
    }

    public static final class b implements Runnable, io.reactivex.disposables.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f52459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f52460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f52461c;

        public b(Handler handler, Runnable runnable) {
            this.f52459a = handler;
            this.f52460b = runnable;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-983217805")) {
                iSurgeon.surgeon$dispatch("-983217805", new Object[]{this});
            } else {
                this.f52459a.removeCallbacks(this);
                this.f52461c = true;
            }
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-988052979") ? ((Boolean) iSurgeon.surgeon$dispatch("-988052979", new Object[]{this})).booleanValue() : this.f52461c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-477817849")) {
                iSurgeon.surgeon$dispatch("-477817849", new Object[]{this});
                return;
            }
            try {
                this.f52460b.run();
            } catch (Throwable th2) {
                bv1.a.b(th2);
            }
        }
    }

    public c(Handler handler) {
        this.f52456b = handler;
    }

    @Override // uu1.r
    public final r.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1996649195") ? (r.c) iSurgeon.surgeon$dispatch("-1996649195", new Object[]{this}) : new a(this.f52456b);
    }

    @Override // uu1.r
    @SuppressLint({"NewApi"})
    public final io.reactivex.disposables.b d(Runnable runnable, long j12, TimeUnit timeUnit) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682885996")) {
            return (io.reactivex.disposables.b) iSurgeon.surgeon$dispatch("1682885996", new Object[]{this, runnable, Long.valueOf(j12), timeUnit});
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f52456b;
        b bVar = new b(handler, runnable);
        if (handler.getLooper() != Looper.myLooper() || timeUnit.toMillis(j12) > 0) {
            handler.sendMessageDelayed(Message.obtain(handler, bVar), timeUnit.toMillis(j12));
            return bVar;
        }
        bVar.run();
        return EmptyDisposable.INSTANCE;
    }
}
