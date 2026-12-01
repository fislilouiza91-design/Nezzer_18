package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j1 f47237c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f47238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47239b = new Object();

    public static j1 a() {
        if (f47237c == null) {
            b();
        }
        return f47237c;
    }

    public static synchronized void b() {
        if (f47237c == null) {
            f47237c = new j1();
        }
    }

    public final JSONObject a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                z.b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    public void b(String str, int i12, String str2, LinkedHashMap<String, String> linkedHashMap) {
        i0.a().a(str, i12, str2, a(linkedHashMap), System.currentTimeMillis());
    }

    public void a(Context context) {
        synchronized (this.f47239b) {
            try {
                if (this.f47238a == null) {
                    this.f47238a = context;
                    i0.a().a(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(String str, int i12) {
        i0.a().a(str, i12);
    }

    public void a(String str, int i12, String str2, LinkedHashMap<String, String> linkedHashMap) {
        i0.a().a(str, i12, str2, a(linkedHashMap));
    }

    public void a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            i0.a().a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            z.f("hmsSdk", "onEvent():JSON structure Exception!");
        }
    }
}
