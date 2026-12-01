package androidx.core.os;

import com.alibaba.aliexpresshd.push.automaticallyopen.AutomaticallyOpenManager;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class l implements d61.f.a {
    public static JSONObject a(JSONObject jSONObject, String str, JSONObject jSONObject2, String str2, String str3) {
        jSONObject.put(str, (Object) jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(str2, (Object) str3);
        return jSONObject3;
    }

    public static String c(int i12, String str, String str2) {
        return str + i12 + str2;
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return AutomaticallyOpenManager.a((d61.f.e) bVar);
    }
}
