package com.taobao.orange.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OrangeReceiver extends BroadcastReceiver {
    private static final String TAG = "OrangeReceiver";
    public static volatile boolean networkValid = false;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        if (intent != null && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.receiver.OrangeReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!AndroidUtil.isNetworkConnected(context)) {
                        OrangeReceiver.networkValid = false;
                    } else {
                        if (OrangeReceiver.networkValid) {
                            return;
                        }
                        OrangeReceiver.networkValid = true;
                        OLog.i(OrangeReceiver.TAG, "onReceive network valid", new Object[0]);
                        ConfigCenter.getInstance().retryFailRequests();
                    }
                }
            });
        }
    }
}
