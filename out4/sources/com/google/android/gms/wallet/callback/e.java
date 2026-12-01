package com.google.android.gms.wallet.callback;

import android.os.Looper;
import android.os.Message;
import android.os.Messenger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends com.google.android.gms.internal.wallet.c {
    public final /* synthetic */ c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, Looper looper) {
        super(looper);
        this.a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.replyTo == null) {
            return;
        }
        CallbackInput callbackInput = (CallbackInput) ai1.b.a(message.getData().getByteArray("extra_callback_input"), CallbackInput.CREATOR);
        Messenger messenger = message.replyTo;
        String string = message.getData().getString("message_task_tag");
        int i = message.arg1;
        c cVar = this.a;
        c.zza(cVar, new f(cVar, callbackInput, messenger, string, i));
    }
}
