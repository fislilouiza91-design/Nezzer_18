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

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            e eVar = e.f42379a;
            if (dh1.a.b(e.class)) {
                return;
            }
            try {
                e.f42379a.a();
                HashSet<String> hashSet = e.f42381c;
                if (hashSet == null || hashSet.isEmpty()) {
                    HashMap map = e.f42382d;
                    if (map != null) {
                        if (map.isEmpty()) {
                        }
                    }
                    e.f42380b = false;
                    return;
                }
                e.f42380b = true;
            } catch (Throwable th2) {
                dh1.a.a(e.class, th2);
            }
        }
    }
}
