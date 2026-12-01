package com.huawei.hms.hwid;

import com.huawei.hms.support.hwid.request.HuaweiIdAuthParams;
import com.huawei.hms.support.hwid.result.AuthHuaweiId;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f47402a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f47403b = new ConcurrentHashMap();

    private y() {
    }

    public static y a() {
        return f47402a;
    }

    public final AuthHuaweiId b() {
        try {
            String str = this.f47403b.get("HuaweiIdAccount");
            if (str != null) {
                return AuthHuaweiId.fromJson(str);
            }
            return null;
        } catch (Throwable th2) {
            as.d("[HUAWEIIDSDK]HuaweiIdAuthMemCache", "getHuaweiSignInAccount faild, exception:".concat(th2.getClass().getSimpleName()), true);
            return null;
        }
    }

    public void c() {
        this.f47403b.clear();
    }

    public void a(AuthHuaweiId authHuaweiId, HuaweiIdAuthParams huaweiIdAuthParams) {
        String json;
        as.b("[HUAWEIIDSDK]HuaweiIdAuthMemCache", "saveDefaultHuaweiIdSignInAccount start.", true);
        if (authHuaweiId != null) {
            try {
                json = authHuaweiId.toJson();
            } catch (Throwable th2) {
                as.d("[HUAWEIIDSDK]HuaweiIdAuthMemCache", "store faild, exception:".concat(th2.getClass().getSimpleName()), true);
                return;
            }
        } else {
            json = null;
        }
        a(json, huaweiIdAuthParams != null ? huaweiIdAuthParams.toJson() : null);
    }

    private void a(String str, String str2) {
        as.b("[HUAWEIIDSDK]HuaweiIdAuthMemCache", "saveDefaultHuaweiIdSignInAccount start.", true);
        this.f47403b.remove("HuaweiIdAccount");
        this.f47403b.remove("HuaweiIdAuthParams");
        if (str != null) {
            this.f47403b.put("HuaweiIdAccount", str);
        }
        if (str2 != null) {
            this.f47403b.put("HuaweiIdAuthParams", str2);
        }
    }
}
