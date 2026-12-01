package u3;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f16377a;

    static {
        HashMap map = new HashMap();
        f16377a = map;
        map.put("tpatch", 3);
        map.put("so", 3);
        map.put("json", 3);
        map.put("html", 4);
        map.put("htm", 4);
        map.put("css", 5);
        map.put("js", 5);
        map.put("webp", 6);
        map.put("png", 6);
        map.put("jpg", 6);
        map.put("do", 6);
        map.put("zip", 9);
        map.put("bin", 9);
        map.put("apk", 9);
    }

    public static int a(l3.c cVar) {
        int iLastIndexOf;
        int iLastIndexOf2;
        Integer num;
        if (cVar == null) {
            throw new NullPointerException("url is null!");
        }
        if (Collections.unmodifiableMap(cVar.f14517f).containsKey("x-pv")) {
            return 1;
        }
        String str = cVar.f14513b.f16357c;
        String strSubstring = null;
        if (str != null) {
            try {
                int length = str.length();
                if (length > 1 && (iLastIndexOf = str.lastIndexOf(47)) != -1 && iLastIndexOf != length - 1 && (iLastIndexOf2 = str.lastIndexOf(46)) != -1 && iLastIndexOf2 > iLastIndexOf) {
                    strSubstring = str.substring(iLastIndexOf2 + 1, length);
                }
            } catch (Exception unused) {
            }
        }
        if (strSubstring == null || (num = (Integer) f16377a.get(strSubstring)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
