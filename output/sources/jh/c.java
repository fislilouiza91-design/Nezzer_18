package jh;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57039a;

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }

    public final void b(String str) {
        ph.e.f("SampleIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f57039a = Integer.parseInt(str);
        } catch (Exception unused) {
            this.f57039a = 0;
        }
    }
}
