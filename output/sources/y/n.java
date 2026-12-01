package y;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f73629a;

    public n(String str) {
        this.f73629a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject object = JSON.parseObject(this.f73629a);
            m.f73627a = object.getBoolean("windvane_call_switch").booleanValue();
            JSONObject jSONObject = object.getJSONObject("windvane_call_config");
            if (jSONObject != null) {
                for (String str : jSONObject.keySet()) {
                    JSONArray jSONArray = jSONObject.getJSONArray(str);
                    if (jSONArray != null && !jSONArray.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (int i12 = 0; i12 < jSONArray.size(); i12++) {
                            String string = jSONArray.getString(i12);
                            if (!TextUtils.isEmpty(string)) {
                                arrayList.add(string);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            m.f73628b.put(str, arrayList);
                        }
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
