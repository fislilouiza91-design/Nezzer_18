package com.taobao.orange.launch;

import android.app.Application;
import com.taobao.orange.OConfig;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HTaoLaunchOrange implements Serializable {
    private static final String TAG = "HTaoLaunchOrange";

    public void init(Application application, HashMap<String, Object> map) {
        String str;
        String str2;
        OLog.d(TAG, "init start", new Object[0]);
        String str3 = "*";
        OConstant.ENV env = OConstant.ENV.ONLINE;
        int envMode = env.getEnvMode();
        try {
            str2 = (String) map.get("appVersion");
            try {
                envMode = ((Integer) map.get(OConstant.LAUNCH_ENVINDEX)).intValue();
                if (envMode == env.getEnvMode()) {
                    str = (String) map.get(OConstant.LAUNCH_ONLINEAPPKEY);
                } else {
                    str = envMode == OConstant.ENV.PREPARE.getEnvMode() ? (String) map.get(OConstant.LAUNCH_PREAPPKEY) : (String) map.get(OConstant.LAUNCH_TESTAPPKEY);
                }
            } catch (Throwable th2) {
                th = th2;
                str3 = str2;
                OLog.e(TAG, "init", th, new Object[0]);
                str = "23070080";
                str2 = str3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        OrangeConfig.getInstance().init(application, new OConfig.Builder().setAppKey(str).setAppVersion(str2).setEnv(envMode).setServerType(OConstant.SERVER.TAOBAO.ordinal()).setIndexUpdateMode(OConstant.UPDMODE.O_XMD.ordinal()).setReportAck(false).build());
    }
}
