package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43386a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue f43387b = new LinkedBlockingQueue();

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final IBinder a() throws InterruptedException {
        com.google.android.gms.common.internal.g.h("BlockingServiceConnection.getService() called on main thread");
        if (this.f43386a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f43386a = true;
        return (IBinder) this.f43387b.take();
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final IBinder b() throws InterruptedException, TimeoutException {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.google.android.gms.common.internal.g.h("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f43386a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f43386a = true;
        IBinder iBinder = (IBinder) this.f43387b.poll(10000L, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f43387b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
