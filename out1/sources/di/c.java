package di;

import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Double> f12953a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Double> f12954b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, Double> f12955c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f12956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f12957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f12958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f12959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ei.a<List<String>> f12960h;

    static {
        f12956d = false;
        f12957e = false;
        f12958f = false;
        f12959g = false;
        ei.a<List<String>> aVar = new ei.a<>();
        aVar.f13205a = null;
        aVar.f13206b = null;
        aVar.a();
        f12960h = aVar;
        f12956d = a("ForceCloseSuccess");
        f12957e = a("ForceCloseFailure");
        "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isPointReportToCrash", "true"));
        f12958f = a("ForceClosePerformancePoint");
        f12959g = a("ForceClosePerformancePage");
        "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isGrayReport", "true"));
        aVar.a();
        OrangeConfig.getInstance().registerListener(new String[]{"umbrella_trace"}, new b());
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", str, "false"));
    }

    public static double b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.001d;
        }
        HashMap<String, Double> map = f12955c;
        Double d10 = map.get(str);
        if (d10 != null) {
            return d10.doubleValue();
        }
        try {
            double d11 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(0.001d)));
            map.put(str, Double.valueOf(d11));
            return d11;
        } catch (NumberFormatException unused) {
            map.put(str, Double.valueOf(0.001d));
            return 0.001d;
        }
    }
}
