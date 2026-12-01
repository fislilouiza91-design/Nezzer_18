package g7;

import com.ali.alihadeviceevaluator.network.RemoteDeviceManager;
import com.alibaba.felin.core.countdown.FelinCountDownView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements RemoteDeviceManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile float f13541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile float f13542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f13543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f13544d;

    public static int a(float f10) {
        l7.c.b();
        if (!l7.c.f14583a.getBoolean("switch", true)) {
            return -3;
        }
        if (f10 >= 80.0f) {
            return 0;
        }
        if (f10 >= 20.0f) {
            return 1;
        }
        return f10 >= 0.0f ? 2 : -2;
    }

    public static boolean c() {
        long j10;
        l7.c.b();
        if (!l7.c.f14583a.contains("score")) {
            return false;
        }
        l7.c.b();
        if (!l7.c.f14583a.contains("lasttimestamp")) {
            return false;
        }
        l7.c.b();
        if (l7.c.f14583a.contains("validperiod")) {
            l7.c.b();
            j10 = l7.c.f14583a.getLong("validperiod", 0L);
        } else {
            j10 = 24;
        }
        l7.c.b();
        return System.currentTimeMillis() < (j10 * FelinCountDownView.HOURS_MILL) + l7.c.f14583a.getLong("lasttimestamp", 0L);
    }

    public final float b() {
        if (this.f13542b != -1.0f) {
            return this.f13542b;
        }
        if (this.f13541a != -1.0f) {
            return this.f13541a;
        }
        return -1.0f;
    }

    public final void d(float f10) {
        e.a aVar = this.f13544d;
        if (aVar != null) {
            aVar.onDeviceLevelChanged(a(f10), (int) f10);
        }
    }
}
