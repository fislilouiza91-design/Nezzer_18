package g7;

import com.ali.alihadeviceevaluator.network.RemoteDeviceManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements RemoteDeviceManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile float f53528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile float f53529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f53530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f53531d;

    public static int a(float f12) {
        l7.c.b();
        if (!l7.c.f60596a.getBoolean(Constants.KEY_EVENT_COLLECT_SWITCH, true)) {
            return -3;
        }
        if (f12 >= 80.0f) {
            return 0;
        }
        if (f12 >= 20.0f) {
            return 1;
        }
        return f12 >= 0.0f ? 2 : -2;
    }

    public static boolean c() {
        long j12;
        l7.c.b();
        if (!l7.c.f60596a.contains(FirebaseAnalytics.Param.SCORE)) {
            return false;
        }
        l7.c.b();
        if (!l7.c.f60596a.contains("lasttimestamp")) {
            return false;
        }
        l7.c.b();
        if (l7.c.f60596a.contains("validperiod")) {
            l7.c.b();
            j12 = l7.c.f60596a.getLong("validperiod", 0L);
        } else {
            j12 = 24;
        }
        l7.c.b();
        return System.currentTimeMillis() < (j12 * 3600000) + l7.c.f60596a.getLong("lasttimestamp", 0L);
    }

    public final float b() {
        if (this.f53529b != -1.0f) {
            return this.f53529b;
        }
        if (this.f53528a != -1.0f) {
            return this.f53528a;
        }
        return -1.0f;
    }

    public final void d(float f12) {
        e.a aVar = this.f53531d;
        if (aVar != null) {
            aVar.onDeviceLevelChanged(a(f12), (int) f12);
        }
    }
}
