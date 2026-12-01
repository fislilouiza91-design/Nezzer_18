package com.aidc.immortal.sync;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import t6.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AuthenticatorService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f6292a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f6292a.getIBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f6292a = new a(this);
    }
}
