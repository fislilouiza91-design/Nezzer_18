package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class WithinAppServiceBinder extends Binder {
    private final IntentHandler intentHandler;

    public interface IntentHandler {
        xi1.g<Void> handle(Intent intent);
    }

    public WithinAppServiceBinder(IntentHandler intentHandler) {
        this.intentHandler = intentHandler;
    }

    public void send(final WithinAppServiceConnection.BindRequest bindRequest) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        this.intentHandler.handle(bindRequest.intent).b(new androidx.profileinstaller.g(), new xi1.c() { // from class: com.google.firebase.messaging.a0
            @Override // xi1.c
            public final void a(xi1.g gVar) {
                bindRequest.finish();
            }
        });
    }
}
