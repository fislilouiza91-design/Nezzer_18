package org.android.agoo.honor;

import android.app.Application;
import android.text.TextUtils;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import org.android.agoo.control.NotifManager;
import pl1.a;
import pl1.i;
import pl1.j;
import pl1.l0;
import pl1.p;
import pl1.s;
import pl1.x;
import pl1.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HonorRegister {
    private static final String TAG = "HonorRegister";
    public static boolean isChannelRegister = false;

    public static void register(Application application) {
        registerBundle(application, false);
    }

    public static void registerBundle(final Application application, boolean z) {
        try {
            isChannelRegister = z;
            if (!z && !UtilityImpl.isMainProcess(application)) {
                ALog.e(TAG, "register not in main process, return", new Object[0]);
                return;
            }
            y yVar = y.e;
            l0 l0Var = new l0();
            l0Var.a = application.getApplicationContext();
            l0Var.b = true;
            i.b(new p(l0Var));
            if (HonorPushErrorEnum.SUCCESS.statusCode == j.j(application)) {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.honor.HonorRegister.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            BaseNotifyClickActivity.addNotifyListener(new HonorParseImpl());
                            a<String> aVar = new a<String>() { // from class: org.android.agoo.honor.HonorRegister.1.1
                                public void onFailure(int i, String str) {
                                    ALog.e(HonorRegister.TAG, "getToken failed.", new Object[]{"errorCode", Integer.valueOf(i), "errorString", str});
                                }

                                public void onSuccess(String str) {
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    ALog.i(HonorRegister.TAG, "onToken", new Object[]{INoCaptchaComponent.token, str});
                                    NotifManager notifManager = new NotifManager();
                                    notifManager.init(application);
                                    notifManager.reportThirdPushToken(str, "HONOR_TOKEN");
                                }
                            };
                            i.b(new x(y.e, new s(aVar, false), aVar));
                        } catch (Exception e) {
                            ALog.e(HonorRegister.TAG, "getToken failed.", e, new Object[0]);
                        }
                    }
                });
            } else {
                ALog.e(TAG, "the device not support honor push", new Object[0]);
            }
        } catch (Throwable th) {
            ALog.e(TAG, "register", th, new Object[0]);
        }
    }
}
