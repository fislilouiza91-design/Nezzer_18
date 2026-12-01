package s;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f15688b = {"apdid", AHESnapshotModel.KEY_H, "imei", "imsi", "mac", "px", "sensor", "umid", "utdid", "apdidToken", AHESnapshotModel.KEY_W, "tid", "idfa", "gss", "gss2", "usb", "wi"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15689a = new HashMap();

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f15688b;
        for (int i10 = 0; i10 < 17; i10++) {
            String str = strArr[i10];
            Object obj = this.f15689a.get(str);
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
