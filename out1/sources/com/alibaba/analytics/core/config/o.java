package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static o f8928e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8929a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8930b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8931c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8932d = -1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f8933a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f8934b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashMap f8935c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8936d = 0;

        public static HashMap a(String str, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            HashMap map = new HashMap();
            if (jSONObject.has(str) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.optString(next));
                }
            }
            return map;
        }

        public static String b(String str, HashMap map) {
            if (str == null) {
                return null;
            }
            for (String str2 : map.keySet()) {
                if (str2.startsWith("%") && str2.endsWith("%")) {
                    if (str.contains(str2.substring(1, str2.length() - 1))) {
                        return (String) map.get(str2);
                    }
                } else if (str.equals(str2)) {
                    return (String) map.get(str2);
                }
            }
            return null;
        }

        public static a c(String str) {
            try {
                a aVar = new a();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("tp")) {
                    aVar.f8936d = o.c(jSONObject.optString("tp"));
                }
                aVar.f8933a = a("pg", jSONObject);
                aVar.f8934b = a("arg1", jSONObject);
                aVar.f8935c = a("arg2", jSONObject);
                return aVar;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    public static int c(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e10) {
            ph.e.f(CodeInputView.EMPTY_TEXT, e10);
            return 0;
        }
    }

    public static o d() {
        if (f8928e == null) {
            f8928e = new o();
        }
        return f8928e;
    }

    public static boolean f() {
        boolean z10;
        fh.c cVar = fh.c.E;
        synchronized (cVar) {
            z10 = cVar.f13382y;
        }
        return z10 || cVar.j() || cVar.i();
    }

    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return new String[]{"ut_realtime"};
    }

    @Override // com.alibaba.analytics.core.config.m
    public final synchronized void b(String str, HashMap map) {
        try {
            ph.e.f(CodeInputView.EMPTY_TEXT, "aGroupname", str, "aConfContent", map);
            this.f8929a.clear();
            this.f8930b = 10;
            this.f8931c = 0;
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str2.equals(Log.FIELD_NAME_TIME)) {
                        int iC = c(str3);
                        if (iC >= 3 && iC <= 20) {
                            this.f8930b = iC;
                        }
                    } else if (str2.equals("sample")) {
                        int iC2 = c(str3);
                        if (iC2 >= 0 && iC2 <= 10000) {
                            this.f8931c = iC2;
                        }
                    } else {
                        a aVarC = a.c(str3);
                        if (aVarC != null) {
                            this.f8929a.put(str2, aVarC);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final int e(String str, String str2, String str3, String str4) {
        a aVar;
        String strB;
        String strB2;
        String strB3;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        HashMap map = this.f8929a;
        if (!map.containsKey(str) || (aVar = (a) map.get(str)) == null) {
            return 0;
        }
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
            return 0;
        }
        if (!ph.m.e(str4) && (strB3 = a.b(str4, aVar.f8935c)) != null) {
            return c(strB3);
        }
        if (ph.m.e(str2) || (strB2 = a.b(str2, aVar.f8933a)) == null) {
            return (ph.m.e(str3) || (strB = a.b(str3, aVar.f8934b)) == null) ? aVar.f8936d : c(strB);
        }
        return c(strB2);
    }
}
