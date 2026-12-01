package com.aidc.immortal;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class ProcessStateService extends Service {
    private static final ServiceConnection serviceConnection = new a();
    private final AtomicBoolean isServiceBound = new AtomicBoolean(false);

    public static class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private void bindService() {
        getApplication().bindService(new Intent(this, (Class<?>) ProcessStateService.class), serviceConnection, 1);
    }

    @Override // android.app.Service
    @Nullable
    @Keep
    @SuppressLint({"WrongConstant"})
    public IBinder onBind(Intent intent) {
        if (this.isServiceBound.compareAndSet(false, true)) {
            bindService();
        }
        return new Binder();
    }
}
