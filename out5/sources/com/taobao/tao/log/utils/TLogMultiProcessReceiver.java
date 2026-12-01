package com.taobao.tao.log.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogController;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import java.util.Map;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogMultiProcessReceiver extends BroadcastReceiver {
    private static final String TAG = "TLogProcessReceiver";

    private void changeLogLevel(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            TLogController.getInstance().setLogLevel((LogLevel) intent.getSerializableExtra(TLogMultiProcessTool.PARAM_LOG_LEVEL));
        } catch (Exception e) {
            e.printStackTrace();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void flushLog() {
        try {
            TLogNative.appenderFlushData(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReceive$0(Intent intent) {
        try {
            intent.getAction();
            byte b = -1;
            if (Process.myPid() == intent.getIntExtra(TLogMultiProcessTool.PARAM_PID, -1)) {
                return;
            }
            String action = intent.getAction();
            int iHashCode = action.hashCode();
            if (iHashCode != -836891243) {
                if (iHashCode != -730623461) {
                    if (iHashCode == -268762717 && action.equals(TLogMultiProcessTool.ACTION_CHANGE_MODULE_LEVEL)) {
                        b = 2;
                    }
                } else if (action.equals(TLogMultiProcessTool.ACTION_FLUSH)) {
                    b = 0;
                }
            } else if (action.equals(TLogMultiProcessTool.ACTION_CHANGE_LOG_LEVEL)) {
                b = 1;
            }
            if (b == 0) {
                flushLog();
            } else if (b == 1) {
                changeLogLevel(intent);
            } else {
                if (b != 2) {
                    return;
                }
                changeModuleLevel(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if (!TLogMultiProcessTool.isEnable(context) || intent == null || intent.getAction() == null) {
            return;
        }
        final int i = 0;
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.utils.c
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        ((TLogMultiProcessReceiver) this).lambda$onReceive$0((Intent) intent);
                        break;
                    default:
                        g0.H((m61.c) this, (PasskeyCreateAccountResult) intent);
                        break;
                }
            }
        });
    }
}
