package o0;

import c1.n;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(String str, Map<String, Object> map) {
        new StringBuilder(str);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            entry.getKey();
            Objects.toString(entry.getValue());
        }
        n.g();
    }
}
