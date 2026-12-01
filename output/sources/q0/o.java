package q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static r f66098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f66099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f66100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static q f66101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f66102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static n f66103f;

    public static c getConfigMonitor() {
        return f66102e;
    }

    public static d getErrorMonitor() {
        return f66099b;
    }

    public static e getJsBridgeMonitor() {
        return f66100c;
    }

    public static q getPackageMonitorInterface() {
        return f66101d;
    }

    public static r getPerformanceMonitor() {
        return f66098a;
    }

    public static n getWvMonitorInterface() {
        return f66103f;
    }

    public static void registerConfigMonitor(c cVar) {
        f66102e = cVar;
    }

    public static void registerErrorMonitor(d dVar) {
        f66099b = dVar;
    }

    public static void registerJsBridgeMonitor(e eVar) {
        f66100c = eVar;
    }

    public static void registerPackageMonitorInterface(q qVar) {
        f66101d = qVar;
    }

    public static void registerPerformanceMonitor(r rVar) {
        f66098a = rVar;
    }

    public static void registerWVMonitor(n nVar) {
        f66103f = nVar;
    }
}
