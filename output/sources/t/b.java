package t;

import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends s.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f68650c = {"type", "pn", "cn", "et", "ad", "t", "seq", TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f68651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f68652b;

    public b(String str, String str2, String str3, int i12) {
        HashMap map = new HashMap();
        this.f68651a = map;
        ArrayList arrayList = new ArrayList();
        this.f68652b = arrayList;
        map.put("type", str3);
        map.put("pn", d.d.y(str) ? "-" : str);
        map.put("cn", d.d.y(str2) ? "-" : str2);
        map.put("et", "ei");
        map.put("ad", arrayList);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        map.put("seq", String.valueOf(i12));
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, 1);
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f68651a;
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, String.valueOf(map.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)));
        String[] strArr = f68650c;
        for (int i12 = 0; i12 < 8; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof s.a)) {
                jSONObject.put(str, ((s.a) obj).a());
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

    public final synchronized void b(String str) {
        HashMap map = new HashMap();
        map.put("key", str);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f68652b.add(map);
    }
}
