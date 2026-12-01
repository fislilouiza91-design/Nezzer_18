package wh;

import ag0.i;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f16816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f16817b;
    }

    /* JADX INFO: renamed from: wh.b$b, reason: collision with other inner class name */
    public static class C0224b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16818a;

        public final int a() {
            return b.b("jsmodule_delay_between_each_js", 200.0d).intValue();
        }

        public final int b() {
            return b.b("jsmodule_init_config_process_delay", 15.0d).intValue() * 1000;
        }

        public final int c() {
            return b.b("jsmodule_init_config_process_thread", 1.0d).intValue();
        }

        public final boolean d() throws Throwable {
            boolean zA = b.a("jsmodule_enable", false);
            if (!zA) {
                uh.a.b.c("JSModule is disabled by orange config.", new Throwable[0]);
            }
            return zA;
        }
    }

    public static boolean a(String str, boolean z10) throws Throwable {
        String strC = c("prefetchx_config", str, String.valueOf(z10));
        if (strC != null && !TextUtils.isEmpty(strC)) {
            try {
                return "true".equalsIgnoreCase(strC.trim()) || "on".equalsIgnoreCase(strC.trim());
            } catch (Throwable unused) {
            }
        }
        return z10;
    }

    public static Double b(String str, double d10) throws Throwable {
        String strC = c("prefetchx_config", str, String.valueOf(d10));
        if (!TextUtils.isEmpty(strC)) {
            try {
                return Double.valueOf(Double.parseDouble(strC.trim()));
            } catch (Throwable unused) {
            }
        }
        return Double.valueOf(d10);
    }

    public static String c(String str, String str2, String str3) throws Throwable {
        try {
            return OrangeConfig.getInstance().getConfig(str, str2, str3);
        } catch (Throwable th2) {
            StringBuilder sbC = i.c("error occurred when getting config of [group:", str, ", key:", str2, "], using default value:");
            sbC.append(str3);
            sbC.append(". message is ");
            sbC.append(th2.getMessage());
            String string = sbC.toString();
            uh.a.c(new Throwable[0]);
            uh.b.a("-10001", string, new Object[0]);
            return str3;
        }
    }
}
