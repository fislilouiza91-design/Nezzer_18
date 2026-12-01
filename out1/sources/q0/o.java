package q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static r f15379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f15380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f15381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static q f15382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f15383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static n f15384f;

    public static c getConfigMonitor() {
        return f15383e;
    }

    public static d getErrorMonitor() {
        return f15380b;
    }

    public static e getJsBridgeMonitor() {
        return f15381c;
    }

    public static q getPackageMonitorInterface() {
        return f15382d;
    }

    public static r getPerformanceMonitor() {
        return f15379a;
    }

    public static n getWvMonitorInterface() {
        return f15384f;
    }

    public static void registerConfigMonitor(c cVar) {
        f15383e = cVar;
    }

    public static void registerErrorMonitor(d dVar) {
        f15380b = dVar;
    }

    public static void registerJsBridgeMonitor(e eVar) {
        f15381c = eVar;
    }

    public static void registerPackageMonitorInterface(q qVar) {
        f15382d = qVar;
    }

    public static void registerPerformanceMonitor(r rVar) {
        f15379a = rVar;
    }

    public static void registerWVMonitor(n nVar) {
        f15384f = nVar;
    }
}
