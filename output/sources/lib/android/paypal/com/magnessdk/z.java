package lib.android.paypal.com.magnessdk;

import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static z f61158c;

    public static synchronized z i() {
        try {
            if (f61158c == null) {
                z zVar = new z();
                new JSONObject();
                new JSONArray();
                new JSONArray();
                new Timer();
                f61158c = zVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61158c;
    }
}
