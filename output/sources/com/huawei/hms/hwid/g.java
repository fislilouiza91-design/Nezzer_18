package com.huawei.hms.hwid;

import com.huawei.hms.support.account.request.AccountAuthParams;
import com.huawei.hms.support.account.result.AuthAccount;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f47390a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f47391b = new ConcurrentHashMap();

    private g() {
    }

    public static g a() {
        return f47390a;
    }

    public final AuthAccount b() {
        as.b("[AccountSDK]AccountAuthMemCache", "getSignInAccount start.", true);
        try {
            String str = this.f47391b.get("AccountAuth");
            if (str != null) {
                return AuthAccount.fromJson(str);
            }
            return null;
        } catch (Throwable th2) {
            as.d("[AccountSDK]AccountAuthMemCache", "getSignInAccount faild, exception:".concat(th2.getClass().getSimpleName()), true);
            return null;
        }
    }

    public void c() {
        this.f47391b.clear();
    }

    public void a(AuthAccount authAccount, AccountAuthParams accountAuthParams) {
        String json;
        as.b("[AccountSDK]AccountAuthMemCache", "saveDefaultAccountSignInAccount start.", true);
        if (authAccount != null) {
            try {
                json = authAccount.toJson();
            } catch (Throwable th2) {
                as.d("[AccountSDK]AccountAuthMemCache", "store faild, exception:".concat(th2.getClass().getSimpleName()), true);
                return;
            }
        } else {
            json = null;
        }
        a(json, accountAuthParams != null ? accountAuthParams.toJson() : null);
    }

    private void a(String str, String str2) {
        as.b("[AccountSDK]AccountAuthMemCache", "saveDefaultAccountSignInAccount start.", true);
        this.f47391b.remove("AccountAuth");
        this.f47391b.remove("AccountAuthParams");
        if (str != null) {
            this.f47391b.put("AccountAuth", str);
        }
        if (str2 != null) {
            this.f47391b.put("AccountAuthParams", str2);
        }
    }
}
