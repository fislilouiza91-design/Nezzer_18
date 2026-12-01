package com.alibaba.wireless.security.open.securityguardaccsadapter;

import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class OrangeListener implements OConfigListener {
    private static final boolean DEBUG = false;
    private static final String SECEVENT_ENUM_PUSH_UNI_CONFIG = "127";
    private static final String TAG = "OrangeListener";
    private static final String UNI_CONFIG_VERSION_KEY = "__177756728";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15298a = 0;
    private static volatile IRouterComponent gGlobalRounterComponent;

    public static String getOrangeConfig(String str, String str2, String str3) {
        try {
            return OrangeConfig.getInstance().getConfig(str, str2, str3);
        } catch (Exception unused) {
            return null;
        }
    }

    private IRouterComponent getRouterComponent() {
        if (gGlobalRounterComponent == null) {
            synchronized (OConfigListener.class) {
                if (gGlobalRounterComponent == null) {
                    try {
                        gGlobalRounterComponent = SecurityGuardManager.getInstance(OrangeAdapter.gContext).getSGPluginManager().getRouter();
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return gGlobalRounterComponent;
    }

    public static String parseTimeStamp(String str) {
        if (str == null || str.length() < 19) {
            return null;
        }
        return str.substring(2, 16);
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map<String, String> map) {
        String string;
        IRouterComponent routerComponent;
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        if (configs != null) {
            String str2 = map.get("configVersion");
            if (configs.containsKey(SECEVENT_ENUM_PUSH_UNI_CONFIG)) {
                try {
                    JSONObject jSONObject = new JSONObject(configs.get(SECEVENT_ENUM_PUSH_UNI_CONFIG));
                    String timeStamp = parseTimeStamp(str2);
                    if (timeStamp != null) {
                        jSONObject.put(UNI_CONFIG_VERSION_KEY, timeStamp);
                        configs.put(SECEVENT_ENUM_PUSH_UNI_CONFIG, jSONObject.toString());
                    }
                } catch (JSONException unused) {
                    configs.remove(SECEVENT_ENUM_PUSH_UNI_CONFIG);
                }
            }
            try {
                string = new JSONObject(configs).toString();
            } catch (Exception unused2) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string == null || (routerComponent = getRouterComponent()) == null) {
            return;
        }
        routerComponent.doCommand(11153, string);
    }
}
