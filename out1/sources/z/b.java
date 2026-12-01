package z;

import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f17363b;

    public final void a(String str) {
        this.f17362a = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getString(AHECanIUseDataParser.AHE_API_TYPE);
            jSONObject.getString("v");
            b(jSONObject.getJSONArray("ret"));
            this.f17363b = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
        } catch (JSONException e10) {
            e10.printStackTrace();
            this.f17362a = false;
        }
    }

    public final void b(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            int iIndexOf = string.indexOf("::");
            if (iIndexOf >= 0) {
                HashMap map = new HashMap();
                map.put("KEY", string.substring(0, iIndexOf));
                map.put("VALUE", string.substring(iIndexOf + 2));
                arrayList.add(map);
            }
        }
        if (arrayList.size() == 1) {
            Map map2 = (Map) arrayList.get(0);
            if ("SUCCESS".equals(map2.get("KEY"))) {
                this.f17362a = true;
            } else {
                this.f17362a = false;
            }
            return;
        }
        if (arrayList.size() == 2) {
            Map map3 = (Map) arrayList.get(0);
            Map map4 = (Map) arrayList.get(1);
            if ("FAIL".equals(map3.get("KEY")) && "ERR_CODE".equals(map4.get("KEY"))) {
                this.f17362a = false;
            } else {
                this.f17362a = false;
            }
        }
    }
}
