package nl;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public final HashMap<String, String> a;

    public a(String str) {
        HashMap<String, String> map = new HashMap<>();
        this.a = map;
        map.put("model", "mediaAndroid");
        map.put("version", "4.2.0");
        map.put("sub_model", str);
        map.put("appKey", null);
        map.put("sdkType", "Android");
    }

    public final void a(String str, Object obj) {
        this.a.put(str, String.valueOf(obj));
    }

    public final void b(Long l, Integer num, String str, Long l2, Object obj) {
        a("totalTime", l);
        a("code", num);
        a("message", str);
        a("startDate", l2);
        a("sessionID", obj);
    }

    public final void c(Object obj, String str, Object obj2, Object obj3, Long l) {
        Boolean bool = Boolean.FALSE;
        a("namespace", obj);
        if (str != null) {
            a("requestId", str);
        }
        a("useHttpdns", bool);
        a("dir", obj2);
        a("name", obj3);
        a("uploadSize", l);
    }
}
