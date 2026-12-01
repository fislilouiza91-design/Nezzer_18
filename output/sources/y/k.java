package y;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile k f73622c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f73623a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73624b = "";

    public static k b() {
        if (f73622c == null) {
            synchronized (k.class) {
                try {
                    if (f73622c == null) {
                        f73622c = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f73622c;
    }

    @Override // y.b
    public final void a(String str) {
        c1.n.f();
        c(str);
        c1.b.h("wv_main_config", "cookie_black_list", str);
    }

    public final void c(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.f73624b = jSONObject.optString("cookieBlackList", this.f73624b);
        }
    }
}
