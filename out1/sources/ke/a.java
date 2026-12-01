package ke;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements OConfigListener {
    @SuppressLint({"ApplySharedPref"})
    public final void onConfigUpdate(String str, Map<String, String> map) {
        if (x.a("ae_android_biz_monitor_config", str)) {
            try {
                String jSONString = JSON.toJSONString(OrangeConfig.getInstance().getConfigs("ae_android_biz_monitor_config"));
                String strC = c.c();
                if (TextUtils.isEmpty(jSONString) || jSONString.equals(strC)) {
                    return;
                }
                com.aidc.immortal.a.f6247a.getSharedPreferences("ae_android_biz_monitor_config", 0).edit().putString("ae_android_biz_monitor_config_key", jSONString).commit();
                com.aidc.immortal.a.f6247a.sendBroadcast(new Intent("biz_monitor_config_update"));
            } catch (Exception e10) {
                e10.toString();
            }
        }
    }
}
