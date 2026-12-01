package tl1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.ju.track.constants.Constants;
import com.taobao.opentracing.api.tag.Tags;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f69460a;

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
        this.f69460a = jSONObject;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("appInfos");
            int i12 = 0;
            while (true) {
                if (i12 >= jSONArray.length()) {
                    jSONObject2 = null;
                    break;
                }
                jSONObject2 = jSONArray.getJSONObject(i12);
                if (jSONObject2.getString("package_name").equals(str)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (jSONObject2 == null) {
                return;
            }
            String strA = a("/configuration_version", "");
            BigDecimal bigDecimal = new BigDecimal(Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE);
            try {
                bigDecimal = BigDecimal.valueOf(Double.parseDouble(strA));
            } catch (NumberFormatException unused2) {
            }
            if (bigDecimal.compareTo(new BigDecimal("2.0")) == 0) {
                jSONObject.getJSONObject(Tags.SPAN_KIND_CLIENT).put(HiAnalyticsConstant.BI_KEY_APP_ID, jSONObject2.getString(HiAnalyticsConstant.BI_KEY_APP_ID));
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
        if (!str.endsWith(MMYYInputEditText.Separator)) {
            String[] strArrSplit = str.split(MMYYInputEditText.Separator);
            try {
                JSONObject jSONObject = this.f69460a;
                for (int i12 = 1; i12 < strArrSplit.length; i12++) {
                    if (i12 == strArrSplit.length - 1) {
                        return jSONObject.get(strArrSplit[i12]).toString();
                    }
                    jSONObject = jSONObject.getJSONObject(strArrSplit[i12]);
                }
            } catch (JSONException unused) {
            }
        }
        return str2;
    }

    public final String toString() {
        return "InputStreamReader{config=" + this.f69460a.toString().hashCode() + '}';
    }
}
