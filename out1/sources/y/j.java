package y;

import android.taobao.windvane.config.WVConfigManager;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements OrangeConfigListenerV1 {
    public final void onConfigUpdate(String str, boolean z10) {
        Map configs = OrangeConfig.getInstance().getConfigs(str);
        if (configs.size() == 0) {
            b bVar = WVConfigManager.c().f222c.get(str);
            if (bVar != null) {
                bVar.a(CodeInputView.EMPTY_TEXT);
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : configs.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put("appVersion", a.a().f16954d);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        WVConfigManager wVConfigManagerC = WVConfigManager.c();
        String string = jSONObject.toString();
        b bVar2 = wVConfigManagerC.f222c.get(str);
        if (bVar2 != null) {
            bVar2.a(string);
        }
        jSONObject.toString();
        c1.n.f();
    }
}
