package jz1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import iz1.e;
import kg0.b;
import org.android.spdy.QuicCacher;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements QuicCacher {
    public static SharedPreferences a;
    public static Context b;

    @Override // org.android.spdy.QuicCacher
    public final void init(Context context) {
        if (e.P && a == null) {
            if (context == null) {
                context = SpdyAgent.getContext();
            }
            if (context == null || a != null) {
                return;
            }
            b = context;
            a = context.getSharedPreferences("tnet_session_cache", 0);
        }
    }

    @Override // org.android.spdy.QuicCacher
    public final byte[] load(String str) {
        try {
            if (a == null) {
                Context context = b;
                if (context == null) {
                    context = SpdyAgent.getContext();
                }
                init(context);
            }
            if (a != null && !TextUtils.isEmpty(str)) {
                String string = a.getString(str, "");
                if (!TextUtils.isEmpty(string)) {
                    String strOptString = new JSONObject(string).optString("cache");
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strA = b.a(str, strOptString);
                        if (!TextUtils.isEmpty(strA)) {
                            return strA.getBytes();
                        }
                        a.edit().remove(str).apply();
                        return null;
                    }
                }
            }
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.QuicSecureSpCache", null, android.taobao.windvane.embed.a.c("load except, key=", str), th);
        }
        return null;
    }

    @Override // org.android.spdy.QuicCacher
    public final void remove(String str) {
        try {
            if (a == null) {
                Context context = b;
                if (context == null) {
                    context = SpdyAgent.getContext();
                }
                init(context);
            }
            if (a != null && !TextUtils.isEmpty(str)) {
                a.edit().remove(str).apply();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // org.android.spdy.QuicCacher
    public final boolean store(String str, String str2) {
        try {
            if (a == null) {
                Context context = b;
                if (context == null) {
                    context = SpdyAgent.getContext();
                }
                init(context);
            }
            if (a != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String strB = b.b(str, str2);
                if (!TextUtils.isEmpty(strB)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", System.currentTimeMillis());
                    jSONObject.put("cache", strB);
                    a.edit().putString(str, jSONObject.toString()).apply();
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.QuicSecureSpCache", null, android.taobao.windvane.embed.a.c("store except, key=", str), th);
            return false;
        }
    }
}
