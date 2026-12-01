package com.aliexpress.framework.pojo;

import com.alibaba.fastjson.JSONObject;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.p0;
import com.facebook.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements FeatureManager.a {
    public static JSONObject a(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        jSONObject.put(str, (Object) str2);
        jSONObject.put(str3, (Object) str4);
        return new JSONObject();
    }

    public static String c(StringBuilder sb2, String str, String str2, long j12) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(j12);
        return sb2.toString();
    }

    public static StringBuilder d(int i12, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i12);
        sb2.append(str4);
        return sb2;
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            og1.b bVar = og1.b.f64217a;
            if (dh1.a.b(og1.b.class)) {
                return;
            }
            try {
                try {
                    p.d().execute(new og1.a());
                } catch (Exception unused) {
                    p0 p0Var = p0.f42653a;
                    p pVar = p.f42882a;
                }
            } catch (Throwable th2) {
                dh1.a.a(og1.b.class, th2);
            }
        }
    }
}
