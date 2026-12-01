package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, c> f47174b = new ConcurrentHashMap(16);

    public c a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f47174b.get(str);
        }
        Logger.w("ApplicationBean", "In getServing(String serviceName), the serviceName is Empty or null");
        return null;
    }

    public String b() {
        return this.f47173a;
    }

    public void a() {
        Map<String, c> map = this.f47174b;
        if (map != null) {
            map.clear();
        }
    }

    public void b(String str) {
        this.f47173a = str;
    }

    public void a(long j12) {
    }

    public void a(String str, c cVar) {
        if (TextUtils.isEmpty(str) || cVar == null) {
            return;
        }
        this.f47174b.put(str, cVar);
    }
}
