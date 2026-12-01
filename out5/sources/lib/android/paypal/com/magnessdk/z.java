package lib.android.paypal.com.magnessdk;

import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends g {
    public static z c;

    public static synchronized z i() {
        try {
            if (c == null) {
                z zVar = new z();
                new JSONObject();
                new JSONArray();
                new JSONArray();
                new Timer();
                c = zVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }
}
