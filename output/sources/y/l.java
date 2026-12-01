package y;

import android.text.TextUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile l f73625b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73626a = "";

    public static l a() {
        if (f73625b == null) {
            synchronized (l.class) {
                try {
                    if (f73625b == null) {
                        f73625b = new l();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f73625b;
    }

    public final boolean b(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.V, "");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        String strOptString2 = jSONObject.optString("aliDomain", "");
        String strOptString3 = jSONObject.optString("thirdPartyDomain", "");
        String strOptString4 = jSONObject.optString("supportDownloadDomain", "");
        String strOptString5 = jSONObject.optString("forbiddenDomain", "");
        String strOptString6 = jSONObject.optString("allowAccessDomain", "");
        this.f73626a = jSONObject.optString("forbiddenDomainRedirectURL", "");
        if (!TextUtils.isEmpty(strOptString2)) {
            q.f73634a = strOptString2;
            q.f73635b = null;
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            q.f73638e = strOptString3;
            q.f73639f = null;
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            String str2 = q.f73634a;
        }
        if (!TextUtils.isEmpty(strOptString6)) {
            q.f73640g = strOptString6;
            q.f73641h = null;
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            q.f73636c = strOptString5;
            q.f73637d = null;
            if (!TextUtils.isEmpty(this.f73626a) && q.b(this.f73626a)) {
                this.f73626a = "";
            }
        }
        q.f73642i = strOptString;
        return true;
    }
}
