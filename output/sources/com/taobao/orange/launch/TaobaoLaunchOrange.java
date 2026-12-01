package com.taobao.orange.launch;

import android.app.Application;
import android.content.Context;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConfig;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaobaoLaunchOrange implements Serializable {
    private static final String ORANGE_LOAD_CONFIG = "orange_load_config_optimize_v2";
    private static final String ORANGE_REGEXP = "orange_regexp_optimize";
    private static final String TAG = "TbLaunchOrange";
    private static final String TAOBAO_MAIN_PROCESS = "com.taobao.taobao";

    private void initABGlobal(Context context) {
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            Method method = cls.getMethod("isFeatureOpened", Context.class, String.class);
            GlobalOrange.regexpOptimize = ((Boolean) method.invoke(cls, context, ORANGE_REGEXP)).booleanValue();
            GlobalOrange.loadConfigOptimize = ((Boolean) method.invoke(cls, context, ORANGE_LOAD_CONFIG)).booleanValue();
            OLog.e(TAG, "initABGlobal", "regexpOptimize", Boolean.valueOf(GlobalOrange.regexpOptimize), "loadConfigOptimize", Boolean.valueOf(GlobalOrange.loadConfigOptimize));
        } catch (Throwable th2) {
            OLog.e(TAG, "initABGlobal error.", "error", th2.getMessage());
        }
    }

    public void init(Application application, HashMap<String, Object> map) {
        String str;
        String str2;
        String str3;
        OLog.d(TAG, "init start", new Object[0]);
        String str4 = "21646297";
        String str5 = "*";
        OConstant.ENV env = OConstant.ENV.ONLINE;
        int envMode = env.getEnvMode();
        try {
            str2 = (String) map.get("appVersion");
            try {
                envMode = ((Integer) map.get(OConstant.LAUNCH_ENVINDEX)).intValue();
                if (envMode == env.getEnvMode()) {
                    str3 = (String) map.get(OConstant.LAUNCH_ONLINEAPPKEY);
                } else {
                    str3 = envMode == OConstant.ENV.PREPARE.getEnvMode() ? (String) map.get(OConstant.LAUNCH_PREAPPKEY) : (String) map.get(OConstant.LAUNCH_TESTAPPKEY);
                }
                str4 = str3;
                str = (String) map.get("process");
            } catch (Throwable th2) {
                th = th2;
                str5 = str2;
                OLog.e(TAG, "init", th, new Object[0]);
                str = null;
                str2 = str5;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if ("com.taobao.taobao".equals(str)) {
            initABGlobal(application);
        }
        OrangeConfig.getInstance().init(application, new OConfig.Builder().setAppKey(str4).setAppVersion(str2).setEnv(envMode).setServerType(OConstant.SERVER.TAOBAO.ordinal()).setIndexUpdateMode(OConstant.UPDMODE.O_XMD.ordinal()).setReportAck(false).setStatUsedConfig(true).setTime(-1L).build());
    }
}
