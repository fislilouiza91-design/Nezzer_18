package tu1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import de.greenrobot.event.EventBusException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends Handler {
    public final h a;
    public final int b;
    public final c c;
    public boolean d;

    public e(c cVar, Looper looper) {
        super(looper);
        this.c = cVar;
        this.b = 10;
        this.a = new h();
    }

    public final void a(l lVar, Object obj) {
        g gVarA = g.a(lVar, obj);
        synchronized (this) {
            try {
                this.a.a(gVarA);
                if (!this.d) {
                    this.d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                g gVarB = this.a.b();
                if (gVarB == null) {
                    synchronized (this) {
                        gVarB = this.a.b();
                        if (gVarB == null) {
                            this.d = false;
                            return;
                        }
                    }
                }
                this.c.c(gVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.d = true;
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }
}
