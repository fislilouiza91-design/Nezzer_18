package jh;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14240a;

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }

    public final void b(String str) {
        ph.e.f("CloseDetectIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            this.f14240a = true;
        } else {
            this.f14240a = false;
        }
    }
}
