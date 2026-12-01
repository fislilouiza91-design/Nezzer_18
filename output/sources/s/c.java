package s;

import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f67774b = {"asdk", "board", Constants.KEY_BRAND, "device", "displayid", "em", "manufacturer", Constants.KEY_MODEL, "name", "incremental", Constants.KEY_OS_VERSION, "qemu", "osRelease", "kerver", ProtocolConst.KEY_ROOT, "tags", "processor", "pf", "pn", "pm"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67775a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f67774b;
        for (int i12 = 0; i12 < 20; i12++) {
            String str = strArr[i12];
            Object obj = this.f67775a.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
