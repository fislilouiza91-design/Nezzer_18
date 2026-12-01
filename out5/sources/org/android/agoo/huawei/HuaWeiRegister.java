package org.android.agoo.huawei;

import android.app.Application;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HuaWeiRegister {
    private static final String TAG = "HuaWeiRegister";
    public static boolean isChannelRegister = false;

    private static boolean checkDevice(Context context) {
        return context != null && HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context, 20600000) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getToken(final Context context) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.huawei.HuaWeiRegister.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.huawei.hms.client.appid");
                    String strReplace = TextUtils.isEmpty(string) ? "" : string.replace("appid=", "");
                    ALog.i(HuaWeiRegister.TAG, "onToken", new Object[]{"appId", strReplace});
                    String token = TextUtils.isEmpty(strReplace) ? HmsInstanceId.getInstance(context).getToken() : HmsInstanceId.getInstance(context).getToken(strReplace, "HCM");
                    if (TextUtils.isEmpty(token)) {
                        return;
                    }
                    ALog.i(HuaWeiRegister.TAG, "onToken", new Object[]{INoCaptchaComponent.token, token});
                    NotifManager notifManager = new NotifManager();
                    notifManager.init(context);
                    notifManager.reportThirdPushToken(token, "HW_TOKEN");
                } catch (Exception unused) {
                }
            }
        });
    }

    public static void register(Application application) {
        registerBundle(application, false);
    }

    public static void registerAsync(final Application application) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: org.android.agoo.huawei.HuaWeiRegister.1
            @Override // java.lang.Runnable
            public void run() {
                HuaWeiRegister.registerBundle(application, false);
            }
        });
    }

    public static void registerBundle(final Application application, boolean z) {
        try {
            isChannelRegister = z;
            if (!z && !UtilityImpl.isMainProcess(application)) {
                ALog.e(TAG, "register not in main process, return", new Object[0]);
            } else if (!checkDevice(application)) {
                ALog.e(TAG, "register checkDevice false", new Object[0]);
            } else {
                BaseNotifyClickActivity.addNotifyListener(new HuaweiMsgParseImpl());
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.android.agoo.huawei.HuaWeiRegister.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ALog.i(HuaWeiRegister.TAG, "register begin", new Object[]{"isChannel", Boolean.valueOf(HuaWeiRegister.isChannelRegister)});
                        HuaWeiRegister.getToken(application.getApplicationContext());
                    }
                }, 5000L);
            }
        } catch (Throwable th) {
            ALog.e(TAG, "register", th, new Object[0]);
        }
    }
}
