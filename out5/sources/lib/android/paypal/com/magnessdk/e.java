package lib.android.paypal.com.magnessdk;

import android.content.Context;
import androidx.annotation.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends c {
    public final JSONObject a;

    public e(@NonNull i20.f fVar, @NonNull dx1.g gVar) {
        JSONObject jSONObjectE;
        c.i.CONF_REFRESH_TIME_KEY.toString();
        Context context = (Context) fVar.d;
        try {
            jSONObjectE = c.a(context, "RAMP_CONFIG");
            if (jSONObjectE == null) {
                cx1.a aVar = new cx1.a(c.h.d.RAMP_CONFIG_URL, fVar, gVar, null);
                aVar.e.getClass();
                aVar.a();
                jSONObjectE = e();
            } else if (c.c(jSONObjectE, Long.parseLong(d(context, "RAMP_CONFIG")), c.EnumC0117c.RAMP)) {
                boolean z = lib.android.paypal.com.magnessdk.log.a.a;
                cx1.a aVar2 = new cx1.a(c.h.d.RAMP_CONFIG_URL, fVar, gVar, null);
                aVar2.e.getClass();
                aVar2.a();
            }
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(e.class, e);
            jSONObjectE = e();
        }
        this.a = jSONObjectE;
        try {
            jSONObjectE.toString(2);
            boolean z2 = lib.android.paypal.com.magnessdk.log.a.a;
        } catch (JSONException unused) {
        }
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(c.i.OPEN.toString(), false);
            jSONObject.put(c.i.RAMP_THRESHOLD.toString(), 0);
            jSONObject.put(c.i.MIN_VERSION.toString(), "4.4.0");
            jSONObject.put(c.i.EXCLUDED.toString(), new JSONArray());
            jSONObject.put(c.i.APP_IDS.toString(), new JSONArray());
            jSONObject.put(c.i.APP_SOURCES.toString(), new JSONArray());
            return jSONObject;
        } catch (Exception e) {
            e.getLocalizedMessage();
            boolean z = lib.android.paypal.com.magnessdk.log.a.a;
            return jSONObject;
        }
    }

    public final JSONObject e() {
        boolean z = lib.android.paypal.com.magnessdk.log.a.a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s", f());
            jSONObject.put("hw", f());
            jSONObject.put("ts", f());
            jSONObject.put("td", f());
            jSONObject.put(c.i.CONF_REFRESH_TIME_KEY.toString(), 7200);
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(e.class, e);
            return jSONObject;
        }
    }
}
