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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Messenger f65865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f65866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f65867c;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f65865a = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f65866b);
        try {
            this.f65865a.send(messageObtain);
        } catch (Exception e12) {
            e12.getMessage();
        }
        try {
            this.f65867c.unbindService(this);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f65865a = null;
        this.f65866b = null;
        this.f65867c = null;
    }
}
