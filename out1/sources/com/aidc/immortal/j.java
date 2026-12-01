package com.aidc.immortal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseInitApplication f6272a;

    public j(BaseInitApplication baseInitApplication) {
        this.f6272a = baseInitApplication;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6272a.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f6272a.unbindService(this);
    }
}
