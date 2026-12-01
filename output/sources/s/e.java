package s;

import com.ahe.jscore.sdk.env.EnvManager;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f67778e = {"dev", "loc", EnvManager.ENV, "usr"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67779a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f67780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f67781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f67782d;

    @Override // s.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f67778e;
        for (int i12 = 0; i12 < 4; i12++) {
            String str = strArr[i12];
            Object obj = this.f67779a.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof a)) {
                jSONObject.put(str, ((a) obj).a());
            }
        }
        return jSONObject;
    }
}
