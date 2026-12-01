package t;

import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends s.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f68660c = {"type", "pn", "cn", "et", "ad", "t", "seq", TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f68661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f68662b;

    public f(String str, String str2, String str3, int i12) {
        HashMap map = new HashMap();
        this.f68661a = map;
        ArrayList arrayList = new ArrayList();
        this.f68662b = arrayList;
        map.put("type", str3);
        map.put("pn", d.d.y(str) ? "-" : str);
        map.put("cn", d.d.y(str2) ? "-" : str2);
        map.put("et", SearchPageParams.KEY_ST);
        map.put("ad", arrayList);
        map.put("seq", String.valueOf(i12));
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, 1);
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f68661a;
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, String.valueOf(map.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)));
        String[] strArr = f68660c;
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

    public final synchronized void b(double d12) {
        HashMap map = new HashMap();
        map.put("x", String.valueOf(d12));
        map.put("y", String.valueOf(d12));
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f68662b.add(map);
    }
}
