package s;

import android.taobao.windvane.jsbridge.WVPluginManager;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f15690b = {"asdk", "board", "brand", "device", "displayid", "em", "manufacturer", "model", WVPluginManager.KEY_NAME, "incremental", "os", "qemu", "osRelease", "kerver", "root", "tags", "processor", "pf", "pn", "pm"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15691a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f15690b;
        for (int i10 = 0; i10 < 20; i10++) {
            String str = strArr[i10];
            Object obj = this.f15691a.get(str);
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
