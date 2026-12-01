package com.taobao.tao.log.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogController;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogMultiProcessReceiver extends BroadcastReceiver {
    private static final String TAG = "TLogProcessReceiver";

    private void changeLogLevel(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            TLogController.getInstance().setLogLevel((LogLevel) intent.getSerializableExtra(TLogMultiProcessTool.PARAM_LOG_LEVEL));
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private void changeModuleLevel(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String stringExtra = intent.getStringExtra(TLogMultiProcessTool.PARAM_MODULE_LEVEL);
            if (TLogConstant.TLOG_MODULE_OFF.equals(stringExtra)) {
                TLogController.getInstance().cleanModuleFilter();
                return;
            }
            Map<String, LogLevel> mapMakeModule = TLogUtils.makeModule(stringExtra);
            if (mapMakeModule == null || mapMakeModule.size() <= 0) {
                return;
            }
            TLogController.getInstance().addModuleFilter(mapMakeModule);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private void flushLog() {
        try {
            TLogNative.appenderFlushData(false);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReceive$0(Intent intent) {
        try {
            intent.getAction();
            byte b12 = -1;
            if (Process.myPid() == intent.getIntExtra(TLogMultiProcessTool.PARAM_PID, -1)) {
                return;
            }
            String action = intent.getAction();
            int iHashCode = action.hashCode();
            if (iHashCode != -836891243) {
                if (iHashCode != -730623461) {
                    if (iHashCode == -268762717 && action.equals(TLogMultiProcessTool.ACTION_CHANGE_MODULE_LEVEL)) {
                        b12 = 2;
                    }
                } else if (action.equals(TLogMultiProcessTool.ACTION_FLUSH)) {
                    b12 = 0;
                }
            } else if (action.equals(TLogMultiProcessTool.ACTION_CHANGE_LOG_LEVEL)) {
                b12 = 1;
            }
            if (b12 == 0) {
                flushLog();
            } else if (b12 == 1) {
                changeLogLevel(intent);
            } else {
                if (b12 != 2) {
                    return;
                }
                changeModuleLevel(intent);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!TLogMultiProcessTool.isEnable(context) || intent == null || intent.getAction() == null) {
            return;
        }
        TLogThreadPool.getInstance().execute(new c(this, intent, 0));
    }
}
