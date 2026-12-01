package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f0 f47196b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Map<String, g0> f47197a = new HashMap();

    public static f0 a() {
        if (f47196b == null) {
            b();
        }
        return f47196b;
    }

    public static synchronized void b() {
        if (f47196b == null) {
            f47196b = new f0();
        }
    }

    public final g0 a(String str) {
        if (!this.f47197a.containsKey(str)) {
            this.f47197a.put(str, new g0());
        }
        return this.f47197a.get(str);
    }

    public g0 a(String str, long j12) {
        g0 g0VarA = a(str);
        g0VarA.a(j12);
        return g0VarA;
    }
}
