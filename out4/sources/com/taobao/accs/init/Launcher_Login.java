package com.taobao.accs.init;

import android.app.Application;
import android.text.TextUtils;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Launcher_Login implements Serializable {
    public void init(final Application application, final HashMap<String, Object> map) {
        ALog.i("Launcher_Login", "login", new Object[0]);
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_Login.1
            /* JADX WARN: Code duplicated, block: B:26:0x0057 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:24:0x0051, B:26:0x0057, B:29:0x0063, B:23:0x004a), top: B:33:0x004a }] */
            @Override // java.lang.Runnable
            public void run() {
                String str;
                Throwable th;
                String str2;
                try {
                    int iIntValue = ((Integer) map.get("envIndex")).intValue();
                    str = (String) map.get("onlineAppKey");
                    try {
                        if (iIntValue != 1) {
                            if ((iIntValue == 2) | (iIntValue == 3)) {
                                str2 = (String) map.get("dailyAppkey");
                            }
                            if (TextUtils.isEmpty(str)) {
                                ALog.e("Launcher_Login", "login get appkey null", new Object[0]);
                                str = "21646297";
                            }
                            Launcher_InitAccs.mContext = application;
                            Launcher_InitAccs.mAppkey = str;
                            Launcher_InitAccs.mForceBindUser = true;
                            Launcher_InitAccs.mUserId = (String) map.get("userId");
                            Launcher_InitAccs.mSid = (String) map.get(Constants.KEY_SID);
                            ACCSClient.getAccsClient().bindApp((String) map.get(Constants.KEY_TTID), Launcher_InitAccs.mAppReceiver);
                        }
                        str2 = (String) map.get("preAppKey");
                        str = str2;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ALog.e("Launcher_Login", "login get param error", th, new Object[0]);
                        } catch (Throwable th3) {
                            ALog.e("Launcher_Login", "login", th3, new Object[0]);
                            return;
                        }
                    }
                } catch (Throwable th4) {
                    str = null;
                    th = th4;
                }
                if (TextUtils.isEmpty(str)) {
                    ALog.e("Launcher_Login", "login get appkey null", new Object[0]);
                    str = "21646297";
                }
                Launcher_InitAccs.mContext = application;
                Launcher_InitAccs.mAppkey = str;
                Launcher_InitAccs.mForceBindUser = true;
                Launcher_InitAccs.mUserId = (String) map.get("userId");
                Launcher_InitAccs.mSid = (String) map.get(Constants.KEY_SID);
                ACCSClient.getAccsClient().bindApp((String) map.get(Constants.KEY_TTID), Launcher_InitAccs.mAppReceiver);
            }
        });
    }
}
