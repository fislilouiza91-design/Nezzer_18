package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RealTimeLogManager {
    private static final String REAL_TIME_SP = "real_time_log";
    static final int RET_CONFIG_DISABLE = 2;
    static final int RET_CONFIG_EMPTY = 4;
    static final int RET_CONFIG_ENABLE = 1;
    static final int RET_CONFIG_INVALID = 5;
    static final int RET_FORBIDDEN = 3;
    static final int RET_INTERNAL_ERROR = 8;
    static final int RET_NET_LIMIT = 10;
    static final int RET_REBOOT_EXPIRE = 7;
    static final int RET_SERVER = 9;
    static final int RET_TIME_EXPIRE = 6;
    private static final String SP_CONFIG_KEY = "config";
    private static final String TAG = "RealTimeLogManager";
    private static boolean delayNotifyStatus = false;
    private static boolean isRunning = false;
    static int lastStatus;
    private static RealTimeLogWriteListener writeListener;

    public static void checkOnceConfig(Context context) {
        if (delayNotifyStatus) {
            RealTimeLogMessageManager.sendStatus();
            delayNotifyStatus = false;
        }
    }

    private static void deleteConfig(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(REAL_TIME_SP, 0);
            if (sharedPreferences.contains(SP_CONFIG_KEY)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove(SP_CONFIG_KEY);
                editorEdit.apply();
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized int handleConfig(Context context, String str) {
        if (!isRealtimeEnable(context)) {
            stop(context, 3);
            return 3;
        }
        int config = setConfig(context, str, false);
        lastStatus = config;
        if (config != 1) {
            stop(context, config);
        }
        return config;
    }

    public static void init(Context context) {
        if (TLogConfig.isMainProcess() && RealTimeLogMessageManager.init(context)) {
            if (!isRealtimeEnable(context)) {
                lastStatus = 3;
                deleteConfig(context);
                return;
            }
            int config = setConfig(context, readConfig(context), true);
            lastStatus = config;
            if (config != 1) {
                if (config == 7) {
                    delayNotifyStatus = true;
                }
                deleteConfig(context);
            }
        }
    }

    private static boolean isRealtimeEnable(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(TLogConstant.TLOG_REAL_TIME_ENABLE, TLogConfig.isRealTimeLogEnable());
    }

    private static String readConfig(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(REAL_TIME_SP, 0);
            if (sharedPreferences.contains(SP_CONFIG_KEY)) {
                return sharedPreferences.getString(SP_CONFIG_KEY, "");
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private static void saveConfig(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(REAL_TIME_SP, 0).edit();
            editorEdit.putString(SP_CONFIG_KEY, str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private static synchronized int setConfig(Context context, String str, boolean z) {
        RealTimeLogConfig realTimeLogConfig;
        if (TextUtils.isEmpty(str)) {
            return 4;
        }
        try {
            realTimeLogConfig = (RealTimeLogConfig) JSON.parseObject(str, RealTimeLogConfig.class);
        } catch (Exception unused) {
            realTimeLogConfig = null;
        }
        if (realTimeLogConfig == null) {
            return 5;
        }
        if (!realTimeLogConfig.enable) {
            return 2;
        }
        if (TextUtils.isEmpty(realTimeLogConfig.token)) {
            return 5;
        }
        if (z && realTimeLogConfig.expireTime == -1) {
            return 7;
        }
        if (realTimeLogConfig.expireTime != -1 && System.currentTimeMillis() > realTimeLogConfig.expireTime) {
            return 6;
        }
        if (!start(context, realTimeLogConfig)) {
            return 8;
        }
        if (!z) {
            saveConfig(context, JSON.toJSONString(realTimeLogConfig));
        }
        return 1;
    }

    private static synchronized boolean start(Context context, RealTimeLogConfig realTimeLogConfig) {
        try {
            realTimeLogConfig.toString();
            ITLogRealTimeUploader realTimeUploader = TLogInitializer.getInstance().getRealTimeUploader();
            if (realTimeUploader == null) {
                return false;
            }
            RealTimeLogWriteListener realTimeLogWriteListener = writeListener;
            if (realTimeLogWriteListener == null) {
                RealTimeLogWriteListener realTimeLogWriteListener2 = new RealTimeLogWriteListener(context.getApplicationContext(), realTimeLogConfig, realTimeUploader);
                writeListener = realTimeLogWriteListener2;
                realTimeLogWriteListener2.start();
            } else {
                realTimeLogWriteListener.updateConfig(realTimeLogConfig);
            }
            isRunning = true;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void stop(Context context, int i) {
        try {
            RealTimeLogWriteListener realTimeLogWriteListener = writeListener;
            if (realTimeLogWriteListener != null) {
                realTimeLogWriteListener.stop();
                writeListener = null;
            }
            lastStatus = i;
            deleteConfig(context);
            if (isRunning) {
                isRunning = false;
                RealTimeLogMessageManager.sendRealTimeStop(i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
