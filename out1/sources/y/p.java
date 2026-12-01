package y;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p f17027c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17028a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17029b = null;

    public static p a() {
        if (f17027c == null) {
            synchronized (p.class) {
                try {
                    if (f17027c == null) {
                        f17027c = new p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17027c;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    public final boolean b() {
        boolean z10;
        String str = this.f17028a;
        boolean z11 = true;
        if (str == null) {
            z10 = false;
        } else {
            String str2 = this.f17029b;
            if (str2 == null) {
                this.f17029b = str;
            } else if (str.equals(str2)) {
                z10 = false;
            } else {
                this.f17029b = this.f17028a;
            }
            z10 = true;
        }
        if (this.f17029b == null || this.f17028a != null) {
            z11 = z10;
        } else {
            this.f17029b = null;
        }
        if (z11 && (this.f17028a != null || this.f17029b != null)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("currentLocale", this.f17028a);
                jSONObject.put("lastLocale", this.f17029b);
                a1.b.b().a(new gy1.c(jSONObject, 1));
                return z11;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return z11;
    }
}
