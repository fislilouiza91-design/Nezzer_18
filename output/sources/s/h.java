package s;

import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends s.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f67784e = {"t", "data"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f67788d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f67786b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList<a> f67787c = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67785a = new HashMap();

    public class a {
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f67785a;
        map.put("data", this.f67786b);
        String[] strArr = f67784e;
        for (int i12 = 0; i12 < 2; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e12) {
                    o.b.e("SEC_SDK-rds", e12);
                }
            } else if (obj != null && (obj instanceof s.a)) {
                try {
                    jSONObject.put(str, ((s.a) obj).a());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
