package y;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p f73631c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73632a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73633b = null;

    public static p a() {
        if (f73631c == null) {
            synchronized (p.class) {
                try {
                    if (f73631c == null) {
                        f73631c = new p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f73631c;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    public final boolean b() {
        boolean z12;
        String str = this.f73632a;
        boolean z13 = true;
        if (str == null) {
            z12 = false;
        } else {
            String str2 = this.f73633b;
            if (str2 == null) {
                this.f73633b = str;
            } else if (str.equals(str2)) {
                z12 = false;
            } else {
                this.f73633b = this.f73632a;
            }
            z12 = true;
        }
        if (this.f73633b == null || this.f73632a != null) {
            z13 = z12;
        } else {
            this.f73633b = null;
        }
        if (z13 && (this.f73632a != null || this.f73633b != null)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("currentLocale", this.f73632a);
                jSONObject.put("lastLocale", this.f73633b);
                a1.b.b().a(new gy1.c(jSONObject, 1));
                return z13;
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        return z13;
    }
}
