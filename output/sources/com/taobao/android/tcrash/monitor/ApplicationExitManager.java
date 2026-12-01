package com.taobao.android.tcrash.monitor;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.ObjectInvoker;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ApplicationExitManager {
    private final ApplicationExit mAppExit;

    public interface ApplicationExit {
        Data getLastExitInfo();
    }

    public static class ApplicationExitImpl implements ApplicationExit {
        private final Context mContext;
        private final String mProcessName;
        private final SharedPreferences preferences;

        public ApplicationExitImpl(Context context, String str) {
            this.mContext = context;
            this.mProcessName = str;
            this.preferences = context.getSharedPreferences("ApplicationExitImpl", 0);
        }

        private int getMyLastPid() {
            return this.preferences.getInt(this.mProcessName, 0);
        }

        private void saveMyPid() {
            this.preferences.edit().putInt(this.mProcessName, Process.myPid()).apply();
        }

        @Override // com.taobao.android.tcrash.monitor.ApplicationExitManager.ApplicationExit
        @TargetApi(30)
        public Data getLastExitInfo() {
            try {
                List historicalProcessExitReasons = ((ActivityManager) this.mContext.getSystemService(ActivityManager.class)).getHistoricalProcessExitReasons(this.mContext.getPackageName(), getMyLastPid(), 1);
                saveMyPid();
                Iterator it = historicalProcessExitReasons.iterator();
                if (!it.hasNext()) {
                    return null;
                }
                ApplicationExitInfo applicationExitInfoA = androidx.work.impl.utils.b.a(it.next());
                int reason = applicationExitInfoA.getReason();
                String strValueOf = String.valueOf(reason);
                String str = "-1";
                try {
                    strValueOf = (String) ObjectInvoker.wrap(applicationExitInfoA).invoke("reasonCodeToString", Integer.valueOf(reason)).toObject();
                } catch (Throwable th2) {
                    Logger.printThrowable(th2);
                }
                try {
                    Integer num = (Integer) ObjectInvoker.wrap(applicationExitInfoA).get("mSubReason").toObject();
                    num.getClass();
                    str = (String) ObjectInvoker.wrap(applicationExitInfoA).invoke("subreasonToString", num).toObject();
                } catch (Throwable th3) {
                    Logger.printThrowable(th3);
                }
                return new Data(strValueOf + MMYYInputEditText.Separator + str, applicationExitInfoA.toString());
            } catch (Exception e12) {
                Logger.printThrowable(e12);
                return null;
            }
        }
    }

    public static class Data {
        public final String content;
        public final String reason;

        public Data(String str, String str2) {
            this.reason = str;
            this.content = str2;
        }
    }

    public static class EmptyApplicationExit implements ApplicationExit {
        private EmptyApplicationExit() {
        }

        @Override // com.taobao.android.tcrash.monitor.ApplicationExitManager.ApplicationExit
        public Data getLastExitInfo() {
            return null;
        }
    }

    public ApplicationExitManager(Context context, String str) {
        this.mAppExit = Build.VERSION.SDK_INT >= 30 ? new ApplicationExitImpl(context, str) : new EmptyApplicationExit();
    }

    @TargetApi(30)
    public Data getLastExitInfo() {
        return this.mAppExit.getLastExitInfo();
    }
}
