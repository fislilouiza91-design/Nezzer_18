package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f11067b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f11068a;

    public static synchronized c b() {
        try {
            if (f11067b == null) {
                c cVar = new c();
                cVar.f11068a = Collections.synchronizedMap(new HashMap());
                com.alibaba.analytics.core.config.f.g().i("loglevel", cVar);
                cVar.a("loglevel", com.alibaba.analytics.core.config.f.g().f("loglevel"));
                f11067b = cVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11067b;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        Map<String, String> map = this.f11068a;
        map.clear();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
                    map.put(next, strOptString);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
