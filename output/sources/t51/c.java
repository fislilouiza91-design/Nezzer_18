package t51;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t51.b f68940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f68941b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f68942c = new b(a0.b("ParseThread").getLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f68943d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f68944a = new c(t51.b.c());
    }

    public class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(Looper looper) {
            super(looper);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-651831283")) {
                iSurgeon.surgeon$dispatch("-651831283", new Object[]{this});
                return;
            }
            long jB = f.a().b(Process.myUid());
            synchronized (this) {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jB != -1) {
                        c cVar = c.this;
                        cVar.f68940a.a(jB, jElapsedRealtime - cVar.f68943d);
                    }
                    c.this.f68943d = jElapsedRealtime;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1058737716")) {
                iSurgeon.surgeon$dispatch("-1058737716", new Object[]{this, message});
                return;
            }
            int i12 = message.what;
            if (i12 == 1) {
                a();
                sendEmptyMessageDelayed(1, 1000L);
            } else if (i12 == 2) {
                a();
                removeMessages(1);
            } else {
                throw new IllegalArgumentException("Unknown what=" + message.what);
            }
        }
    }

    public c(t51.b bVar) {
        this.f68940a = bVar;
    }

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912700732") ? (c) iSurgeon.surgeon$dispatch("-912700732", new Object[0]) : a.f68944a;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "846216240")) {
            iSurgeon.surgeon$dispatch("846216240", new Object[]{this});
        } else if (this.f68941b.getAndIncrement() == 0) {
            this.f68942c.sendEmptyMessage(1);
            this.f68943d = SystemClock.elapsedRealtime();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382774289")) {
            iSurgeon.surgeon$dispatch("-382774289", new Object[]{this});
        } else {
            this.f68942c.sendEmptyMessage(2);
            this.f68941b.set(0);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666875016")) {
            iSurgeon.surgeon$dispatch("666875016", new Object[]{this});
        } else if (this.f68941b.decrementAndGet() == 0) {
            this.f68942c.sendEmptyMessage(2);
        }
    }
}
