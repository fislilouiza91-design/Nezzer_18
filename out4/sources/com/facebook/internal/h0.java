package com.facebook.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 extends Handler {
    public final /* synthetic */ com.facebook.result.g a;

    public h0(com.facebook.result.g gVar) {
        this.a = gVar;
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
                com.facebook.result.g gVar = this.a;
                gVar.getClass();
                if (message.what == gVar.g) {
                    Bundle data = message.getData();
                    if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                        gVar.a(null);
                    } else {
                        gVar.a(data);
                    }
                    try {
                        gVar.a.unbindService(gVar);
                        return;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                return;
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return;
            }
            dh1.a.a(this, th);
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }
}
