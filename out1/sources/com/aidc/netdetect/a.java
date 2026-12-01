package com.aidc.netdetect;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile a f6313g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f6314h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f6315i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f6316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f6317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public anet.channel.strategy.l f6318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f6319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0061a f6320e = new C0061a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f6321f = new b();

    /* JADX INFO: renamed from: com.aidc.netdetect.a$a, reason: collision with other inner class name */
    public class C0061a {
        public C0061a() {
        }
    }

    public class b {
    }

    public static a a() {
        if (f6313g == null) {
            synchronized (a.class) {
                try {
                    if (f6313g == null) {
                        f6313g = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6313g;
    }

    public static void b(String str, String str2, anetwork.channel.entity.c cVar) {
        v6.g gVar = new v6.g("mtr_" + System.currentTimeMillis(), str, 5000, cVar, null);
        gVar.f16608k = "icmp";
        gVar.f16607j = str2;
        NetDetectInner.startMtrInner(gVar);
        fh.b.c("netd.NetDetectMrg", "开始MTR探测: " + str + ", falcoId: " + str2);
    }

    public static void c(String str, int i10, v6.a aVar) {
        if (!f6314h) {
            fh.b.b("netd.NetDetectMrg", "startTcpPingDetect: not initialized or invalid parameters");
            return;
        }
        NetDetectInner.startTcpPingInner(new v6.j("tcpPing_" + System.currentTimeMillis(), str, i10, 1, 3000, aVar, null));
        fh.b.c("netd.NetDetectMrg", "开始TCP Ping探测: " + str + ":" + i10);
    }
}
