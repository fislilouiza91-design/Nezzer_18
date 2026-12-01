package u3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    public static boolean a(l3.c cVar, int i10) {
        return cVar.f14521j && i10 >= 300 && i10 < 400 && i10 != 304 && cVar.f14524m < 10;
    }

    public static Map<String, List<String>> b(Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            map2.put(entry.getKey(), new ArrayList(entry.getValue()));
        }
        return map2;
    }

    public static String c(String str, Map map) {
        List list;
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    list = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (str.equalsIgnoreCase((String) entry.getKey())) {
                    list = (List) entry.getValue();
                    break;
                }
            }
        } else {
            list = null;
            break;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static boolean d(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("X-Cache");
            if (list != null && !list.isEmpty()) {
                return list.get(0).toUpperCase().startsWith("HIT");
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int e(Map<String, List<String>> map) {
        try {
            return Integer.parseInt(c("Content-Length", map));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String f(Map<String, List<String>> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                List<String> listJ = anet.channel.b.j();
                if (!listJ.contains("x-net-p")) {
                    listJ.add("x-net-p");
                }
                Iterator<String> it = listJ.iterator();
                while (it.hasNext()) {
                    if (key.startsWith(it.next())) {
                        try {
                            jSONObject.put(key, value.get(0));
                            break;
                        } catch (JSONException unused) {
                            break;
                        }
                    }
                }
            }
        }
        return jSONObject.toString();
    }

    public static long g(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("s-rt");
            if (list == null || list.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(list.get(0));
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static void h(String str, Map map) {
        String str2;
        Iterator it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                str2 = null;
                break;
            }
            str2 = (String) it.next();
        } while (!str.equalsIgnoreCase(str2));
        if (str2 != null) {
            map.remove(str2);
        }
    }
}
