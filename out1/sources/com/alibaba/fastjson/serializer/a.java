package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONObject;
import com.facebook.appevents.integrity.e;
import com.facebook.internal.FeatureManager;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements FeatureManager.a {
    public static String a(JSONObject jSONObject, String str, JSONObject jSONObject2, String str2, String str3) {
        jSONObject2.put(str2, jSONObject.getString(str));
        return jSONObject.getString(str3);
    }

    public static String c(Object obj, String str) {
        return str + obj;
    }

    public void b(boolean z10) {
        if (z10) {
            e eVar = e.a;
            if (dh1.a.b(e.class)) {
                return;
            }
            try {
                e.a.a();
                HashSet hashSet = e.c;
                if (hashSet == null || hashSet.isEmpty()) {
                    HashMap map = e.d;
                    if (map != null) {
                        if (map.isEmpty()) {
                        }
                    }
                    e.b = false;
                    return;
                }
                e.b = true;
            } catch (Throwable th2) {
                dh1.a.a(e.class, th2);
            }
        }
    }
}
