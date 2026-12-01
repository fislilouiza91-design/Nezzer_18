package tu1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import de.greenrobot.event.EventBusException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f69792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f69793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f69794d;

    public e(c cVar, Looper looper) {
        super(looper);
        this.f69793c = cVar;
        this.f69792b = 10;
        this.f69791a = new h();
    }

    public final void a(l lVar, Object obj) {
        g gVarA = g.a(lVar, obj);
        synchronized (this) {
            try {
                this.f69791a.a(gVarA);
                if (!this.f69794d) {
                    this.f69794d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                g gVarB = this.f69791a.b();
                if (gVarB == null) {
                    synchronized (this) {
                        gVarB = this.f69791a.b();
                        if (gVarB == null) {
                            this.f69794d = false;
                            return;
                        }
                    }
                }
                this.f69793c.c(gVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f69792b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f69794d = true;
        } catch (Throwable th2) {
            this.f69794d = false;
            throw th2;
        }
    }
}
