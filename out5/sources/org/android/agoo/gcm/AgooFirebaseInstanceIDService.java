package org.android.agoo.gcm;

import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdService;
import com.google.firebase.iid.a;
import com.taobao.accs.utl.ALog;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import mk1.e;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AgooFirebaseInstanceIDService extends FirebaseInstanceIdService {
    public static final String GCM_TOKEN = "gcm";

    public static void reportGcmToken(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        NotifManager notifManager = new NotifManager();
        notifManager.init(context.getApplicationContext());
        notifManager.reportThirdPushToken(str, "gcm", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        ALog.d(GcmRegister.TAG, "Token注册服务已经开启", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTokenRefresh() {
        a aVar = FirebaseInstanceId.j;
        String strH = FirebaseInstanceId.getInstance(e.c()).h();
        ALog.i(GcmRegister.TAG, "onTokenRefresh", new Object[]{INoCaptchaComponent.token, strH});
        reportGcmToken(this, strH);
    }
}
