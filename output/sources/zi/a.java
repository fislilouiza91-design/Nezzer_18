package zi;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Bundle;
import androidx.core.app.v;
import androidx.core.app.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Notification f75381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f75382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75383c;

    public a(v vVar, int i12) {
        this.f75382b = vVar;
        this.f75383c = i12;
    }

    public final void a() {
        int i12 = this.f75383c;
        z zVar = new z(d.f75385b.f75386a);
        Notification notification = this.f75381a;
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = zVar.f2306b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i12, notification);
            return;
        }
        z.b bVar = new z.b(zVar.f2305a.getPackageName(), i12, notification);
        synchronized (z.f2303f) {
            try {
                if (z.f2304g == null) {
                    z.f2304g = new z.d(zVar.f2305a.getApplicationContext());
                }
                z.f2304g.f2313b.obtainMessage(0, bVar).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notificationManager.cancel(null, i12);
    }
}
