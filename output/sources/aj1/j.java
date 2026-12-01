package aj1;

import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public static HashMap a(Map map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        map2.put("ug_trackChannel", "ae_user_growth");
        return map2;
    }

    public static void b(String str, String str2, String str3, Map map) {
        ke.i.E(str, str2, str3, a(map));
    }

    public static void c(String str, String str2, Map map) {
        ke.i.F(str, str2, a(map));
    }

    public static void d(String str, String str2, Map map) {
        ke.i.t(str, str2, a(map));
    }

    public static void e(String str, Map map) {
        d("", str, map);
    }

    public static void f(String str, String str2, Map map) {
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        map2.put("isExceptionReport", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        d(str, str2, map2);
    }

    public static void g(String str, Map map) {
        f("", str, map);
    }

    public static void h(String str, String str2, String str3, Map map) {
        ke.i.e(str, str2, str3, a(map));
    }

    public static void i(String str, String str2, Map map) {
        ke.i.f(str, str2, a(map));
    }
}
