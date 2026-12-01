package oh;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f64247b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f64248a;

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }

    public final void b(String str) {
        ph.e.f("SampleNetworkLogListener", "ut_sample_nw", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            this.f64248a = true;
        } else {
            this.f64248a = false;
        }
    }
}
