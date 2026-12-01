package com.google.android.gms.wallet.callback;

import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BasePaymentDataCallbacksService extends c {
    public abstract a createPaymentDataCallbacks();

    @Override // com.google.android.gms.wallet.callback.c, android.app.Service
    @CallSuper
    public IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // com.google.android.gms.wallet.callback.c, android.app.Service
    @CallSuper
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.google.android.gms.wallet.callback.c
    public final void onRunTask(String str, CallbackInput callbackInput, b<CallbackOutput> bVar) {
        if (callbackInput.getCallbackType() == 0) {
            throw new IllegalStateException("Callback Types must be set");
        }
        createPaymentDataCallbacks();
        if (callbackInput.getCallbackType() == 1) {
            throw null;
        }
        if (callbackInput.getCallbackType() != 2) {
            throw new IllegalStateException("Unknown Callback Types");
        }
        throw null;
    }
}
