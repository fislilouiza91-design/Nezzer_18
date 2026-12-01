package y;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17025a;

    public n(String str) {
        this.f17025a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject object = JSON.parseObject(this.f17025a);
            m.f17023a = object.getBoolean("windvane_call_switch").booleanValue();
            JSONObject jSONObject = object.getJSONObject("windvane_call_config");
            if (jSONObject != null) {
                for (String str : jSONObject.keySet()) {
                    JSONArray jSONArray = jSONObject.getJSONArray(str);
                    if (jSONArray != null && !jSONArray.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                            String string = jSONArray.getString(i10);
                            if (!TextUtils.isEmpty(string)) {
                                arrayList.add(string);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            m.f17024b.put(str, arrayList);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
