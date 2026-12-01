package z;

import com.taobao.message.kit.monitor.trace.TracerConsts;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f75005b;

    public final void a(String str) {
        this.f75004a = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.getString("api");
            jSONObject.getString(MtopJSBridge.MtopJSParam.V);
            b(jSONObject.getJSONArray(ANetBridge.RESULT_KEY));
            this.f75005b = jSONObject.getJSONObject("data");
        } catch (JSONException e12) {
            e12.printStackTrace();
            this.f75004a = false;
        }
    }

    public final void b(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < length; i12++) {
            String string = jSONArray.getString(i12);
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
                this.f75004a = true;
            } else {
                this.f75004a = false;
            }
            return;
        }
        if (arrayList.size() == 2) {
            Map map3 = (Map) arrayList.get(0);
            Map map4 = (Map) arrayList.get(1);
            if (TracerConsts.SPAN_STATUS_FAIL.equals(map3.get("KEY")) && "ERR_CODE".equals(map4.get("KEY"))) {
                this.f75004a = false;
            } else {
                this.f75004a = false;
            }
        }
    }
}
