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
    public static final String[] f15931c = {"type", "pn", "cn", "et", "ad", "t", "seq", TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f15933b;

    public f(String str, String str2, String str3, int i10) {
        HashMap map = new HashMap();
        this.f15932a = map;
        ArrayList arrayList = new ArrayList();
        this.f15933b = arrayList;
        map.put("type", str3);
        map.put("pn", d.d.y(str) ? "-" : str);
        map.put("cn", d.d.y(str2) ? "-" : str2);
        map.put("et", SearchPageParams.KEY_ST);
        map.put("ad", arrayList);
        map.put("seq", String.valueOf(i10));
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, 1);
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f15932a;
        map.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, String.valueOf(map.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)));
        String[] strArr = f15931c;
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

    public final synchronized void b(double d10) {
        HashMap map = new HashMap();
        map.put("x", String.valueOf(d10));
        map.put("y", String.valueOf(d10));
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f15933b.add(map);
    }
}
