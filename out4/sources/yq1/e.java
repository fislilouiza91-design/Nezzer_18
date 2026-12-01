package yq1;

import com.aliexpress.app.AEApp;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements OConfigListener {
    public final /* synthetic */ a a;

    public e(a aVar) {
        this.a = aVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        Map configs = OrangeConfig.getInstance().getConfigs(str);
        JSONObject jSONObject = new JSONObject();
        if (configs.containsKey("sevendays_update")) {
            Boolean.parseBoolean((String) configs.get("sevendays_update"));
        }
        try {
            for (Map.Entry entry : configs.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jSONObject.toString();
        AEApp aEApp = this.a.a;
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(aEApp.getDir("tombstone", 0).getAbsolutePath());
        String str2 = File.separator;
        File file = new File(android.taobao.windvane.jsbridge.a.a(sb, str2, "minisafemode", str2, "minitb_configs"));
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                if (!file.createNewFile()) {
                    return;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(string.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable th) {
            th.toString();
            th.printStackTrace();
        }
    }
}
