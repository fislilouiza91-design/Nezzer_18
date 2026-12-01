package org.android.agoo.gcm;

import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.taobao.accs.utl.ALog;
import org.android.agoo.control.AgooFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AgooFirebaseMessagingService extends FirebaseMessagingService {
    AgooFactory agooFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        ALog.d(GcmRegister.TAG, "AgooFirebaseMessagingService oncreate", new Object[0]);
        AgooFactory agooFactory = new AgooFactory();
        this.agooFactory = agooFactory;
        agooFactory.init(this, null, null);
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
        try {
            ALog.d(GcmRegister.TAG, "onMessageReceived", new Object[0]);
            if (remoteMessage.getData() != null) {
                String str = (String) remoteMessage.getData().get("payload");
                ALog.d(GcmRegister.TAG, "onMessageReceived", new Object[]{"payload msg", str});
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.agooFactory.msgRecevie(str.getBytes("UTF-8"), "gcm", null);
            }
        } catch (Throwable th) {
            ALog.e(GcmRegister.TAG, "onMessageReceived", th, new Object[0]);
        }
    }
}
