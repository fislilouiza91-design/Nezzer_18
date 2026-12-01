package s;

import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f67776b = {"active", "bssid", SearchPageParams.KEY_CID, "omac", "la", "lac", "lo", "mcc", "mnc", "acc", "ssid", "strength", "carrier", "nettype", "t"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67777a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f67776b;
        for (int i12 = 0; i12 < 15; i12++) {
            String str = strArr[i12];
            Object obj = this.f67777a.get(str);
            if (obj != null && ((obj instanceof String) || (obj instanceof JSONArray))) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
