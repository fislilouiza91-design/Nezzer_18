package com.taobao.agoo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AgooCommondReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.agoo.AgooCommondReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String agooCustomServiceName = AdapterGlobalClientInfo.getAgooCustomServiceName(context.getPackageName());
                    intent.setFlags(0);
                    intent.setClassName(context, agooCustomServiceName);
                    IntentDispatch.dispatchIntent(context, intent);
                } catch (Throwable th2) {
                    ALog.e("AgooCommondReceiver", "onReceive error", th2, new Object[0]);
                }
            }
        });
    }
}
