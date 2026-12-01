package com.google.android.play.core.splitinstall.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f46242a;

    public /* synthetic */ e(f fVar) {
        this.f46242a = fVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f fVar = this.f46242a;
        fVar.f46251b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        fVar.a().post(new c(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f fVar = this.f46242a;
        fVar.f46251b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        fVar.a().post(new d(this));
    }
}
