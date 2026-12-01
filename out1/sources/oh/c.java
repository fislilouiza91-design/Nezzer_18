package oh;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f15109b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15110a = "https://h-adashx.ut.taobao.com/upload";

    public c() {
        try {
            Context context = fh.c.E.f13359b;
            if (context != null) {
                c(ph.a.c(context, "utanalytics_https_host"));
                c(ph.l.a(context, "utanalytics_https_host"));
            }
            c(com.alibaba.analytics.core.config.f.g().f("utanalytics_https_host"));
            com.alibaba.analytics.core.config.f.g().i("utanalytics_https_host", this);
        } catch (Throwable unused) {
        }
    }

    public static synchronized c b() {
        try {
            if (f15109b == null) {
                f15109b = new c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15109b;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        c(str2);
    }

    public final void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f15110a = android.taobao.windvane.extra.uc.i.b("https://", str, "/upload");
    }
}
