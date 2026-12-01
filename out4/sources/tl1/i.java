package tl1;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements f {
    public final JSONObject a;

    public i(InputStream inputStream, String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (inputStream != null) {
            try {
                jSONObject = new JSONObject(b.c(inputStream));
            } catch (IOException | JSONException unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.a = jSONObject;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("appInfos");
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    jSONObject2 = null;
                    break;
                }
                jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.getString("package_name").equals(str)) {
                    break;
                } else {
                    i++;
                }
            }
            if (jSONObject2 == null) {
                return;
            }
            String strA = a("/configuration_version", "");
            BigDecimal bigDecimal = new BigDecimal("0.0");
            try {
                bigDecimal = BigDecimal.valueOf(Double.parseDouble(strA));
            } catch (NumberFormatException unused2) {
            }
            if (bigDecimal.compareTo(new BigDecimal("2.0")) == 0) {
                jSONObject.getJSONObject("client").put(HiAnalyticsConstant.BI_KEY_APP_ID, jSONObject2.getString(HiAnalyticsConstant.BI_KEY_APP_ID));
                return;
            }
            if (bigDecimal.compareTo(new BigDecimal("3.0")) >= 0) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!"package_name".equals(next)) {
                        b(next, jSONObject2.get(next), jSONObject);
                    }
                }
            }
        } catch (JSONException unused3) {
        }
    }

    public static void b(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (str == null || obj == null || jSONObject == null) {
            return;
        }
        if (!(obj instanceof JSONObject)) {
            jSONObject.put(str, obj);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            b(next, jSONObject2.get(next), jSONObject.getJSONObject(str));
        }
    }

    @Override // tl1.f
    public final String a(String str, String str2) {
        if (!str.endsWith("/")) {
            String[] strArrSplit = str.split("/");
            try {
                JSONObject jSONObject = this.a;
                for (int i = 1; i < strArrSplit.length; i++) {
                    if (i == strArrSplit.length - 1) {
                        return jSONObject.get(strArrSplit[i]).toString();
                    }
                    jSONObject = jSONObject.getJSONObject(strArrSplit[i]);
                }
            } catch (JSONException unused) {
            }
        }
        return str2;
    }

    public final String toString() {
        return "InputStreamReader{config=" + this.a.toString().hashCode() + '}';
    }
}
