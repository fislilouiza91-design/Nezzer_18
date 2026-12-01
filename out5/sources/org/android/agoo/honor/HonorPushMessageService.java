package org.android.agoo.honor;

import android.text.TextUtils;
import com.hihonor.push.sdk.HonorMessageService;
import com.taobao.accs.utl.ALog;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;
import pl1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HonorPushMessageService extends HonorMessageService {
    private static final String HONOR_TOKEN = "HONOR_TOKEN";
    private static final String TAG = "HonorPushMessageService";
    private AgooFactory agooFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*android.app.Service*/.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(b bVar) {
        super.onMessageReceived(bVar);
        try {
            String str = bVar.a;
            ALog.i(TAG, "onMessageReceived", new Object[]{"content", str});
            if (this.agooFactory == null) {
                AgooFactory agooFactory = new AgooFactory();
                this.agooFactory = agooFactory;
                agooFactory.init(this, null, null);
            }
            this.agooFactory.msgRecevie(str.getBytes(), AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR, null);
        } catch (Throwable th) {
            ALog.e(TAG, "onMessageReceived err", th, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String str) {
        super.onNewToken(str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ALog.i(TAG, "onToken", new Object[]{INoCaptchaComponent.token, str});
            NotifManager notifManager = new NotifManager();
            notifManager.init(getApplicationContext());
            notifManager.reportThirdPushToken(str, HONOR_TOKEN);
        } catch (Throwable th) {
            ALog.e(TAG, "onToken", th, new Object[0]);
        }
    }
}
