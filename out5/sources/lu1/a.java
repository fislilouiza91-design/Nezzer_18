package lu1;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import ju1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements f {
    public final int a;
    public final Map<String, String> b;
    public final Object[] c;

    public a(HashMap map, Object... objArr) {
        this.a = 1;
        this.b = map;
        this.c = objArr;
    }

    public final String a(String str) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.b) == null) {
            return null;
        }
        return map.get(str);
    }

    public a(int i, Map<String, String> map) {
        this.a = i;
        this.b = map;
        this.c = null;
    }
}
