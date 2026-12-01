package di;

import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements OrangeConfigListenerV1 {
    @Override // com.taobao.orange.OrangeConfigListenerV1
    public final void onConfigUpdate(String str, boolean z12) {
        if ("umbrella_trace".equals(str)) {
            for (String str2 : c.f51363a.keySet()) {
                try {
                    c.f51363a.put(str2, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str2, String.valueOf(5.0E-5d)))));
                } catch (NumberFormatException unused) {
                    c.f51363a.put(str2, Double.valueOf(5.0E-5d));
                }
            }
            for (String str3 : c.f51364b.keySet()) {
                try {
                    c.f51364b.put(str3, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str3, String.valueOf(1.0d)))));
                } catch (NumberFormatException unused2) {
                    c.f51364b.put(str3, Double.valueOf(1.0d));
                }
            }
            for (String str4 : c.f51365c.keySet()) {
                try {
                    c.f51364b.put(str4, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str4, String.valueOf(0.001d)))));
                } catch (NumberFormatException unused3) {
                    c.f51364b.put(str4, Double.valueOf(0.001d));
                }
            }
            c.f51366d = c.a("ForceCloseSuccess");
            c.f51367e = c.a("ForceCloseFailure");
            c.f51368f = c.a("ForceClosePerformancePoint");
            c.f51369g = c.a("ForceClosePerformancePage");
            MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isPointReportToCrash", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
            MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isGrayReport", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
            c.f51370h.a();
        }
    }
}
