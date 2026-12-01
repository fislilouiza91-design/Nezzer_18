package com.google.android.gms.wallet.callback;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    public final CallbackInput a;
    public final String b;
    public final d c;
    public final /* synthetic */ c d;

    public f(c cVar, CallbackInput callbackInput, Messenger messenger, String str, int i) {
        this.d = cVar;
        this.a = callbackInput;
        this.b = str;
        this.c = new d(messenger, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Log.isLoggable("BaseCallbackTaskService", 4)) {
            Locale locale = Locale.US;
        }
        try {
            this.d.onRunTask(this.b, this.a, this.c);
        } catch (Throwable th) {
            d dVar = this.c;
            CallbackOutput.a aVarZze = CallbackOutput.zze();
            int i = this.a.zzex;
            CallbackOutput callbackOutput = CallbackOutput.this;
            callbackOutput.zzex = i;
            callbackOutput.zzfa = 5;
            String message = th.getMessage();
            CallbackOutput callbackOutput2 = CallbackOutput.this;
            callbackOutput2.zzfc = message;
            synchronized (dVar) {
                if (dVar.a != null) {
                    try {
                        com.google.android.gms.common.internal.g.a("Callback Response Status must be set - status value must be non-zero.", callbackOutput2.zzfa != 0);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        messageObtain.arg1 = dVar.b;
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("extra_callback_output", ai1.b.b(callbackOutput2));
                        messageObtain.setData(bundle);
                        dVar.a.send(messageObtain);
                        dVar.a = null;
                    } catch (RemoteException unused) {
                    }
                }
                throw th;
            }
        }
    }
}
