package j3;

import anet.channel.monitor.NetworkSpeed;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f14169d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f14170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f14171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f14172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f14173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f14174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static double f14175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static double f14176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static double f14177l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f14180c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f14181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f14182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f14183c;

        public a(long j10, long j11, long j12) {
            this.f14181a = j10;
            this.f14182b = j11;
            this.f14183c = j12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = c.f14170e + 1;
            c.f14170e = i10;
            long j10 = c.f14173h + this.f14181a;
            c.f14173h = j10;
            if (i10 == 1) {
                c.f14172g = this.f14182b - this.f14183c;
            }
            if (i10 >= 2 && i10 <= 3) {
                long j11 = this.f14183c;
                long j12 = c.f14171f;
                if (j11 >= j12) {
                    c.f14172g = (this.f14182b - j11) + c.f14172g;
                } else if (j11 < j12) {
                    long j13 = this.f14182b;
                    if (j13 >= j12) {
                        c.f14172g = ((j13 - j11) + c.f14172g) - (j12 - j11);
                    }
                }
            }
            c.f14171f = this.f14182b;
            if (i10 == 3) {
                e eVar = c.this.f14180c;
                double d10 = j10 / c.f14172g;
                if (d10 < 8.0d) {
                    eVar.getClass();
                    eVar.f14187b = d10;
                } else {
                    eVar.getClass();
                    if (d10 < 0.0d) {
                        eVar.f14187b = eVar.f14186a * 0.7d;
                    } else {
                        eVar.f14187b = d10;
                    }
                    d10 = eVar.f14187b;
                }
                double d11 = (long) d10;
                c.f14177l = d11;
                long j14 = c.f14174i + 1;
                c.f14174i = j14;
                c cVar = c.this;
                cVar.f14179b++;
                if (j14 > 30) {
                    cVar.f14180c.f14187b = 0.0d;
                    c.f14174i = 3L;
                }
                double d12 = c.f14176k;
                double d13 = (c.f14175j * 0.05d) + (0.27d * d12) + (0.68d * d11);
                c.f14175j = d12;
                c.f14176k = d11;
                if (d11 < 0.65d * d12 || d11 > d12 * 2.0d) {
                    c.f14177l = d13;
                }
                ALog.c("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(c.f14173h), "mKalmanTimeUsed", Long.valueOf(c.f14172g), "speed", Double.valueOf(c.f14177l), "mSpeedKalmanCount", Long.valueOf(c.f14174i));
                if (c.this.f14179b > 5 || c.f14174i == 2) {
                    if (j3.a.f14166b == null) {
                        synchronized (j3.a.class) {
                            try {
                                if (j3.a.f14166b == null) {
                                    j3.a.f14166b = new j3.a();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    j3.a aVar = j3.a.f14166b;
                    double d14 = c.f14177l;
                    for (Map.Entry entry : aVar.f14167a.entrySet()) {
                        d dVar = (d) entry.getKey();
                        f fVar = (f) entry.getValue();
                        if (dVar != null && fVar != null) {
                            if (fVar.f14189b) {
                                if (System.currentTimeMillis() > 0) {
                                    fVar.f14189b = false;
                                }
                            }
                            boolean z10 = d14 < 40.0d;
                            if (fVar.f14188a != z10) {
                                fVar.f14188a = z10;
                                NetworkSpeed networkSpeed = NetworkSpeed.Slow;
                                dVar.a();
                            }
                        }
                    }
                    c cVar2 = c.this;
                    cVar2.f14179b = 0;
                    cVar2.f14178a = c.f14177l < 40.0d ? 1 : 5;
                    ALog.f("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
                }
                c.f14172g = 0L;
                c.f14173h = 0L;
                c.f14170e = 0;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14185a;

        static {
            c cVar = new c();
            cVar.f14178a = 5;
            cVar.f14179b = 0;
            e eVar = new e();
            eVar.f14186a = 0.0d;
            eVar.f14187b = 0.0d;
            cVar.f14180c = eVar;
            NetworkStatusHelper.a(new j3.b(cVar));
            f14185a = cVar;
        }
    }

    public final void a(long j10, long j11, long j12) {
        if (f14169d) {
            ALog.c("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j10), "mRequestFinishedTime", Long.valueOf(j11), "mRequestDataSize", Long.valueOf(j12));
            if (j12 <= 3000 || j10 >= j11) {
                return;
            }
            t3.b.g(new a(j12, j11, j10));
        }
    }

    public final synchronized void b() {
        try {
            boolean z10 = NetworkStatusHelper.f3968a;
            ALog.f("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", anet.channel.status.b.f3974c);
            if (anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.G2) {
                f14169d = false;
            } else {
                f14169d = true;
            }
        } catch (Exception e10) {
            ALog.g("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e10, new Object[0]);
        }
    }
}
