package y;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile l f17021b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17022a = CodeInputView.EMPTY_TEXT;

    public static l a() {
        if (f17021b == null) {
            synchronized (l.class) {
                try {
                    if (f17021b == null) {
                        f17021b = new l();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17021b;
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
        String strOptString = jSONObject.optString("v", CodeInputView.EMPTY_TEXT);
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        String strOptString2 = jSONObject.optString("aliDomain", CodeInputView.EMPTY_TEXT);
        String strOptString3 = jSONObject.optString("thirdPartyDomain", CodeInputView.EMPTY_TEXT);
        String strOptString4 = jSONObject.optString("supportDownloadDomain", CodeInputView.EMPTY_TEXT);
        String strOptString5 = jSONObject.optString("forbiddenDomain", CodeInputView.EMPTY_TEXT);
        String strOptString6 = jSONObject.optString("allowAccessDomain", CodeInputView.EMPTY_TEXT);
        this.f17022a = jSONObject.optString("forbiddenDomainRedirectURL", CodeInputView.EMPTY_TEXT);
        if (!TextUtils.isEmpty(strOptString2)) {
            q.f17030a = strOptString2;
            q.f17031b = null;
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            q.f17034e = strOptString3;
            q.f17035f = null;
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            String str2 = q.f17030a;
        }
        if (!TextUtils.isEmpty(strOptString6)) {
            q.f17036g = strOptString6;
            q.f17037h = null;
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            q.f17032c = strOptString5;
            q.f17033d = null;
            if (!TextUtils.isEmpty(this.f17022a) && q.b(this.f17022a)) {
                this.f17022a = CodeInputView.EMPTY_TEXT;
            }
        }
        q.f17038i = strOptString;
        return true;
    }
}
