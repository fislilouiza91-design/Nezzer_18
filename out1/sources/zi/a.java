package zi;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Bundle;
import androidx.core.app.v;
import androidx.core.app.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Notification f17473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f17474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17475c;

    public a(v vVar, int i10) {
        this.f17474b = vVar;
        this.f17475c = i10;
    }

    public final void a() {
        int i10 = this.f17475c;
        z zVar = new z(d.f17477b.f17478a);
        Notification notification = this.f17473a;
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = zVar.f1778b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i10, notification);
            return;
        }
        z.b bVar = new z.b(zVar.f1777a.getPackageName(), i10, notification);
        synchronized (z.f1775f) {
            try {
                if (z.f1776g == null) {
                    z.f1776g = new z.d(zVar.f1777a.getApplicationContext());
                }
                z.f1776g.f1785b.obtainMessage(0, bVar).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notificationManager.cancel(null, i10);
    }
}
