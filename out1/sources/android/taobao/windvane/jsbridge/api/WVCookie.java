package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import android.webkit.CookieManager;
import c1.e;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVCookie extends WVApiPlugin {
    private static final String TAG = "WVCookie";

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("readCookies".equals(str)) {
            readCookies(wVCallBackContext, str2);
            return true;
        }
        if ("writeCookies".equals(str)) {
            writeCookies(wVCallBackContext, str2);
            return true;
        }
        if ("read".equals(str)) {
            read(wVCallBackContext, str2);
            return true;
        }
        if (!"write".equals(str)) {
            return false;
        }
        write(wVCallBackContext, str2);
        return true;
    }

    public void read(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception unused) {
                n.g();
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String cookie = TextUtils.isEmpty(string) ? null : CookieManager.getInstance().getCookie(string);
        if (cookie == null) {
            n.h();
            cookie = CodeInputView.EMPTY_TEXT;
        }
        String[] strArrSplit = cookie.replace("\"", "\\\\\"").split(";");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            if (strArrSplit2 != null && strArrSplit2.length > 1) {
                try {
                    jSONObject2.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        try {
            if (!e.a()) {
                jSONObject.put("values", jSONObject2);
            }
            jSONObject.put("value", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        wVResult.addData("value", jSONObject);
        wVCallBackContext.success(wVResult);
    }

    public void readCookies(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception unused) {
                n.g();
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String cookie = TextUtils.isEmpty(string) ? null : CookieManager.getInstance().getCookie(string);
        if (cookie == null) {
            n.h();
            cookie = CodeInputView.EMPTY_TEXT;
        }
        String strReplace = cookie.replace("\"", "\\\\\"");
        strReplace.split(";");
        wVResult.addData("value", strReplace);
        wVCallBackContext.success(wVResult);
    }

    public void write(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception unused) {
                n.g();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string2 = jSONObject.getString(next);
                    sb2.append(next);
                    sb2.append("=");
                    sb2.append(string2);
                    if (itKeys.hasNext()) {
                        sb2.append("; ");
                    }
                }
                string = jSONObject.getString("domain");
            } catch (JSONException unused2) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string3 = sb2.toString();
        if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string)) {
            iu1.b.e(string, string3);
            wVCallBackContext.success(wVResult);
        } else {
            if (n.e()) {
                n.h();
            }
            wVCallBackContext.error(wVResult);
        }
    }

    public void writeCookies(WVCallBackContext wVCallBackContext, String str) {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception unused) {
                n.g();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string2 = jSONObject.getString(WVPluginManager.KEY_NAME);
                String string3 = jSONObject.getString("value");
                try {
                    string3 = URLEncoder.encode(string3, "utf-8");
                } catch (UnsupportedEncodingException unused2) {
                    n.g();
                }
                string = jSONObject.getString("domain");
                String strOptString = jSONObject.optString("expires");
                String strOptString2 = jSONObject.optString("path");
                String strOptString3 = jSONObject.optString("secure");
                sb2.append(string2);
                sb2.append("=");
                sb2.append(string3);
                sb2.append("; Domain=");
                sb2.append(string);
                if (!TextUtils.isEmpty(strOptString2)) {
                    sb2.append("; Path=");
                    sb2.append(strOptString2);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    sb2.append("; Expires=");
                    sb2.append(strOptString);
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    sb2.append("; Secure");
                }
            } catch (JSONException unused3) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string4 = sb2.toString();
        if (!TextUtils.isEmpty(string4) && !TextUtils.isEmpty(string)) {
            iu1.b.e(string, string4);
            wVCallBackContext.success(wVResult);
        } else {
            if (n.e()) {
                n.h();
            }
            wVCallBackContext.error(wVResult);
        }
    }
}
