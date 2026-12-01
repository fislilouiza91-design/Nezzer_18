package com.alibaba.analytics.core.config;

import android.net.Uri;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static q f8945d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f8946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f8947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8948c;

    public static String a(String str, Uri uri, Map map) {
        String str2;
        if (!ph.m.e(str)) {
            if (str.startsWith("${url|") && str.length() > 7) {
                String strB = anet.channel.session.h.b(1, 6, str);
                if (!ph.m.e(strB) && uri != null) {
                    return uri.getQueryParameter(strB);
                }
            } else if (str.startsWith("${ut|") && str.length() > 6) {
                String strB2 = anet.channel.session.h.b(1, 5, str);
                if (!ph.m.e(strB2) && map != null) {
                    return (String) map.get(strB2);
                }
            } else {
                if (!str.startsWith("${") || str.length() <= 3) {
                    return str;
                }
                String strB3 = anet.channel.session.h.b(1, 2, str);
                if (!ph.m.e(strB3)) {
                    if (map != null && (str2 = (String) map.get(strB3)) != null) {
                        return str2;
                    }
                    if (uri != null) {
                        return uri.getQueryParameter(strB3);
                    }
                }
            }
        }
        return null;
    }

    public static synchronized q c() {
        try {
            if (f8945d == null) {
                q qVar = new q();
                qVar.f8946a = new LinkedList();
                qVar.f8947b = new HashMap();
                qVar.f8948c = null;
                f8945d = qVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f8945d;
    }

    public final void b(String str) {
        ph.e.f("UTMCTPKBiz", CodeInputView.EMPTY_TEXT, "pConfName", null, "pConfContent", str);
        if (ph.m.e(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("kn") && !jSONObjectOptJSONObject.isNull("kn")) {
                    String string = jSONObjectOptJSONObject.getString("kn");
                    if (!"a".equals(string)) {
                        r rVar = new r();
                        String strOptString = jSONObjectOptJSONObject.optString("v");
                        if (ph.m.e(strOptString)) {
                            strOptString = "${" + string + "}";
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("ty", "far");
                        rVar.f8949a = string;
                        rVar.f8950b = strOptString;
                        rVar.f8951c = strOptString2;
                        this.f8946a.add(rVar);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized String d(Uri uri, Map<String, String> map) {
        String value;
        try {
            String strB = i.c().b();
            ph.e.f("UTTPKBiz", "tpk_md5", strB);
            if (strB != null && !strB.equals(this.f8948c)) {
                IAnalytics iAnalytics = AnalyticsMgr.f8852b;
                if (iAnalytics == null) {
                    value = null;
                } else {
                    try {
                        value = iAnalytics.getValue("tpk_string");
                    } catch (Exception unused) {
                        value = null;
                    }
                }
                if (value != null) {
                    b(value);
                    this.f8948c = CodeInputView.EMPTY_TEXT + value.hashCode();
                }
            }
            for (r rVar : this.f8946a) {
                String str = rVar.f8949a;
                String str2 = rVar.f8951c;
                String str3 = rVar.f8950b;
                if (ph.m.e(str)) {
                    return null;
                }
                if (ph.m.e((String) this.f8947b.get(str))) {
                    String strA = a(str3, uri, map);
                    if (!ph.m.e(strA)) {
                        this.f8947b.put(str, strA);
                    }
                } else if (!"far".equals(str2)) {
                    String strA2 = a(str3, uri, map);
                    if (!ph.m.e(strA2)) {
                        this.f8947b.put(str, strA2);
                    }
                }
            }
            if (!this.f8947b.containsKey("ttid") && !ph.m.e(fh.a.a().f13353e)) {
                this.f8947b.put("ttid", fh.a.a().f13353e);
            }
            if (this.f8947b.size() <= 0) {
                return null;
            }
            return "{" + ph.m.a(this.f8947b) + "}";
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
