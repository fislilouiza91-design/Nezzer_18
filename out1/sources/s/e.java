package s;

import com.ahe.jscore.sdk.env.EnvManager;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f15694e = {"dev", "loc", EnvManager.ENV, "usr"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15695a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f15696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f15697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f15698d;

    @Override // s.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f15694e;
        for (int i10 = 0; i10 < 4; i10++) {
            String str = strArr[i10];
            Object obj = this.f15695a.get(str);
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
