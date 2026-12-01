package com.google.android.gms.wallet.callback;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import androidx.annotation.CallSuper;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c extends Service {
    public Messenger a = new Messenger(new e(this, Looper.getMainLooper()));

    @VisibleForTesting
    public ExecutorService b;

    public static void zza(c cVar, f fVar) {
        cVar.b.execute(fVar);
    }

    @Override // android.app.Service
    @CallSuper
    public IBinder onBind(Intent intent) {
        return this.a.getBinder();
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        super.onCreate();
        this.a = new Messenger(new e(this, Looper.getMainLooper()));
        this.b = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
    }

    public abstract void onRunTask(String str, CallbackInput callbackInput, b<CallbackOutput> bVar);
}
