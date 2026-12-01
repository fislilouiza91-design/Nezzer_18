package com.taobao.message.kit.util;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AppOpsUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String OP_POST_NOTIFICATION_VAR = "OP_POST_NOTIFICATION";
    public static final String OP_SYSTEM_ALERT_WINDOW_VAR = "OP_SYSTEM_ALERT_WINDOW";
    private static final String TAG = "AppOpsUtil";

    public enum OptionCheckResult {
        ALLOWED("allowed"),
        NOT_ALLOWED("notAllowed"),
        UNKNOW("unknow");

        private String type;

        OptionCheckResult(String str) {
            this.type = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.type.toString();
        }

        public String type() {
            return this.type;
        }
    }

    public static OptionCheckResult checkOption(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810709873")) {
            return (OptionCheckResult) iSurgeon.surgeon$dispatch("810709873", new Object[]{context, str});
        }
        OptionCheckResult optionCheckResult = OptionCheckResult.UNKNOW;
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i12 = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField(str).get(appOpsManager);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i12), packageName)).intValue() == 0 ? OptionCheckResult.ALLOWED : OptionCheckResult.NOT_ALLOWED;
        } catch (Throwable th2) {
            MessageLog.e(TAG, th2, new Object[0]);
            return optionCheckResult;
        }
    }
}
