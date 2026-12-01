package s;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f67796b = {DictionaryKeys.V2_APPVER, "ua", DictionaryKeys.V2_USER, DictionaryKeys.V2_APPNAME, DictionaryKeys.V2_SDKVER, DictionaryKeys.V2_SDKNAME, "pubkey", "appkey"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67797a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f67796b;
        for (int i12 = 0; i12 < 8; i12++) {
            String str = strArr[i12];
            Object obj = this.f67797a.get(str);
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
