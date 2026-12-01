package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Future<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelableFuture f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NetworkResponse f4819b;

    public a(NetworkResponse networkResponse) {
        this.f4819b = networkResponse;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z12) {
        ParcelableFuture parcelableFuture = this.f4818a;
        if (parcelableFuture == null) {
            return false;
        }
        try {
            return parcelableFuture.cancel(z12);
        } catch (RemoteException e12) {
            ALog.g("anet.FutureResponse", "[cancel]", null, e12, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final l get() throws ExecutionException, InterruptedException {
        NetworkResponse networkResponse = this.f4819b;
        if (networkResponse != null) {
            return networkResponse;
        }
        ParcelableFuture parcelableFuture = this.f4818a;
        if (parcelableFuture != null) {
            try {
                return parcelableFuture.get(20000L);
            } catch (RemoteException e12) {
                ALog.g("anet.FutureResponse", "[get]", null, e12, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        try {
            return this.f4818a.isCancelled();
        } catch (RemoteException e12) {
            ALog.g("anet.FutureResponse", "[isCancelled]", null, e12, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        try {
            return this.f4818a.isDone();
        } catch (RemoteException e12) {
            ALog.g("anet.FutureResponse", "[isDone]", null, e12, new Object[0]);
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public final l get(long j12, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        NetworkResponse networkResponse = this.f4819b;
        if (networkResponse != null) {
            return networkResponse;
        }
        ParcelableFuture parcelableFuture = this.f4818a;
        if (parcelableFuture != null) {
            try {
                return parcelableFuture.get(j12);
            } catch (RemoteException e12) {
                ALog.g("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e12, new Object[0]);
            }
        }
        return null;
    }
}
