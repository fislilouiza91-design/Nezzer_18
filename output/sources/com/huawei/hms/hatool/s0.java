package com.huawei.hms.hatool;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class s0 {
    public static void a(String str, String str2) {
        c0 c0VarA;
        String str3;
        try {
            c0VarA = b0.a("{url}/getPublicKey?keytype=2".replace("{url}", c.f(str, str2)), new byte[0], androidx.appcompat.widget.k.b("App-Id", b.f()));
        } catch (Exception e12) {
            z.e("GetPublicKey", "get pubKey response Exception :" + e12.getMessage());
            c0VarA = null;
        }
        if (c0VarA == null) {
            str3 = "get pubKey response is null";
        } else if (c0VarA.b() == 200) {
            if (TextUtils.isEmpty(c0VarA.a())) {
                return;
            }
            c(c0VarA.a(), str2);
            return;
        } else {
            str3 = "get pubKey fail HttpCode :" + c0VarA.b();
        }
        z.e("GetPublicKey", str3);
    }

    public static String b(String str, String str2) {
        String strO;
        String strC = b.c();
        if (TextUtils.isEmpty(strC)) {
            strC = h0.a(b.i(), "Privacy_MY", "public_key_version", "");
            b.g(strC);
        }
        if ("maint".equals(str2)) {
            strO = b.n();
            if (TextUtils.isEmpty(strO)) {
                strO = zl1.f.b("HiAnalytics_Sdk_Public_Sp_Key", h0.a(b.i(), "Privacy_MY", "public_key_maint", ""));
                b.d(strO);
            }
        } else {
            strO = b.o();
            if (TextUtils.isEmpty(strO)) {
                strO = zl1.f.b("HiAnalytics_Sdk_Public_Sp_Key", h0.a(b.i(), "Privacy_MY", "public_key_oper", ""));
                b.e(strO);
            }
        }
        if (!TextUtils.isEmpty(strO) && !TextUtils.isEmpty(strC) && !a()) {
            return strO;
        }
        p0.a().a(new n0(str, str2));
        return null;
    }

    public static void c(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("publicKey");
            String strOptString2 = jSONObject.optString("publicKeyOM");
            String strOptString3 = jSONObject.optString("pubkey_version");
            String str3 = System.currentTimeMillis() + "";
            String strOptString4 = jSONObject.optString("timeInterval");
            h0.b(b.i(), "Privacy_MY", "public_key_oper", zl1.f.d("HiAnalytics_Sdk_Public_Sp_Key", strOptString));
            h0.b(b.i(), "Privacy_MY", "public_key_maint", zl1.f.d("HiAnalytics_Sdk_Public_Sp_Key", strOptString2));
            h0.b(b.i(), "Privacy_MY", "public_key_time_interval", strOptString4);
            h0.b(b.i(), "Privacy_MY", "public_key_version", strOptString3);
            h0.b(b.i(), "Privacy_MY", "public_key_time_last", str3);
            b.e(strOptString);
            b.d(strOptString2);
            b.g(strOptString3);
            b.c(str3);
            b.f(strOptString4);
        } catch (JSONException e12) {
            z.e("GetPublicKey", "get pubKey parse json JSONException :" + e12.getMessage());
        }
    }

    public static boolean a() {
        String strA = b.a();
        if (TextUtils.isEmpty(strA)) {
            strA = h0.a(b.i(), "Privacy_MY", "public_key_time_interval", "");
            b.f(strA);
        }
        String strM = b.m();
        if (TextUtils.isEmpty(strM)) {
            strM = h0.a(b.i(), "Privacy_MY", "public_key_time_last", "");
            b.c(strM);
        }
        if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strM)) {
            try {
                if (System.currentTimeMillis() - Long.parseLong(strM) <= Integer.parseInt(strA)) {
                    return false;
                }
            } catch (NumberFormatException e12) {
                z.e("GetPublicKey", "checkCachePubKey NumberFormatException :" + e12.getMessage());
            }
        }
        return true;
    }
}
