package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<String, m> f47215b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f47216c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f47217a = new l();

    public static i c() {
        if (f47216c == null) {
            d();
        }
        return f47216c;
    }

    public static synchronized void d() {
        if (f47216c == null) {
            f47216c = new i();
        }
    }

    public m a(String str) {
        return f47215b.get(str);
    }

    public l b() {
        return this.f47217a;
    }

    public Set<String> a() {
        return f47215b.keySet();
    }

    public void a(String str, m mVar) {
        f47215b.put(str, mVar);
    }
}
