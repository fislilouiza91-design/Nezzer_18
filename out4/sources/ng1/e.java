package ng1;

import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (dh1.a.b(i.class)) {
            return;
        }
        try {
            i.e = null;
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = l.c;
            if (l.a.b() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                i.d(FlushReason.TIMER);
            }
        } catch (Throwable th) {
            dh1.a.a(i.class, th);
        }
    }
}
