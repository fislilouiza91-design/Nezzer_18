package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            try {
                ((s) message.obj).recycle();
            } catch (Exception unused) {
            }
            return true;
        }
    }

    public final synchronized void a(s<?> sVar, boolean z) {
        if (this.a || z) {
            this.b.obtainMessage(1, sVar).sendToTarget();
        } else {
            this.a = true;
            try {
                sVar.recycle();
            } catch (Exception unused) {
            }
            this.a = false;
        }
    }
}
