package or1;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.AEApp;
import com.t.u.datasource.local.UpdateInfo;
import dr1.h;
import dr1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static String a;

    public static UpdateInfo a(JSONObject jSONObject, String str) {
        UpdateInfo updateInfo = new UpdateInfo();
        updateInfo.appVersion = b();
        for (String str2 : jSONObject.keySet()) {
            Object obj = jSONObject.get(str2);
            if (obj != null && (obj instanceof JSONObject)) {
                if (i.h.d() && i.h.e()) {
                    String str3 = h.a;
                    if (str.equals("mtop") && str2.equals("main")) {
                        return null;
                    }
                }
                UpdateInfo.UpdateData updateData = new UpdateInfo.UpdateData();
                updateData.name = str2;
                updateData.value = (JSONObject) obj;
                updateData.valid = true;
                updateData.from = str;
                updateInfo.updateList.put(str2, updateData);
            }
        }
        return updateInfo;
    }

    public static String b() {
        AEApp aEApp = i.g;
        if (aEApp == null) {
            throw new RuntimeException("application is null");
        }
        try {
            return aEApp.getPackageManager().getPackageInfo(i.g.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "1.0.0";
        }
    }
}
