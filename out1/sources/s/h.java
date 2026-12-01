package s;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends s.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f15700e = {"t", AHEScrollableLayout.MSG_PROPERTY_data};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f15704d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15702b = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList<a> f15703c = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15701a = new HashMap();

    public class a {
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f15701a;
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, this.f15702b);
        String[] strArr = f15700e;
        for (int i10 = 0; i10 < 2; i10++) {
            String str = strArr[i10];
            Object obj = map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e10) {
                    o.b.e("SEC_SDK-rds", e10);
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
