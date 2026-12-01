package com.facebook.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.facebook.login.g f42588a;

    public h0(com.facebook.login.g gVar) {
        this.f42588a = gVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NotNull Message message) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.i.f(message, "message");
                com.facebook.login.g gVar = this.f42588a;
                gVar.getClass();
                if (message.what == gVar.f42783g) {
                    Bundle data = message.getData();
                    if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                        gVar.a(null);
                    } else {
                        gVar.a(data);
                    }
                    try {
                        gVar.f42777a.unbindService(gVar);
                        return;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                return;
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
                return;
            }
            dh1.a.a(this, th);
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }
}
