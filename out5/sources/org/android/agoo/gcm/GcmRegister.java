package org.android.agoo.gcm;

import android.content.Context;
import com.google.android.gms.common.internal.g;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.a;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import mk1.e;
import mk1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GcmRegister {
    public static final String TAG = "GcmPush";
    private static volatile boolean isRegistered = false;

    public static void register(final Context context, final String str, final String str2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.gcm.GcmRegister.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (GcmRegister.isRegistered) {
                        ALog.w(GcmRegister.TAG, "registered already", new Object[0]);
                        return;
                    }
                    boolean unused = GcmRegister.isRegistered = true;
                    String str3 = str;
                    String str4 = str2;
                    g.f(str4, "ApplicationId must be set.");
                    try {
                        e.f(context.getApplicationContext(), new f(str4, (String) null, (String) null, (String) null, str3, (String) null, (String) null));
                    } catch (Throwable th) {
                        ALog.w(GcmRegister.TAG, "register initializeApp", th, new Object[0]);
                    }
                    a aVar = FirebaseInstanceId.j;
                    String strH = FirebaseInstanceId.getInstance(e.c()).h();
                    ALog.i(GcmRegister.TAG, "register", new Object[]{INoCaptchaComponent.token, strH});
                    AgooFirebaseInstanceIDService.reportGcmToken(context, strH);
                } catch (Throwable th2) {
                    ALog.e(GcmRegister.TAG, "register", th2, new Object[0]);
                }
            }
        });
    }
}
