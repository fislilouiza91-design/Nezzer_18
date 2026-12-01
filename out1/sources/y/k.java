package y;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile k f17018c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f17019a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17020b = CodeInputView.EMPTY_TEXT;

    public static k b() {
        if (f17018c == null) {
            synchronized (k.class) {
                try {
                    if (f17018c == null) {
                        f17018c = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17018c;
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
            this.f17020b = jSONObject.optString("cookieBlackList", this.f17020b);
        }
    }
}
