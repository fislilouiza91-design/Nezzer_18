package com.huawei.hms.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ServiceConnection f47547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f47548b = null;

    public class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f47549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f47550b;

        public a(Bundle bundle, Context context) {
            this.f47549a = bundle;
            this.f47550b = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HMSLog.i("RemoteService", "remote service onConnected");
            p.this.f47548b = new Messenger(iBinder);
            Message messageObtain = Message.obtain();
            messageObtain.setData(this.f47549a);
            try {
                p.this.f47548b.send(messageObtain);
            } catch (RemoteException unused) {
                HMSLog.i("RemoteService", "remote service message send failed");
            }
            HMSLog.i("RemoteService", "remote service unbindservice");
            this.f47550b.unbindService(p.this.f47547a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            HMSLog.i("RemoteService", "remote service onDisconnected");
            p.this.f47548b = null;
        }
    }

    public boolean a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.f47547a = new a(bundle, applicationContext);
        HMSLog.i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f47547a, 1);
    }
}
