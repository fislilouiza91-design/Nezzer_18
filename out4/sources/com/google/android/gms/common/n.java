package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SuppressLint({"HandlerLeak"})
public final class n extends mi1.e {
    public final Context a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h hVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.b = hVar;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = i.a;
        h hVar = this.b;
        Context context = this.a;
        int iB = hVar.b(i, context);
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = hVar.a(context, iB, "n");
            hVar.f(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, com.google.android.gms.internal.common.g.a | 134217728));
        }
    }
}
