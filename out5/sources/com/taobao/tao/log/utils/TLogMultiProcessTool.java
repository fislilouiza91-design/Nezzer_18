package com.taobao.tao.log.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.preference.PreferenceManager;
import androidx.core.app.n;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogMultiProcessTool {
    public static final String ACTION_CHANGE_LOG_LEVEL = "com.taobao.tao.log.change.loglevel";
    public static final String ACTION_CHANGE_MODULE_LEVEL = "com.taobao.tao.log.change.modulelevel";
    public static final String ACTION_FLUSH = "com.taobao.tao.log.flush";
    public static final String PARAM_LOG_LEVEL = "tlog_log_level";
    public static final String PARAM_MODULE_LEVEL = "tlog_module_level";
    public static final String PARAM_PID = "tlog_pid";
    private static final String TAG = "TLogProcessTool";
    private static TLogMultiProcessReceiver tlogReceiver = new TLogMultiProcessReceiver();
    private static AtomicBoolean isRegister = new AtomicBoolean(false);

    public static boolean isEnable(Context context) {
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY)) {
                return defaultSharedPreferences.getBoolean(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY, true);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void notifyProcessChangeLogLevel(LogLevel logLevel) {
        Intent intent = new Intent(ACTION_CHANGE_LOG_LEVEL);
        intent.putExtra(PARAM_LOG_LEVEL, logLevel);
        sendNotify(intent);
    }

    public static void notifyProcessChangeModuleLevel(String str) {
        Intent intent = new Intent(ACTION_CHANGE_MODULE_LEVEL);
        intent.putExtra(PARAM_MODULE_LEVEL, str);
        sendNotify(intent);
    }

    public static void notifyProcessFlushLog() {
        sendNotify(new Intent(ACTION_FLUSH));
    }

    public static void registerMultiProcessReceiver(Context context) {
        if (!isEnable(context) || isRegister.get()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_FLUSH);
        intentFilter.addAction(ACTION_CHANGE_LOG_LEVEL);
        intentFilter.addAction(ACTION_CHANGE_MODULE_LEVEL);
        if (Build.VERSION.SDK_INT > 33) {
            n.b(context, tlogReceiver, intentFilter);
        } else {
            context.registerReceiver(tlogReceiver, intentFilter);
        }
        isRegister.set(true);
    }

    private static void sendNotify(Intent intent) {
        Context context = TLogInitializer.getInstance().getContext();
        if (context == null || intent == null || !isEnable(context)) {
            return;
        }
        intent.putExtra(PARAM_PID, Process.myPid());
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static void unregisterMultiProcessReceiver(Context context) {
        if (isRegister.get()) {
            context.unregisterReceiver(tlogReceiver);
            isRegister.set(false);
        }
    }
}
