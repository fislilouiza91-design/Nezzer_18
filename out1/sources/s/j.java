package s;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f15712b = {"appver", "ua", "user", "appname", "sdkver", "sdkname", "pubkey", "appkey"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15713a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f15712b;
        for (int i10 = 0; i10 < 8; i10++) {
            String str = strArr[i10];
            Object obj = this.f15713a.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof a)) {
                jSONObject.put(str, ((a) obj).a());
            }
        }
        return jSONObject;
    }
}
