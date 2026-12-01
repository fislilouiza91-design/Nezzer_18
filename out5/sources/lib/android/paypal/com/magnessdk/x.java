package lib.android.paypal.com.magnessdk;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x extends g {
    public static x l;
    public String c = "";
    public JSONObject d;
    public f e;
    public JSONArray f;
    public dx1.g g;
    public i20.f h;
    public a0 i;
    public a0 j;
    public a0 k;

    public final void i(int i, i20.f fVar) {
        a0 a0Var;
        try {
            Context context = (Context) fVar.d;
            if (i == 96) {
                this.e.getClass();
                if (!f.b.get(i)) {
                    return;
                }
                this.i = new a0(context, this.g, 1);
                if (!this.d.optBoolean(c.l.AC.toString(), false)) {
                    return;
                } else {
                    a0Var = this.i;
                }
            } else if (i == 97) {
                this.e.getClass();
                if (!f.b.get(i)) {
                    return;
                }
                this.j = new a0(context, this.g, 4);
                if (!this.d.optBoolean(c.l.GY.toString(), false)) {
                    return;
                } else {
                    a0Var = this.j;
                }
            } else {
                if (i != 102) {
                    return;
                }
                this.e.getClass();
                if (!f.b.get(i)) {
                    return;
                }
                this.k = new a0(context, this.g, 2);
                if (!this.d.optBoolean(c.l.MG.toString(), false)) {
                    return;
                } else {
                    a0Var = this.k;
                }
            }
            a0Var.getClass();
            a0Var.c = new JSONObject();
            a0Var.f = new JSONArray();
            a0Var.d = new JSONArray();
            a0Var.a();
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(x.class, e);
        }
    }
}
