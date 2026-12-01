package lu1;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import ju1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f61401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f61402c;

    public a(HashMap map, Object... objArr) {
        this.f61400a = 1;
        this.f61401b = map;
        this.f61402c = objArr;
    }

    public final String a(String str) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.f61401b) == null) {
            return null;
        }
        return map.get(str);
    }

    public a(int i12, Map<String, String> map) {
        this.f61400a = i12;
        this.f61401b = map;
        this.f61402c = null;
    }
}
