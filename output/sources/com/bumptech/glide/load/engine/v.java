package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f41684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f41685b = new Handler(Looper.getMainLooper(), new a());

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

    public final synchronized void a(s<?> sVar, boolean z12) {
        if (this.f41684a || z12) {
            this.f41685b.obtainMessage(1, sVar).sendToTarget();
        } else {
            this.f41684a = true;
            try {
                sVar.recycle();
            } catch (Exception unused) {
            }
            this.f41684a = false;
        }
    }
}
