package pl1;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements ServiceConnection {
    public Messenger a;
    public Bundle b;
    public Context c;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.b);
        try {
            this.a.send(messageObtain);
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            this.c.unbindService(this);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        this.b = null;
        this.c = null;
    }
}
