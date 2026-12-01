package lib.android.paypal.com.magnessdk;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements Runnable {
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ x b;

    public w(x xVar, JSONObject jSONObject) {
        this.b = xVar;
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectC;
        x xVar = this.b;
        a0 a0Var = xVar.i;
        JSONObject jSONObject = this.a;
        if (a0Var != null && jSONObject.optBoolean(c.l.AC.toString(), false)) {
            xVar.f.put(xVar.i.b());
        }
        if (xVar.j != null && jSONObject.optBoolean(c.l.GY.toString(), false)) {
            xVar.f.put(xVar.j.b());
        }
        if (xVar.k != null && jSONObject.optBoolean(c.l.MG.toString(), false)) {
            xVar.f.put(xVar.k.b());
        }
        try {
            b bVarB = b.b();
            if (bVarB.f == null) {
                bVarB.f = new e(bVarB.b, bVarB.c);
            }
            JSONObject jSONObjectOptJSONObject = bVarB.f.a.optJSONObject("s");
            boolean z = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt(c.i.RAMP_THRESHOLD.toString(), 0) < 0;
            if (z) {
                jSONObjectC = g.c(xVar.c, xVar.f);
            } else {
                String str = xVar.c;
                JSONArray jSONArray = xVar.f;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("pairing_id", str);
                jSONObject2.put("s", jSONArray);
                jSONObjectC = jSONObject2;
            }
            cx1.b bVar = new cx1.b(c.h.d.PRODUCTION_JSON_URL, jSONObjectC, z, xVar.h, xVar.g);
            bVar.e.getClass();
            bVar.a();
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(x.class, e);
        }
    }
}
