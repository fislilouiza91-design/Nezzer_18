package di;

import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Double> f51363a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Double> f51364b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, Double> f51365c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f51366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f51367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f51368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f51369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ei.a<List<String>> f51370h;

    static {
        f51366d = false;
        f51367e = false;
        f51368f = false;
        f51369g = false;
        ei.a<List<String>> aVar = new ei.a<>();
        aVar.f52234a = null;
        aVar.f52235b = null;
        aVar.a();
        f51370h = aVar;
        f51366d = a("ForceCloseSuccess");
        f51367e = a("ForceCloseFailure");
        MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isPointReportToCrash", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
        f51368f = a("ForceClosePerformancePoint");
        f51369g = a("ForceClosePerformancePage");
        MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isGrayReport", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
        aVar.a();
        OrangeConfig.getInstance().registerListener(new String[]{"umbrella_trace"}, new b());
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("umbrella_trace", str, "false"));
    }

    public static double b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.001d;
        }
        HashMap<String, Double> map = f51365c;
        Double d12 = map.get(str);
        if (d12 != null) {
            return d12.doubleValue();
        }
        try {
            double d13 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(0.001d)));
            map.put(str, Double.valueOf(d13));
            return d13;
        } catch (NumberFormatException unused) {
            map.put(str, Double.valueOf(0.001d));
            return 0.001d;
        }
    }
}
