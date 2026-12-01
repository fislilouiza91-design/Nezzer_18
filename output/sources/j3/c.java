package j3;

import anet.channel.monitor.NetworkSpeed;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f56895d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f56896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f56897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f56898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f56899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f56900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static double f56901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static double f56902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static double f56903l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f56906c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f56907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f56908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f56909c;

        public a(long j12, long j13, long j14) {
            this.f56907a = j12;
            this.f56908b = j13;
            this.f56909c = j14;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i12 = c.f56896e + 1;
            c.f56896e = i12;
            long j12 = c.f56899h + this.f56907a;
            c.f56899h = j12;
            if (i12 == 1) {
                c.f56898g = this.f56908b - this.f56909c;
            }
            if (i12 >= 2 && i12 <= 3) {
                long j13 = this.f56909c;
                long j14 = c.f56897f;
                if (j13 >= j14) {
                    c.f56898g = (this.f56908b - j13) + c.f56898g;
                } else if (j13 < j14) {
                    long j15 = this.f56908b;
                    if (j15 >= j14) {
                        c.f56898g = ((j15 - j13) + c.f56898g) - (j14 - j13);
                    }
                }
            }
            c.f56897f = this.f56908b;
            if (i12 == 3) {
                e eVar = c.this.f56906c;
                double d12 = j12 / c.f56898g;
                if (d12 < 8.0d) {
                    eVar.getClass();
                    eVar.f56913b = d12;
                } else {
                    eVar.getClass();
                    if (d12 < 0.0d) {
                        eVar.f56913b = eVar.f56912a * 0.7d;
                    } else {
                        eVar.f56913b = d12;
                    }
                    d12 = eVar.f56913b;
                }
                double d13 = (long) d12;
                c.f56903l = d13;
                long j16 = c.f56900i + 1;
                c.f56900i = j16;
                c cVar = c.this;
                cVar.f56905b++;
                if (j16 > 30) {
                    cVar.f56906c.f56913b = 0.0d;
                    c.f56900i = 3L;
                }
                double d14 = c.f56902k;
                double d15 = (c.f56901j * 0.05d) + (0.27d * d14) + (0.68d * d13);
                c.f56901j = d14;
                c.f56902k = d13;
                if (d13 < 0.65d * d14 || d13 > d14 * 2.0d) {
                    c.f56903l = d15;
                }
                ALog.c("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(c.f56899h), "mKalmanTimeUsed", Long.valueOf(c.f56898g), "speed", Double.valueOf(c.f56903l), "mSpeedKalmanCount", Long.valueOf(c.f56900i));
                if (c.this.f56905b > 5 || c.f56900i == 2) {
                    if (j3.a.f56892b == null) {
                        synchronized (j3.a.class) {
                            try {
                                if (j3.a.f56892b == null) {
                                    j3.a.f56892b = new j3.a();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    j3.a aVar = j3.a.f56892b;
                    double d16 = c.f56903l;
                    for (Map.Entry entry : aVar.f56893a.entrySet()) {
                        d dVar = (d) entry.getKey();
                        f fVar = (f) entry.getValue();
                        if (dVar != null && fVar != null) {
                            if (fVar.f56915b) {
                                if (System.currentTimeMillis() > 0) {
                                    fVar.f56915b = false;
                                }
                            }
                            boolean z12 = d16 < 40.0d;
                            if (fVar.f56914a != z12) {
                                fVar.f56914a = z12;
                                NetworkSpeed networkSpeed = NetworkSpeed.Slow;
                                dVar.a();
                            }
                        }
                    }
                    c cVar2 = c.this;
                    cVar2.f56905b = 0;
                    cVar2.f56904a = c.f56903l < 40.0d ? 1 : 5;
                    ALog.f("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
                }
                c.f56898g = 0L;
                c.f56899h = 0L;
                c.f56896e = 0;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56911a;

        static {
            c cVar = new c();
            cVar.f56904a = 5;
            cVar.f56905b = 0;
            e eVar = new e();
            eVar.f56912a = 0.0d;
            eVar.f56913b = 0.0d;
            cVar.f56906c = eVar;
            NetworkStatusHelper.a(new j3.b(cVar));
            f56911a = cVar;
        }
    }

    public final void a(long j12, long j13, long j14) {
        if (f56895d) {
            ALog.c("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j12), "mRequestFinishedTime", Long.valueOf(j13), "mRequestDataSize", Long.valueOf(j14));
            if (j14 <= OrderTotalData.PriceReminder.DEFAULT_DURATION_MS || j12 >= j13) {
                return;
            }
            t3.b.g(new a(j14, j13, j12));
        }
    }

    public final synchronized void b() {
        try {
            boolean z12 = NetworkStatusHelper.f4507a;
            ALog.f("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", anet.channel.status.b.f4513c);
            if (anet.channel.status.b.f4513c == NetworkStatusHelper.NetworkStatus.G2) {
                f56895d = false;
            } else {
                f56895d = true;
            }
        } catch (Exception e12) {
            ALog.g("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e12, new Object[0]);
        }
    }
}
