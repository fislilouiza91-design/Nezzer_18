package t;

import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends s.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f15928c = {"type", "pn", "cn", "et", "ad", "t", "seq", TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f15930b;

    public e(String str, int i10) {
        HashMap map = new HashMap();
        this.f15929a = map;
        ArrayList arrayList = new ArrayList();
        this.f15930b = arrayList;
        map.put("type", "1");
        map.put("pn", d.d.y(str) ? "-" : str);
        map.put("cn", "-");
        map.put("et", "pe");
        map.put("ad", arrayList);
        map.put("seq", String.valueOf(i10));
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, 1);
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f15929a;
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, String.valueOf(map.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)));
        String[] strArr = f15928c;
        for (int i10 = 0; i10 < 8; i10++) {
            String str = strArr[i10];
            Object obj = map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof s.a)) {
                jSONObject.put(str, ((s.a) obj).a());
            } else if (obj != null && (obj instanceof Map)) {
                JSONObject jSONObject2 = new JSONObject();
                Map map2 = (Map) obj;
                for (String str2 : map2.keySet()) {
                    jSONObject2.put(str2, map2.get(str2));
                }
                jSONObject.put(str, jSONObject2);
            } else if (obj != null && (obj instanceof List)) {
                List listSubList = (List) obj;
                if (listSubList.size() > 20) {
                    listSubList = listSubList.subList(listSubList.size() - 20, listSubList.size());
                }
                jSONObject.put(str, d.d.u(listSubList));
            }
        }
        return jSONObject;
    }
}
