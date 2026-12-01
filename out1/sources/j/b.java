package j;

import d.d;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, String> f14079h;

    public final int a() {
        if (this.f14072a) {
            return d.y(this.f14074c) ? 2 : 1;
        }
        return "APPKEY_ERROR".equals(this.f14073b) ? 3 : 2;
    }

    public final String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f14072a);
            jSONObject.put("token", this.f14075d);
            jSONObject.put("apdid", this.f14074c);
            jSONObject.put("lastTime", this.f14076e);
            jSONObject.put("vkeySwitch", (Object) null);
            jSONObject.put("bugTrackSwitch", this.f14077f);
            jSONObject.put("dynamicKey", this.f14078g);
            jSONObject.put("resultData", d.k(this.f14079h));
            return jSONObject.toString();
        } catch (JSONException e10) {
            o.b.e("SEC_SDK-apdid", e10);
            return "{}";
        }
    }
}
