package ph;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class g {
    public static HashMap a(HashMap map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (map.size() <= 0 || (r1 = map.keySet().iterator()) == null) {
            return null;
        }
        for (String str : map.keySet()) {
            String strB = m.b(map.get(str));
            if (str != null) {
                map2.put(str, strB);
            }
        }
        return map2;
    }

    public static HashMap b(Properties properties) {
        if (properties == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (Object obj : properties.keySet()) {
            if (obj instanceof String) {
                String strB = m.b(obj);
                String strB2 = m.b(properties.get(obj));
                if (!m.e(strB) && !m.e(strB2)) {
                    map.put(strB, strB2);
                }
            }
        }
        return map;
    }

    public static Map<String, String> c(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (str != null) {
                String str2 = map.get(str);
                if (!m.e(str) && !m.e(str2)) {
                    try {
                        map2.put(URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return map2;
    }
}
