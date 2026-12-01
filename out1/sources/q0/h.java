package q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class h {
    public static final int OPTION_ERROR = 2;
    public static final int OPTION_JSBRIDGE = 4;
    public static final int OPTION_PACKAGEAPP = 8;
    public static final int OPTION_PERFORMANCE = 1;

    public static void init() {
        init(15);
        j.getInstance().init();
    }

    public static void init(int i10) {
        m mVar = new m();
        if ((i10 & 1) > 0) {
            o.registerPerformanceMonitor(mVar);
            o.registerConfigMonitor(mVar);
            o.registerWVMonitor(mVar);
        }
        if ((i10 & 2) > 0) {
            o.registerErrorMonitor(mVar);
        }
        if ((i10 & 4) > 0) {
            o.registerJsBridgeMonitor(new f());
        }
        if ((i10 & 8) > 0) {
            o.registerPackageMonitorInterface(new p());
            System.currentTimeMillis();
            o.getPackageMonitorInterface().uploadStartAppTime(System.currentTimeMillis());
        }
        a.init();
    }
}
