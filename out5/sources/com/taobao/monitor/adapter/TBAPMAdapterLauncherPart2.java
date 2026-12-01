package com.taobao.monitor.adapter;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.m;
import com.taobao.login4android.api.Login;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.session.SessionManager;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.init.ApmConfigChangeHelper;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.impl.data.battery.BatteryCanary;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.procedure.Header;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBAPMAdapterLauncherPart2 implements Serializable {
    private static final float DEFAULT_SAMPLE = 1.0f;
    private static final String IS_APM = "isApm";
    private static final String TAG = "TBAPMAdapterLauncherPart2";
    private static boolean init = false;
    private final long apmStartTime = TimeUtils.currentTimeMillis();

    private void configOrange(HashMap<String, Object> map) {
        if (TBAPMConstants.needOrange && ParseUtil.parseBoolean(map.get("needApmListenOrange"), true)) {
            OrangeConfig.getInstance().getConfigs(ApmConfigChangeHelper.ORANGE_NAMESPACE);
            OrangeConfig.getInstance().registerListener(new String[]{ApmConfigChangeHelper.ORANGE_NAMESPACE}, new OConfigListener() { // from class: com.taobao.monitor.adapter.TBAPMAdapterLauncherPart2.1
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map2) {
                    ApmConfigChangeHelper.updateConfig(OrangeConfig.getInstance().getConfigs(ApmConfigChangeHelper.ORANGE_NAMESPACE), false);
                }
            }, true);
        }
    }

    private static void initBatteryCanary(Application application) {
        BatteryCanary.init(application);
    }

    private void initLogin(final Context context, HashMap<String, Object> map) {
        if (TBAPMConstants.open && ParseUtil.parseBoolean(map.get("needApmAutoWrapLoginInfo"), true)) {
            ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.TBAPMAdapterLauncherPart2.2
                @Override // java.lang.Runnable
                public void run() {
                    Header.userNick = SessionManager.getInstance(context).getNick();
                    Header.userId = SessionManager.getInstance(context).getUserId();
                }
            });
            LoginBroadcastHelper.registerLoginReceiver(context, new BroadcastReceiver() { // from class: com.taobao.monitor.adapter.TBAPMAdapterLauncherPart2.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (intent == null || LoginAction.valueOf(intent.getAction()) == null) {
                        return;
                    }
                    Header.userNick = Login.getNick();
                    Header.userId = Login.getUserId();
                }
            });
        }
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (!init) {
            init = true;
            Logger.i(TAG, "init start");
            initLogin(application, map);
            configOrange(map);
            initBatteryCanary(application);
            Logger.i(TAG, "init end");
        }
        Logger.i(TAG, m.a(TimeUtils.currentTimeMillis(), this.apmStartTime, new StringBuilder("apmStartTime:")));
    }
}
